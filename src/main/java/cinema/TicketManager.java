package cinema;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TicketManager {

    private final Cinema cinema;
    private final SeatPricingPolicy pricing; // 추가

    public TicketManager(Cinema cinema) {
        this(cinema, new RowRangeSeatPricingPolicy()); // 기본 정책
    }

    public TicketManager(Cinema cinema, SeatPricingPolicy pricing) {
        this.cinema = cinema;
        this.pricing = pricing;
    }

    public Reservation reserveScreenings(List<Ticket> tickets, int point, PaymentMethod method) {
        if (tickets == null || tickets.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 티켓이 비어있습니다.");
        }

        List<Screening> screenings = new ArrayList<>();
        Money total = new Money(0);

        // 모든 티켓 검사
        for (Ticket ticket : tickets) {
            Screening screening = cinema.findScreeningByTitleAndStartTime(
                    ticket.getTitle(), ticket.getStartTime()
            );

            if (!screening.reserve(ticket.getSeat())) {
                throw new IllegalArgumentException("[ERROR] 이미 예약된 좌석입니다: " + ticket.getSeat());
            }

            for (Screening s : screenings) {
                if (isOverlapped(s, screening)) {
                    throw new IllegalArgumentException("[ERROR] 시간이 겹치는 상영은 동시에 예매할 수 없습니다.");
                }
            }
            screenings.add(screening);

            // 좌석 등급 가격에 따라 기본 좌석 비용 변견
            Money unit = pricing.priceFor(ticket.getSeat());

            // 프로모션 적용
            Money afterMovieDay = applyDiscount(unit, screening, new MovieDayPolicy());
            Money afterTime = applyDiscount(afterMovieDay, screening, new TimePolicy());

            total = total.plus(afterTime);
        }

        Money afterPoint = total.apply(point);
        Money finalPay = afterPoint.apply(method);

        return new Reservation(tickets, screenings, finalPay);
    }

    private Money applyDiscount(Money money, Screening screening, DiscountPolicy policy) {
        return policy.apply(money, screening);
    }

    private boolean isOverlapped(Screening a, Screening b) {
        LocalDateTime aStart = a.getStartTime();
        LocalDateTime aEnd = aStart.plus(a.getMovie().getRunningTime());
        LocalDateTime bStart = b.getStartTime();
        LocalDateTime bEnd = bStart.plus(b.getMovie().getRunningTime());
        return aStart.isBefore(bEnd) && bStart.isBefore(aEnd);
    }

}
