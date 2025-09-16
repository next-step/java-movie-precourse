package com.example.precourse;

import com.example.precourse.User.MemoryUserRepository;
import com.example.precourse.User.UserRepository;
import com.example.precourse.User.UserService;
import com.example.precourse.User.UserServiceImpl;

public class AppConfig {

    public UserService userService() {
        return new UserServiceImpl(userRepository());
    }

    public UserRepository userRepository() {
        return new MemoryUserRepository();
    }
}
