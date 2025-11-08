package domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("좌석(Seat) 테스트")
class SeatTest {

    @Test
    @DisplayName("유효한 행과 열로 좌석을 생성할 수 있다")
    void 좌석을_유효한_행과_열로_생성할_수_있다() {
        // given
        char row = 'A';
        int column = 1;

        // when
        Seat seat = new Seat(row, column);

        // then
        assertThat(seat.row()).isEqualTo('A');
        assertThat(seat.column()).isEqualTo(1);
    }

    @ParameterizedTest
    @ValueSource(chars = {'A', 'B', 'M', 'Z'})
    @DisplayName("좌석의 행은 A부터 Z까지 가능하다")
    void 좌석의_행은_A부터_Z까지_가능하다(char row) {
        // given
        int column = 10;

        // when
        Seat seat = new Seat(row, column);

        // then
        assertThat(seat.row()).isEqualTo(row);
    }

    @ParameterizedTest
    @ValueSource(chars = {'a', '@', '[', '0', '9'})
    @DisplayName("좌석의 행이 A-Z 범위를 벗어나면 예외가 발생한다")
    void 좌석의_행이_A에서_Z_범위를_벗어나면_예외가_발생한다(char invalidRow) {
        // given
        int column = 10;

        // when & then
        assertThatThrownBy(() -> new Seat(invalidRow, column))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("행");
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 25, 50})
    @DisplayName("좌석의 열은 1부터 50까지 가능하다")
    void 좌석의_열은_1부터_50까지_가능하다(int column) {
        // given
        char row = 'A';

        // when
        Seat seat = new Seat(row, column);

        // then
        assertThat(seat.column()).isEqualTo(column);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, 51, 100})
    @DisplayName("좌석의 열이 1-50 범위를 벗어나면 예외가 발생한다")
    void 좌석의_열이_1에서_50_범위를_벗어나면_예외가_발생한다(int invalidColumn) {
        // given
        char row = 'A';

        // when & then
        assertThatThrownBy(() -> new Seat(row, invalidColumn))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("열");
    }

    @Test
    @DisplayName("같은 행과 열을 가진 좌석은 동일하다")
    void 같은_행과_열을_가진_좌석은_동일하다() {
        // given
        Seat seat1 = new Seat('A', 10);
        Seat seat2 = new Seat('A', 10);

        // when & then
        assertThat(seat1).isEqualTo(seat2);
        assertThat(seat1.hashCode()).isEqualTo(seat2.hashCode());
    }

    @Test
    @DisplayName("다른 행 또는 열을 가진 좌석은 동일하지 않다")
    void 다른_행_또는_열을_가진_좌석은_동일하지_않다() {
        // given
        Seat seat1 = new Seat('A', 10);
        Seat seat2 = new Seat('B', 10);
        Seat seat3 = new Seat('A', 11);

        // when & then
        assertThat(seat1).isNotEqualTo(seat2);
        assertThat(seat1).isNotEqualTo(seat3);
    }
}
