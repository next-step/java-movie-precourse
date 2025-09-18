package com.example.precourse.Reservation;

import com.example.precourse.Discount.PaymentMethod;
import com.example.precourse.Schedule.Schedule;
import com.example.precourse.Seat.Seat;
import com.example.precourse.User.User;

import java.util.List;

public class ReservationServiceImpl implements ReservationService{

    private final PricingService pricingService;

    public ReservationServiceImpl(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    @Override
    public void reserve(User user, Schedule schedule, char row, int col, PaymentMethod method, int usePoints) {
        List<Reservation> reservations = user.getReservationList();

        for (Reservation r : reservations) {
            if (isOverlapping(r.getSchedule(), schedule)) {
                throw new IllegalArgumentException("이미 예매한 영화와 겹치는 시간의 영화입니다.");
            }
        }

        Seat seat = schedule.getSeats()[row - 'A'][col - 1];
        if (seat.isReserved()) throw new IllegalStateException("이미 예약된 좌석입니다.");

        int finalPrice = pricingService.calculateFinalPrice(user, schedule, seat, method, usePoints);

        seat.setReserved(true);
        Reservation reservation = new Reservation(user, schedule, seat, finalPrice);
        user.addReservation(reservation);
    }

    public boolean isOverlapping(Schedule s1, Schedule s2) {
        return s1.getStartTime().isBefore(s2.getEndTime())
                && s1.getEndTime().isAfter(s2.getStartTime());
    }
}
