package movie.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SeatTest {

    private Seat seat;

    @BeforeEach
    void setUp() {
        seat = new Seat('A', 1, SeatGrade.S);
    }

    @Test
    @DisplayName("예약되지 않은 좌석을 예약하면 예약 상태가 된다")
    void reserveAvailableSeat() {
        seat.reserve();
        assertThat(seat.isBooked()).isTrue();
    }

    @Test
    @DisplayName("이미 예약된 좌석을 다시 예약하면 예외가 발생한다")
    void reserveBookedSeat_throwsException() {
        seat.reserve(); // 첫 번째 예약

        assertThatThrownBy(() -> seat.reserve()) // 두 번째 예약 시도
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("이미 예약된 좌석입니다.");
    }
}
