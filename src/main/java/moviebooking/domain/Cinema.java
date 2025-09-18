package moviebooking.domain;

import java.time.LocalDateTime;
import java.time.LocalTime;

public class Cinema {
    private String name;
    private Theaters theaters;
    private LocalTime openTime;
    private LocalTime closeTime;

    private Cinema(String name, Theaters theaters, LocalTime openTime, LocalTime closeTime) {
        this.name = name;
        this.theaters = theaters;
        this.openTime = openTime;
        this.closeTime = closeTime;
    }

    public static Cinema of(String name, Theaters theaters, LocalTime openTime, LocalTime closeTime) {
        return new Cinema(name, theaters, openTime, closeTime);
    }

    public Screenings getAvailableScreenings() {
        return theaters.getAvailableScreenings();
    }

    public boolean isOperatingTime(LocalTime time) {
        return !time.isBefore(openTime) && !time.isAfter(closeTime);
    }

    public boolean canScreenMovie(Movie movie, LocalDateTime startTime) {
        LocalTime statLocalTime = startTime.toLocalTime();

        // 시작 시간 체크
        if (!isOperatingTime(statLocalTime)) {
            return false;
        }

        // 종료 시간 체크
        LocalTime endLocalTime = statLocalTime.plusMinutes(movie.getDurationMinutes());

        // 종료 시간이 영화관 종료 시간 이전이어야 함
        return endLocalTime.isBefore(closeTime);
    }

    public boolean isEqualTo(String cinemaName) {
        return this.name.equals(cinemaName);
    }
}
