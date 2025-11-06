package domain;

public record Payment(
        Ticket ticket,
        User user,
        PaymentMethod paymentMethod
) {

    public int calculateFinalPrice() {
        int price = ticket.price();

        // 1. 무비데이 할인
        price = DiscountPolicy.applyMovieDayDiscount(price, ticket.screeningDateTime());

        // 2. 시간대 할인
        price = DiscountPolicy.applyTimeDiscount(price, ticket.screeningDateTime());

        // 3. 포인트 차감
        price = applyPoints(price, user.point());

        // 4. 결제 수단 할인
        price = DiscountPolicy.applyPaymentMethodDiscount(price, paymentMethod);

        return Math.max(0, price);
    }

    private int applyPoints(int price, Point point) {
        int pointsToUse = Math.min(point.value(), price);
        return price - pointsToUse;
    }
}
