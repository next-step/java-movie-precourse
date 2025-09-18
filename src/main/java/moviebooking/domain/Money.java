package moviebooking.domain;

import moviebooking.exception.InvalidMoneyAmountException;

import java.util.Objects;

public class Money {
    private final long amount;

    private Money(long amount) {
        checkIfNegativeAmount(amount);
        this.amount = amount;
    }

    private void checkIfNegativeAmount(long amount) {
        if (isLessThanZero(amount)) {
            throw new InvalidMoneyAmountException("구입금액은 양수여야 합니다.");
        }
    }

    public boolean isLessThanZero(long amount) {
        return amount < 0;
    }

    public boolean isMoreThanZero() {
        return amount > 0;
    }

    public static Money of(long amount) {
        return new Money(amount);
    }

    public Money minus(Money money) {
        return Money.of(this.amount - money.amount);
    }

    public long getAmount() {
        return amount;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Money money = (Money) o;
        return amount == money.amount;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(amount);
    }

    public boolean isBiggerThan(Money points) {
        return amount > points.amount;
    }
}
