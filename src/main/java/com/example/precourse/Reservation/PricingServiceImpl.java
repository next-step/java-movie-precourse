package com.example.precourse.Reservation;

import com.example.precourse.Discount.DiscountPolicy;
import com.example.precourse.Discount.PaymentMethod;
import com.example.precourse.Schedule.Schedule;
import com.example.precourse.Seat.Grade;
import com.example.precourse.Seat.Seat;
import com.example.precourse.User.User;

import java.util.List;

public class PricingServiceImpl implements PricingService {

    private final List<DiscountPolicy> discountPolicies;

    public PricingServiceImpl(List<DiscountPolicy> discountPolicies) {
        this.discountPolicies = discountPolicies;
    }

    @Override
    public int calculateFinalPrice(User user, Schedule schedule, Seat seat, PaymentMethod method, int usePoints) {
        int seatPrice = 12000;
        if (seat.getGrade() == Grade.S) seatPrice = 18000;
        if (seat.getGrade() == Grade.A) seatPrice = 15000;

        DiscountPolicy movieDayPolicy = discountPolicies.get(0);
        seatPrice -= movieDayPolicy.discountAmount(seatPrice, schedule, user, method);

        DiscountPolicy timePolicy = discountPolicies.get(1);
        seatPrice -= timePolicy.discountAmount(seatPrice, schedule, user, method);

        if (usePoints > user.getPoint()) {
            throw new IllegalArgumentException("보유 포인트가 부족합니다.");
        }
        seatPrice -= usePoints;

        DiscountPolicy paymentMethodPolicy = discountPolicies.get(2);
        seatPrice -= paymentMethodPolicy.discountAmount(seatPrice, schedule, user, method);

        return seatPrice;
    }
}
