package domain;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class ScreeningScheduler {
    private final LocalTime theaterOpenTime;
    private final LocalTime theaterCloseTime;
    private final LocalDate fromDate;
    private final LocalDate toDate;

    public ScreeningScheduler(
        LocalTime theaterOpenTime,
        LocalTime theaterCloseTime,
        LocalDate fromDate,
        LocalDate toDate
    ) {
        this.theaterOpenTime = theaterOpenTime;
        this.theaterCloseTime = theaterCloseTime;
        this.fromDate = fromDate;
        this.toDate = toDate;
    }

    public Map<Long, List<ScreeningSlot>> schedule(int breakTime, Movie[] movies) {
        if (breakTime <= 0) throw new IllegalArgumentException("쉬는 시간은 0보다 큰 정수여야 합니다.");
        if (movies == null || movies.length == 0) return Collections.emptyMap();
        Map<Long, List<ScreeningSlot>> timeTable = new HashMap<>(movies.length);
        for (Movie movie : movies) {
            timeTable.put(movie.getId(), new ArrayList<>());
        }
        int nextMovie = 0;
        for (LocalDate date = fromDate; !date.isAfter(toDate); date = date.plusDays(1)) {
            LocalDateTime dayOpen = date.atTime(theaterOpenTime);
            LocalDateTime dayClose = getDayClose(date);
            scheduleOnDay(timeTable, dayOpen, dayClose, movies, nextMovie, breakTime);
        }
        return timeTable;
    }

    private LocalDateTime getDayClose(LocalDate date) {
        if (theaterCloseTime.isBefore(theaterOpenTime)) return date.plusDays(1).atTime(theaterCloseTime);
        return date.atTime(theaterCloseTime);
    }

    private void scheduleOnDay(Map<Long, List<ScreeningSlot>> timeTable, LocalDateTime dayOpen, LocalDateTime dayClose, Movie[] movies, int nextMovie, int breakTime) {
        LocalDateTime cursor = dayOpen;
        while(true) {
            LocalDateTime end = cursor.plusMinutes(movies[nextMovie].getRunningTime());
            if (end.isAfter(dayClose)) break;
            ScreeningSlot slot = new ScreeningSlot(cursor, end, new ArrayList<>());
            timeTable.get(movies[nextMovie].getId()).add(slot);
            cursor = end.plusMinutes(breakTime);
            nextMovie = (nextMovie + 1) % movies.length;
        }
    }
}
