package moviebooking.domain;

import moviebooking.exception.ScreeningNotFoundException;

import javax.swing.text.html.Option;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class Screenings {

    private final List<Screening> screenings;

    private Screenings(List<Screening> screenings) {
        this.screenings = new ArrayList<>(screenings); ;
    }

    public static Screenings of(List<Screening> screenings) {
        return new Screenings(screenings);
    }

    public List<Screening> getScreenings() {
        return Collections.unmodifiableList(screenings);
    }

    public Screening getByMovieAndTime(String title, String startTime) {
        return findByMovieTitleAndTime(title, startTime)
                .orElseThrow(ScreeningNotFoundException::new);
    }

    private Optional<Screening> findByMovieTitleAndTime(String title, String startTime) {
        LocalTime targetTime = LocalTime.parse(startTime, DateTimeFormatter.ofPattern("HH:mm"));
        return screenings.stream()
                .filter(screening -> screening.getMovie().isEqualTo(title))
                .filter(screening -> screening.getStartTime().toLocalTime().equals(targetTime))
                .findFirst();
    }
}
