import org.example.Calculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/*Use this checklist to assess the quality of your test. Copy this checklist into your
code as a comment and ensure that you go through it to make sure the unit test is
of high quality.
The test class mirrors the name of the class being tested (with Test at the
end)
The test method name clearly describes what is being tested
The test can run independently and doesn’t rely on other tests
There is at least one test for the normal (“happy path”) case
There is at least one test for an edge case or unusual input
The test uses appropriate assertions to verify behavior*/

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

