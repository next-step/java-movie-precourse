package domain;

public record Theater(
        OperatingHours operatingHours
) {
    public Theater {
        if (operatingHours == null) {
            throw new IllegalArgumentException("운영시간은 비어있을 수 없습니다.");
        }
    }

    public boolean isOpen(java.time.LocalTime time) {
        return operatingHours.isWithinOperatingHours(time);
    }
}
