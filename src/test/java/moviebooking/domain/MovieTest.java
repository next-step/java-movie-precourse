package moviebooking.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class MovieTest {

    @DisplayName("영화를 생성할 수 있다.")
    @Test
    void createMovie() {
        Movie movie = Movie.of("아바타", 120);

        assertThat(movie.isEqualTo("아바타")).isTrue();
    }

    @DisplayName("영화 제목이 다르면 false를 반환한다.")
    @Test
    void isEqualToFalse() {
        Movie movie = Movie.of("아바타", 120);

        assertThat(movie.isEqualTo("타이타닉")).isFalse();
    }

    @DisplayName("영화 종료 시간을 계산할 수 있다.")
    @Test
    void getEndTime() {
        Movie movie = Movie.of("아바타", 120);
        LocalDateTime startTime = LocalDateTime.of(2024, 12, 25, 14, 0);

        LocalDateTime endTime = movie.getEndTime(startTime);

        assertThat(endTime).isEqualTo(LocalDateTime.of(2024, 12, 25, 16, 0));
    }
}
