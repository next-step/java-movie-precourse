package domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("상영 기간(ScreeningPeriod) 테스트")
class ScreeningPeriodTest {

    @Test
    @DisplayName("유효한 시작일과 종료일로 상영 기간을 생성할 수 있다")
    void 유효한_시작일과_종료일로_상영_기간을_생성할_수_있다() {
        // given
        LocalDate startDate = LocalDate.of(2025, 8, 22);
        LocalDate endDate = LocalDate.of(2025, 9, 30);

        // when
        ScreeningPeriod period = new ScreeningPeriod(startDate, endDate);

        // then
        assertThat(period.startDate()).isEqualTo(startDate);
        assertThat(period.endDate()).isEqualTo(endDate);
    }

    @Test
    @DisplayName("종료일이 시작일보다 이전이면 예외가 발생한다")
    void 종료일이_시작일보다_이전이면_예외가_발생한다() {
        // given
        LocalDate startDate = LocalDate.of(2025, 9, 30);
        LocalDate endDate = LocalDate.of(2025, 8, 22);

        // when & then
        assertThatThrownBy(() -> new ScreeningPeriod(startDate, endDate))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("상영 종료일은 시작일보다 이후여야 합니다.");
    }

    @Test
    @DisplayName("종료일이 시작일과 같으면 예외가 발생한다")
    void 종료일이_시작일과_같으면_예외가_발생한다() {
        // given
        LocalDate sameDate = LocalDate.of(2025, 8, 22);

        // when & then
        assertThatThrownBy(() -> new ScreeningPeriod(sameDate, sameDate))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("상영 종료일은 시작일보다 이후여야 합니다.");
    }

    @Test
    @DisplayName("특정 날짜가 상영 기간에 포함되는지 확인할 수 있다")
    void 특정_날짜가_상영_기간에_포함되는지_확인할_수_있다() {
        // given
        ScreeningPeriod period = new ScreeningPeriod(
                LocalDate.of(2025, 8, 22),
                LocalDate.of(2025, 9, 30)
        );

        // when & then
        assertThat(period.contains(LocalDate.of(2025, 9, 1))).isTrue();
        assertThat(period.contains(LocalDate.of(2025, 8, 22))).isTrue();  // 시작일 포함
        assertThat(period.contains(LocalDate.of(2025, 9, 30))).isTrue();  // 종료일 포함
        assertThat(period.contains(LocalDate.of(2025, 8, 21))).isFalse(); // 시작일 이전
        assertThat(period.contains(LocalDate.of(2025, 10, 1))).isFalse(); // 종료일 이후
    }

    @Test
    @DisplayName("같은 시작일과 종료일을 가진 상영 기간은 동일하다")
    void 같은_시작일과_종료일을_가진_상영_기간은_동일하다() {
        // given
        ScreeningPeriod period1 = new ScreeningPeriod(
                LocalDate.of(2025, 8, 22),
                LocalDate.of(2025, 9, 30)
        );
        ScreeningPeriod period2 = new ScreeningPeriod(
                LocalDate.of(2025, 8, 22),
                LocalDate.of(2025, 9, 30)
        );

        // when & then
        assertThat(period1).isEqualTo(period2);
        assertThat(period1.hashCode()).isEqualTo(period2.hashCode());
    }
}