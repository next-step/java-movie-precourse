package moviebooking.domain;

import moviebooking.exception.InvalidGradeException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SeatGradeTest {

    @DisplayName("모든 좌석 등급의 가격을 조회할 수 있다.")
    @Test
    void getAllSeatGradePrices() {
        assertThat(SeatGrade.getSeatGradePrice("S")).isEqualTo(18_000);
        assertThat(SeatGrade.getSeatGradePrice("A")).isEqualTo(15_000);
        assertThat(SeatGrade.getSeatGradePrice("B")).isEqualTo(12_000);
    }

    @DisplayName("존재하지 않는 좌석 등급을 조회하면 예외가 발생한다.")
    @Test
    void getSeatGradePriceNotFound() {
        assertThatThrownBy(() -> SeatGrade.getSeatGradePrice("C"))
                .isInstanceOf(InvalidGradeException.class);
    }
}