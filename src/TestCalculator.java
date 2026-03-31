import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TestCalculator {
    calculator calc = new calculator();

    @Test
    void testAdd() {
        assertEquals(5, calc.add(2, 3));
        assertEquals(-1, calc.add(-2, 1));
    }

    @Test
    void testSub() {
        assertEquals(1, calc.sub(3, 2));
        assertEquals(-3, calc.sub(-2, 1));
    }

    @Test
    void testMul() {
        assertEquals(6, calc.mul(2, 3));
        assertEquals(-2, calc.mul(-2, 1));
    }

    @Test
    void testDiv() {
        assertEquals(2.0, calc.div(6, 3));
        assertEquals(-2.5, calc.div(-5, 2));
    }

    @Test
    void testDivByZero() {
        assertThrows(ArithmeticException.class, () -> calc.div(1, 0));
    }
}
