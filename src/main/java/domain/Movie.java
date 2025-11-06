package domain;

import java.time.LocalDate;

public record Movie(
        String title,
        Minute runtime,
        ScreeningPeriod screeningPeriod
) {
    public Movie {
        validateTitle(title);
    }

    private void validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("영화 제목은 비어있을 수 없습니다.");
        }
    }

    public boolean isScreeningOn(LocalDate date) {
        return screeningPeriod.contains(date);
    }
}