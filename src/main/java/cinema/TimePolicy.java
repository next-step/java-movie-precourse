package cinema;

public class TimePolicy implements DiscountPolicy {

    private final int DISCOUNT_AMOUNT = 2000;

    @Override
    public Money apply(Money base, Screening screening) {
        return base.apply(DISCOUNT_AMOUNT);
    }

}
