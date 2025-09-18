package cinema;

import java.time.LocalDateTime;

public class Ticket {

    private final String title;
    private final LocalDateTime startTime;
    private final Seat seat;

    public Ticket(String title, LocalDateTime startTime, String seat) {
        this.title = title;
        this.startTime = startTime;
        this.seat = new Seat(seat);
    }

    public String getTitle() {
        return title;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public Seat getSeat() {
        return seat;
    }

}
