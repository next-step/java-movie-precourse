package domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.junit.jupiter.api.Assertions.assertAll;

class SeatPositionTest {
    @Test
    @DisplayName("좌석의 위치는 알파벳 행, 숫자 열로 나타낼 수 있다")
    void label_rowIsAlphabetAndColIsNumber(){
        // given
        SeatPosition seatPosition = SeatPosition.fromLabel("A11");

        // when
        String seatLabel = seatPosition.label();

        // then
        assertThat(seatLabel).isEqualTo("A11");
    }

    @Test
    @DisplayName("좌석 라벨이 비어있거나 공백이라면 예외가 발생한다")
    void failOn_LabelIsBlank() {
        assertAll(
            () -> assertThatIllegalArgumentException()
                .isThrownBy(
                    () -> SeatPosition.fromLabel("")
                ),
            () -> assertThatIllegalArgumentException()
                .isThrownBy(
                    () -> SeatPosition.fromLabel(" ")
                )
        );
    }

    @Test
    @DisplayName("행이 알파벳이 아니면 예외가 발생한다")
    void failOn_RowIsNotAlphabet() {
        assertAll(
            () -> assertThatIllegalArgumentException()
                .isThrownBy(
                    () -> SeatPosition.fromLabel("123")
                ),
            () -> assertThatIllegalArgumentException()
                .isThrownBy(
                    () -> SeatPosition.fromLabel("일3")
                ),
            () -> assertThatIllegalArgumentException()
                .isThrownBy(
                    () -> SeatPosition.fromLabel(" 3")
                )
        );
    }

    @Test
    @DisplayName("열이 숫자가 아니라면 예외가 발생한다")
    void failOn_ColIsNotNumber() {
        assertAll(
            () -> assertThatExceptionOfType(NumberFormatException.class)
                .isThrownBy(
                    () -> SeatPosition.fromLabel("AB")
                ),
            () -> assertThatExceptionOfType(NumberFormatException.class)
                .isThrownBy(
                    () -> SeatPosition.fromLabel("I일")
                )
        );
    }

    @Test
    @DisplayName("열의 숫자가 0보다 작으면 예외가 발생한다")
    void failOn_ColIsUnderZero() {
        assertAll(
            () -> assertThatIllegalArgumentException()
                .isThrownBy(
                    () -> SeatPosition.fromLabel("B0")
                ),
            () -> assertThatIllegalArgumentException()
                .isThrownBy(
                    () -> SeatPosition.fromLabel("C-2")
                )
        );
    }
}
