package com.example.precourse.Movie;

import java.time.LocalDate;

public class Movie {

    private Long movieId;
    private String title;
    private LocalDate startDay;
    private LocalDate endDay;

    public Movie(Long movieId, String title, LocalDate startDay, LocalDate endDay) {
        this.movieId = movieId;
        this.title = title;
        this.startDay = startDay;
        this.endDay = endDay;
    }

    public Long getMovieId() {
        return movieId;
    }

    public void setMovieId(Long movieId) {
        this.movieId = movieId;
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
