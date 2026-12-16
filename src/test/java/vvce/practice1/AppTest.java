
package vvce.practice1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Unit test for App.
 */
public class AppTest {

    App c = new App();

    @Test
    public void testAdd() {
        assertEquals(30, c.add(10, 20));
    }

    @Test
    public void testSubtract() {
        assertEquals(10, c.subtract(20, 10));
    }

    @Test
    public void testMultiply() {
        assertEquals(200, c.multiply(10, 20));
    }

    @Test
    public void testDivide() {
        assertEquals(2, c.divide(20, 10));
    }

    @Test
    public void testDivideByZero() {
        assertThrows(ArithmeticException.class,
                () -> c.divide(10, 0));
    }
}
