package domain;

import java.time.LocalDateTime;
import java.util.Set;

public record ScreeningSlot(
    long movieId,
    LocalDateTime startTime,
    LocalDateTime endTime,
    Set<SeatPosition> bookedSeats
) { }
