package com.example.precourse.Schedule;

import com.example.precourse.Movie.Movie;
import com.example.precourse.Theater.Theater;

import java.util.ArrayList;
import java.util.List;

public class MemoryScheduleRepository implements ScheduleRepository{

    private static List<Schedule> scheduleStore = new ArrayList<>();

    @Override
    public void save(Schedule schedule) {
        scheduleStore.add(schedule);
    }

    @Override
    public List<Schedule> findAll() {

        List<Schedule> schedules = new ArrayList<>();

        for (Schedule s : scheduleStore) {
            schedules.add(s);
        }

        return schedules;
    }

    @Override
    public List<Schedule> findByMovie(Movie movie) {

        List<Schedule> schedules = new ArrayList<>();

        for (Schedule s : scheduleStore) {
            if (s.getMovie().equals(movie)) schedules.add(s);
        }

        return schedules;
    }

    @Override
    public List<Schedule> findByTheater(Theater theater) {

        List<Schedule> schedules = new ArrayList<>();

        for (Schedule s : scheduleStore) {
            if (s.getTheater().equals(theater)) schedules.add(s);
        }

        return schedules;
    }

    @Override
    public List<Schedule> findByMovieAndTheater(Movie movie, Theater theater) {

        List<Schedule> schedules = new ArrayList<>();

        for (Schedule s : scheduleStore) {
            if (s.getMovie().equals(movie) && s.getTheater().equals(theater)) schedules.add(s);
        }
        return schedules;
    }
}
