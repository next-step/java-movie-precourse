package moviebooking.domain;

import moviebooking.exception.SeatNotFoundException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SeatsTest {

    @DisplayName("좌석 목록을 생성할 수 있다.")
    @Test
    void createSeats() {
        SeatPosition position1 = SeatPosition.of("A", 1);
        SeatPosition position2 = SeatPosition.of("A", 2);
        Seat seat1 = Seat.of(position1, SeatGrade.A);
        Seat seat2 = Seat.of(position2, SeatGrade.A);

        Seats seats = Seats.of(List.of(seat1, seat2));

        assertThat(seats.getSeats()).hasSize(2);
    }

    @DisplayName("좌석 위치로 좌석을 찾을 수 있다.")
    @Test
    void getSeatByPosition() {
        SeatPosition position = SeatPosition.of("A", 3);
        Seat seat = Seat.of(position, SeatGrade.A);

        Seats seats = Seats.of(List.of(seat));

        assertThat(seats.getSeatBySeatPosition("A3")).isEqualTo(seat);
    }

    @DisplayName("존재하지 않는 좌석을 찾으면 예외가 발생한다.")
    @Test
    void getSeatByPositionNotFound() {
        SeatPosition position = SeatPosition.of("A", 3);
        Seat seat = Seat.of(position, SeatGrade.A);

        Seats seats = Seats.of(List.of(seat));

        assertThatThrownBy(() -> seats.getSeatBySeatPosition("B3"))
                .isInstanceOf(SeatNotFoundException.class);
    }
}
