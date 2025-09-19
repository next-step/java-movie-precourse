package domain;

import java.util.ArrayList;
import java.util.List;

public class Booking {
    private final MovieTheater movieTheater;
    private final List<Book> books;

    public Booking(MovieTheater movieTheater) {
        this.books = new ArrayList<>();
        this.movieTheater = movieTheater;
    }

    public void bookMovie(Movie movie, ScreeningSlot screeningSlot, Seat seat) {
        Book book = makeABook(movie, screeningSlot, seat);
        books.add(book);
    }

    private Book makeABook(Movie movie, ScreeningSlot screeningSlot, Seat seat) {
        checkScreeningMovie(movie);
        checkValidScreeningTime(movie, screeningSlot);
        checkAvailableSeat(screeningSlot, seat);
        return new Book(movie, screeningSlot.startTime(), screeningSlot.endTime(), seat);
    }

    private void checkScreeningMovie(Movie movie) {
        List<ScreeningSlot> screeningSlots = movieTheater.getScreeningList(movie.getId());
        if (screeningSlots == null || screeningSlots.isEmpty()) throw new IllegalArgumentException("상영 중인 영화가 아닙니다.");
    }

    private void checkValidScreeningTime(Movie movie, ScreeningSlot screeningSlot) {
        List<ScreeningSlot> screeningSlots = movieTheater.getScreeningList(movie.getId());
        if (screeningSlots == null) throw new IllegalStateException("영화를 먼저 선택해야 합니다.");
        if (!screeningSlots.contains(screeningSlot)) throw new IllegalArgumentException("존재하지 않은 상영 정보입니다.");
    }

    private void checkAvailableSeat(ScreeningSlot screeningSlot, Seat seat) {
        if (screeningSlot == null) throw new IllegalStateException("시간표에서 상영 정보를 먼저 선택해야 합니다.");
        if (screeningSlot.bookedSeats().contains(seat.position())) throw new IllegalArgumentException("이미 예매된 좌석입니다.");
    }

    public List<Book> getBooks() {
        if (books.isEmpty()) throw new IllegalStateException("예매를 진행하지 않았습니다.");
        return List.copyOf(books);
    }
}
