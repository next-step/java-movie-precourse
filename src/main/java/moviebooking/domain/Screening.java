package moviebooking.domain;

import moviebooking.exception.InvalidScreeningTimeException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class Screening {

    private final Movie movie;
    private final LocalDateTime startTime;
    private final Theater theater;

    private Screening(Movie movie, LocalDateTime startTime, Theater theater) {
        this.movie = movie;
        this.startTime = startTime;
        this.theater = theater;
    }

    public static Screening of(Movie movie, LocalDateTime startTime, Cinema cinema, Theater theater) {
        validateScreeningTime(movie, startTime, cinema);

        return new Screening(movie, startTime, theater);
    }

    private static void validateScreeningTime(Movie movie, LocalDateTime startTime, Cinema cinema) {
        if (!cinema.canScreenMovie(movie, startTime)) {
            throw new InvalidScreeningTimeException();
        }
    }

    public Seats getAvailableSeats() {
        List<Seat> seats = theater.getSeats().stream()
                .filter(seat -> !seat.isReserved(this))
                .toList();
        return Seats.of(seats);
    }

    public Movie getMovie() {
        return movie;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Screening screening = (Screening) o;
        return Objects.equals(movie, screening.movie) && Objects.equals(startTime, screening.startTime) && Objects.equals(theater, screening.theater);
    }

    @Override
    public int hashCode() {
        return Objects.hash(movie, startTime, theater);
    }
}
