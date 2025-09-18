package cinema;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Screen {

    private final Movie movie;
    private final LocalDateTime startTime;
    private final List<String> reserved;

    public Screen(Movie movie, LocalDateTime startTime) {
        this.movie = movie;
        this.startTime = startTime;
        this.reserved = new ArrayList<>();
    }


}
