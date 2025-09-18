package cinema;

public class TicketManager {

    private final Cinema cinema;

    public TicketManager(Cinema cinema) {
        this.cinema = cinema;
    }

    public boolean reserveScreening(Ticket ticket) {
        Screening screening = cinema.findScreeningByTitleAndStartTime(
                ticket.getTitle(), ticket.getStartTime()
        );

        return screening.reserve(ticket.getSeat());
    }

    public Reservation reserveScreening(Ticket ticket, int point, PaymentMethod method) {
        Screening screening = cinema.findScreeningByTitleAndStartTime(
                ticket.getTitle(), ticket.getStartTime()
        );

        // 좌석 선점
        if (!screening.reserve(ticket.getSeat())) {
            throw new IllegalArgumentException("[ERROR] 이미 예약된 좌석입니다.");
        }

        // 1) 기본 1장 가격
        Money unit = screening.getMovie().getFee();

        // 2) 프로모션 적용
        Money afterMovieDay = applyDiscount(unit, screening, new MovieDayPolicy());
        Money afterTime = applyDiscount(afterMovieDay, screening, new TimePolicy());

        // 3) 포인트 차감
        Money afterPoint = afterTime.apply(point);
        // 4) 결제수단 할인
        Money finalPay = afterPoint.apply(method);

        return new Reservation(ticket, screening, finalPay);
    }

    private Money applyDiscount(Money money, Screening screening, DiscountPolicy policy) {
        return policy.apply(money, screening);
    }

}
