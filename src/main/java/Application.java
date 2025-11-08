import application.BookingService;
import domain.Movie;
import domain.Reservation;
import domain.Screening;
import domain.Seat;
import java.time.LocalDateTime;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        BookingService bookingService = new BookingService();
        Movie walle = new Movie("업", 98);
        Screening walleScreening = new Screening(walle, LocalDateTime.of(2024, 1, 10, 10, 0));
        List<Seat> walleSeats = List.of(
                new Seat('A', 1, 'S'),
                new Seat('A', 2, 'A')
        );

        System.out.println("ㅡㅡ업 예매 시작ㅡㅡ");
        Reservation walleReservation = bookingService.book(walleScreening, walleSeats);

        double walleFinalPrice = walleReservation.calculateFinalPrice(1000, "credit-card");
        System.out.println("업 최종 결제 금액: " + walleFinalPrice + "원");

        System.out.println("\n프로그램 정상 종료.");
    }
}