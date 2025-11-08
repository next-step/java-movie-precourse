package domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.offset;

class ReservationTest {
    @Test
    @DisplayName("모든 할인이 적용된 최종 결제 금액을 정확하게 계산한다")
    void calculateFinalPrice_withAllDiscounts() {
        // given
        Movie movie = new Movie("up", 98);
        LocalDateTime screeningTime = LocalDateTime.of(2024, 1, 10, 10, 0);
        Screening screening = new Screening(movie, screeningTime);
        List<Seat> seats = List.of(new Seat('A', 1, 'S'), new Seat('A', 2, 'A'));
        Reservation reservation = new Reservation(screening, seats);

        // when
        double finalPrice = reservation.calculateFinalPrice(1000, "credit-card");

        // then
        //25365
        assertThat(finalPrice).isCloseTo(25365.0, offset(0.01));
    }
}