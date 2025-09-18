package cinema;

public interface DiscountPolicy {

    Money apply(Money base, Screening screening);

}
