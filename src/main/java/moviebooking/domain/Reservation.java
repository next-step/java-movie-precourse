package moviebooking.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Reservation {
    private String reservationId;
    private Customer customer;
    private List<ReservationItem> reservationItems;

    private Money baseAmount;
    private Money discountAmount;
    private Money usedPoints;
    private Money finalAmount;

    private PaymentMethod paymentMethod;
    private ReservationStatus status;

    private Reservation(Customer customer, List<ReservationItem> reservationItems, Money baseAmount, Money discountAmount, Money usedPoints, Money finalAmount, PaymentMethod paymentMethod) {
        this.customer = customer;
        this.reservationItems = new ArrayList<>(reservationItems);
        this.baseAmount = baseAmount;
        this.discountAmount = discountAmount;
        this.usedPoints = usedPoints;
        this.finalAmount = finalAmount;
        this.paymentMethod = paymentMethod;
        this.status = ReservationStatus.PENDING;
    }

    public static Reservation create(Customer customer) {
        return new Reservation(customer, List.of(), null, null, null, null, null);
    }

    /**
     * 상영시간 겹침 여부 확인
     */
    public boolean hasTimeConflicts(Screening screening) {
        return reservationItems.stream()
                .anyMatch(reservationItem -> isTimeOverlapping(reservationItem.getScreening(), screening));
    }

    private boolean isTimeOverlapping(Screening existing, Screening newScreening) {
        LocalDateTime existingStart = existing.getStartTime();
        LocalDateTime existingEnd = existingStart.plusMinutes(existing.getMovie().getDurationMinutes());

        LocalDateTime newStart = newScreening.getStartTime();
        LocalDateTime newEnd = newStart.plusMinutes(newScreening.getMovie().getDurationMinutes());

        return existingStart.isBefore(newEnd) && newStart.isBefore(existingEnd);
    }

    public void addReservationItem(Screening screening, Seat seat) {
        reservationItems.add(ReservationItem.of(screening, seat));
    }


}
