package moviebooking.domain;

import moviebooking.exception.NotEnoughPointsException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CustomerTest {

    @DisplayName("유효한 이름과 포인트로 고객을 생성한다.")
    @Test
    void createCustomer() {
        String name = "최지호";
        Money points = Money.of(10_000);

        Customer customer = Customer.create(name, points);

        assertThat(customer.getPoints()).isEqualTo(Money.of(10_000));
        assertThat(customer.getName()).isEqualTo("최지호");
    }

    @DisplayName("포인트를 차감할 수 있다.")
    @Test
    void minusPoints() {
        Customer customer = Customer.create("최지호", Money.of(10_000));

        customer.minusPoints(Money.of(5_000));

        assertThat(customer.getPoints()).isEqualTo(Money.of(5_000));
    }

    @DisplayName("소지한 포인트보다 더 큰 금액을 차감하면 예외가 발생한다.")
    @Test
    void minusPointsException() {
        Customer customer = Customer.create("최지호", Money.of(4_900));

        assertThatThrownBy(() -> customer.minusPoints(Money.of(5_000)))
            .isInstanceOf(NotEnoughPointsException.class);
    }

}