package com.example.precourse.Schedule;

import com.example.precourse.Movie.Movie;
import com.example.precourse.Theater.Theater;

import java.util.List;

public class ScheduleServiceImpl implements ScheduleService{

    private final ScheduleRepository scheduleRepository;

    public ScheduleServiceImpl(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    @Override
    public void register(Schedule schedule) {
        scheduleRepository.save(schedule);
    }

    @Override
    public List<Schedule> findAllSchedule() {
        return scheduleRepository.findAll();
    }

    @Override
    public List<Schedule> findScheduleByMovie(Movie movie) {
        return scheduleRepository.findByMovie(movie);
    }

    @Override
    public List<Schedule> findScheduleByTheater(Theater theater) {
        return scheduleRepository.findByTheater(theater);
    }

    @Override
    public List<Schedule> findScheduleByMovieAndTheater(Movie movie, Theater theater) {
        return scheduleRepository.findByMovieAndTheater(movie, theater);
    }
}
