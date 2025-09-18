package moviebooking.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SeatPositionTest {

    @DisplayName("좌석 위치를 생성할 수 있다.")
    @Test
    void createSeatPosition() {
        SeatPosition seatPosition = SeatPosition.of("A", 3);

        assertThat(seatPosition.getRow()).isEqualTo("A");
        assertThat(seatPosition.getColumn()).isEqualTo(3);
    }

    @DisplayName("좌석 위치 문자열과 비교할 수 있다.")
    @Test
    void isEqualTo() {
        SeatPosition seatPosition = SeatPosition.of("A", 3);

        assertThat(seatPosition.isEqualTo("A3")).isTrue();
        assertThat(seatPosition.isEqualTo("B3")).isFalse();
        assertThat(seatPosition.isEqualTo("A4")).isFalse();
    }
}