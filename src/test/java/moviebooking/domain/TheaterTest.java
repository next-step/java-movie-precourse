package moviebooking.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class TheaterTest {

    @DisplayName("상영관을 생성할 수 있다.")
    @Test
    void createTheater() {
        SeatPosition position = SeatPosition.of("A", 1);
        Seat seat = Seat.of(position, SeatGrade.A);
        Movie movie = Movie.of("아바타", 120);
        Theater theater = Theater.of("1관", List.of(seat), List.of());
        Theaters theaters = Theaters.of(List.of(theater));
        Cinema cinema = Cinema.of("CGV 강남점", theaters, LocalTime.of(9, 0), LocalTime.of(23, 0));
        Screening screening = Screening.of(movie, LocalDateTime.of(2024, 12, 25, 14, 0), cinema, theater);
        theater.addScreening(screening);

        assertThat(theater.getSeats()).hasSize(1);
        assertThat(theater.getScreenings()).hasSize(1);
    }

    @DisplayName("상영관의 좌석 목록을 조회할 수 있다.")
    @Test
    void getSeats() {
        SeatPosition position1 = SeatPosition.of("A", 1);
        SeatPosition position2 = SeatPosition.of("A", 2);
        Seat seat1 = Seat.of(position1, SeatGrade.A);
        Seat seat2 = Seat.of(position2, SeatGrade.B);

        Theater theater = Theater.of("1관", List.of(seat1, seat2), List.of());

        assertThat(theater.getSeats()).hasSize(2);
        assertThat(theater.getSeats()).containsExactly(seat1, seat2);
    }

    @DisplayName("상영관의 상영 목록을 조회할 수 있다.")
    @Test
    void getScreenings() {
        Movie movie1 = Movie.of("아바타", 120);
        Movie movie2 = Movie.of("타이타닉", 150);
        Theater theater = Theater.of("1관", List.of(), List.of());
        Theaters theaters = Theaters.of(List.of(theater));
        Cinema cinema = Cinema.of("CGV 강남점", theaters, LocalTime.of(9, 0), LocalTime.of(23, 0));
        Screening screening1 = Screening.of(movie1, LocalDateTime.of(2024, 12, 25, 14, 0), cinema, theater);
        Screening screening2 = Screening.of(movie2, LocalDateTime.of(2024, 12, 25, 16, 0), cinema, theater);

        theater.addScreening(screening1);
        theater.addScreening(screening2);

        assertThat(theater.getScreenings()).hasSize(2);
        assertThat(theater.getScreenings()).containsExactly(screening1, screening2);
    }
}