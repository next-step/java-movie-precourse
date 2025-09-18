package cinema;

public class RowRangeSeatPricingPolicy implements SeatPricingPolicy {

    // 좌석별 등급 정책은 명시되지 않았음으로 임의 설정
    @Override
    public SeatGrade gradeFor(Seat seat) {
        char r = Character.toUpperCase(seat.getRow());
        if (r >= 'A' && r <= 'D') {
            return SeatGrade.S;
        }
        if (r >= 'E' && r <= 'H') {
            return SeatGrade.A;
        }
        return SeatGrade.B;
    }

}
