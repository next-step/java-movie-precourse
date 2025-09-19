package domain;

public record SeatPosition(int row, int col) {
    public SeatPosition {
        if (row < 0 || row >= 26) throw new IllegalArgumentException("좌석의 행 범위(0~26)가 올바르지 않습니다.");
        if (col < 0) throw new IllegalArgumentException("좌석의 열은 0 이상의 정수여야 합니다.");
    }

    public String label() {
        return Character.toString(row + 'A') + (col + 1);
    }

    public static SeatPosition fromLabel(String label) {
        if (label.isBlank()) throw new IllegalArgumentException("좌석 라벨은 비어있지 않아야 합니다.");
        if (!Character.isAlphabetic(label.charAt(0))) throw new IllegalArgumentException("좌석의 행은 알파벳이어야 합니다.");
        int row = Character.toUpperCase(label.charAt(0)) - 'A';
        int col = Integer.parseInt(label.substring(1)) - 1;
        return new SeatPosition(row, col);
    }
}
