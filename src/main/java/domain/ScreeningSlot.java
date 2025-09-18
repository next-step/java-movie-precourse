package domain;

import java.time.LocalDateTime;
import java.util.Set;

class ScreeningSlot {
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Set<SeatPosition> reservedSeats;

    public ScreeningSlot(LocalDateTime startTime, LocalDateTime endTime, Set<SeatPosition> reservedSeats) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.reservedSeats = reservedSeats;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public Set<SeatPosition> getReservedSeats() {
        return reservedSeats;
    }
}
