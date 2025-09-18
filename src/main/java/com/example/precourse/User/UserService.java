package com.example.precourse.User;

import com.example.precourse.Reservation.Reservation;

import java.util.List;

public interface UserService {

    void join(User user);

    User findUser(Long userId);

    List<Reservation> getReservationList(Long userId);

    boolean usePoint(User user, int point);
}
