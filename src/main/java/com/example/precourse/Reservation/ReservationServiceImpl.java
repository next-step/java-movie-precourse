package com.example.precourse.Reservation;

import com.example.precourse.Schedule.Schedule;
import com.example.precourse.Seat.Seat;
import com.example.precourse.User.User;

public class ReservationServiceImpl implements ReservationService{

    @Override
    public void reserve(User user, Schedule schedule, char row, int col) {
        int rowIdx = row - 'A';
        int colIdx = col - 1;

        Seat[][] seats = schedule.getSeats();

        Seat seat = seats[rowIdx][colIdx];
        if (seat.isReserved()) {
            throw new IllegalStateException("이미 예약된 좌석입니다.");
        }

        seat.setReserved(true);
        Reservation reservation = new Reservation(user, schedule, seat);
        user.addReservation(reservation);
    }
}
