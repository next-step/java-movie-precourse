package domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class TestFixtures {

    public static class Movies {
        public static final Movie 귀멸의_칼날 = new Movie(
                "극장판 귀멸의 칼날: 무한성편",
                Minutes.RUNTIME_155,
                ScreeningPeriods.DEFAULT
        );
    }

    public static class Minutes {
        public static final Minute RUNTIME_155 = new Minute(155);
    }

    public static class ScreeningPeriods {
        public static final ScreeningPeriod DEFAULT = new ScreeningPeriod(
                LocalDate.of(2025, 8, 22),
                LocalDate.of(2025, 9, 30)
        );
    }

    public static class Dates {
        public static final LocalDate SCREENING_START = LocalDate.of(2025, 8, 22);
        public static final LocalDate SCREENING_END = LocalDate.of(2025, 9, 30);
        public static final LocalDate VALID_DATE = LocalDate.of(2025, 9, 1);
        public static final LocalDate BEFORE_START = LocalDate.of(2025, 8, 21);
        public static final LocalDate AFTER_END = LocalDate.of(2025, 10, 1);
    }

    public static class DateTimes {
        public static final LocalDateTime VALID_SCREENING = LocalDateTime.of(2025, 9, 1, 14, 0);
        public static final LocalDateTime ON_START_DATE = LocalDateTime.of(2025, 8, 22, 14, 0);
        public static final LocalDateTime ON_END_DATE = LocalDateTime.of(2025, 9, 30, 14, 0);
        public static final LocalDateTime BEFORE_START = LocalDateTime.of(2025, 8, 21, 14, 0);
        public static final LocalDateTime AFTER_END = LocalDateTime.of(2025, 10, 1, 14, 0);
    }

    public static class Seats {
        public static final Seat A10 = new Seat('A', 10);
        public static final Seat B10 = new Seat('B', 10);
        public static final Seat C10 = new Seat('C', 10);
    }

    public static class Tickets {
        public static final Ticket DEFAULT = new Ticket(
                Movies.귀멸의_칼날,
                DateTimes.VALID_SCREENING,
                Seats.A10,
                SeatGrade.S
        );

        public static final Ticket S_GRADE = new Ticket(
                Movies.귀멸의_칼날,
                DateTimes.VALID_SCREENING,
                Seats.A10,
                SeatGrade.S
        );

        public static final Ticket A_GRADE = new Ticket(
                Movies.귀멸의_칼날,
                DateTimes.VALID_SCREENING,
                Seats.B10,
                SeatGrade.A
        );

        public static final Ticket B_GRADE = new Ticket(
                Movies.귀멸의_칼날,
                DateTimes.VALID_SCREENING,
                Seats.C10,
                SeatGrade.B
        );
    }

    private TestFixtures() {
    }
}