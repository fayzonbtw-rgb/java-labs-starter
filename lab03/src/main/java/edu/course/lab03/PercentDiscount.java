package edu.course.lab03;

public class PercentDiscount implements DiscountPolicy {
    private final double percent;

    public PercentDiscount(double percent) {
        if (percent < 0 || percent > 100 || Double.isNaN(percent) || Double.isInfinite(percent)) {
            throw new IllegalArgumentException("Discount percent must be between 0 and 100");
        }
        this.percent = percent;
    }

    @Override
    public double apply(double price) {
        if (price < 0 || Double.isNaN(price) || Double.isInfinite(price)) {
            throw new IllegalArgumentException("Price must be non-negative and finite");
        }
        return price * (1.0 - percent / 100.0);
    }
}
