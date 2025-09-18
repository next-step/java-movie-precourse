package com.example.precourse.Reservation;

import com.example.precourse.Schedule.Schedule;
import com.example.precourse.Seat.Seat;
import com.example.precourse.User.User;

public class Reservation {

    private User user;
    private Schedule schedule;
    private Seat seat;
    private int finalPrice;

    public Reservation(User user, Schedule schedule, Seat seat, int finalPrice) {
        this.user = user;
        this.schedule = schedule;
        this.seat = seat;
        this.finalPrice = finalPrice;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Schedule getSchedule() {
        return schedule;
    }

    public void setSchedule(Schedule schedule) {
        this.schedule = schedule;
    }

    public Seat getSeat() {
        return seat;
    }

    public void setSeat(Seat seat) {
        this.seat = seat;
    }

    public int getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(int finalPrice) {
        this.finalPrice = finalPrice;
    }
}
