package cinema;

public enum PaymentMethod {

    CREDIT_CARD(0.05),
    CASH(0.02);

    private final double rate;

    PaymentMethod(double rate) {
        this.rate = rate;
    }

    public double rate() {
        return this.rate;
    }

}
