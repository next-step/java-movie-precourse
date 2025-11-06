package domain;

public record Minute(int value) {
    public Minute {
        if (value < 0) {
            throw new IllegalArgumentException("Minute은 0이거나 0보다 커야 합니다.");
        }
    }
}
