package edu.course.lab03;

public class NoDiscount implements DiscountPolicy {
    @Override
    public double apply(double price) {
        if (price < 0 || Double.isNaN(price) || Double.isInfinite(price)) {
            throw new IllegalArgumentException("Price must be non-negative and finite");
        }
        return price;
    }
}
