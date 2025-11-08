package domain;

import java.time.LocalDateTime;
import java.time.LocalTime;

public class DiscountPolicy {

    private static final int TIME_DISCOUNT_AMOUNT = 2000;
    
    public static int applyMovieDayDiscount(int price, LocalDateTime screeningDateTime) {
        if (isMovieDay(screeningDateTime)) {
            return (int) (price * 0.9);
        }
        return price;
    }
    
    public static int applyTimeDiscount(int price, LocalDateTime screeningDateTime) {
        if (isEarlyOrLateShow(screeningDateTime)) {
            return price - TIME_DISCOUNT_AMOUNT;
        }
        return price;
    }
    
    public static int applyPaymentMethodDiscount(int price, PaymentMethod method) {
        return (int) (price * (1 - method.discountRate()));
    }
    
    private static boolean isMovieDay(LocalDateTime dateTime) {
        int dayOfMonth = dateTime.getDayOfMonth();
        return dayOfMonth == 10 || dayOfMonth == 20 || dayOfMonth == 30;
    }
    
    private static boolean isEarlyOrLateShow(LocalDateTime dateTime) {
        LocalTime time = dateTime.toLocalTime();
        return time.isBefore(LocalTime.of(11, 0)) || 
               !time.isBefore(LocalTime.of(20, 0));
    }
}