package moviebooking.exception;

public class ScreeningNotFoundException extends RuntimeException {

    public static final String SCREENING_NOT_FOUND_EXCEPTION_MESSAGE = "해당 상영을 찾을 수 없습니다";

    public ScreeningNotFoundException() {
        super(SCREENING_NOT_FOUND_EXCEPTION_MESSAGE);
    }
}
