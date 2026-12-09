package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiscountPolicyTest {

    @Test
    void noDiscountReturnsOriginalPriceAndRejectsNegative() {
        DiscountPolicy policy = new NoDiscount();
        assertEquals(100.0, policy.apply(100.0), 1e-9);
        assertThrows(IllegalArgumentException.class, () -> policy.apply(-1.0));
    }

    @Test
    void percentDiscountAppliesTwentyPercentToHundred() {
        DiscountPolicy policy = new PercentDiscount(20.0);
        assertEquals(80.0, policy.apply(100.0), 1e-9);
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(-5.0));
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(105.0));
        assertThrows(IllegalArgumentException.class, () -> policy.apply(-10.0));
    }

    @Test
    void priceCalculatorAllowsReplacingPolicy() {
        PriceCalculator calculatorWithNoDiscount = new PriceCalculator(new NoDiscount());
        assertEquals(100.0, calculatorWithNoDiscount.calculateFinalPrice(100.0), 1e-9);

        PriceCalculator calculatorWithPercentDiscount = new PriceCalculator(new PercentDiscount(20.0));
        assertEquals(80.0, calculatorWithPercentDiscount.calculateFinalPrice(100.0), 1e-9);
    }
}