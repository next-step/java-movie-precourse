package cinema;

import java.time.Duration;

public class Movie {

    private final String title;
    private final Duration runningTime;

    public Movie(String title, Duration runningTime) {
        this.title = title;
        this.runningTime = runningTime;
    }

    public Duration getRunningTime() {
        return runningTime;
    }

}
