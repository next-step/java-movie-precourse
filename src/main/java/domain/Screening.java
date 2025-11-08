package domain;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Screening {
    private final Movie movie;
    private final LocalDateTime startTime;
    private final Set<String> reservedSeatNames = new HashSet<>();

    public Screening(Movie movie, LocalDateTime startTime) {
        this.movie = movie;
        this.startTime = startTime;
    }

    public void reserve(List<Seat> seats) {
        for (Seat seat : seats) {
            if (reservedSeatNames.contains(seat.getName())) {
                throw new IllegalArgumentException("이미 예약된 좌석입니다: " + seat.getName());
            }
            reservedSeatNames.add(seat.getName());
        }
    }

    public boolean isOverlapping(Screening other) {
        LocalDateTime myEndTime = this.startTime.plusMinutes(this.movie.getDurationInMinutes());
        LocalDateTime otherEndTime = other.startTime.plusMinutes(other.movie.getDurationInMinutes());
        return this.startTime.isBefore(otherEndTime) && myEndTime.isAfter(other.startTime);
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }
}