package moviebooking.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ReservationItemTest {

    @DisplayName("예매 항목을 생성할 수 있다.")
    @Test
    void createReservationItem() {
        Movie movie = Movie.of("아바타", 120);
        Theater theater = Theater.of("1관", List.of(), List.of());
        Theaters theaters = Theaters.of(List.of());
        Cinema cinema = Cinema.of("CGV 강남점", theaters, LocalTime.of(9, 0), LocalTime.of(23, 0));
        Screening screening = Screening.of(movie,  LocalDateTime.of(2024, 12, 25, 14, 0), cinema, theater);
        SeatPosition position = SeatPosition.of("A", 3);
        Seat seat = Seat.of(position, SeatGrade.A);

        ReservationItem item = ReservationItem.of(screening, seat);

        assertThat(item.getScreening()).isEqualTo(screening);
    }
}
