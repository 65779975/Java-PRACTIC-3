import org.example.Calculator;
import org.example.InvalidInputException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalcTest {

    @Test
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> Calculator.divide(10, 0));
    }

    @Test
    void testSqrtPositive() throws InvalidInputException {
        assertEquals(3.0, Calculator.sqrt(9.0));
    }

    @Test
    void testSqrtNegative() {
        Exception ex = assertThrows(InvalidInputException.class, () -> Calculator.sqrt(-25));
        assertTrue(ex.getMessage().contains("Не можна взяти квадратний корінь"));
    }

    @Test
    void testInvalidNumberInput() {
        assertThrows(NumberFormatException.class, () -> Double.parseDouble("abc"));
    }
}
