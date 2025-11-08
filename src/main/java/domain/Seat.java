package domain;

public class Seat {
    private final char row;
    private final int column;
    private final char grade;

    public Seat(char row, int column, char grade) {
        this.row = row;
        this.column = column;
        this.grade = grade;
    }

    public int getPrice() {
        if (grade == 'S') return 18000;
        if (grade == 'A') return 15000;
        return 12000;
    }

    public String getName() {
        return row + "" + column;
    }
}