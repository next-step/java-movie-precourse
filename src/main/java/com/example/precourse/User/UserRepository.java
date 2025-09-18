package com.example.precourse.User;

import com.example.precourse.Reservation.Reservation;

import java.util.List;

public interface UserRepository {
    void save(User use);

    User findById(Long userId);

    List<Reservation> getReservationList(Long userId);
}
