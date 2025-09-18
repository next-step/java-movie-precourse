package movie.domain;

/**
 * 결제 수단을 정의하는 Enum 입니다.
 */
public enum PaymentMethod {
    CARD(0.05),
    CASH(0.02);

    private final double discountRate;

    PaymentMethod(double discountRate) {
        this.discountRate = discountRate;
    }

    public double getDiscountRate() {
        return discountRate;
    }
}
