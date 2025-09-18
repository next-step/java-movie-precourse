package com.example.precourse.Reservation;

import com.example.precourse.AppConfig;
import com.example.precourse.Discount.PaymentMethod;
import com.example.precourse.Movie.Movie;
import com.example.precourse.Schedule.Schedule;
import com.example.precourse.Seat.Seat;
import com.example.precourse.Theater.Theater;
import com.example.precourse.User.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class ReservationServiceImplTest {

    ReservationService reservationService;
    User user;
    Schedule schedule;

    @BeforeEach
    public void beforeEach() {
        AppConfig appConfig = new AppConfig();
        reservationService = appConfig.reservationService();

        user = new User(1L, 500, "keunho");

        LocalDate startDay = LocalDate.parse("2025-08-22");
        LocalDate endDay = LocalDate.parse("2025-10-20");
        Movie movie = new Movie(1L, "귀멸의 칼날", startDay, endDay);

        LocalTime openTime = LocalTime.parse("10:00:00");
        LocalTime closeTime = LocalTime.parse("23:00:00");
        Theater theater = new Theater(1L, "1관", 6, 10, openTime, closeTime);

        LocalDateTime movieStartTime = LocalDateTime.parse("2025-08-22T11:00:00");
        LocalDateTime movieEndTime = LocalDateTime.parse("2025-08-22T13:00:00");
        schedule = new Schedule(movie, theater, movieStartTime, movieEndTime);
    }

    @Test
    @DisplayName("좌석 예약 성공 테스트")
    void reserve() {
        //given
        Seat seat = schedule.getSeats()[0][0];

        //when
        reservationService.reserve(user, schedule, 'A', 1, PaymentMethod.CASH, 0);

        //then
        List<Reservation> reservationList = user.getReservationList();
        assertThat(reservationList.size()).isEqualTo(1);
        assertThat(reservationList.get(0).getSeat()).isEqualTo(seat);
        assertThat(seat.isReserved()).isEqualTo(true);
    }

    @Test
    @DisplayName("이미 예매한 영화와 겹치는 시간의 영화를 예매할 때 예외 발생")
    void overlapTime() {
        //given
        LocalDate startDay = LocalDate.parse("2025-08-22");
        LocalDate endDay = LocalDate.parse("2025-10-20");
        Movie movie2 = new Movie(2L, "어쩔 수 없다", startDay, endDay);

        LocalTime openTime = LocalTime.parse("10:00:00");
        LocalTime closeTime = LocalTime.parse("23:00:00");
        Theater theater2 = new Theater(2L, "2관", 6, 10, openTime, closeTime);

        LocalDateTime movieStartTime = LocalDateTime.parse("2025-08-22T12:30:00");
        LocalDateTime movieEndTime = LocalDateTime.parse("2025-08-22T14:30:00");
        Schedule schedule2 = new Schedule(movie2, theater2, movieStartTime, movieEndTime);

        reservationService.reserve(user, schedule, 'A', 1, PaymentMethod.CASH, 0);

        //when & then
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> reservationService.reserve(user, schedule2, 'A', 1, PaymentMethod.CASH, 0))
                .withMessageContaining("이미 예매한 영화와 겹치는 시간의 영화입니다.");
    }
}