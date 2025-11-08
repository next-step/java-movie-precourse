package domain;

import java.time.LocalTime;

public record OperatingHours(
        LocalTime openTime,
        LocalTime closeTime
) {
    public OperatingHours {
        validateOperatingHours(openTime, closeTime);
    }

    private void validateOperatingHours(LocalTime openTime, LocalTime closeTime) {
        if (openTime == null || closeTime == null) {
            throw new IllegalArgumentException("운영시간은 비어있을 수 없습니다.");
        }
        if (closeTime.isBefore(openTime) || closeTime.equals(openTime)) {
            throw new IllegalArgumentException(
                    String.format("마감시간은 오픈시간보다 이후여야 합니다. 오픈: %s, 마감: %s",
                            openTime, closeTime)
            );
        }
    }

    public boolean isWithinOperatingHours(LocalTime time) {
        return !time.isBefore(openTime) && !time.isAfter(closeTime);
    }
}