package cinema;

public class Ticket {

    private final String name;
    private final Time startTime;
    private final Seat seat;

    public Ticket(String name, String time, String seat) {
        this.name = name;
        this.startTime = new Time(time);
        this.seat = new Seat(seat);
    }

}
