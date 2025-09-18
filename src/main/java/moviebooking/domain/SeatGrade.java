package moviebooking.domain;

import moviebooking.exception.InvalidGradeException;

import java.util.Arrays;

public enum SeatGrade {
    S(18_000),
    A(15_000),
    B(12_000)
    ;
    private int price;

    SeatGrade(int price) {
        this.price = price;
    }

    public static int getSeatGradePrice(String seatGradeText) {
        return Arrays.stream(SeatGrade.values())
                .filter(seatGrade -> seatGrade.name().equalsIgnoreCase(seatGradeText))
                .findFirst()
                .orElseThrow(InvalidGradeException::new)
                .price;
    }


    public int getPrice() {
        return price;
    }
}
