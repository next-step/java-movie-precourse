package cinema;

public interface SeatPricingPolicy {

    SeatGrade gradeFor(Seat seat);

    default Money priceFor(Seat seat) {
        return gradeFor(seat).price();
    }

}
