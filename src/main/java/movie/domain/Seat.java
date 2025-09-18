package movie.domain;

/**
 * 좌석 정보를 나타내는 클래스입니다.
 */
public class Seat {
    private final char row;
    private final int column;
    private final SeatGrade grade;
    private boolean isBooked;

    public Seat(char row, int column, SeatGrade grade) {
        this.row = row;
        this.column = column;
        this.grade = grade;
        this.isBooked = false;
    }

    /**
     * 좌석을 예약 처리합니다. 이미 예약된 좌석은 예외를 발생시킵니다.
     */
    public void reserve() {
        if (this.isBooked) {
            throw new IllegalStateException("이미 예약된 좌석입니다.");
        }
        this.isBooked = true;
    }

    public String getId() {
        return "" + row + column;
    }

    public double getPrice() {
        return grade.getPrice();
    }

    public boolean isBooked() {
        return isBooked;
    }
}
