package com.example.precourse.Discount;

import com.example.precourse.Movie.Movie;
import com.example.precourse.Schedule.Schedule;
import com.example.precourse.Theater.Theater;
import com.example.precourse.User.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import static org.assertj.core.api.Assertions.*;

class TimeDiscountPolicyTest {

    User user;
    Theater theater;
    DiscountPolicy discountPolicy = new TimeDiscountPolicy();

    @BeforeEach
    void beforeEach() {
        user = new User(1L, 0, "keunho");

        LocalTime openTime = LocalTime.parse("10:00:00");
        LocalTime closeTime = LocalTime.parse("23:00:00");
        theater = new Theater(1L, "1관", 6, 10, openTime, closeTime);
    }

    @Test
    @DisplayName("영화 상영이 할인 시간 조건에 해당할 때")
    void timeDiscount_o() {
        //given
        LocalDate startDay = LocalDate.parse("2025-08-22");
        LocalDate endDay = LocalDate.parse("2025-10-20");
        Movie movie = new Movie(1L, "귀멸의 칼날", startDay, endDay);

        LocalDateTime movieStartTime = LocalDateTime.parse("2025-08-22T10:00:00");
        LocalDateTime movieEndTime = LocalDateTime.parse("2025-08-22T12:00:00");
        Schedule schedule = new Schedule(movie, theater, movieStartTime, movieEndTime);

        //when
        int discountAmount = discountPolicy.discountAmount(12000, schedule, user, PaymentMethod.CARD);

        //then
        assertThat(discountAmount).isEqualTo(2000);
    }

    @Test
    @DisplayName("영화 상영이 할인 시간 조건에 해당하지 않을 때")
    void timeDiscount_x() {
        //given
        LocalDate startDay = LocalDate.parse("2025-08-22");
        LocalDate endDay = LocalDate.parse("2025-10-20");
        Movie movie = new Movie(1L, "귀멸의 칼날", startDay, endDay);

        LocalDateTime movieStartTime = LocalDateTime.parse("2025-08-22T13:00:00");
        LocalDateTime movieEndTime = LocalDateTime.parse("2025-08-22T16:00:00");
        Schedule schedule = new Schedule(movie, theater, movieStartTime, movieEndTime);

        //when
        int discountAmount = discountPolicy.discountAmount(12000, schedule, user, PaymentMethod.CARD);

        //then
        assertThat(discountAmount).isEqualTo(0);
    }
}