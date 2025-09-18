package com.example.precourse.Schedule;

import com.example.precourse.Movie.Movie;
import com.example.precourse.Theater.Theater;

import java.util.List;

public interface ScheduleService {

    void register(Schedule schedule);

    List<Schedule> findAllSchedule();

    List<Schedule> findScheduleByMovie(Movie movie);

    List<Schedule> findScheduleByTheater(Theater theater);

    List<Schedule> findScheduleByMovieAndTheater(Movie movie, Theater theater);
}
