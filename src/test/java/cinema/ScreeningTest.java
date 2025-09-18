package cinema;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class ScreeningTest {

    @Test
    void 좌석을_예약할_수_있다() {
        Movie movie = new Movie("영화", Duration.ofMinutes(120), new Money(10000));
        Screening screening = new Screening(movie, LocalDateTime.of(2025, 9, 18, 20, 0));
        Seat seat = new Seat("A1");

        boolean result = screening.reserve(seat);

        assertThat(result).isTrue();
    }

    @Test
    void 이미_예약된_좌석은_예약할_수_없다() {
        Movie movie = new Movie("영화", java.time.Duration.ofMinutes(120), new Money(10000));
        Screening screening = new Screening(movie, LocalDateTime.of(2025, 9, 18, 20, 0));
        Seat seat = new Seat("A1");
        screening.reserve(seat);

        boolean result = screening.reserve(new Seat("A1")); // 같은 좌석

        assertThat(result).isFalse();
    }

}
