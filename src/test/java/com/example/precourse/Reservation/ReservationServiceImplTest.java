package com.example.precourse.Reservation;

import com.example.precourse.AppConfig;
import com.example.precourse.Movie.Movie;
import com.example.precourse.Schedule.Schedule;
import com.example.precourse.Seat.Seat;
import com.example.precourse.Theater.Theater;
import com.example.precourse.User.User;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

class ReservationServiceImplTest {

    ReservationService reservationService;
    User user;
    Schedule schedule;

    @BeforeEach
    public void beforeEach() {
        AppConfig appConfig = new AppConfig();
        reservationService = appConfig.reservationService();

        user = new User(1L, "keunho");

        LocalDate startDay = LocalDate.parse("2025-08-22");
        LocalDate endDay = LocalDate.parse("2025-10-20");
        Movie movie = new Movie(1L, "귀멸의 칼날", startDay, endDay);

        LocalTime openTime = LocalTime.parse("10:00:00");
        LocalTime closeTime = LocalTime.parse("23:00:00");
        Theater theater = new Theater(1L, "1관", 6, 10, openTime, closeTime);

        LocalTime movieStartTime = LocalTime.parse("11:00:00");
        LocalTime movieEndTime = LocalTime.parse("13:00:00");
        schedule = new Schedule(movie, theater, movieStartTime, movieEndTime);
    }

    @Test
    @DisplayName("좌석 예약 성공 테스트")
    void reserve() {
        //given
        Seat seat = schedule.getSeats()[0][0];

        //when
        reservationService.reserve(user, schedule, 'A', 1);

        //then
        List<Reservation> reservationList = user.getReservationList();
        Assertions.assertThat(reservationList.size()).isEqualTo(1);
        Assertions.assertThat(reservationList.get(0).getSeat()).isEqualTo(seat);
        Assertions.assertThat(seat.isReserved()).isEqualTo(true);
    }

    @Test
    @DisplayName("이미 예매된 좌석을 예약할 경우 예외 발생")
    void reservedSeat() {
        //given
        reservationService.reserve(user, schedule, 'A', 1);

        //when & then
        Assertions.assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> reservationService.reserve(user, schedule, 'A', 1))
                .withMessageContaining("이미 예약된 좌석입니다.");
    }
}