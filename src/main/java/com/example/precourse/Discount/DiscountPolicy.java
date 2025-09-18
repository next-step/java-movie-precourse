package com.example.precourse.Discount;

import com.example.precourse.Schedule.Schedule;
import com.example.precourse.User.User;

public interface DiscountPolicy {

    int dicountAmount(int price, Schedule schedule, User user, PaymentMethod method);
}
