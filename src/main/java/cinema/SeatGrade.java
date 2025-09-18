package cinema;

public enum SeatGrade {
    S(18_000),
    A(15_000),
    B(12_000);

    private final int price;

    SeatGrade(int price) {
        this.price = price;
    }

    public Money price() {
        return new Money(price);
    }

}
