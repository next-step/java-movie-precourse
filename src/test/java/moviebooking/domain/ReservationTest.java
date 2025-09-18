package moviebooking.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ReservationTest {

    @DisplayName("예매를 생성할 수 있다.")
    @Test
    void createReservation() {
        Customer customer = Customer.create("최지호", Money.of(10000));

        Reservation reservation = Reservation.create(customer);

        assertThat(reservation).isNotNull();
    }

    @DisplayName("예매 항목을 추가할 수 있다.")
    @Test
    void addReservationItem() {
        Customer customer = Customer.create("최지호", Money.of(10000));
        Reservation reservation = Reservation.create(customer);

        Movie movie = Movie.of("아바타", 120);
        Theater theater = Theater.of("1관", List.of(), List.of());
        Cinema cinema = Cinema.of("CGV", Theaters.of(List.of(theater)), LocalTime.of(9, 0), LocalTime.of(23, 0));
        Screening screening = Screening.of(movie, LocalDateTime.of(2024, 12, 25, 14, 0), cinema, theater);
        Seat seat = Seat.of(SeatPosition.of("A", 1), SeatGrade.A);

        reservation.addReservationItem(screening, seat);

        assertThat(reservation.hasTimeConflicts(screening)).isTrue();
    }

    @DisplayName("상영 시간이 겹치면 충돌이 발생한다.")
    @Test
    void hasTimeConflictsWhenOverlapping() {
        Customer customer = Customer.create("김철수", Money.of(10000));
        Reservation reservation = Reservation.create(customer);

        Movie movie = Movie.of("아바타", 120); // 2시간
        Theater theater = Theater.of("1관", List.of(), List.of());
        Cinema cinema = Cinema.of("CGV", Theaters.of(List.of(theater)), LocalTime.of(9, 0), LocalTime.of(23, 0));

        // 기존 예매: 14:00 ~ 16:00
        Screening existingScreening = Screening.of(movie, LocalDateTime.of(2024, 12, 25, 14, 0), cinema, theater);
        Seat seat = Seat.of(SeatPosition.of("A", 1), SeatGrade.A);
        reservation.addReservationItem(existingScreening, seat);

        // 새 예매: 15:00 ~ 17:00 (겹침!)
        Screening newScreening = Screening.of(movie, LocalDateTime.of(2024, 12, 25, 15, 0), cinema, theater);

        assertThat(reservation.hasTimeConflicts(newScreening)).isTrue();
    }

    @DisplayName("여러 영화를 한 번에 예매할 수 있다.")
    @Test
    void reserveMultipleMovies() {
        Customer customer = Customer.create("김철수", Money.of(10000));
        Reservation reservation = Reservation.create(customer);

        Movie movie1 = Movie.of("아바타", 120);
        Movie movie2 = Movie.of("타이타닉", 150);
        Theater theater = Theater.of("1관", List.of(), List.of());
        Cinema cinema = Cinema.of("CGV", Theaters.of(List.of(theater)), LocalTime.of(9, 0), LocalTime.of(23, 0));

        // 첫 번째 영화: 10:00 ~ 12:00
        Screening screening1 = Screening.of(movie1, LocalDateTime.of(2024, 12, 25, 10, 0), cinema, theater);
        Seat seat1 = Seat.of(SeatPosition.of("A", 1), SeatGrade.A);
        reservation.addReservationItem(screening1, seat1);

        // 두 번째 영화: 13:00 ~ 15:30 (시간이 겹치지 않음)
        Screening screening2 = Screening.of(movie2, LocalDateTime.of(2024, 12, 25, 13, 0), cinema, theater);
        Seat seat2 = Seat.of(SeatPosition.of("A", 2), SeatGrade.B);
        reservation.addReservationItem(screening2, seat2);

        // 세 번째 영화: 16:00 ~ 18:00 (시간이 겹치지 않음)
        Screening screening3 = Screening.of(movie1, LocalDateTime.of(2024, 12, 25, 16, 0), cinema, theater);
        Seat seat3 = Seat.of(SeatPosition.of("A", 3), SeatGrade.S);
        reservation.addReservationItem(screening3, seat3);

        // 모든 영화가 성공적으로 예매되었는지 확인
        assertThat(reservation.hasTimeConflicts(screening1)).isTrue();
        assertThat(reservation.hasTimeConflicts(screening2)).isTrue();
        assertThat(reservation.hasTimeConflicts(screening3)).isTrue();
    }

}