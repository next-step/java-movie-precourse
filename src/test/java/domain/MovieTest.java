package domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.junit.jupiter.api.Assertions.assertAll;

class MovieTest {
    @Test
    @DisplayName("영화의 제목은 비어있거나 빈 문자열이 아니다.")
    void title_isNotEmptyOrNull() {
        assertAll(
                () -> assertThatIllegalArgumentException()
                        .isThrownBy(
                                () -> new Movie(1L, "", 60)
                        ).withMessage("영화의 제목은 비어있을 수 없습니다."),
                () -> assertThatIllegalArgumentException()
                        .isThrownBy(
                                () -> new Movie(1L, null, 60)
                        ).withMessage("영화의 제목은 비어있을 수 없습니다.")
        );
    }

    @Test
    @DisplayName("영화의 상영 시간은 0보다 큰 정수여야 한다.")
    void runningTime_isPositive() {
        assertAll(
                () -> assertThatIllegalArgumentException()
                        .isThrownBy(
                                () -> new Movie(1L, "F1 더 무비", -155)
                        ).withMessage("영화의 상영 시간은 0보다 큰 정수여야 합니다."),
                () -> assertThatIllegalArgumentException()
                        .isThrownBy(
                                () -> new Movie(1L, "F1 더 무비", 0)
                        ).withMessage("영화의 상영 시간은 0보다 큰 정수여야 합니다.")
        );
    }
}
