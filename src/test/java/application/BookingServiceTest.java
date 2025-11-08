package application;

import domain.Movie;
import domain.Screening;
import domain.Seat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BookingServiceTest {
    private BookingService bookingService;
    private Movie movie;
    private List<Seat> seats;

    @BeforeEach
    void setUp() {
        bookingService = new BookingService();
        movie = new Movie("테스트 영화", 90);
        seats = List.of(new Seat('A', 1, 'S'));
    }

    @Test
    @DisplayName("이미 예매한 영화와 시간이 겹치면 예외가 발생한다")
    void book_withOverlappingScreenings_shouldThrowException() {
        Screening screening1 = new Screening(movie, LocalDateTime.of(2024, 1, 1, 10, 0));
        Screening screening2 = new Screening(movie, LocalDateTime.of(2024, 1, 1, 11, 0));
        bookingService.book(screening1, seats);
        assertThatThrownBy(() -> bookingService.book(screening2, seats))
                .isInstanceOf(IllegalArgumentException.class);
    }
}