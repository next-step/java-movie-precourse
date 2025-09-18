package cinema;

public class TicketManager {

    private final Cinema cinema;

    public TicketManager(Cinema cinema) {
        this.cinema = cinema;
    }

    public boolean reserveScreening(Ticket ticket) {
        Screening screening = cinema.findScreeningByTitleAndStartTime(
                ticket.getTitle(),
                ticket.getStartTime()
        );

        return screening.reserve(ticket.getSeat());
    }

}
