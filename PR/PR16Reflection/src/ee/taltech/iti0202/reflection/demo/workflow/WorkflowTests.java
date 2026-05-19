package ee.taltech.iti0202.reflection.demo.workflow;

import ee.taltech.iti0202.reflection.annotations.BeforeMethod;
import ee.taltech.iti0202.reflection.annotations.MyTest;
import ee.taltech.iti0202.reflection.support.Assert;

public class WorkflowTests {
    private int value;

    /**
     * Resets the shared value before each test invocation.
     */
    @BeforeMethod
    public void setUp() {
        value = 10;
    }

    /**
     * Example of a failing test used to demonstrate dependency skipping.
     */
    @MyTest(groups = {"workflow"})
    public void failingStep() {
        Assert.fail("Intentional failure");
    }

    /**
     * Example of an independent passing test.
     */
    @MyTest(groups = {"workflow"})
    public void startingStep() {
        Assert.equals(value, 10);
    }

    /**
     * Example of a dependent test that should be skipped after a failed dependency.
     */
    @MyTest(groups = {"workflow"}, dependsOnMethods = {"failingStep"})
    public void skippedStep() {
        Assert.fail("This test should be skipped");
    }

    /**
     * Example of a dependent test that should run after a successful dependency.
     */
    @MyTest(groups = {"workflow"}, dependsOnMethods = {"startingStep"})
    public void successfulDependentStep() {
        Assert.equals(value, 10);
    }
}
