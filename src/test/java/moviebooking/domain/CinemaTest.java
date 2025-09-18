package moviebooking.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CinemaTest {

    @DisplayName("영화관을 생성할 수 있다.")
    @Test
    void createCinema() {
        Theaters theaters = Theaters.of(List.of());
        Cinema cinema = Cinema.of("CGV 강남점", theaters, LocalTime.of(9, 0), LocalTime.of(23, 0));

        assertThat(cinema.isEqualTo("CGV 강남점")).isTrue();
    }

    @DisplayName("영화관 운영 시간을 확인할 수 있다.")
    @Test
    void isOperatingTime() {
        Theaters theaters = Theaters.of(List.of());
        Cinema cinema = Cinema.of("CGV 강남점", theaters, LocalTime.of(9, 0), LocalTime.of(23, 0));

        assertThat(cinema.isOperatingTime(LocalTime.of(14, 0))).isTrue();
        assertThat(cinema.isOperatingTime(LocalTime.of(8, 0))).isFalse();
        assertThat(cinema.isOperatingTime(LocalTime.of(23, 50))).isFalse();
    }

    @DisplayName("영화 상영 가능 여부를 확인할 수 있다.")
    @Test
    void canScreenMovie() {
        Theaters theaters = Theaters.of(List.of());
        Cinema cinema = Cinema.of("CGV 강남점", theaters, LocalTime.of(9, 0), LocalTime.of(23, 0));
        Movie movie = Movie.of("아바타", 120);
        LocalDateTime startTime = LocalDateTime.of(2024, 12, 25, 14, 0);

        assertThat(cinema.canScreenMovie(movie, startTime)).isTrue();
    }
}