package movie.service;

import movie.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

class PricingServiceTest {

    private PricingService pricingService;
    private Movie movie;

    @BeforeEach
    void setUp() {
        pricingService = new PricingService();
        movie = new Movie(
                "Test Movie",
                Duration.ofMinutes(120),
                LocalDate.now(),
                LocalDate.now().plusMonths(1)
        );
    }

    @Test
    @DisplayName("무비데이(10일)에는 10% 할인이 적용된다")
    void applyMovieDayDiscount() {
        Screening screening = new Screening(movie, LocalDateTime.of(2025, 10, 10, 15, 0));
        Booking booking = createBookingWithSeats(screening, List.of(new Seat('A', 1, SeatGrade.S))); // 18000원
        double finalPrice = pricingService.calculateFinalPrice(booking);

        // 18000 * 0.9 = 16200
        assertThat(finalPrice).isCloseTo(16200, within(0.01));
    }

    @Test
    @DisplayName("무비데이가 아니면 할인이 적용되지 않는다")
    void doNotApplyMovieDayDiscount() {
        Screening screening = new Screening(movie, LocalDateTime.of(2025, 10, 11, 15, 0));
        Booking booking = createBookingWithSeats(screening, List.of(new Seat('A', 1, SeatGrade.S))); // 18000원
        double finalPrice = pricingService.calculateFinalPrice(booking);

        assertThat(finalPrice).isCloseTo(18000, within(0.01));
    }

    @Test
    @DisplayName("오전 11시 이전 상영은 2000원 할인된다")
    void applyEarlyBirdDiscount() {
        Screening screening = new Screening(movie, LocalDateTime.of(2025, 10, 11, 10, 59));
        Booking booking = createBookingWithSeats(screening, List.of(new Seat('A', 1, SeatGrade.S))); // 18000원
        double finalPrice = pricingService.calculateFinalPrice(booking);

        // 18000 - 2000 = 16000
        assertThat(finalPrice).isCloseTo(16000, within(0.01));
    }

    @Test
    @DisplayName("오후 8시 이후 상영은 2000원 할인된다")
    void applyLateNightDiscount() {
        Screening screening = new Screening(movie, LocalDateTime.of(2025, 10, 11, 20, 0));
        Booking booking = createBookingWithSeats(screening, List.of(new Seat('A', 1, SeatGrade.S))); // 18000원
        double finalPrice = pricingService.calculateFinalPrice(booking);

        // 18000 - 2000 = 16000
        assertThat(finalPrice).isCloseTo(16000, within(0.01));
    }

    @Test
    @DisplayName("무비데이 할인(비율)이 시간 조건 할인(정액)보다 먼저 적용된다")
    void discountOrder_MovieDayFirst() {
        Screening screening = new Screening(movie, LocalDateTime.of(2025, 10, 10, 10, 0));
        Booking booking = createBookingWithSeats(screening, List.of(new Seat('A', 1, SeatGrade.S))); // 18000원
        double finalPrice = pricingService.calculateFinalPrice(booking);

        // (18000 * 0.9) - 2000 = 16200 - 2000 = 14200
        assertThat(finalPrice).isCloseTo(14200, within(0.01));
    }

    @Test
    @DisplayName("포인트 사용 시 금액이 차감된다")
    void applyPoints() {
        Screening screening = new Screening(movie, LocalDateTime.of(2025, 10, 11, 15, 0));
        Booking booking = createBookingWithSeats(screening, List.of(new Seat('A', 1, SeatGrade.S))); // 18000원
        booking.confirm(pricingService, 1000, null); // 포인트 1000점 사용

        assertThat(booking.getFinalPrice()).isCloseTo(17000, within(0.01));
    }

    @Test
    @DisplayName("신용카드 결제 시 5% 추가 할인이 적용된다")
    void applyCardPaymentDiscount() {
        Screening screening = new Screening(movie, LocalDateTime.of(2025, 10, 11, 15, 0));
        Booking booking = createBookingWithSeats(screening, List.of(new Seat('A', 1, SeatGrade.S))); // 18000원
        booking.confirm(pricingService, 0, PaymentMethod.CARD);

        // 18000 * 0.95 = 17100
        assertThat(booking.getFinalPrice()).isCloseTo(17100, within(0.01));
    }

    @Test
    @DisplayName("모든 할인(무비데이, 시간, 포인트, 결제수단)이 순서대로 적용된다")
    void applyAllDiscountsInOrder() {
        Screening screening = new Screening(movie, LocalDateTime.of(2025, 10, 20, 21, 0));
        Booking booking = createBookingWithSeats(screening, List.of(new Seat('A', 1, SeatGrade.S))); // 18000원
        booking.confirm(pricingService, 1500, PaymentMethod.CARD);

        // 1. 기본 금액: 18000
        // 2. 무비데이 할인: 18000 * 0.9 = 16200
        // 3. 시간 할인: 16200 - 2000 = 14200
        // 4. 포인트 차감: 14200 - 1500 = 12700
        // 5. 결제 수단 할인: 12700 * 0.95 = 12065
        assertThat(booking.getFinalPrice()).isCloseTo(12065, within(0.01));
    }

    // 테스트를 위한 Booking 객체 생성 헬퍼 메소드
    private Booking createBookingWithSeats(Screening screening, List<Seat> seats) {
        Booking booking = new Booking();
        booking.addScreening(screening, seats);
        // 기본 결제수단을 null로 설정하여 결제수단 할인을 제외한 가격 계산을 위함
        booking.confirm(pricingService, 0, null);
        return booking;
    }
}
