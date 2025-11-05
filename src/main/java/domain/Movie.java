package domain;

import java.time.LocalDate;

public record Movie(
        String title,
        int runtimeMinutes,
        ScreeningPeriod screeningPeriod
) {
    private static final int MIN_RUNTIME = 1;

    public Movie {
        validateTitle(title);
        validateRuntime(runtimeMinutes);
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

    public boolean isScreeningOn(LocalDate date) {
        return screeningPeriod.contains(date);
    }
}