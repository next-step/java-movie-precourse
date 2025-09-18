package com.example.precourse.User;

import com.example.precourse.Reservation.Reservation;

import java.util.ArrayList;
import java.util.List;

public class User {

    private Long userId;
    private String name;
    private int point;
    private List<Reservation> reservationList = new ArrayList<>();

    public User(Long userId, int point, String name) {
        this.userId = userId;
        this.point = point;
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

    public int getPoint() {
        return point;
    }

    public void setPoint(int point) {
        this.point = point;
    }

    public List<Reservation> getReservationList() {
        return reservationList;
    }

    public void addReservation(Reservation reservation) {
        this.reservationList.add(reservation);
    }
}
