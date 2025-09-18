package domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class SeatTest {
    SeatPosition A1 = SeatPosition.fromLabel("A1");
    SeatPosition B1 = SeatPosition.fromLabel("B2");
    SeatPosition C1 = SeatPosition.fromLabel("C3");

    Seat sGradeSeat = new Seat(A1, SeatGrade.S, SeatState.AVAILABLE);
    Seat aGradeSeat = new Seat(B1, SeatGrade.A, SeatState.AVAILABLE);
    Seat bGradeSeat = new Seat(C1, SeatGrade.B, SeatState.BOOKED);

    @Test
    void 좌석은_위치를_가지고_있으며_알파벳_행과_숫자_열로_나타낸다() {
        assertThat(sGradeSeat.position().label()).isEqualTo("A1");
        assertThat(aGradeSeat.position().label()).isEqualTo("B2");
        assertThat(bGradeSeat.position().label()).isEqualTo("C3");
    }

    @Test
    void 좌석은_등급을_가지고_있으며_등급_별_가격을_가지고_있다() {
        assertThat(sGradeSeat.seatGrade().getPrice()).isEqualTo(18000);
        assertThat(aGradeSeat.seatGrade().getPrice()).isEqualTo(15000);
        assertThat(bGradeSeat.seatGrade().getPrice()).isEqualTo(12000);
    }

    @Test
    void 좌석은_예매_가능_상태와_예매_완료_상태를_가지고_있다() {
        assertThat(sGradeSeat.seatState()).isEqualTo(SeatState.AVAILABLE);
        assertThat(bGradeSeat.seatState()).isEqualTo(SeatState.BOOKED);
    }

    @Test
    void 좌석은_위치와_등급과_예매_상태를_필수로_가져야_한다() {
        assertThatIllegalArgumentException().isThrownBy(() ->
            new Seat(null, SeatGrade.B, SeatState.AVAILABLE)
        );
        assertThatIllegalArgumentException().isThrownBy(() ->
            new Seat(A1, null, SeatState.AVAILABLE)
        );
        assertThatIllegalArgumentException().isThrownBy(() ->
            new Seat(A1, SeatGrade.B, null)
        );
    }

    @Test
    void 예매_가능한_좌석에_예매를_진행하면_예매_완료_상태로_변경된_좌석을_반환한다() {
        // given
        Seat originalSeat = new Seat(A1, SeatGrade.A, SeatState.AVAILABLE);

        // when
        Seat bookedSeat = originalSeat.book();

        // then
        assertThat(bookedSeat.position()).isEqualTo(originalSeat.position());
        assertThat(bookedSeat.seatGrade()).isEqualTo(originalSeat.seatGrade());

        assertThat(originalSeat.seatState()).isEqualTo(SeatState.AVAILABLE);
        assertThat(bookedSeat.seatState()).isEqualTo(SeatState.BOOKED);
    }

    @Test
    void 예매_완료된_좌석은_예매를_진행할_수_없다() {
        Seat bookedSeat = new Seat(A1, SeatGrade.A, SeatState.BOOKED);
        assertThatIllegalStateException().isThrownBy(
            bookedSeat::book
        );
    }
}
