package moviebooking.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Theater {

    private String name;
    private List<Seat> seats;
    private List<Screening> screenings;

    private Theater(String name, List<Seat> seats, List<Screening> screenings) {
        this.name = name;
        this.seats = seats;
        this.screenings = new ArrayList<>(screenings);
    }

    public static Theater of(String name, List<Seat> seats, List<Screening> screenings) {
        return new Theater(name, seats, screenings);
    }

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public List<Seat> getSeats() {
        return Collections.unmodifiableList(seats);
    }

    public List<Screening> getScreenings() {
        return Collections.unmodifiableList(screenings);
    }

}
