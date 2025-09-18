package movie.domain;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/**
 * 한 번의 영화 상영 정보를 관리하는 클래스입니다.
 */
public class Screening {
    private final Movie movie;
    private final LocalDateTime startTime;
    private final Map<String, Seat> seats;

    public Screening(Movie movie, LocalDateTime startTime) {
        this.movie = movie;
        this.startTime = startTime;
        this.seats = createSeats();
    }

    /**
     * 상영관의 좌석을 생성합니다.
     * 예시로 3개의 등급(S, A, B)으로 구성된 5x5 좌석을 생성합니다.
     */
    private Map<String, Seat> createSeats() {
        Map<String, Seat> seatMap = new TreeMap<>();
        // S석 (A, B열)
        createSeatRows(seatMap, 'A', 'B', 5, SeatGrade.S);
        // A석 (C, D열)
        createSeatRows(seatMap, 'C', 'D', 5, SeatGrade.A);
        // B석 (E열)
        createSeatRows(seatMap, 'E', 'E', 5, SeatGrade.B);
        return Collections.unmodifiableMap(seatMap);
    }

    private void createSeatRows(Map<String, Seat> seatMap, char startRow, char endRow, int numCols, SeatGrade grade) {
        for (char row = startRow; row <= endRow; row++) {
            for (int col = 1; col <= numCols; col++) {
                Seat seat = new Seat(row, col, grade);
                seatMap.put(seat.getId(), seat);
            }
        }
    }

    /**
     * 특정 좌석을 예약합니다.
     */
    public void reserveSeat(String seatId) {
        Seat seat = seats.get(seatId);
        if (seat == null) {
            throw new IllegalArgumentException("존재하지 않는 좌석입니다: " + seatId);
        }
        seat.reserve();
    }

    /**
     * 다른 상영 시간과 겹치는지 확인합니다.
     */
    public boolean isOverlapping(Screening other) {
        LocalDateTime thisEndTime = this.startTime.plus(this.movie.getRunningTime());
        LocalDateTime otherEndTime = other.startTime.plus(other.movie.getRunningTime());

        // this가 other보다 늦게 시작하지만 other가 끝나기 전에 시작하는 경우
        if (this.startTime.isBefore(otherEndTime) && this.startTime.isAfter(other.startTime)) {
            return true;
        }
        // other가 this보다 늦게 시작하지만 this가 끝나기 전에 시작하는 경우
        if (other.startTime.isBefore(thisEndTime) && other.startTime.isAfter(this.startTime)) {
            return true;
        }
        // 시작 시간이 같은 경우
        return this.startTime.isEqual(other.startTime);
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public Seat getSeat(String seatId) {
        return seats.get(seatId);
    }
}
