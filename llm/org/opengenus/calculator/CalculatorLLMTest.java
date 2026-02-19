package llm.org.opengenus.calculator;

import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorLLMTest {

    @Test
    public void testAddition() {
        assertEquals(10.0, Helper.evaluate("4+6"), 0.0001);
    }

    @Test
    public void testSubtraction() {
        assertEquals(5.0, Helper.evaluate("10-5"), 0.0001);
    }

    @Test
    public void testMultiplication() {
        assertEquals(20.0, Helper.evaluate("4*5"), 0.0001);
    }

    @Test
    public void testDivision() {
        assertEquals(2.0, Helper.evaluate("10/5"), 0.0001);
    }

    @Test
    public void testSequentialOperations() {
        double result = Helper.evaluate("10+5");
        result = Helper.evaluate(result + "-3");
        assertEquals(12.0, result, 0.0001);
    }
}