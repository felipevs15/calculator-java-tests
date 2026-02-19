package llm.org.opengenus.calculator;

import org.junit.Test;
import static org.junit.Assert.*;

public class HelperLLMTest {

    private static final double DELTA = 0.0001;

    // ----------------------
    // Operações básicas
    // ----------------------

    @Test
    public void testAddition() {
        assertEquals(5.0, Helper.evaluate("2+3"), DELTA);
    }

    @Test
    public void testSubtraction() {
        assertEquals(1.0, Helper.evaluate("3-2"), DELTA);
    }

    @Test
    public void testMultiplication() {
        assertEquals(6.0, Helper.evaluate("2*3"), DELTA);
    }

    @Test
    public void testDivision() {
        assertEquals(2.0, Helper.evaluate("6/3"), DELTA);
    }

    // ----------------------
    // Precedência
    // ----------------------

    @Test
    public void testMultiplicationBeforeAddition() {
        assertEquals(14.0, Helper.evaluate("2+3*4"), DELTA);
    }

    @Test
    public void testAdditionAfterMultiplication() {
        assertEquals(10.0, Helper.evaluate("2*4+2"), DELTA);
    }

    @Test
    public void testDivisionBeforeSubtraction() {
        assertEquals(6.0, Helper.evaluate("9-6/2"), DELTA);
    }

    @Test
    public void testChainedMultiplication() {
        assertEquals(16.0, Helper.evaluate("2*2*2*2"), DELTA);
    }

    @Test
    public void testChainedDivision() {
        assertEquals(2.0, Helper.evaluate("8/2/2"), DELTA);
    }

    // ----------------------
    // Parênteses
    // ----------------------

    @Test
    public void testParenthesesSimple() {
        assertEquals(20.0, Helper.evaluate("(2+3)*4"), DELTA);
    }

    @Test
    public void testNestedParentheses() {
        assertEquals(15.0, Helper.evaluate("((2+3)*3)"), DELTA);
    }

    @Test
    public void testComplexParentheses() {
        assertEquals(11.0, Helper.evaluate("(1+2)*3+2"), DELTA);
    }

    // ----------------------
    // Decimais
    // ----------------------

    @Test
    public void testDecimalAddition() {
        assertEquals(5.5, Helper.evaluate("2.5+3.0"), DELTA);
    }

    @Test
    public void testDecimalDivision() {
        assertEquals(2.5, Helper.evaluate("5/2"), DELTA);
    }

    // ----------------------
    // Espaços
    // ----------------------

    @Test
    public void testExpressionWithSpaces() {
        assertEquals(7.0, Helper.evaluate(" 3 + 4 "), DELTA);
    }

    @Test
    public void testManySpaces() {
        assertEquals(9.0, Helper.evaluate("   4   +    5 "), DELTA);
    }

    // ----------------------
    // Casos simples / borda
    // ----------------------

    @Test
    public void testSingleNumber() {
        assertEquals(7.0, Helper.evaluate("7"), DELTA);
    }

    @Test
    public void testZeroOperations() {
        assertEquals(0.0, Helper.evaluate("0+0"), DELTA);
    }

    @Test
    public void testLargeNumbers() {
        assertEquals(1000000.0, Helper.evaluate("500000+500000"), DELTA);
    }

    // ----------------------
    // Combinação completa
    // ----------------------

    @Test
    public void testMixedOperators() {
        assertEquals(9.0, Helper.evaluate("1+2*3+2"), DELTA);
    }

    @Test
    public void testLongExpression() {
        assertEquals(15.0, Helper.evaluate("5*3+10/2-5"), DELTA);
    }

    // ----------------------
    // Exceções
    // ----------------------

    @Test(expected = UnsupportedOperationException.class)
    public void testDivisionByZero() {
        Helper.evaluate("5/0");
    }

    @Test
    public void testInvalidExpressionTrailingOperator() {
        try {
            Helper.evaluate("5+");
            fail("Expected an exception");
        } catch (Exception e) {
            assertTrue(e instanceof RuntimeException);
        }
    }

    @Test
    public void testInvalidExpressionOnlyOperator() {
        try {
            Helper.evaluate("+");
            fail("Expected an exception");
        } catch (Exception e) {
            assertTrue(e instanceof RuntimeException);
        }
    }
}