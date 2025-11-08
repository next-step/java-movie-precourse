package domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static domain.TestFixtures.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("티켓(Ticket) 테스트")
class TicketTest {

    @Test
    @DisplayName("티켓을 생성할 수 있다")
    void 티켓을_생성할_수_있다() {
        // when
        Ticket ticket = Tickets.DEFAULT;

        // then
        assertThat(ticket.movie()).isEqualTo(Movies.귀멸의_칼날);
        assertThat(ticket.screeningDateTime()).isEqualTo(DateTimes.VALID_SCREENING);
        assertThat(ticket.seat()).isEqualTo(Seats.A10);
        assertThat(ticket.seatGrade()).isEqualTo(SeatGrade.S);
    }

    @Test
    @DisplayName("티켓의 가격은 좌석 등급의 가격과 같다")
    void 티켓의_가격은_좌석_등급의_가격과_같다() {
        // given
        Ticket sTicket = Tickets.S_GRADE;
        Ticket aTicket = Tickets.A_GRADE;
        Ticket bTicket = Tickets.B_GRADE;

        // when & then
        assertThat(sTicket.price()).isEqualTo(18000);
        assertThat(aTicket.price()).isEqualTo(15000);
        assertThat(bTicket.price()).isEqualTo(12000);
    }

    @Test
    @DisplayName("상영 날짜가 영화 상영 기간 내에 있어야 한다")
    void 상영_날짜가_영화_상영_기간_내에_있어야_한다() {
        // when
        Ticket ticket = Tickets.DEFAULT;

        // then
        assertThat(ticket).isNotNull();
    }

    @Test
    @DisplayName("상영 날짜가 영화 상영 시작일 이전이면 예외가 발생한다")
    void 상영_날짜가_영화_상영_시작일_이전이면_예외가_발생한다() {
        // when & then
        assertThatThrownBy(() -> new Ticket(Movies.귀멸의_칼날, DateTimes.BEFORE_START, Seats.A10, SeatGrade.S))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("상영 날짜가 영화 상영 기간에 포함되지 않습니다");
    }

    @Test
    @DisplayName("상영 날짜가 영화 상영 종료일 이후이면 예외가 발생한다")
    void 상영_날짜가_영화_상영_종료일_이후이면_예외가_발생한다() {
        // when & then
        assertThatThrownBy(() -> new Ticket(Movies.귀멸의_칼날, DateTimes.AFTER_END, Seats.A10, SeatGrade.S))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("상영 날짜가 영화 상영 기간에 포함되지 않습니다");
    }

    @Test
    @DisplayName("상영 시작일과 종료일 경계값에서 티켓을 생성할 수 있다")
    void 상영_시작일과_종료일_경계값에서_티켓을_생성할_수_있다() {
        // when
        Ticket startTicket = new Ticket(Movies.귀멸의_칼날, DateTimes.ON_START_DATE, Seats.A10, SeatGrade.S);
        Ticket endTicket = new Ticket(Movies.귀멸의_칼날, DateTimes.ON_END_DATE, Seats.A10, SeatGrade.S);

        // then
        assertThat(startTicket).isNotNull();
        assertThat(endTicket).isNotNull();
    }
}