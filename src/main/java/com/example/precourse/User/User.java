package com.example.precourse.User;

import java.util.ArrayList;

public class User {

    private Long userId;
    private String name;
//    private List<Reservation> reservationList;

    public User(Long userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
