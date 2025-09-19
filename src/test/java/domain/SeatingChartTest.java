package domain;

import java.util.Map;
import org.junit.jupiter.api.Test;

import static java.util.Map.entry;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

class SeatingChartTest {
    Map<SeatPosition, SeatGrade> gradeChart =
        Map.ofEntries(
            // A행
            entry(SeatPosition.fromLabel("A1"), SeatGrade.B),
            entry(SeatPosition.fromLabel("A2"), SeatGrade.B),
            entry(SeatPosition.fromLabel("A3"), SeatGrade.B),
            entry(SeatPosition.fromLabel("A4"), SeatGrade.B),

            // B행
            entry(SeatPosition.fromLabel("B1"), SeatGrade.A),
            entry(SeatPosition.fromLabel("B2"), SeatGrade.A),
            entry(SeatPosition.fromLabel("B3"), SeatGrade.A),
            entry(SeatPosition.fromLabel("B4"), SeatGrade.A),

            // C행
            entry(SeatPosition.fromLabel("C1"), SeatGrade.B),
            entry(SeatPosition.fromLabel("C2"), SeatGrade.S),
            entry(SeatPosition.fromLabel("C3"), SeatGrade.S),
            entry(SeatPosition.fromLabel("C4"), SeatGrade.B)
        );

    SeatingChart seatingChart = new SeatingChart(3, 4, gradeChart);

    @Test
    void 좌석_배치도의_행_크기는_1에서_26사이의_정수여야_한다() {
        assertThatIllegalArgumentException().isThrownBy(
            () -> new SeatingChart(0, 4, gradeChart)
        );
        assertThatIllegalArgumentException().isThrownBy(
            () -> new SeatingChart(27, 4, gradeChart)
        );
    }

    @Test
    void 좌석_배치도의_열_크기는_0보다_큰_정수여야_한다() {
        assertThatIllegalArgumentException().isThrownBy(
            () -> new SeatingChart(3, 0, gradeChart)
        );
        assertThatIllegalArgumentException().isThrownBy(
            () -> new SeatingChart(3, -2, gradeChart)
        );
    }

    @Test
    void 좌석_배치도와_행_열_크기가_일치하지_않으면_예외가_발생한다() {
        assertThatIllegalArgumentException().isThrownBy(
            () -> new SeatingChart(4, 5, gradeChart)
        );
    }

    @Test
    void 좌석_배치도에서_좌석의_등급을_찾을_수_있다() {
        // when
        SeatGrade result = seatingChart.findSeatGrade(SeatPosition.fromLabel("C2"));

        // then
        assertThat(result).isEqualTo(SeatGrade.S);
    }

    @Test
    void 좌석_배치도에_없는_좌석을_찾으려는_경우_예외가_발생한다() {
        assertThatIllegalArgumentException().isThrownBy(
            () -> seatingChart.findSeatGrade(SeatPosition.fromLabel("D1"))
        );
    }
}
