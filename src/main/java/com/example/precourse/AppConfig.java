package com.example.precourse;

import com.example.precourse.Discount.MovieDayDiscountPolicy;
import com.example.precourse.Discount.PaymentMethodDiscountPolicy;
import com.example.precourse.Discount.TimeDiscountPolicy;
import com.example.precourse.Movie.MemoryMovieRepository;
import com.example.precourse.Movie.MovieRepository;
import com.example.precourse.Movie.MovieService;
import com.example.precourse.Movie.MovieServiceImpl;
import com.example.precourse.Reservation.PricingService;
import com.example.precourse.Reservation.PricingServiceImpl;
import com.example.precourse.Reservation.ReservationService;
import com.example.precourse.Reservation.ReservationServiceImpl;
import com.example.precourse.Schedule.MemoryScheduleRepository;
import com.example.precourse.Schedule.ScheduleRepository;
import com.example.precourse.Schedule.ScheduleService;
import com.example.precourse.Schedule.ScheduleServiceImpl;
import com.example.precourse.Theater.MemoryTheaterRepository;
import com.example.precourse.Theater.TheaterRepository;
import com.example.precourse.Theater.TheaterService;
import com.example.precourse.Theater.TheaterServiceImpl;
import com.example.precourse.User.MemoryUserRepository;
import com.example.precourse.User.UserRepository;
import com.example.precourse.User.UserService;
import com.example.precourse.User.UserServiceImpl;

import java.util.List;

public class AppConfig {

    public UserService userService() {
        return new UserServiceImpl(userRepository());
    }

    public UserRepository userRepository() {
        return new MemoryUserRepository();
    }

    public MovieService movieService() {
        return new MovieServiceImpl(movieRepository());
    }

    public MovieRepository movieRepository() {
        return new MemoryMovieRepository();
    }

    public TheaterService theaterService() {
        return new TheaterServiceImpl(theaterRepository());
    }

    public TheaterRepository theaterRepository() {
        return new MemoryTheaterRepository();
    }

    public ScheduleService scheduleService() { return new ScheduleServiceImpl(scheduleRepository()); }

    public ScheduleRepository scheduleRepository() { return new MemoryScheduleRepository(); }

    public ReservationService reservationService() { return new ReservationServiceImpl(pricingService()); }

    public PricingService pricingService() {
        return new PricingServiceImpl(List.of(
                new MovieDayDiscountPolicy(),
                new TimeDiscountPolicy(),
                new PaymentMethodDiscountPolicy()
        ));
    }
}
