package com.example.precourse.User;

public interface UserService {

    void join(User user);

    User findUser(Long userId);

    //List<Reservation> getReservationList(Long userId);
}
