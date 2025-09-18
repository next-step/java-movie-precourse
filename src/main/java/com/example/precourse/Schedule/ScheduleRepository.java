package com.example.precourse.Schedule;

import com.example.precourse.Movie.Movie;
import com.example.precourse.Theater.Theater;

import java.util.List;

public interface ScheduleRepository {

    void save(Schedule schedule);

    List<Schedule> findAll();

    List<Schedule> findByMovie(Movie movie);

    List<Schedule> findByTheater(Theater theater);

    List<Schedule> findByMovieAndTheater(Movie movie, Theater theater);
}
