package cinema;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Screening {

    private final Movie movie;
    private final LocalDateTime startTime;
    private final List<Seat> reserved;

    public Screening(Movie movie, LocalDateTime startTime) {
        this.movie = movie;
        this.startTime = startTime;
        this.reserved = new ArrayList<>();
    }

    public boolean reserve(Seat seat) {
        if (reserved.contains(seat)) {
            return false;
        }
        reserved.add(seat);
        return true;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public Movie getMovie() {
        return movie;
    }

}
