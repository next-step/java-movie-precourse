package domain;

import java.util.Map;

public class SeatingChart {
    private final int rows;
    private final int cols;
    private final Map<SeatPosition, SeatGrade> gradeChart;

    public SeatingChart(
        int rows,
        int cols,
        Map<SeatPosition, SeatGrade> gradeChart
    ) {
        if (rows <= 0 || rows > 26) throw new IllegalArgumentException("좌석 배치도의 행 크기는 1~26사이여야 합니다.");
        if (cols <= 0) throw new IllegalArgumentException("좌석 배치도의 열 크기는 0보다 커야 합니다.");
        if (rows * cols != gradeChart.size()) throw new IllegalArgumentException("좌석 배치도와 행, 열 크기가 일치하지 않습니다.");
        this.rows = rows;
        this.cols = cols;
        this.gradeChart = Map.copyOf(gradeChart);
    }

    public Map<SeatPosition, SeatGrade> getGradeChart() {
        return Map.copyOf(gradeChart);
    }

    public SeatGrade findSeatGrade(SeatPosition seatPosition) {
        if (!gradeChart.containsKey(seatPosition)) throw new IllegalArgumentException("좌석 배치도에 존재하지 않는 좌석입니다.");
        return gradeChart.get(seatPosition);
    }
}
