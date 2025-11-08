package domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ScreeningTest {
    @Test
    @DisplayName("이미 예약된 좌석을 다시 예약하려고하면 예외가 발생")
    void reserve_withAlreadyReservedSeat_shouldThrowException() {
        Movie movie = new Movie("테스트 영화", 120);
        Screening screening = new Screening(movie, LocalDateTime.now());
        List<Seat> seatsToReserve = List.of(new Seat('A', 1, 'S'));
        screening.reserve(seatsToReserve);
        assertThatThrownBy(() -> screening.reserve(seatsToReserve))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("상영시간이 겹치면 true를 반환")
    void isOverlapping_whenTimesOverlap_shouldReturnTrue() {
        Movie movie = new Movie("테스트 영화", 90);
        Screening screening1 = new Screening(movie, LocalDateTime.of(2024, 1, 1, 10, 0));
        Screening screening2 = new Screening(movie, LocalDateTime.of(2024, 1, 1, 11, 0));
        assertThat(screening1.isOverlapping(screening2)).isTrue();
    }
}