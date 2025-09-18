package cinema;

public class MovieDayPolicy implements DiscountPolicy {

    private final double DISCOUNT_RATE = 0.1;

    @Override
    public Money apply(Money base, Screening screening) {
        int day = screening.getStartTime().getDayOfMonth();

        if (MovieDay.isMovieDay(day)) {
            return base.apply(DISCOUNT_RATE);
        }
        return base;
    }

}
