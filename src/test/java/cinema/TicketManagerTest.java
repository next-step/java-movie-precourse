package cinema;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;

class TicketManagerTest {

    @Test
    void 같은_좌석은_두번_예매할_수_없다() {
        Cinema cinema = new Cinema(
                LocalDateTime.of(2025, 9, 18, 7, 0),
                LocalDateTime.of(2025, 9, 18, 23, 0)
        );
        cinema.addMovie("영화", Duration.ofMinutes(120), new Money(15_000));

        TicketManager manager = new TicketManager(cinema);
        LocalDateTime startTime = LocalDateTime.of(2025, 9, 18, 7, 0);
        Ticket ticket = new Ticket("영화", startTime, "A1");

        Reservation reservation = manager.reserveScreenings(List.of(ticket), 0, PaymentMethod.CASH);
        assertThat(reservation.getFinalPay().getAmount()).isPositive();

        assertThrows(IllegalArgumentException.class, () ->
                manager.reserveScreenings(List.of(ticket), 0, PaymentMethod.CASH)
        );
    }

    @Test
    void 존재하지_않는_영화는_오류를_발생시킨다() {
        Cinema cinema = new Cinema(
                LocalDateTime.of(2025, 9, 18, 7, 0),
                LocalDateTime.of(2025, 9, 18, 23, 0)
        );

        TicketManager manager = new TicketManager(cinema);
        Ticket ticket = new Ticket("없는영화", LocalDateTime.of(2025, 9, 18, 9, 0), "A1");

        assertThrows(IllegalArgumentException.class, () ->
                manager.reserveScreenings(List.of(ticket), 0, PaymentMethod.CASH)
        );
    }

    @Test
    void 상영시간이_맞지않는_티켓은_오류를_발생시킨다() {
        Cinema cinema = new Cinema(
                LocalDateTime.of(2025, 9, 18, 7, 0),
                LocalDateTime.of(2025, 9, 18, 23, 0)
        );
        cinema.addMovie("영화", Duration.ofMinutes(120), new Money(15_000));

        // 07:30은 자동 생성 회차(07:00/09:00/11:00 ...)에 없음
        Ticket wrongTime = new Ticket("영화", LocalDateTime.of(2025, 9, 18, 7, 30), "A1");
        TicketManager manager = new TicketManager(cinema);

        assertThrows(IllegalArgumentException.class, () ->
                manager.reserveScreenings(List.of(wrongTime), 0, PaymentMethod.CASH)
        );
    }

    @Test
    void 무비데이와_시간할인_동시적용_후_포인트와_결제수단할인을_순서대로_적용한다() {
        Cinema cinema = new Cinema(
                LocalDateTime.of(2025, 9, 10, 7, 0), // 무비데이(10일)
                LocalDateTime.of(2025, 9, 10, 23, 0)
        );
        assertTrue(cinema.addMovie("영화", Duration.ofMinutes(120), new Money(10_000)));
        TicketManager manager = new TicketManager(cinema);

        Ticket ticket = new Ticket("영화", LocalDateTime.of(2025, 9, 10, 7, 0), "A1");

        Reservation reservation = manager.reserveScreenings(List.of(ticket), 3_000, PaymentMethod.CREDIT_CARD);

        // 무비데이 10%(10,000 → 9,000) → 시간 2,000원(9,000 → 7,000)
        // 포인트 3,000 차감(7,000 → 4,000) → 카드 5% 할인(4,000 → 3,800)
        assertThat(reservation.getFinalPay().getAmount()).isEqualTo(3_800);
    }

    @Test
    void 여러_티켓_배치_예매_성공_총액_할인_적용_시간할인x() {
        Cinema cinema = new Cinema(
                LocalDateTime.of(2025, 9, 20, 7, 0),
                LocalDateTime.of(2025, 9, 20, 23, 0)
        );
        cinema.addMovie("A", Duration.ofMinutes(120), new Money(10_000));
        cinema.addMovie("B", Duration.ofMinutes(150), new Money(10_000));

        TicketManager manager = new TicketManager(cinema);

        // A 07:00 시작 >> 무비데이 + 시간할인
        // B 12:00 시작 >> 무비데이
        Ticket t1 = new Ticket("A", LocalDateTime.of(2025, 9, 20, 7, 0), "A1");
        Ticket t2 = new Ticket("B", LocalDateTime.of(2025, 9, 20, 12, 0), "B1");

        // 개별 금액:
        // t1: 10,000 -> 9,000(10% 할인) -> 7,000(2,000원 할인)
        // t2: 10,000 -> 9,000(10% 할인)
        // 합계: 16,000
        // 포인트 1,000 -> 15,000
        // 결제(카드 5%) -> 14,250
        Reservation reservation = manager.reserveScreenings(List.of(t1, t2), 1_000, PaymentMethod.CREDIT_CARD);

        assertThat(reservation.getFinalPay().getAmount()).isEqualTo(14_250);
    }

    @Test
    void 여러_티켓_배치_예매_성공_총액_할인_적용_무비데이x() {
        Cinema cinema = new Cinema(
                LocalDateTime.of(2025, 9, 12, 7, 0),
                LocalDateTime.of(2025, 9, 12, 23, 0)
        );
        cinema.addMovie("A", Duration.ofMinutes(120), new Money(10_000));
        cinema.addMovie("B", Duration.ofMinutes(150), new Money(10_000));

        TicketManager manager = new TicketManager(cinema);

        Ticket t1 = new Ticket("A", LocalDateTime.of(2025, 9, 12, 7, 0), "A1"); // 시간할인 적용
        Ticket t2 = new Ticket("B", LocalDateTime.of(2025, 9, 12, 12, 0), "B1"); // 할인 없음

        // 개별 금액: 8,000 + 10,000 = 18,000
        // 포인트 1,000 -> 17,000
        // 결제(카드 5%) -> 16,150
        Reservation reservation = manager.reserveScreenings(List.of(t1, t2), 1_000, PaymentMethod.CREDIT_CARD);

        assertThat(reservation.getFinalPay().getAmount()).isEqualTo(16_150);
    }

    @Test
    void 시간이_겹치면_배치_예매_실패() {
        Cinema cinema = new Cinema(
                LocalDateTime.of(2025, 9, 18, 7, 0),
                LocalDateTime.of(2025, 9, 18, 23, 0)
        );
        cinema.addMovie("A", Duration.ofMinutes(150), new Money(10_000));
        cinema.addMovie("B", Duration.ofMinutes(120), new Money(10_000));

        TicketManager manager = new TicketManager(cinema);

        // A 07:00~09:30, B 08:00~10:00 겹침
        Ticket t1 = new Ticket("A", LocalDateTime.of(2025, 9, 18, 7, 0), "C1");
        Ticket t2 = new Ticket("B", LocalDateTime.of(2025, 9, 18, 8, 0), "D1");

        assertThrows(IllegalArgumentException.class,
                () -> manager.reserveScreenings(List.of(t1, t2), 0, PaymentMethod.CASH));
    }

    @Test
    void 좌석_중복이면_배치_예매_실패() {
        Cinema cinema = new Cinema(
                LocalDateTime.of(2025, 9, 18, 7, 0),
                LocalDateTime.of(2025, 9, 18, 23, 0)
        );
        cinema.addMovie("영화", Duration.ofMinutes(120), new Money(10_000));

        TicketManager manager = new TicketManager(cinema);

        LocalDateTime start = LocalDateTime.of(2025, 9, 18, 7, 0);
        Ticket t1 = new Ticket("영화", start, "A1");
        Ticket t2 = new Ticket("영화", start, "A1"); // 같은 좌석

        assertThrows(IllegalArgumentException.class,
                () -> manager.reserveScreenings(List.of(t1, t2), 0, PaymentMethod.CASH));
    }

}
