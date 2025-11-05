package domain;

import java.time.LocalDateTime;

public record Ticket (
    Movie movie,
    LocalDateTime screeningDateTime,
    Seat seat,
    SeatGrade seatGrade
) {
    public Ticket {
        validateScreeningDateTime(movie, screeningDateTime);
    }

    private void validateScreeningDateTime(Movie movie, LocalDateTime screeningDateTime) {
        if (!movie.isScreeningOn(screeningDateTime.toLocalDate())) {
            throw new IllegalArgumentException(
                    String.format("상영 날짜가 영화 상영 기간에 포함되지 않습니다. 영화 상영 기간: %s ~ %s, 요청 날짜: %s",
                            movie.screeningPeriod().startDate(), movie.screeningPeriod().endDate(), screeningDateTime.toLocalDate())
            );
        }
    }

    public int price() {
        return seatGrade.price();
    }
}
