package cinema;

public class Reservation {

    private final Ticket ticket;          // 누가 무엇을 예매했는지(제목/시작시각/좌석)
    private final Screening screening;    // 실제 상영 회차(정합성 확인용)
    private final Money finalPay;         // 최종 결제 금액

    public Reservation(Ticket ticket, Screening screening, Money finalPay) {
        this.ticket = ticket;
        this.screening = screening;
        this.finalPay = finalPay;
    }

    public Money getFinalPay() {
        return finalPay;
    }

}
