package com.example.precourse.Discount;

import com.example.precourse.Schedule.Schedule;
import com.example.precourse.User.User;

import java.time.LocalTime;

public class TimeDiscountPolicy implements DiscountPolicy{

    private final int discountPrice = 2000;
    private final LocalTime discountEndTime = LocalTime.parse("11:00:00");
    private final LocalTime discountStartTime = LocalTime.parse("20:00:00");

    @Override
    public int discountAmount(int price, Schedule schedule, User user, PaymentMethod method) {

        LocalTime movieStartTime = schedule.getStartTime().toLocalTime();

        if (movieStartTime.isBefore(discountEndTime)
                || movieStartTime.isAfter(discountStartTime)) {
            return discountPrice;
        }

        return 0;
    }
}
