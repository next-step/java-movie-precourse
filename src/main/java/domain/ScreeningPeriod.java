package domain;

import java.time.LocalDate;

public record ScreeningPeriod(LocalDate startDate, LocalDate endDate) {

    public ScreeningPeriod {
        validatePeriod(startDate, endDate);
    }

    private void validatePeriod(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("상영 기간의 시작일과 종료일은 비어있을 수 없습니다.");
        }
        if (endDate.isBefore(startDate) || endDate.isEqual(startDate)) {
            throw new IllegalArgumentException(
                    String.format("상영 종료일은 시작일보다 이후여야 합니다. 시작일: %s, 종료일: %s",
                            startDate, endDate)
            );
        }
    }

    public boolean contains(LocalDate date) {
        return !date.isBefore(startDate) && !date.isAfter(endDate);
    }
}