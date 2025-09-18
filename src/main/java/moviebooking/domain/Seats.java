package moviebooking.domain;

import moviebooking.exception.SeatNotFoundException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Seats {
    private final List<Seat> seats;

    private Seats(List<Seat> seats) {
        this.seats = new ArrayList<>(seats);
    }

    public static Seats of(List<Seat> seats) {
        return new Seats(seats);
    }

    public List<Seat> getSeats() {
        return Collections.unmodifiableList(seats);
    }

    public Seat getSeatBySeatPosition(String seatPositionText) {
        return seats.stream()
                .filter(seat -> seat.equals(seatPositionText))
                .findFirst()
                .orElseThrow(SeatNotFoundException::new);
    }
}
