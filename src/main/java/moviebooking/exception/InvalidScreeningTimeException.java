package moviebooking.exception;

public class InvalidScreeningTimeException extends RuntimeException {

    public static final String INVALID_SCREENING_TIME_EXCEPTION_MESSAGE = "상영관의 운영시간에 맞지 않습니다";

    public InvalidScreeningTimeException() {
        super(INVALID_SCREENING_TIME_EXCEPTION_MESSAGE);
    }
}
