package cinema;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Cinema {

    private final LocalDateTime opening;
    private final LocalDateTime closing;
    private final List<Movie> movies;

    public Cinema(LocalDateTime opening, LocalDateTime closing) {
        this.opening = opening;
        this.closing = closing;
        this.movies = new ArrayList<>();
    }

    public boolean addMovie(String title, Duration runningTime, Money fee) {
        try {
            Movie movie = new Movie(title, runningTime, fee);
            movies.add(movie);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

}
