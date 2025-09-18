package com.example.precourse.Discount;

import com.example.precourse.Schedule.Schedule;
import com.example.precourse.User.User;

public class PaymentMethodDiscountPolicy implements DiscountPolicy{

    private final int creditCardDiscountPercent = 5;
    private final int cashDiscountPercent = 2;

    @Override
    public int discountAmount(int price, Schedule schedule, User user, PaymentMethod method) {
        if (method == PaymentMethod.CARD) {
            return price * creditCardDiscountPercent / 100;
        }
        if (method == PaymentMethod.CASH) {
            return price * cashDiscountPercent / 100;
        }

        return 0;
    }
}
