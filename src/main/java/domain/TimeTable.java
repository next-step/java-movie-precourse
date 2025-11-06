package domain;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public record TimeTable(
        Movie movie,
        Theater theater
) {
    public Set<LocalDateTime> schedule() {
        ScreeningPeriod screeningPeriod = movie.screeningPeriod();
        OperatingHours operatingHours = theater.operatingHours();
        Minute runtime = movie.runtime();
        return screeningPeriod.dates().stream()
                .flatMap(date -> generateScheduleForDate(date, operatingHours, runtime))
                .collect(Collectors.toSet());
    }

    private Stream<LocalDateTime> generateScheduleForDate(
            LocalDate date,
            OperatingHours operatingHours,
            Minute runtime) {

        LocalTime openTime = operatingHours.openTime();
        LocalTime closeTime = operatingHours.closeTime();

        List<LocalDateTime> schedule = new ArrayList<>();
        LocalDateTime current = date.atTime(openTime);

        while (canScheduleAt(current, runtime, closeTime.atDate(date))) {

            schedule.add(current);
            current = calculateNextShowTime(current, runtime);
        }

        return schedule.stream();
    }

    private boolean canScheduleAt(LocalDateTime startTime, Minute runtime, LocalDateTime closeTime) {
        LocalDateTime endTime = startTime.plusMinutes(runtime.value());
        return !endTime.isAfter(closeTime);
    }

    private LocalDateTime calculateNextShowTime(LocalDateTime current, Minute runtime) {
        // 현재 시간 + 상영시간 + 20분
        LocalDateTime next = current
                .plusMinutes(runtime.value())
                .plusMinutes(20);

        // 분 단위 조정
        int minute = next.getMinute();
        int adjustedMinute = adjustMinute(minute);

        return next.withMinute(adjustedMinute).withSecond(0).withNano(0);
    }

    private int adjustMinute(int minute) {
        int lastDigit = minute % 10;

        // 1~4분: 5분으로 올림
        if (lastDigit >= 1 && lastDigit <= 4) {
            return minute - lastDigit + 5;
        }
        // 6~9분: 10의 자리로 올림 (0분)
        if (lastDigit >= 6 && lastDigit <= 9) {
            return minute - lastDigit + 10;
        }
        // 0분, 5분: 그대로
        return minute;
    }
}
