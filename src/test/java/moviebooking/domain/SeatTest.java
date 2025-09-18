package moviebooking.domain;

import moviebooking.exception.SeatAlreadyReservedException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SeatTest {

    @DisplayName("좌석을 생성할 수 있다.")
    @Test
    void createSeat() {
        SeatPosition position = SeatPosition.of("A", 3);
        Seat seat = Seat.of(position, SeatGrade.A);

        assertThat(seat.equals("A3")).isTrue();
    }

    @DisplayName("좌석이 예약되지 않은 상태를 확인할 수 있다.")
    @Test
    void isNotReserved() {
        SeatPosition position = SeatPosition.of("A", 3);
        Seat seat = Seat.of(position, SeatGrade.A);
        Movie movie = Movie.of("아바타", 120);
        Theater theater = Theater.of("1관", List.of(seat), List.of());
        Theaters theaters = Theaters.of(List.of(theater));
        Cinema cinema = Cinema.of("CGV 강남점", theaters, LocalTime.of(9, 0), LocalTime.of(23, 0));
        Screening screening = Screening.of(movie, LocalDateTime.of(2024, 12, 25, 14, 0), cinema, theater);

        assertThat(seat.isReserved(screening)).isFalse();
    }

    @DisplayName("좌석을 예약할 수 있다.")
    @Test
    void reserveSeat() {
        SeatPosition position = SeatPosition.of("A", 3);
        Seat seat = Seat.of(position, SeatGrade.A);
        Movie movie = Movie.of("아바타", 120);
        Theater theater = Theater.of("1관", List.of(seat), List.of());
        Theaters theaters = Theaters.of(List.of(theater));
        Cinema cinema = Cinema.of("CGV 강남점", theaters, LocalTime.of(9, 0), LocalTime.of(23, 0));
        Screening screening = Screening.of(movie, LocalDateTime.of(2024, 12, 25, 14, 0), cinema, theater);
        Customer customer = Customer.create("김철수", Money.of(10000));

        seat.reserve(screening, customer);

        assertThat(seat.isReserved(screening)).isTrue();
    }

    @DisplayName("이미 예약된 좌석을 다시 예약하면 예외가 발생한다.")
    @Test
    void reserveAlreadyReservedSeat() {
        SeatPosition position = SeatPosition.of("A", 3);
        Seat seat = Seat.of(position, SeatGrade.A);
        Movie movie = Movie.of("아바타", 120);
        Theater theater = Theater.of("1관", List.of(seat), List.of());
        Theaters theaters = Theaters.of(List.of(theater));
        Cinema cinema = Cinema.of("CGV 강남점", theaters, LocalTime.of(9, 0), LocalTime.of(23, 0));
        Screening screening = Screening.of(movie, LocalDateTime.of(2025, 9, 19, 13, 0), cinema, theater);
        Customer customer = Customer.create("김철수", Money.of(10000));

        seat.reserve(screening, customer);

        assertThatThrownBy(() -> seat.reserve(screening, customer))
                .isInstanceOf(SeatAlreadyReservedException.class);
    }
}
