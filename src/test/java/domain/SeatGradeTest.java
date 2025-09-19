package domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SeatGradeTest {
    @Test
    void 등급_별로_금액이_다르다() {
        assertThat(SeatGrade.S.getPrice()).isEqualTo(18_000);
        assertThat(SeatGrade.A.getPrice()).isEqualTo(15_000);
        assertThat(SeatGrade.B.getPrice()).isEqualTo(12_000);
    }

    @Test
    void 등급의_금액은_음수가_아니다() {
        for(SeatGrade grade: SeatGrade.values()) {
            assertThat(grade.getPrice()).isGreaterThanOrEqualTo(0);
        }
    }
}
