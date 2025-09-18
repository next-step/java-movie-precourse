package movie.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class ScreeningTest {

    private Movie movie;

    @BeforeEach
    void setUp() {
        movie = new Movie(
                "Test Movie",
                Duration.ofMinutes(120),
                LocalDate.now(),
                LocalDate.now().plusMonths(1)
        );
    }

    @Test
    @DisplayName("상영 시간이 서로 겹치면 isOverlapping은 true를 반환한다")
    void isOverlapping_returnTrue() {
        Screening screening1 = new Screening(movie, LocalDateTime.of(2025, 1, 1, 10, 0)); // 10:00 ~ 12:00
        Screening screening2 = new Screening(movie, LocalDateTime.of(2025, 1, 1, 11, 30)); // 11:30 ~ 13:30

        assertThat(screening1.isOverlapping(screening2)).isTrue();
        assertThat(screening2.isOverlapping(screening1)).isTrue();
    }

    @Test
    @DisplayName("상영 시간이 정확히 붙어있으면 isOverlapping은 false를 반환한다")
    void isNotOverlapping_whenAdjacent() {
        Screening screening1 = new Screening(movie, LocalDateTime.of(2025, 1, 1, 10, 0)); // 10:00 ~ 12:00
        Screening screening2 = new Screening(movie, LocalDateTime.of(2025, 1, 1, 12, 0)); // 12:00 ~ 14:00

        assertThat(screening1.isOverlapping(screening2)).isFalse();
        assertThat(screening2.isOverlapping(screening1)).isFalse();
    }

    @Test
    @DisplayName("상영 시간이 떨어져 있으면 isOverlapping은 false를 반환한다")
    void isNotOverlapping_whenApart() {
        Screening screening1 = new Screening(movie, LocalDateTime.of(2025, 1, 1, 10, 0));
        Screening screening2 = new Screening(movie, LocalDateTime.of(2025, 1, 1, 15, 0));

        assertThat(screening1.isOverlapping(screening2)).isFalse();
        assertThat(screening2.isOverlapping(screening1)).isFalse();
    }
}
