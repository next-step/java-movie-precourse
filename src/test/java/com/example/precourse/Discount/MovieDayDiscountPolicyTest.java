package com.example.precourse.Discount;

import com.example.precourse.Movie.Movie;
import com.example.precourse.Schedule.Schedule;
import com.example.precourse.Theater.Theater;
import com.example.precourse.User.User;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

class MovieDayDiscountPolicyTest {

    User user;
    Movie movie;
    Theater theater;
    Schedule schedule;
    DiscountPolicy discountPolicy = new MovieDayDiscountPolicy();

    @BeforeEach
    public void beforeEach() {
        user = new User(1L, 0, "keunho");

        LocalDate startDay = LocalDate.parse("2025-08-22");
        LocalDate endDay = LocalDate.parse("2025-10-20");
        movie = new Movie(1L, "귀멸의 칼날", startDay, endDay);

        LocalTime openTime = LocalTime.parse("10:00:00");
        LocalTime closeTime = LocalTime.parse("23:00:00");
        theater = new Theater(1L, "1관", 6, 10, openTime, closeTime);
    }

    @Test
    @DisplayName("무비데이에 해당하는 날짜 상영이면 할인 적용")
    void movieDay_o() {
        //given
        LocalDateTime movieStartTime = LocalDateTime.parse("2025-08-10T11:00:00");
        LocalDateTime movieEndTime = LocalDateTime.parse("2025-08-10T13:00:00");
        schedule = new Schedule(movie, theater, movieStartTime, movieEndTime);

        //when
        int discountAmount = discountPolicy.discountAmount(12000, schedule, user, PaymentMethod.CARD);

        //then
        Assertions.assertThat(discountAmount).isEqualTo(1200);
    }

    @Test
    @DisplayName("무비데이에 해당하는 날짜가 아니면 할인 미적용")
    void movieDay_x() {
        //given
        LocalDateTime movieStartTime = LocalDateTime.parse("2025-08-11T11:00:00");
        LocalDateTime movieEndTime = LocalDateTime.parse("2025-08-11T13:00:00");
        schedule = new Schedule(movie, theater, movieStartTime, movieEndTime);

        //when
        int discountAmount = discountPolicy.discountAmount(12000, schedule, user, PaymentMethod.CARD);

        //then
        Assertions.assertThat(discountAmount).isEqualTo(0);
    }
}