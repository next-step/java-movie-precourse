package movie.service;

import movie.domain.Booking;
import movie.domain.PaymentMethod;
import movie.domain.Screening;
import movie.domain.Seat;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 가격 계산 및 할인 적용 로직을 담당하는 서비스 클래스입니다.
 */
public class PricingService {

    private static final List<Integer> MOVIE_DAYS = List.of(10, 20, 30);
    private static final double MOVIE_DAY_DISCOUNT_RATE = 0.10;
    private static final double TIME_DISCOUNT_AMOUNT = 2000;
    private static final int EARLY_BIRD_HOUR = 11;
    private static final int LATE_NIGHT_HOUR = 20;

    /**
     * 예매에 대한 최종 결제 금액을 계산합니다.
     * 할인 규칙의 적용 순서를 보장합니다.
     */
    public double calculateFinalPrice(Booking booking) {
        double totalPrice = 0;

        for (Map.Entry<Screening, List<Seat>> entry : booking.getSelectedSeatsByScreening().entrySet()) {
            Screening screening = entry.getKey();
            List<Seat> seats = entry.getValue();

            double priceForScreening = calculateBasePriceForSeats(seats);
            priceForScreening = applyMovieDayDiscount(priceForScreening, screening.getStartTime());
            priceForScreening = applyTimeDiscount(priceForScreening, screening.getStartTime());
            totalPrice += priceForScreening;
        }

        totalPrice = applyPoints(totalPrice, booking.getPointsUsed());
        totalPrice = applyPaymentMethodDiscount(totalPrice, booking.getPaymentMethod());

        return Math.max(0, totalPrice);
    }

    private double calculateBasePriceForSeats(List<Seat> seats) {
        return seats.stream().mapToDouble(Seat::getPrice).sum();
    }

    private double applyMovieDayDiscount(double price, LocalDateTime screeningTime) {
        if (isMovieDay(screeningTime)) {
            return price * (1 - MOVIE_DAY_DISCOUNT_RATE);
        }
        return price;
    }

    private boolean isMovieDay(LocalDateTime screeningTime) {
        return MOVIE_DAYS.contains(screeningTime.getDayOfMonth());
    }

    private double applyTimeDiscount(double price, LocalDateTime screeningTime) {
        if (isTimeDiscountApplicable(screeningTime)) {
            return price - TIME_DISCOUNT_AMOUNT;
        }
        return price;
    }

    private boolean isTimeDiscountApplicable(LocalDateTime screeningTime) {
        int hour = screeningTime.getHour();
        return hour < EARLY_BIRD_HOUR || hour >= LATE_NIGHT_HOUR;
    }

    private double applyPoints(double price, int pointsToUse) {
        return price - pointsToUse;
    }

    private double applyPaymentMethodDiscount(double price, PaymentMethod paymentMethod) {
        if (price > 0 && paymentMethod != null) {
            return price * (1 - paymentMethod.getDiscountRate());
        }
        return price;
    }
}
