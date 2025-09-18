package cinema;

import java.time.LocalTime;

public class TimePolicy implements DiscountPolicy {

    private final int DISCOUNT_AMOUNT = 2000;

    @Override
    public Money apply(Money base, Screening s) {
        LocalTime time = s.getStartTime().toLocalTime();

        boolean matched = TimeSaleCondition.BEFORE_11.isMatched(time)
                || TimeSaleCondition.AFTER_20.isMatched(time);

        return matched ? base.apply(DISCOUNT_AMOUNT) : base;
    }

}
