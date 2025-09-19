package domain;

public record Seat(SeatPosition position, SeatGrade seatGrade, SeatState seatState) {
    public Seat {
        if (position == null) throw new IllegalArgumentException("좌석 위치가 필요합니다.");
        if (seatGrade == null) throw new IllegalArgumentException("좌석 등급이 필요합니다.");
        if (seatState == null) throw new IllegalArgumentException("좌석 예매 상태가 필요합니다.");
    }

    public Seat book() {
        if (seatState == SeatState.BOOKED) {
            throw new IllegalStateException("이미 예매된 좌석입니다: " + position.label());
        }
        return new Seat(position, seatGrade, SeatState.BOOKED);
    }
}
