package moviebooking.exception;

public class SeatNotFoundException extends RuntimeException {

    public static final String SEAT_NOT_FOUND_EXCEPTION_MESSAGE = "좌석을 찾지 못했습니다.";

    public SeatNotFoundException() {
        super(SEAT_NOT_FOUND_EXCEPTION_MESSAGE);
    }
}
