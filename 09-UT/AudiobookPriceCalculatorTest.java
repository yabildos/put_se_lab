package put.io.testing.audiobooks;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Task 5 – Path analysis of AudiobookPriceCalculator.calculate()
 *
 * Q5.1 – Test type: WHITE-BOX (structural / path analysis).
 *   We look at the internal control flow of the method to derive test cases.
 *
 * Q5.2 – Paths in calculate():
 *
 *   if (customer.isSubscriber())          ← branch 1
 *       return 0.0;                        PATH A: subscriber → 0.0
 *
 *   if (loyaltyLevel == SILVER)           ← branch 2
 *       return 0.9 * price;               PATH B: non-subscriber, SILVER
 *
 *   if (loyaltyLevel == GOLD)             ← branch 3
 *       return 0.8 * price;               PATH C: non-subscriber, GOLD
 *
 *   return price;                         PATH D: non-subscriber, STANDARD
 *
 *   Total: 4 distinct paths.
 */
class AudiobookPriceCalculatorTest {

    private AudiobookPriceCalculator calculator;
    private Audiobook audiobook;           // reused across tests, price = 20.0

    @BeforeEach
    void setUp() {
        calculator = new AudiobookPriceCalculator();
        audiobook  = new Audiobook("Test Book", 20.0);
    }

    /**
     * PATH A – customer is a subscriber → price is always 0.0
     * (loyalty level is irrelevant when isSubscriber == true)
     */
    @Test
    void testSubscriberPaysNothing() {
        Customer subscriber = new Customer("Alice", Customer.LoyaltyLevel.STANDARD, true);
        double price = calculator.calculate(subscriber, audiobook);
        assertEquals(0.0, price, 1e-9,
                "A subscriber should always pay 0.0 regardless of loyalty level");
    }

    /**
     * PATH B – non-subscriber with SILVER loyalty → 10% discount (×0.9)
     */
    @Test
    void testSilverCustomerGetsTenPercentDiscount() {
        Customer silver = new Customer("Bob", Customer.LoyaltyLevel.SILVER, false);
        double price = calculator.calculate(silver, audiobook);
        assertEquals(0.9 * 20.0, price, 1e-9,
                "A SILVER customer should pay 90% of the starting price");
    }

    /**
     * PATH C – non-subscriber with GOLD loyalty → 20% discount (×0.8)
     */
    @Test
    void testGoldCustomerGetsTwentyPercentDiscount() {
        Customer gold = new Customer("Carol", Customer.LoyaltyLevel.GOLD, false);
        double price = calculator.calculate(gold, audiobook);
        assertEquals(0.8 * 20.0, price, 1e-9,
                "A GOLD customer should pay 80% of the starting price");
    }

    /**
     * PATH D – non-subscriber with STANDARD loyalty → full price
     */
    @Test
    void testStandardCustomerPaysFullPrice() {
        Customer standard = new Customer("Dave", Customer.LoyaltyLevel.STANDARD, false);
        double price = calculator.calculate(standard, audiobook);
        assertEquals(20.0, price, 1e-9,
                "A STANDARD customer should pay the full starting price");
    }
}
