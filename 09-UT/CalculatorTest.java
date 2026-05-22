package put.io.testing.junit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    // Task 3: shared field, initialized before each test
    private Calculator calculator;

    // Task 3: @BeforeEach runs before every test method (DRY principle)
    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // Task 1: tests for add()
    @Test
    void testAdd() {
        assertEquals(5,  calculator.add(2, 3),  "2 + 3 should be 5");
        assertEquals(0,  calculator.add(0, 0),  "0 + 0 should be 0");
        assertEquals(-1, calculator.add(2, -3), "2 + (-3) should be -1");
        assertEquals(100, calculator.add(60, 40), "60 + 40 should be 100");
    }

    // Task 1: tests for multiply()
    // NOTE: the implementation uses subtraction (x - y) instead of multiplication —
    //       these assertions expose the bug.
    @Test
    void testMultiply() {
        assertEquals(6,  calculator.multiply(2, 3),  "2 * 3 should be 6");
        assertEquals(0,  calculator.multiply(0, 5),  "0 * 5 should be 0");
        assertEquals(-6, calculator.multiply(2, -3), "2 * (-3) should be -6");
        assertEquals(25, calculator.multiply(5, 5),  "5 * 5 should be 25");
    }

    // Task 2: tests for addPositiveNumbers()
    @Test
    void testAddPositiveNumbers() {
        // Happy path
        assertEquals(5, calculator.addPositiveNumbers(2, 3));
        assertEquals(10, calculator.addPositiveNumbers(4, 6));

        // Expect exception when x <= 0
        assertThrows(IllegalArgumentException.class,
                () -> calculator.addPositiveNumbers(-1, 5),
                "Negative x should throw IllegalArgumentException");

        // Expect exception when y <= 0
        assertThrows(IllegalArgumentException.class,
                () -> calculator.addPositiveNumbers(5, 0),
                "Zero y should throw IllegalArgumentException");

        // Expect exception when both non-positive
        assertThrows(IllegalArgumentException.class,
                () -> calculator.addPositiveNumbers(-3, -7),
                "Both negative should throw IllegalArgumentException");
    }
}
