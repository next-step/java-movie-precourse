package com.example.precourse.Reservation;

import com.example.precourse.Schedule.Schedule;
import com.example.precourse.Seat.Seat;
import com.example.precourse.User.User;

public interface ReservationService {

    void reserve(User user, Schedule schedule, char row, int col);

}
