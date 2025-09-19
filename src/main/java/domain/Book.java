package domain;

import java.time.LocalDateTime;

public record Book(Movie movie, LocalDateTime startTime, LocalDateTime endTime, Seat seat) {
}
