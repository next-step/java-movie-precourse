package moviebooking.domain;

import java.util.List;

public class MovieBookingMain {
    public static void main(String[] args) {
        // 고객 생성
        Customer customer = Customer.create("김철수", Money.of(5_000)); // 이름, 보유포인트
        
        // 예매 시작
        Reservation reservation = Reservation.create(customer);
        
        // 영화관 선택
        Cinemas cinemas = Cinemas.of(List.of());
        Cinema selectedCinema = cinemas.findCinemaByCinemaName("CGV 강남점");

        // 해당 영화관의 상영 목록 조회
        Screenings availableScreenings = selectedCinema.getAvailableScreenings();

        // 영화 선택 (상영시간 포함)
        Screening selectedScreening = availableScreenings.getByMovieAndTime("아바타", "12/25 14:00"); // "아바타 12/25 14:00"

        if (reservation.hasTimeConflicts(selectedScreening)) {
            return;
        }

        // 영화 좌석 선택
        Seats availableSeats = selectedScreening.getAvailableSeats();
        Seat selectedSeat = availableSeats.getSeatBySeatPosition("A3");

        // 예매에 항목 추가
        reservation.addReservationItem(selectedScreening, selectedSeat);
    }
    

}