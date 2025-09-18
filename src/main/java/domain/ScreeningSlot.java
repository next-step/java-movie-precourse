package domain;

import java.time.LocalDateTime;
import java.util.List;

class ScreeningSlot {
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private List<String> reservedSeats;

    public ScreeningSlot(LocalDateTime startTime, LocalDateTime endTime, List<String> reservedSeats) {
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

    public List<String> getReservedSeats() {
        return reservedSeats;
    }
}
