package domain;

public record Seat(char row, int column) {
    
    private static final char MIN_ROW = 'A';
    private static final char MAX_ROW = 'Z';
    private static final int MIN_COLUMN = 1;
    private static final int MAX_COLUMN = 50;

    public Seat {
        validateRow(row);
        validateColumn(column);
    }

    private void validateRow(char row) {
        if (row < MIN_ROW || row > MAX_ROW) {
            throw new IllegalArgumentException(
                    String.format("좌석의 행은 %c부터 %c까지 가능합니다. 입력된 행: %c", 
                            MIN_ROW, MAX_ROW, row)
            );
        }
    }

    private void validateColumn(int column) {
        if (column < MIN_COLUMN || column > MAX_COLUMN) {
            throw new IllegalArgumentException(
                    String.format("좌석의 열은 %d부터 %d까지 가능합니다. 입력된 열: %d", 
                            MIN_COLUMN, MAX_COLUMN, column)
            );
        }
    }
}