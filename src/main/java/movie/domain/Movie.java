package movie.domain;

import java.time.Duration;
import java.time.LocalDate;

/**
 * 영화 정보를 나타내는 클래스입니다.
 */
public class Movie {
    private final String title;
    private final Duration runningTime;
    private final LocalDate startDate;
    private final LocalDate endDate;

    public Movie(String title, Duration runningTime, LocalDate startDate, LocalDate endDate) {
        this.title = title;
        this.runningTime = runningTime;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Duration getRunningTime() {
        return runningTime;
    }
}
