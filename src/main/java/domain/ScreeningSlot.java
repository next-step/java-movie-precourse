package domain;

import java.time.LocalDateTime;
import java.util.Set;

public class ScreeningSlot {
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Set<SeatPosition> bookedSeats;

    public ScreeningSlot(LocalDateTime startTime, LocalDateTime endTime, Set<SeatPosition> bookedSeats) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.bookedSeats = bookedSeats;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public Set<SeatPosition> getBookedSeats() {
        return bookedSeats;
    }
}
