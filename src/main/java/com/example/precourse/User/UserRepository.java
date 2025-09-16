package com.example.precourse.User;

public interface UserRepository {
    void save(User use);

    User findById(Long userId);
}
