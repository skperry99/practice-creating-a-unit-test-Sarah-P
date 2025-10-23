import org.example.Calculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    @Test
    void testAdd() {
        assertEquals(5, Calculator.add(2, 3));
        assertEquals(0, Calculator.add(-5, 5));
        assertEquals(-10, Calculator.add(-5, -5));
    }

    @Test
    void testSubtract() {
        assertEquals(1, Calculator.subtract(3, 2));
        assertEquals(-10, Calculator.subtract(5, 15));
        assertEquals(0, Calculator.subtract(7, 7));
    }

    @Test
    void testMultiply() {
        assertEquals(6, Calculator.multiply(2, 3));
        assertEquals(-10, Calculator.multiply(5, -2));
        assertEquals(0, Calculator.multiply(0, 100));
    }

    @Test
    void testDivide() {
        assertEquals(4, Calculator.divide(8, 2));
        assertEquals(-5, Calculator.divide(10, -2));
    }

    @Test
    void testDivideByZero() {
        // The test should throw an ArithmeticException
        assertThrows(ArithmeticException.class, () -> Calculator.divide(10, 0));
    }
}

