package moviebooking.exception;

public class SeatAlreadyReservedException extends RuntimeException {

    public static final String SEAT_ALREADY_RESERVED_EXCEPTION_MESSAGE = "이미 예약확정된 좌석입니다.";

    public SeatAlreadyReservedException() {
        super(SEAT_ALREADY_RESERVED_EXCEPTION_MESSAGE);
    }
}
