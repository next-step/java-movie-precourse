package com.example.precourse.Schedule;

import com.example.precourse.Movie.Movie;
import com.example.precourse.Seat.Seat;
import com.example.precourse.Theater.Theater;

import java.time.LocalTime;

public class Schedule {

    private Movie movie;
    private Theater theater;
    private LocalTime startTime;
    private LocalTime endTime;
    private Seat[][] seats;

    public Schedule(Movie movie, Theater theater, LocalTime startTime, LocalTime endTime, Seat[][] seats) {
        this.movie = movie;
        this.theater = theater;
        this.startTime = startTime;
        this.endTime = endTime;
        this.seats = seats;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public Theater getTheater() {
        return theater;
    }

    public void setTheater(Theater theater) {
        this.theater = theater;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public Seat[][] getSeats() {
        return seats;
    }

    public void setSeats(Seat[][] seats) {
        this.seats = seats;
    }
}
