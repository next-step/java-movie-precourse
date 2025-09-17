package com.example.precourse.Schedule;

import com.example.precourse.Movie.Movie;
import com.example.precourse.Seat.Grade;
import com.example.precourse.Seat.Seat;
import com.example.precourse.Theater.Theater;

import java.time.LocalDateTime;
import java.time.LocalTime;

public class Schedule {

    private Movie movie;
    private Theater theater;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Seat[][] seats;

    public Schedule(Movie movie, Theater theater, LocalDateTime startTime, LocalDateTime endTime) {
        this.movie = movie;
        this.theater = theater;
        this.startTime = startTime;
        this.endTime = endTime;
        this.seats = initSeats(theater);
    }

    /*
    * 좌석의 행 기준으로 1/3으로 씩 등급 배정
    * 앞쪽 열부터 S, A, B 등급
    */
    public Seat[][] initSeats(Theater theater) {
        int rows = theater.getRow();
        int cols = theater.getCol();
        Seat[][] seats = new Seat[rows][cols];

        for (int i = 0; i < rows; i++) {
            char rowChar = (char) ('A' + i);

            Grade grade = Grade.S;
            if (i >= (2 * rows) / 3) grade = Grade.B;
            if (i >= rows / 3) grade = Grade.A;

            for (int j = 0; j < cols; j++) {
                seats[i][j] = new Seat(rowChar, j+1, grade, false);
            }
        }

        return seats;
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

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public Seat[][] getSeats() {
        return seats;
    }

    public void setSeats(Seat[][] seats) {
        this.seats = seats;
    }
}
