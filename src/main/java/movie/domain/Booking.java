package movie.domain;

import movie.service.PricingService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 예매 정보를 관리하는 클래스입니다.
 */
public class Booking {
    private final Map<Screening, List<Seat>> selectedSeatsByScreening;
    private double finalPrice;
    private PaymentMethod paymentMethod;
    private int pointsUsed;

    public Booking() {
        this.selectedSeatsByScreening = new HashMap<>();
        this.finalPrice = 0;
        this.pointsUsed = 0;
    }

    /**
     * 예매에 상영 정보와 좌석을 추가합니다.
     * 추가하려는 상영이 기존에 추가된 상영과 시간이 겹치면 예외를 발생시킵니다.
     */
    public void addScreening(Screening newScreening, List<Seat> seats) {
        validateNoOverlap(newScreening);
        selectedSeatsByScreening.put(newScreening, seats);
    }

    private void validateNoOverlap(Screening newScreening) {
        for (Screening existingScreening : selectedSeatsByScreening.keySet()) {
            if (existingScreening.isOverlapping(newScreening)) {
                throw new IllegalArgumentException("선택한 상영 시간이 기존 상영과 겹칩니다.");
            }
        }
    }

    /**
     * 예매를 확정하고 최종 결제 금액을 계산합니다.
     * 이 과정에서 실제 좌석이 예약 처리됩니다.
     */
    public void confirm(PricingService pricingService, int pointsToUse, PaymentMethod paymentMethod) {
        this.pointsUsed = pointsToUse;
        this.paymentMethod = paymentMethod;

        this.finalPrice = pricingService.calculateFinalPrice(this);

        reserveAllSeats();
    }

    private void reserveAllSeats() {
        for (Map.Entry<Screening, List<Seat>> entry : selectedSeatsByScreening.entrySet()) {
            Screening screening = entry.getKey();
            List<Seat> seats = entry.getValue();
            for (Seat seat : seats) {
                screening.reserveSeat(seat.getId());
            }
        }
    }

    public Map<Screening, List<Seat>> getSelectedSeatsByScreening() {
        return selectedSeatsByScreening;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public int getPointsUsed() {
        return pointsUsed;
    }
}




