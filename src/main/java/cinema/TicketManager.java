package cinema;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TicketManager {

    private final Cinema cinema;

    public TicketManager(Cinema cinema) {
        this.cinema = cinema;
    }

    public Reservation reserveScreenings(List<Ticket> tickets, int point, PaymentMethod method) {
        if (tickets == null || tickets.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 티켓이 비어있습니다.");
        }

        List<Screening> screenings = new ArrayList<>();
        Money total = new Money(0);

        // 1) Screening 매칭 및 좌석 선점
        for (Ticket ticket : tickets) {
            Screening screening = cinema.findScreeningByTitleAndStartTime(
                    ticket.getTitle(), ticket.getStartTime()
            );

            if (!screening.reserve(ticket.getSeat())) {
                throw new IllegalArgumentException("[ERROR] 이미 예약된 좌석입니다: " + ticket.getSeat());
            }

            // 회차 겹침 체크
            for (Screening s : screenings) {
                if (isOverlapped(s, screening)) {
                    throw new IllegalArgumentException("[ERROR] 시간이 겹치는 상영은 동시에 예매할 수 없습니다.");
                }
            }
            screenings.add(screening);

            // 2) 각 티켓별 가격 계산
            Money unit = screening.getMovie().getFee();
            Money afterMovieDay = applyDiscount(unit, screening, new MovieDayPolicy());
            Money afterTime = applyDiscount(afterMovieDay, screening, new TimePolicy());

            total = total.plus(afterTime);
        }

        // 3) 포인트 차감
        Money afterPoint = total.apply(point);
        // 4) 결제수단 할인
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
