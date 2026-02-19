package llm.org.opengenus.calculator;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.*;
import java.lang.reflect.Field;

import static org.junit.Assert.*;

public class MainLLMTest {

    private final PrintStream originalOut = System.out;
    private final InputStream originalIn = System.in;

    @Before
    public void resetPrevResult() throws Exception {
        Field fieldCalc = Calculator.class.getDeclaredField("prevResult");
        fieldCalc.setAccessible(true);
        fieldCalc.setDouble(null, 0.0);

        Field fieldMain = Main.class.getDeclaredField("prevResult");
        fieldMain.setAccessible(true);
        fieldMain.setDouble(null, 0.0);
    }

    @After
    public void restoreStreams() {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }

    /* =======================
       TESTES CALCULATOR
       ======================= */

    @Test
    public void testCalculatorExitMessageAndPrompt() {
        String input = "q\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Calculator.main(new String[]{});

        String output = out.toString();
        assertTrue(output.contains("Enter expression"));
        assertTrue(output.contains("You have exited the calculator"));
    }

    @Test
    public void testCalculatorSimpleOperation() {
        String input = "2+3\nq\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Calculator.main(new String[]{});

        String output = out.toString();
        assertTrue(output.contains("Result: 5"));
    }

    @Test
    public void testCalculatorPreviousResultWithMultiply() {
        String input = "4+1\n*2\nq\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Calculator.main(new String[]{});

        String output = out.toString();
        assertTrue(output.contains("Result: 10"));
    }

    @Test
    public void testCalculatorUpperCaseExit() {
        String input = "Q\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        Calculator.main(new String[]{});
    }

    /* =======================
       TESTES MAIN
       ======================= */

    @Test
    public void testMainExitMessageAndPrompt() {
        String input = "q\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        String output = out.toString();
        assertTrue(output.contains("Enter expression"));
        assertTrue(output.contains("You have exited the calculator"));
    }

    @Test
    public void testMainSimpleOperation() {
        String input = "3+2\nq\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        String output = out.toString();
        assertTrue(output.contains("Result: 5"));
    }
}