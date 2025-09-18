package cinema;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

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

}
