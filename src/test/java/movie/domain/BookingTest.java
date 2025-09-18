package movie.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BookingTest {

    private Movie movie;
    private Booking booking;

    @BeforeEach
    void setUp() {
        movie = new Movie(
                "Test Movie",
                Duration.ofMinutes(120),
                LocalDate.now(),
                LocalDate.now().plusMonths(1)
        );
        booking = new Booking();
    }

    @Test
    @DisplayName("시간이 겹치지 않는 상영들은 정상적으로 추가된다")
    void addNonOverlappingScreenings() {
        Screening screening1 = new Screening(movie, LocalDateTime.of(2025, 1, 1, 10, 0));
        Screening screening2 = new Screening(movie, LocalDateTime.of(2025, 1, 1, 13, 0));

        assertThatCode(() -> {
            booking.addScreening(screening1, List.of());
            booking.addScreening(screening2, List.of());
        }).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("시간이 겹치는 상영을 추가하면 예외가 발생한다")
    void addOverlappingScreenings_throwsException() {
        Screening screening1 = new Screening(movie, LocalDateTime.of(2025, 1, 1, 10, 0)); // 10:00 ~ 12:00
        Screening screening2 = new Screening(movie, LocalDateTime.of(2025, 1, 1, 11, 0)); // 11:00 ~ 13:00

        booking.addScreening(screening1, List.of());

        assertThatThrownBy(() -> booking.addScreening(screening2, List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("선택한 상영 시간이 기존 상영과 겹칩니다.");
    }
}
