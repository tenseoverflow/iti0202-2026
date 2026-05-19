package ee.taltech.iti0202.reflection.demo.calculator;

import ee.taltech.iti0202.reflection.annotations.AfterMethod;
import ee.taltech.iti0202.reflection.annotations.BeforeMethod;
import ee.taltech.iti0202.reflection.annotations.Disabled;
import ee.taltech.iti0202.reflection.annotations.MyTest;
import ee.taltech.iti0202.reflection.support.Assert;

public class CalculatorTests {
    private Calculator calculator;

    /**
     * Creates a fresh calculator before each test invocation.
     */
    @BeforeMethod
    public void setUp() {
        calculator = new Calculator();
    }

    /**
     * Clears the calculator reference after each test invocation.
     */
    @AfterMethod
    public void tearDown() {
        calculator = null;
    }

    /**
     * Example of a normal passing test without parameters.
     */
    @MyTest(groups = {"fast"})
    public void addsNumbers() {
        Assert.equals(calculator.add(2, 3), 5);
    }

    /**
     * Example of a test that passes by throwing the expected exception.
     */
    @MyTest(groups = {"fast"}, expected = IllegalArgumentException.class)
    public void rejectsDivisionByZero() {
        calculator.divide(10, 0);
    }

    /**
     * Example of a disabled test that should appear in the report only.
     */
    @Disabled("This test is not ready yet")
    @MyTest(groups = {"fast"})
    public void willBeImplementedLater() {
        Assert.fail("Disabled test must not run");
    }
}
