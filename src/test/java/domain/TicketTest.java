package domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("티켓(Ticket) 테스트")
class TicketTest {

    @Test
    @DisplayName("티켓을 생성할 수 있다")
    void 티켓을_생성할_수_있다() {
        // given
        ScreeningPeriod period = new ScreeningPeriod(
                LocalDate.of(2025, 8, 22),
                LocalDate.of(2025, 9, 30)
        );
        Movie movie = new Movie("극장판 귀멸의 칼날: 무한성편", 155, period);
        LocalDateTime screeningDateTime = LocalDateTime.of(2025, 9, 1, 14, 0);
        Seat seat = new Seat('A', 10);
        SeatGrade seatGrade = SeatGrade.S;

        // when
        Ticket ticket = new Ticket(movie, screeningDateTime, seat, seatGrade);

        // then
        assertThat(ticket.movie()).isEqualTo(movie);
        assertThat(ticket.screeningDateTime()).isEqualTo(screeningDateTime);
        assertThat(ticket.seat()).isEqualTo(seat);
        assertThat(ticket.seatGrade()).isEqualTo(seatGrade);
    }

    @Test
    @DisplayName("티켓의 가격은 좌석 등급의 가격과 같다")
    void 티켓의_가격은_좌석_등급의_가격과_같다() {
        // given
        ScreeningPeriod period = new ScreeningPeriod(
                LocalDate.of(2025, 8, 22),
                LocalDate.of(2025, 9, 30)
        );
        Movie movie = new Movie("극장판 귀멸의 칼날: 무한성편", 155, period);
        LocalDateTime screeningDateTime = LocalDateTime.of(2025, 9, 1, 14, 0);
        Seat seat = new Seat('A', 10);

        Ticket sTicket = new Ticket(movie, screeningDateTime, seat, SeatGrade.S);
        Ticket aTicket = new Ticket(movie, screeningDateTime, new Seat('B', 10), SeatGrade.A);
        Ticket bTicket = new Ticket(movie, screeningDateTime, new Seat('C', 10), SeatGrade.B);

        // when & then
        assertThat(sTicket.price()).isEqualTo(18000);
        assertThat(aTicket.price()).isEqualTo(15000);
        assertThat(bTicket.price()).isEqualTo(12000);
    }

    @Test
    @DisplayName("상영 날짜가 영화 상영 기간 내에 있어야 한다")
    void 상영_날짜가_영화_상영_기간_내에_있어야_한다() {
        // given
        ScreeningPeriod period = new ScreeningPeriod(
                LocalDate.of(2025, 8, 22),
                LocalDate.of(2025, 9, 30)
        );
        Movie movie = new Movie("극장판 귀멸의 칼날: 무한성편", 155, period);
        LocalDateTime validDateTime = LocalDateTime.of(2025, 9, 1, 14, 0);
        Seat seat = new Seat('A', 10);
        SeatGrade seatGrade = SeatGrade.S;

        // when
        Ticket ticket = new Ticket(movie, validDateTime, seat, seatGrade);

        // then
        assertThat(ticket).isNotNull();
    }

    @Test
    @DisplayName("상영 날짜가 영화 상영 시작일 이전이면 예외가 발생한다")
    void 상영_날짜가_영화_상영_시작일_이전이면_예외가_발생한다() {
        // given
        ScreeningPeriod period = new ScreeningPeriod(
                LocalDate.of(2025, 8, 22),
                LocalDate.of(2025, 9, 30)
        );
        Movie movie = new Movie("극장판 귀멸의 칼날: 무한성편", 155, period);
        LocalDateTime beforeStartDate = LocalDateTime.of(2025, 8, 21, 14, 0);
        Seat seat = new Seat('A', 10);
        SeatGrade seatGrade = SeatGrade.S;

        // when & then
        assertThatThrownBy(() -> new Ticket(movie, beforeStartDate, seat, seatGrade))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("상영 날짜가 영화 상영 기간에 포함되지 않습니다");
    }

    @Test
    @DisplayName("상영 날짜가 영화 상영 종료일 이후이면 예외가 발생한다")
    void 상영_날짜가_영화_상영_종료일_이후이면_예외가_발생한다() {
        // given
        ScreeningPeriod period = new ScreeningPeriod(
                LocalDate.of(2025, 8, 22),
                LocalDate.of(2025, 9, 30)
        );
        Movie movie = new Movie("극장판 귀멸의 칼날: 무한성편", 155, period);
        LocalDateTime afterEndDate = LocalDateTime.of(2025, 10, 1, 14, 0);
        Seat seat = new Seat('A', 10);
        SeatGrade seatGrade = SeatGrade.S;

        // when & then
        assertThatThrownBy(() -> new Ticket(movie, afterEndDate, seat, seatGrade))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("상영 날짜가 영화 상영 기간에 포함되지 않습니다");
    }

    @Test
    @DisplayName("상영 시작일과 종료일 경계값에서 티켓을 생성할 수 있다")
    void 상영_시작일과_종료일_경계값에서_티켓을_생성할_수_있다() {
        // given
        ScreeningPeriod period = new ScreeningPeriod(
                LocalDate.of(2025, 8, 22),
                LocalDate.of(2025, 9, 30)
        );
        Movie movie = new Movie("극장판 귀멸의 칼날: 무한성편", 155, period);
        LocalDateTime startDate = LocalDateTime.of(2025, 8, 22, 14, 0);
        LocalDateTime endDate = LocalDateTime.of(2025, 9, 30, 14, 0);
        Seat seat = new Seat('A', 10);
        SeatGrade seatGrade = SeatGrade.S;

        // when
        Ticket startTicket = new Ticket(movie, startDate, seat, seatGrade);
        Ticket endTicket = new Ticket(movie, endDate, seat, seatGrade);

        // then
        assertThat(startTicket).isNotNull();
        assertThat(endTicket).isNotNull();
    }
}