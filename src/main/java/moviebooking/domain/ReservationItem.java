package moviebooking.domain;

public class ReservationItem {

    private final Screening screening;
    private final Seat seat;

    private ReservationItem(Screening screening, Seat seat) {
        this.screening = screening;
        this.seat = seat;
    }

    public static ReservationItem of(Screening screening, Seat seat) {
        return new ReservationItem(screening, seat);
    }

    public Screening getScreening() {
        return screening;
    }
}
