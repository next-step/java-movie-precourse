package movie.domain;

/**
 * 좌석 등급과 가격을 정의하는 Enum 입니다.
 */
public enum SeatGrade {
    S(18000),
    A(15000),
    B(12000);

    private final double price;

    SeatGrade(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}
