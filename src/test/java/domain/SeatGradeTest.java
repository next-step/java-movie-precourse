package domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("좌석 등급(SeatGrade) 테스트")
class SeatGradeTest {

    @Test
    @DisplayName("B등급의 가격은 12000원이다")
    void B등급의_가격은_12000원이다() {
        // given
        SeatGrade grade = SeatGrade.B;

        // when
        int price = grade.price();

        // then
        assertThat(price).isEqualTo(12000);
    }

    @Test
    @DisplayName("A등급의 가격은 15000원이다")
    void A등급의_가격은_15000원이다() {
        // given
        SeatGrade grade = SeatGrade.A;

        // when
        int price = grade.price();

        // then
        assertThat(price).isEqualTo(15000);
    }

    @Test
    @DisplayName("S등급의 가격은 18000원이다")
    void S등급의_가격은_18000원이다() {
        // given
        SeatGrade grade = SeatGrade.S;

        // when
        int price = grade.price();

        // then
        assertThat(price).isEqualTo(18000);
    }

    @Test
    @DisplayName("등급은 B < A < S 순서로 높아진다")
    void 등급은_B_A_S_순서로_높아진다() {
        assertThat(SeatGrade.B.ordinal()).isLessThan(SeatGrade.A.ordinal());
        assertThat(SeatGrade.A.ordinal()).isLessThan(SeatGrade.S.ordinal());
    }
}