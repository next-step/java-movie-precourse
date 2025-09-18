package moviebooking.domain;

import moviebooking.exception.InvalidMoneyAmountException;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MoneyTest {

    @DisplayName("유효한 금액으로 Money 인스턴스 생성한다.")
    @Test
    void createValidMoney() {
        Money money = Money.of(10_000);
        Assertions.assertThat(money.getAmount()).isEqualTo(10_000);
    }

    @DisplayName("유효하지 않은 금액(음수) 생성 시 예외가 발생한다.")
    @Test
    void throwExceptionWhenNegativeAmount() {
        Assertions.assertThatThrownBy(() -> Money.of(-1_000))
                .isInstanceOf(InvalidMoneyAmountException.class)
                .hasMessage("구입금액은 양수여야 합니다.");
    }

}