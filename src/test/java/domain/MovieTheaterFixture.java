package domain;

import java.util.Map;

import static java.util.Map.entry;

class MovieTheaterFixture {
    public static Map<SeatPosition, SeatGrade> gradeChart =
        Map.ofEntries(
            // A행
            entry(SeatPosition.fromLabel("A1"), SeatGrade.B),
            entry(SeatPosition.fromLabel("A2"), SeatGrade.B),
            entry(SeatPosition.fromLabel("A3"), SeatGrade.B),
            entry(SeatPosition.fromLabel("A4"), SeatGrade.B),

            // B행
            entry(SeatPosition.fromLabel("B1"), SeatGrade.A),
            entry(SeatPosition.fromLabel("B2"), SeatGrade.A),
            entry(SeatPosition.fromLabel("B3"), SeatGrade.A),
            entry(SeatPosition.fromLabel("B4"), SeatGrade.A),

            // C행
            entry(SeatPosition.fromLabel("C1"), SeatGrade.B),
            entry(SeatPosition.fromLabel("C2"), SeatGrade.S),
            entry(SeatPosition.fromLabel("C3"), SeatGrade.S),
            entry(SeatPosition.fromLabel("C4"), SeatGrade.B)
        );
}
