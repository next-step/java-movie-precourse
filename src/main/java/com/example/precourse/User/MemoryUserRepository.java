package com.example.precourse.User;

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
}
