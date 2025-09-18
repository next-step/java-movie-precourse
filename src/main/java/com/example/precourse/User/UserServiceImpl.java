package com.example.precourse.User;

import com.example.precourse.Reservation.Reservation;

import java.util.List;

public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void join(User user) {
        userRepository.save(user);
    }

    @Override
    public User findUser(Long userId) {
        return userRepository.findById(userId);
    }

    @Override
    public List<Reservation> getReservationList(Long userId) {
        return userRepository.getReservationList(userId);
    }

    @Override
    public boolean usePoint(User user, int point) {
        return point <= userRepository.getUserPoint(user.getUserId());
    }
}
