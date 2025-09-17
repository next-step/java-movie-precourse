package com.example.precourse.Reservation;

import com.example.precourse.Schedule.Schedule;
import com.example.precourse.Seat.Seat;
import com.example.precourse.User.User;

public class Reservation {

    private User user;
    private Schedule schedule;
    private Seat seat;

    public Reservation(User user, Schedule schedule, Seat seat) {
        this.user = user;
        this.schedule = schedule;
        this.seat = seat;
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
}
