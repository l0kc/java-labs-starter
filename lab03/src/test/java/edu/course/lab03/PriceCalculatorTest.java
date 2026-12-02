package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class PriceCalculatorTest {
    @Test
    void usesNoDiscountPolicy() {
        PriceCalculator calculatr = new PriceCalculator(new NoDiscount());
        assertEquals(100.0, calculatr.finalPrice(100.0));
    }

    @Test
    void usesPercentDiscountPolicy() {
        PriceCalculator calculator = new PriceCalculator(new PercentDiscount(20));
        assertEquals(80.0, calculator.finalPrice(100.0));
    }

    @Test
    void policyCanBeReplacedWithoutChangingCalculator() {
        double price = 200.0;
        DiscountPolicy[] policies = {new NoDiscount(), new PercentDiscount(25)};
        double[] expected = {200.0, 150.0};

        for (int i = 0; i < policies.length; i++) {
            PriceCalculator calculator = new PriceCalculator(policies[i]);
            assertEquals(expected[i], calculator.finalPrice(price));
        }
    }

    @Test
    void nullPolicyIsRejected() {
        assertThrows(NullPointerException.class, () -> new PriceCalculator(null));
    }
}
