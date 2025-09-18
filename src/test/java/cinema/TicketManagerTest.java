package cinema;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class TicketManagerTest {

    @Test
    void 예매에_성공하면_좌석이_예약된다() {
        Cinema cinema = new Cinema(
                LocalDateTime.of(2025, 9, 18, 7, 0),
                LocalDateTime.of(2025, 9, 18, 23, 0)
        );
        cinema.addMovie("영화", Duration.ofMinutes(120), new Money(15000));

        TicketManager manager = new TicketManager(cinema);
        LocalDateTime startTime = LocalDateTime.of(2025, 9, 18, 7, 0);
        Ticket ticket = new Ticket("영화", startTime, "A1");

        boolean reserved = manager.reserveScreening(ticket);

        assertThat(reserved).isTrue();
    }

    @Test
    void 같은_좌석은_두번_예매할_수_없다() {
        Cinema cinema = new Cinema(
                LocalDateTime.of(2025, 9, 18, 7, 0),
                LocalDateTime.of(2025, 9, 18, 23, 0)
        );
        cinema.addMovie("영화", Duration.ofMinutes(120), new Money(15000));

        TicketManager manager = new TicketManager(cinema);
        LocalDateTime startTime = LocalDateTime.of(2025, 9, 18, 7, 0);
        Ticket ticket1 = new Ticket("영화", startTime, "A1");
        Ticket ticket2 = new Ticket("영화", startTime, "A1");

        boolean try1 = manager.reserveScreening(ticket1);
        boolean try2 = manager.reserveScreening(ticket2);

        assertThat(try1).isTrue();
        assertThat(try2).isFalse();
    }

    @Test
    void 존재하지_않는_영화는_오류를_발생시킨다() {
        Cinema cinema = new Cinema(
                LocalDateTime.of(2025, 9, 18, 7, 0),
                LocalDateTime.of(2025, 9, 18, 23, 0)
        );

        assertThrows(IllegalArgumentException.class, () ->
                cinema.findScreeningByTitleAndStartTime("없는영화", LocalDateTime.of(2025, 9, 18, 9, 0))
        );
    }

    @Test
    void 상영시간이_맞지않는_티켓은_오류를_발생시킨다() {
        Cinema cinema = new Cinema(
                LocalDateTime.of(2025, 9, 18, 7, 0),
                LocalDateTime.of(2025, 9, 18, 23, 0)
        );
        cinema.addMovie("영화", Duration.ofMinutes(120), new Money(15000));

        assertThrows(IllegalArgumentException.class, () ->
                cinema.findScreeningByTitleAndStartTime("영화", LocalDateTime.of(2025, 9, 18, 7, 30))
        );
    }

    @Test
    void 무비데이와_시간할인_동시적용_후_포인트와_결제수단할인을_순서대로_적용한다() {
        Cinema cinema = new Cinema(
                LocalDateTime.of(2025, 9, 10, 7, 0),
                LocalDateTime.of(2025, 9, 10, 23, 0)
        );
        assertTrue(cinema.addMovie("영화", Duration.ofMinutes(120), new Money(10_000)));
        TicketManager manager = new TicketManager(cinema);

        LocalDateTime screeningStart = LocalDateTime.of(2025, 9, 10, 7, 0);
        Ticket ticket = new Ticket("영화", screeningStart, "A1");

        Reservation reservation = manager.reserveScreening(ticket, 3_000, PaymentMethod.CREDIT_CARD);

        // 무비데이 10%(10,000 → 9,000) → 시간 2,000원(9,000 → 7,000)
        // 포인트 3,000 차감(7,000 → 4,000) → 카드 5% 할인(4,000 → 3,800)
        assertThat(reservation.getFinalPay().getAmount()).isEqualTo(3_800);
    }

}
