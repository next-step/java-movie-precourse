package movie;

import movie.domain.*;
import movie.service.PricingService;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Application {
    /**
     * 프로그램 실행의 시작점입니다.
     * 객체 생성 및 메소드 호출을 통해 프로그램의 기능 흐름과 결과를 콘솔에 출력합니다.
     */
    public static void main(String[] args) {
        // 1. 서비스 및 데이터 초기화
        PricingService pricingService = new PricingService();
        Movie movie = new Movie(
                "탑건: 매버릭",
                Duration.ofMinutes(130),
                LocalDate.of(2025, 10, 1),
                LocalDate.of(2025, 10, 31)
        );
        System.out.println("영화 및 서비스 초기화 완료.");

        // 2. 상영 정보 생성
        // 무비데이 + 조조 할인 적용 대상
        Screening screening1 = new Screening(
                movie,
                LocalDateTime.of(2025, 10, 10, 9, 30)
        );
        // 일반 상영
        Screening screening2 = new Screening(
                movie,
                LocalDateTime.of(2025, 10, 11, 14, 0)
        );
        System.out.println("상영 정보 생성 완료.");

        // 3. 예매 생성 및 상영 추가
        Booking booking = new Booking();

        // 3-1. 첫 번째 상영과 좌석 예매 시도
        List<Seat> seatsForScreening1 = List.of(screening1.getSeat("A1"), screening1.getSeat("C5"));
        try {
            booking.addScreening(screening1, seatsForScreening1);
            System.out.println("첫 번째 상영('탑건', 2025-10-10 09:30) 및 좌석(A1, C5) 추가 성공");
        } catch (IllegalArgumentException e) {
            System.out.println("오류: " + e.getMessage());
        }

        // 3-2. 두 번째 상영(시간 겹치지 않음)과 좌석 예매 시도
        List<Seat> seatsForScreening2 = List.of(screening2.getSeat("B3"));
        try {
            booking.addScreening(screening2, seatsForScreening2);
            System.out.println("두 번째 상영('탑건', 2025-10-11 14:00) 및 좌석(B3) 추가 성공");
        } catch (IllegalArgumentException e) {
            System.out.println("오류: " + e.getMessage());
        }

        // 4. 예매 확정 및 결제
        booking.confirm(pricingService, 1000, PaymentMethod.CARD);
        System.out.println("\n예매 확정! (포인트 1000점 사용, 신용카드 결제)");

        double finalPrice = booking.getFinalPrice();
        System.out.println(">> 최종 결제 금액: " + finalPrice + "원");

        // 좌석이 정상적으로 예약되었는지 확인
        System.out.println("\n--- 좌석 예약 상태 확인 ---");
        boolean isSeatA1Reserved = screening1.getSeat("A1").isBooked();
        System.out.println("A1 좌석 예약 상태: " + isSeatA1Reserved);

        boolean isSeatC5Reserved = screening1.getSeat("C5").isBooked();
        System.out.println("C5 좌석 예약 상태: " + isSeatC5Reserved);

        boolean isSeatB3Reserved = screening2.getSeat("B3").isBooked();
        System.out.println("B3 좌석 예약 상태: " + isSeatB3Reserved);
    }
}
