package domain;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class TimeTableTest {
    private TimeTable timeTable;

    @BeforeEach
    void setup() {
        timeTable = new TimeTable(
                LocalTime.of(9,0),
                LocalTime.of(23, 0),
                LocalDate.of(2025, 9, 19),
                LocalDate.of(2025, 9, 21)
        );
        timeTable.scheduleTimeTable(
                15,
                new Movie(1L, "F1 더무비", 155),
                new Movie(2L, "귀멸의칼날", 160),
                new Movie(3L, "귀멸의칼날", 160)
            );
    }

    @Test
    @DisplayName("상영 중인 영화의 상영 정보 목록을 반환한다.")
    void shouldReturnScreeningSlots_WhenMovieExist() {
        // when
        List<ScreeningSlot> screenings = timeTable.getScreeningList(1L);

        // then
        assertThat(screenings).isNotNull();
        assertThat(screenings).isNotEmpty();
    }

    @Test
    @DisplayName("상영 시간표에 있지만 상영 정보가 없다면 빈 목록을 반환한다.")
    void shouldReturnEmptyList_WhenScheduledButNoInfo() {
        // when
        List<ScreeningSlot> screenings = timeTable.getScreeningList(2L);

        // then
        assertThat(screenings).isNotNull();
        assertThat(screenings).isEmpty();
    }

    @Test
    @DisplayName("상영 시간표에 없는 영화라면 null을 반환한다.")
    void shouldReturnNull_WhenMovieDoesNotExist() {
        // when
        List<ScreeningSlot> screenings = timeTable.getScreeningList(3L);

        // then
        assertThat(screenings).isNull();
    }

    @Test
    @DisplayName("영화는 하루에도 여러 차례 상영될 수 있다.")
    void movie_CanBeScheduledSeveralTimes_OnDay() {
        List<ScreeningSlot> screeningSlots = timeTable.getScreeningList(1L);

        int scheduledCounts = 0;
        for (ScreeningSlot slot: screeningSlots) {
            if (slot.getStartTime().toLocalDate().isEqual(LocalDate.of(2025, 9, 19))) {
                scheduledCounts++;
            }
        }

        assertThat(scheduledCounts).isGreaterThanOrEqualTo(2);
    }

    @Test
    @DisplayName("상영 시작 시간은 상영관 운영 시작 시간보다 앞설 수 없다.")
    void movieStartTime_shouldBeOnOrAfterTheaterOpenTime() {
        List<ScreeningSlot> screeningSlots = timeTable.getScreeningList(1L);
        LocalTime firstMovieStartTime = screeningSlots.getFirst().getStartTime().toLocalTime();

        assertThat(firstMovieStartTime).isAfterOrEqualTo(timeTable.getTheaterOpenTime());
    }

    @Test
    @DisplayName("상영 종료 시간은 상영관 운영 종료 시간보다 이후일 수 없다.")
    void movieEndTime_shouldBeOnOrBeforeTheaterCloseTime() {
        List<ScreeningSlot> screeningSlots = timeTable.getScreeningList(1L);
        LocalTime lastMovieEndTime = screeningSlots.getLast().getEndTime().toLocalTime();

        assertThat(lastMovieEndTime).isBeforeOrEqualTo(timeTable.getTheaterCloseTime());
    }
}
