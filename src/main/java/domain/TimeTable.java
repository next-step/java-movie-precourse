package domain;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

class TimeTable {
    private Map<Long, List<ScreeningSlot>> timeTable;
    private final LocalTime theaterOpenTime;
    private final LocalTime theaterCloseTime;
    private LocalDate from;
    private LocalDate to;
    private ScreeningScheduler screeningScheduler;

    public TimeTable(LocalTime theaterOpenTime, LocalTime theaterCloseTime, LocalDate fromDate, LocalDate toDate) {
        this.theaterOpenTime = theaterOpenTime;
        this.theaterCloseTime = theaterCloseTime;
        this.from = fromDate;
        this.to = toDate;
        this.screeningScheduler = new ScreeningScheduler(theaterOpenTime, theaterCloseTime, from, to);
    }

    public void scheduleTimeTable(int breakTime, Movie... movies) {
        this.timeTable = screeningScheduler.schedule(breakTime, movies);
    }

    public List<ScreeningSlot> getScreeningList(Long movieId) {
        if (!timeTable.containsKey(movieId)) return null;
        return timeTable.get(movieId);
    }

    public void updateBookedSeat(Long movieId, ScreeningSlot screeningSlot, Seat seat) {
        List<ScreeningSlot> screeningSlots = timeTable.get(movieId);
        for (int i = 0; i < screeningSlots.size(); i++) {
            if (screeningSlots.get(i).equals(screeningSlot)) {
                screeningSlots.set(i, screeningSlot.updateBookedSeat(seat)); // record는 불변 → 새 객체로 교체
                break;
            }
        }
    }

    public LocalTime getTheaterOpenTime() {
        return theaterOpenTime;
    }

    public LocalTime getTheaterCloseTime() {
        return theaterCloseTime;
    }
}
