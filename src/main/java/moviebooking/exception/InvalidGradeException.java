package moviebooking.exception;

public class InvalidGradeException extends RuntimeException {

    public static final String INVALID_GRADE_EXCEPTION_MESSAGE = "이미 예약확정된 좌석입니다.";

    public InvalidGradeException() {
        super(INVALID_GRADE_EXCEPTION_MESSAGE);
    }
}
