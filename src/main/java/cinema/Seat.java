package cinema;

public class Seat {

    private final Character row;
    private final Integer col;

    public Seat(String seat) {
        validate(seat);

        this.row = seat.charAt(0);
        this.col = Integer.parseInt(seat.substring(1));
    }

    public Character getRow() {
        return row;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Seat other)) {
            return false;
        }
        return row.equals(other.row) && col.equals(other.col);
    }

    @Override
    public int hashCode() {
        return 31 * row.hashCode() + col.hashCode();
    }

    private void validate(String seat) {
        if (!seat.matches("^[A-Z][0-9]+$")) {
            throw new IllegalArgumentException("[ERROR] 올바르지 않은 좌석 입력입니다!");
        }
    }

}
