package moviebooking.domain;

import java.time.LocalDateTime;

public class Movie {
    private final String title;
    private final int durationMinutes;

    private Movie(String title, int durationMinutes) {
        this.title = title;
        this.durationMinutes = durationMinutes;
    }

    public static Movie of(String title, int durationMinutes) {
        return new Movie(title, durationMinutes);
    }

    public boolean isEqualTo(String title) {
        return this.title.equals(title);
    }

    public LocalDateTime getEndTime(LocalDateTime startTime) {
        return startTime.plusMinutes(durationMinutes);
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }
}
