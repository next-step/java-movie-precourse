package cinema;

import java.time.LocalTime;

public enum TimeSaleCondition {

    BEFORE_11(LocalTime.of(11, 0)),    // [00:00, 11:00)
    AFTER_20(LocalTime.of(20, 0));     // [20:00, 24:00)

    private final LocalTime base;

    TimeSaleCondition(LocalTime base) {
        this.base = base;
    }

    public boolean isMatched(LocalTime localTime) {
        return switch (this) {
            case BEFORE_11 -> localTime.isBefore(base);   // 11:00 미만
            case AFTER_20 -> !localTime.isBefore(base);   // 20:00 이상
        };
    }

}
