package domain;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

public class MovieTheater {
    private String name;
    private LocalTime openTime;
    private LocalTime closeTime;
    private TimeTable timeTable;
    private SeatingChart seatingChart;

    public MovieTheater(
        String name,
        LocalTime openTime,
        LocalTime closeTime,
        LocalDate startDate,
        LocalDate endDate,
        int rows,
        int cols,
        Map<SeatPosition, SeatGrade> gradeChart
    ) {
        this.name = name;
        this.openTime = openTime;
        this.closeTime = closeTime;
        this.timeTable = new TimeTable(openTime, closeTime, startDate, endDate);
        this.seatingChart = new SeatingChart(rows, cols, gradeChart);
    }

    public void scheduleTimeTable(int breakTime, Movie... movies) {
        timeTable.scheduleTimeTable(breakTime, movies);
    }

    public List<ScreeningSlot> getScreeningList(Long movieId) {
        return timeTable.getScreeningList(movieId);
    }

    public void updateBookedSeat(Long movieId, ScreeningSlot screeningSlot, Seat seat) {
        timeTable.updateBookedSeat(movieId, screeningSlot, seat);
    }
}
