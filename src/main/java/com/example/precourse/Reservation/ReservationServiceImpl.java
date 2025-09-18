package com.example.precourse.Reservation;

import com.example.precourse.Schedule.Schedule;
import com.example.precourse.Seat.Seat;
import com.example.precourse.User.User;

import java.util.List;

public class ReservationServiceImpl implements ReservationService{

    @Override
    public void reserve(User user, Schedule schedule, char row, int col) {
        int rowIdx = row - 'A';
        int colIdx = col - 1;

        List<Reservation> reservations = user.getReservationList();

        for (Reservation r : reservations) {
            if (isOverlapping(r.getSchedule(), schedule)) {
                throw new IllegalArgumentException("이미 예매한 영화와 겹치는 시간의 영화입니다.");
            }
        }

        Seat[][] seats = schedule.getSeats();
        Seat seat = seats[rowIdx][colIdx];

        if (seat.isReserved()) throw new IllegalStateException("이미 예약된 좌석입니다.");

        seat.setReserved(true);
        Reservation reservation = new Reservation(user, schedule, seat);
        user.addReservation(reservation);
    }

    public boolean isOverlapping(Schedule s1, Schedule s2) {
        return s1.getStartTime().isBefore(s2.getEndTime())
                && s1.getEndTime().isAfter(s2.getStartTime());
    }
}
