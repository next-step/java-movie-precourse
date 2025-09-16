package com.example.precourse.Movie;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Movie {

    String title;
    LocalDate startDay;
    LocalDate endDay;

    public Movie(String title, LocalDate startDay, LocalDate endDay) {
        this.title = title;
        this.startDay = startDay;
        this.endDay = endDay;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getStartDay() {
        return startDay;
    }

    public void setStartDay(LocalDate startDay) {
        this.startDay = startDay;
    }

    public LocalDate getEndDay() {
        return endDay;
    }

    public void setEndDay(LocalDate endDay) {
        this.endDay = endDay;
    }
}
