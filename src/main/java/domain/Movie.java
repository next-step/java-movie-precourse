package domain;

import java.time.LocalDate;

public record Movie(
        String title,
        int runtimeMinutes,
        LocalDate startDate,
        LocalDate endDate
) {
    private static final int MIN_RUNTIME = 1;

    public Movie {
        validateTitle(title);
        validateRuntime(runtimeMinutes);
        validateScreeningPeriod(startDate, endDate);
    }

    private void validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("영화 제목은 비어있을 수 없습니다.");
        }
    }

    private void validateRuntime(int runtimeMinutes) {
        if (runtimeMinutes < MIN_RUNTIME) {
            throw new IllegalArgumentException(
                    String.format("상영 길이는 %d분 이상이어야 합니다. 입력된 상영 길이: %d분",
                            MIN_RUNTIME, runtimeMinutes)
            );
        }
    }

    private void validateScreeningPeriod(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("상영 기간은 비어있을 수 없습니다.");
        }
        if (endDate.isBefore(startDate) || endDate.isEqual(startDate)) {
            throw new IllegalArgumentException(
                    String.format("상영 종료일은 시작일보다 이후여야 합니다. 시작일: %s, 종료일: %s",
                            startDate, endDate)
            );
        }
    }

    public boolean isScreeningOn(LocalDate date) {
        return !date.isBefore(startDate) && !date.isAfter(endDate);
    }
}