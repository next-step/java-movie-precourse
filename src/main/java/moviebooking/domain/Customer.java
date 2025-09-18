package moviebooking.domain;

import moviebooking.exception.NotEnoughPointsException;

public class Customer {

    private String name;
    private Money points;

    private Customer(String name, Money points) {
        this.name = name;
        this.points = points;
    }

    public static Customer create(String name, Money points) {
        return new Customer(name, points);
    }

    public void minusPoints(Money pointsToUse) {
        if (pointsToUse.isBiggerThan(points)) {
            throw new NotEnoughPointsException("고객의 포인트가 부족합니다.");
        }

        this.points = this.points.minus(pointsToUse);
    }

    public Money getPoints() {
        return points;
    }

    public String getName() {
        return name;
    }
}
