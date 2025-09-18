package moviebooking.domain;

import moviebooking.exception.ScreeningNotFoundException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ScreeningsTest {

    @DisplayName("상영 목록을 생성할 수 있다.")
    @Test
    void createScreenings() {
        Movie movie = Movie.of("아바타", 120);
        SeatPosition position = SeatPosition.of("A", 3);
        Seat seat = Seat.of(position, SeatGrade.A);
        Theater theater = Theater.of("1관", List.of(seat), List.of());
        Theaters theaters = Theaters.of(List.of(theater));
        Cinema cinema = Cinema.of("CGV 강남점", theaters, LocalTime.of(9, 0), LocalTime.of(23, 0));
        Screening screening = Screening.of(movie, LocalDateTime.of(2024, 12, 25, 14, 0), cinema, theater);

        Screenings screenings = Screenings.of(List.of(screening));

        assertThat(screenings.getScreenings()).hasSize(1);
    }

    @DisplayName("영화 제목과 시간으로 상영을 찾을 수 있다.")
    @Test
    void getByMovieAndTime() {
        Movie movie = Movie.of("아바타", 120);
        SeatPosition position = SeatPosition.of("A", 3);
        Seat seat = Seat.of(position, SeatGrade.A);
        Theater theater = Theater.of("1관", List.of(seat), List.of());
        Theaters theaters = Theaters.of(List.of(theater));
        Cinema cinema = Cinema.of("CGV 강남점", theaters, LocalTime.of(9, 0), LocalTime.of(23, 0));
        Screening screening = Screening.of(movie, LocalDateTime.of(2024, 12, 25, 14, 0), cinema, theater);

        Screenings screenings = Screenings.of(List.of(screening));

        assertThat(screenings.getByMovieAndTime("아바타", "14:00")).isEqualTo(screening);
    }

    @DisplayName("존재하지 않는 상영을 찾으면 예외가 발생한다.")
    @Test
    void getByMovieAndTimeNotFound() {
        Movie movie = Movie.of("아바타", 120);
        SeatPosition position = SeatPosition.of("A", 3);
        Seat seat = Seat.of(position, SeatGrade.A);
        Theater theater = Theater.of("1관", List.of(seat), List.of());
        Theaters theaters = Theaters.of(List.of(theater));
        Cinema cinema = Cinema.of("CGV 강남점", theaters, LocalTime.of(9, 0), LocalTime.of(23, 0));
        Screening screening = Screening.of(movie, LocalDateTime.of(2024, 12, 25, 14, 0), cinema, theater);

        Screenings screenings = Screenings.of(List.of(screening));

        assertThatThrownBy(() -> screenings.getByMovieAndTime("타이타닉", "14:00"))
                .isInstanceOf(ScreeningNotFoundException.class);
    }
}
