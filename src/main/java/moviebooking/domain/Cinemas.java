package moviebooking.domain;

import moviebooking.exception.CinemaNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class Cinemas {
    private final List<Cinema> cinemas;

    private Cinemas(List<Cinema> cinemas) {
        this.cinemas =  new ArrayList<>(cinemas);
    }

    public static Cinemas of(List<Cinema> cinemas) {
        return new Cinemas(cinemas);
    }

    public Cinema findCinemaByCinemaName(String cinemaName) {
        return cinemas.stream()
                .filter(cinema -> cinema.isEqualTo(cinemaName))
                .findFirst()
                .orElseThrow(CinemaNotFoundException::new);
    }
}
