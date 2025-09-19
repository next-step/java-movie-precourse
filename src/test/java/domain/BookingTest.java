package domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

class BookingTest {
    MovieTheater movieTheater =
        new MovieTheater(
            "시네마극장",
            LocalTime.of(7, 0),
            LocalTime.of(2, 0),
            LocalDate.of(2025, 9, 1),
            LocalDate.of(2025, 9, 30),
            3, 4, MovieTheaterFixture.gradeChart
        );
    Booking booking;

    @BeforeEach
    void setup() {
        movieTheater.scheduleTimeTable(
                10,
                new Movie(1L, "F1 더무비", 155),
                new Movie(2L, "귀멸의 칼날", 160)
        );
        booking = new Booking(movieTheater);
    }

    @Test
    void 영화와_상영시간과_좌석을_선택하면_예매가_진행되고_예매_내역을_저장한다() {
        // given
        Movie movie = new Movie(1L, "F1 더무비", 155);
        ScreeningSlot screeningSlot = movieTheater.getScreeningList(movie.getId()).getFirst();
        Seat seat = new Seat(SeatPosition.fromLabel("A1"), SeatGrade.B, SeatState.AVAILABLE);

        // when
        booking.bookMovie(movie, screeningSlot, seat);

        // then
        List<Book> books = booking.getBooks();
        assertThat(books).isNotEmpty();
        assertThat(books.getFirst().movie()).isEqualTo(movie);
        assertThat(books.getFirst().startTime()).isEqualTo(screeningSlot.startTime());
        assertThat(books.getFirst().endTime()).isEqualTo(screeningSlot.endTime());
        assertThat(books.getFirst().seat()).isEqualTo(seat);
    }

    @Test
    void 이미_예매된_좌석은_다시_선택할_수_없다() {
        // given
        Movie movie = new Movie(1L, "F1 더무비", 155);
        ScreeningSlot screeningSlot = movieTheater.getScreeningList(movie.getId()).getFirst();
        Seat seat = new Seat(SeatPosition.fromLabel("A1"), SeatGrade.B, SeatState.AVAILABLE);

        // when
        booking.bookMovie(movie, screeningSlot, seat);
        movieTheater.updateBookedSeat(movie.getId(), screeningSlot, seat);

        // then
        assertThatIllegalArgumentException().isThrownBy(
                () -> booking.bookMovie(movie, screeningSlot, seat)
        );
    }
}
