package moviebooking.domain;

import moviebooking.exception.CinemaNotFoundException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CinemasTest {

    @DisplayName("영화관 목록을 생성할 수 있다.")
    @Test
    void createCinemas() {
        Theaters theaters = Theaters.of(List.of());
        Cinema cinema1 = Cinema.of("CGV 강남점", theaters, LocalTime.of(9, 0), LocalTime.of(23, 0));
        Cinema cinema2 = Cinema.of("롯데 대전점", theaters, LocalTime.of(9, 0), LocalTime.of(23, 0));

        Cinemas cinemas = Cinemas.of(List.of(cinema1, cinema2));

        assertThat(cinemas.findCinemaByCinemaName("CGV 강남점")).isEqualTo(cinema1);
        assertThat(cinemas.findCinemaByCinemaName("롯데 대전점")).isEqualTo(cinema2);
    }

    @DisplayName("영화관 이름으로 영화관을 찾을 수 있다.")
    @Test
    void findCinemaByCinemaName() {
        Theaters theaters = Theaters.of(List.of());
        Cinema cinema = Cinema.of("CGV 강남점", theaters, LocalTime.of(9, 0), LocalTime.of(23, 0));

        Cinemas cinemas = Cinemas.of(List.of(cinema));

        assertThat(cinemas.findCinemaByCinemaName("CGV 강남점")).isEqualTo(cinema);
    }

    @DisplayName("존재하지 않는 영화관을 찾으면 예외가 발생한다.")
    @Test
    void findCinemaByCinemaNameNotFound() {
        Theaters theaters = Theaters.of(List.of());
        Cinema cinema = Cinema.of("CGV 강남점", theaters, LocalTime.of(9, 0), LocalTime.of(23, 0));

        Cinemas cinemas = Cinemas.of(List.of(cinema));

        assertThatThrownBy(() -> cinemas.findCinemaByCinemaName("메가박스"))
                .isInstanceOf(CinemaNotFoundException.class);
    }
}