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

class PaymentMethodDiscountPolicyTest {

    User user;
    Movie movie;
    Theater theater;
    Schedule schedule;
    DiscountPolicy discountPolicy = new PaymentMethodDiscountPolicy();

    @BeforeEach
    public void beforeEach() {
        user = new User(1L, 0, "keunho");

        LocalDate startDay = LocalDate.parse("2025-08-22");
        LocalDate endDay = LocalDate.parse("2025-10-20");
        movie = new Movie(1L, "귀멸의 칼날", startDay, endDay);

        LocalTime openTime = LocalTime.parse("10:00:00");
        LocalTime closeTime = LocalTime.parse("23:00:00");
        theater = new Theater(1L, "1관", 6, 10, openTime, closeTime);

        LocalDateTime movieStartTime = LocalDateTime.parse("2025-08-10T11:00:00");
        LocalDateTime movieEndTime = LocalDateTime.parse("2025-08-10T13:00:00");
        schedule = new Schedule(movie, theater, movieStartTime, movieEndTime);
    }

    @Test
    @DisplayName("카드 결제 시 할인 금액")
    void discount_card() {
        //given

        //when
        int discountAmount = discountPolicy.discountAmount(12000, schedule, user, PaymentMethod.CARD);

        //then
        assertThat(discountAmount).isEqualTo(600);
    }

    @Test
    @DisplayName("현금 결제 시 할인 금액")
    void discount_cash() {
        //given

        //when
        int discountAmount = discountPolicy.discountAmount(12000, schedule, user, PaymentMethod.CASH);

        //then
        assertThat(discountAmount).isEqualTo(240);
    }
}