package domain;

import java.time.LocalDateTime;
import java.util.List;

public class Reservation {
    private final Screening screening;
    private final List<Seat> seats;
    private final int personCount;

    public Reservation(Screening screening, List<Seat> seats) {
        this.screening = screening;
        this.seats = seats;
        this.personCount = seats.size();
    }

    public double calculateFinalPrice(int points, String paymentMethod) {
        double price = calculateBasePrice();
        price = applyDiscounts(price);
        price = applyPoints(price, points);
        price = applyPaymentMethodDiscount(price, paymentMethod);
        return price;
    }

    private double calculateBasePrice() {
        double total = 0;
        for (Seat seat : seats) {
            total += seat.getPrice();
        }
        return total;
    }

    private double applyDiscounts(double price) {
        double discountedPrice = price;
        discountedPrice = applyMovieDayDiscount(discountedPrice);
        discountedPrice = applyTimeDiscount(discountedPrice);
        return discountedPrice;
    }

    private double applyMovieDayDiscount(double price) {
        LocalDateTime screeningTime = screening.getStartTime();
        int day = screeningTime.getDayOfMonth();
        if (day == 10 || day == 20 || day == 30) {
            return price * 0.9;
        }
        return price;
    }

    private double applyTimeDiscount(double price) {
        LocalDateTime screeningTime = screening.getStartTime();
        int hour = screeningTime.getHour();
        if (hour < 11 || hour >= 20) {
            return price - 2000.0;
        }
        return price;
    }

    private double applyPoints(double price, int points) {
        if (price < points) {
            return 0;
        }
        return price - points;
    }

    private double applyPaymentMethodDiscount(double price, String paymentMethod) {
        if ("credit-card".equals(paymentMethod)) {
            return price * 0.95;
        }
        if ("cash".equals(paymentMethod)) {
            return price * 0.98;
        }
        return price;
    }
}