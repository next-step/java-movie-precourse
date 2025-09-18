package moviebooking.domain;

import moviebooking.exception.SeatAlreadyReservedException;

import java.util.HashMap;
import java.util.Map;

public class Seat {
    private final SeatPosition seatPosition;
    private final SeatGrade seatGrade;
    private final Map<Screening, Customer> seatReservations = new HashMap<>();

    private Seat(SeatPosition seatPosition, SeatGrade seatGrade) {
        this.seatPosition = seatPosition;
        this.seatGrade = seatGrade;
    }

    public static Seat of(SeatPosition seatPosition, SeatGrade seatGrade) {
        return new Seat(seatPosition, seatGrade);
    }

    public boolean equals(String seatPositionText) {
        return seatPosition.isEqualTo(seatPositionText);
    }

    public boolean isReserved(Screening screening) {
        return seatReservations.containsKey(screening);
    }

    public void reserve(Screening screening, Customer customer) {
        if (isReserved(screening)) {
            throw new SeatAlreadyReservedException();
        }

        seatReservations.put(screening, customer);
    }
}
