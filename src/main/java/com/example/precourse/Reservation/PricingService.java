package com.example.precourse.Reservation;

import com.example.precourse.Discount.PaymentMethod;
import com.example.precourse.Schedule.Schedule;
import com.example.precourse.Seat.Seat;
import com.example.precourse.User.User;

public interface PricingService {

    int calculateFinalPrice(User user, Schedule schedule, Seat seat, PaymentMethod method, int usePoints);
}
