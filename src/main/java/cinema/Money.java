package cinema;

public class Money {

    private final Integer amount;   // 원

    public Money(Integer amount) {
        this.amount = amount;
    }

    public Money apply(double rate) {
        return new Money((int) (this.amount * (1.0 - rate)));
    }

    public Money apply(int amount) {
        return new Money(this.amount - amount);
    }

    public Money apply(PaymentMethod method) {
        return new Money((int) (this.amount * (1.0 - method.rate())));
    }

    public Money plus(Money other) {
        return new Money(this.amount + other.amount);
    }

    public Integer getAmount() {
        return amount;
    }

}
