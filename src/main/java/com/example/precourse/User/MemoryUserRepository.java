package com.example.precourse.User;

import com.example.precourse.Reservation.Reservation;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MemoryUserRepository implements UserRepository{

    private static Map<Long, User> userStore = new ConcurrentHashMap<>();

    @Override
    public void save(User user) {
        userStore.put(user.getUserId(), user);
    }

    @Override
    public User findById(Long userId) {
        return userStore.get(userId);
    }

    @Override
    public List<Reservation> getReservationList(Long userId) {
        return userStore.get(userId).getReservationList();
    }

    @Override
    public int getUserPoint(Long userId) {
        return userStore.get(userId).getPoint();
    }
}
