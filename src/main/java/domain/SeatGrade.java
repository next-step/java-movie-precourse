package domain;

public enum SeatGrade {
    B(12000),
    A(15000),
    S(18000);

    private final int price;

    SeatGrade(int price) {
        this.price = price;
    }

    public int price() {
        return price;
    }
}