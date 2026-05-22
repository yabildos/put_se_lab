package put.io.testing.junit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Task 4 – Failure vs Error
 *
 * FAILURE  (yellow circle with !)  – an assertion failed; JUnit catches an
 *   AssertionError (which extends Error, not Exception).
 *
 * ERROR    (red circle with !)     – an unexpected exception was thrown from
 *   the test body (anything that is NOT an AssertionError).
 */
class FailureOrErrorTest {

    /**
     * test1 → FAILURE
     * The assertion is always false, so JUnit receives an AssertionError.
     */
    @Test
    void test1() {
        assertEquals(1, 2, "This assertion is always false → Failure");
    }

    /**
     * test2 → ERROR
     * An unexpected RuntimeException propagates out of the test method.
     */
    @Test
    void test2() {
        throw new RuntimeException("Unexpected exception → Error");
    }

    /**
     * test3 – catching a Throwable to reveal the type JUnit uses.
     *
     * AssertionError extends Error (not Exception), so only a catch(Throwable)
     * block can intercept it.  The printed class name will be:
     *   org.opentest4j.AssertionFailedError
     * (which is a subclass of AssertionError).
     *
     * Because the catch block swallows the error, JUnit sees the test as
     * PASSING – demonstrating why catching assertion errors is dangerous.
     *
     * Q4.2 answer: JUnit expects a Throwable of type AssertionError
     *              (specifically opentest4j's AssertionFailedError) to
     *              classify a test as a Failure.
     */
    @Test
    void test3() {
        try {
            assertEquals(1, 2, "Always false");
        } catch (Throwable t) {
            // Print the actual type so you can see it in the console
            System.out.println("Caught type: " + t.getClass().getName());
            t.printStackTrace();
            // If we re-throw, the test is a Failure; if we swallow, it passes.
            // Swallowing here intentionally to show the effect:
        }
    }
}
