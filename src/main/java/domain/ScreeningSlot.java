package domain;

import java.time.LocalDateTime;
import java.util.Set;

public record ScreeningSlot(
    long movieId,
    LocalDateTime startTime,
    LocalDateTime endTime,
    Set<SeatPosition> bookedSeats
) {
    public ScreeningSlot updateBookedSeat(Seat seat) {
        bookedSeats.add(seat.position());
        return new ScreeningSlot(movieId, startTime, endTime, bookedSeats);
    }
}
