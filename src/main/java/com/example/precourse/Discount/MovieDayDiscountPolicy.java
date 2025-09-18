package com.example.precourse.Discount;

import com.example.precourse.Schedule.Schedule;
import com.example.precourse.User.User;

public class MovieDayDiscountPolicy implements DiscountPolicy {

    private final int discountPercent = 10;
    private final int[] discountDays = {10, 20, 30};

    @Override
    public int discountAmount(int price, Schedule schedule, User user, PaymentMethod method) {

        for (int day : discountDays) {
            if (day == schedule.getStartTime().getDayOfMonth()) {
                return price * discountPercent / 100;
            }
        }

        return 0;
    }
}
