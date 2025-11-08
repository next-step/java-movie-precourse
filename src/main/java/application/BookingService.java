package application;

import domain.Reservation;
import domain.Screening;
import domain.Seat;
import java.util.ArrayList;
import java.util.List;

public class BookingService {
    private final List<Screening> bookedScreenings = new ArrayList<>();

    public Reservation book(Screening screeningToBook, List<Seat> seats) {
        validateNoOverlapping(screeningToBook);
        screeningToBook.reserve(seats);
        bookedScreenings.add(screeningToBook);
        return new Reservation(screeningToBook, seats);
    }

    private void validateNoOverlapping(Screening screeningToBook) {
        for (Screening alreadyBooked : bookedScreenings) {
            if (alreadyBooked.isOverlapping(screeningToBook)) {
                throw new IllegalArgumentException("이미 예매한 영화와 시간이 겹칩니다.");
            }
        }
    }
}