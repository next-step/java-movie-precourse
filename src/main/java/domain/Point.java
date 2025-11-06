package domain;

public record Point(int value) {
    public Point {
        if (value < 0) {
            throw new IllegalArgumentException("Point는 0이거나 0보다 커야 합니다.");
        }
    }

    public int calculateUsableAmount(int price) {
        return Math.min(value, price);
    }

    public int applyTo(int price) {
        return price - calculateUsableAmount(price);
    }
}
