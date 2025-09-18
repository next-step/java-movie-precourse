package moviebooking.domain;

public class SeatPosition {
    private String row;
    private int column;

    private SeatPosition(String row, int column) {
        this.row = row;
        this.column = column;
    }

    public static SeatPosition of(String row, int column) {
        return new SeatPosition(row, column);
    }

    public String getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public boolean isEqualTo(String seatPositionText) {
        String targetRow = seatPositionText.substring(0, 1);
        int targetColumn = Integer.parseInt(seatPositionText.substring(1));
        return row.equalsIgnoreCase(targetRow) && column == targetColumn;
    }
}
