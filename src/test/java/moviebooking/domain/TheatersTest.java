package moviebooking.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class TheatersTest {

    @DisplayName("상영관 목록을 생성할 수 있다.")
    @Test
    void createTheaters() {
        SeatPosition position = SeatPosition.of("A", 1);
        Seat seat = Seat.of(position, SeatGrade.A);
        Theater theater1 = Theater.of("1관", List.of(seat), List.of());
        Theater theater2 = Theater.of("2관", List.of(seat), List.of());

        Theaters theaters = Theaters.of(List.of(theater1, theater2));

        assertThat(theaters.getTheaters()).hasSize(2);
        assertThat(theaters.getTheaters()).containsExactly(theater1, theater2);
    }

    @DisplayName("상영관 목록을 조회할 수 있다.")
    @Test
    void getTheaters() {
        Theater theater = Theater.of("1관", List.of(), List.of());

        Theaters theaters = Theaters.of(List.of(theater));

        assertThat(theaters.getTheaters()).hasSize(1);
        assertThat(theaters.getTheaters()).containsExactly(theater);
    }

    @DisplayName("모든 상영관의 상영 목록을 조회할 수 있다.")
    @Test
    void getAvailableScreenings() {
        Movie movie1 = Movie.of("아바타", 120);
        Movie movie2 = Movie.of("타이타닉", 150);


        Theater theater1 = Theater.of("1관", List.of(), List.of());
        Theater theater2 = Theater.of("2관", List.of(), List.of());
        Theaters theaters = Theaters.of(List.of(theater1, theater2));
        Cinema cinema = Cinema.of("CGV 강남점", theaters, LocalTime.of(9, 0), LocalTime.of(23, 0));

        Screening screening2 = Screening.of(movie2, LocalDateTime.of(2024, 12, 25, 16, 0), cinema, theater1);
        Screening screening1 = Screening.of(movie1, LocalDateTime.of(2024, 12, 25, 14, 0), cinema, theater2);
        theater1.addScreening(screening1);
        theater2.addScreening(screening2);

        Screenings availableScreenings = theaters.getAvailableScreenings();

        assertThat(availableScreenings.getScreenings()).hasSize(2);
        assertThat(availableScreenings.getScreenings()).containsExactly(screening1, screening2);
    }

    @DisplayName("빈 상영관 목록으로 상영관 목록을 생성할 수 있다.")
    @Test
    void createTheatersWithEmptyList() {
        Theaters theaters = Theaters.of(List.of());

        assertThat(theaters.getTheaters()).isEmpty();
    }
}