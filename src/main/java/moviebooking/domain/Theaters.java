package moviebooking.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Theaters {

    private final List<Theater> theaters;

    private Theaters(List<Theater> theaters) {
        this.theaters = new ArrayList<>(theaters);
    }

    public static Theaters of(List<Theater> theater) {
        return new Theaters(theater);
    }

    public List<Theater> getTheaters() {
        return Collections.unmodifiableList(theaters);
    }


    public Screenings getAvailableScreenings() {
        return Screenings.of(theaters.stream()
                .flatMap(theater -> theater.getScreenings().stream())
                .toList());
    }
}
