package cinema;

import java.util.List;

public class Reservation {

    private final List<Ticket> tickets;
    private final List<Screening> screenings;
    private final Money finalPay;

    public Reservation(List<Ticket> tickets, List<Screening> screenings, Money finalPay) {
        this.tickets = List.copyOf(tickets);
        this.screenings = List.copyOf(screenings);
        this.finalPay = finalPay;
    }

    public Money getFinalPay() {
        return finalPay;
    }

}
