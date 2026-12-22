package in.learning.springTestingDemo.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PriceCalculatorTest {

    // Simple Java Method Testing
    // No Autowiring or Constructor wiring !

    private PriceCalculator priceCalculator;

    @BeforeEach
    void setUp() {
        priceCalculator = new PriceCalculator();
    }

    @Test
    void shouldApplyDiscountToPrice() {

        // Arrange --> Initial Input
        double price = 1000;
        double discount = 20;

        // Act --> Performed;
        double priceToBePaid = priceCalculator.calculatePrice(price, discount);

        // Assertion --> Expected Output
        assertEquals(800, priceToBePaid);
    }

    @Test
    void shouldRejectDiscountAboveHundred() {
        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class,
                        () -> priceCalculator.calculatePrice(1000, 101));

        assertEquals("Discount must be withIn 0 to 100", exception.getMessage());
    }
}
