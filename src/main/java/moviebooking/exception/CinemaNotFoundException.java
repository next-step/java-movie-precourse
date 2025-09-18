package moviebooking.exception;

public class CinemaNotFoundException extends RuntimeException {

    public static final String CINEMA_NOT_FOUND_EXCEPTION_MESSAGE = "해당 영화관을 찾을 수 없습니다";

    public CinemaNotFoundException() {
        super(CINEMA_NOT_FOUND_EXCEPTION_MESSAGE);
    }
}
