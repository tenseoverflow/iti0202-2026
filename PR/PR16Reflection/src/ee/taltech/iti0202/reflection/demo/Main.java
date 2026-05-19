package ee.taltech.iti0202.reflection.demo;

import ee.taltech.iti0202.reflection.report.TestReport;
import ee.taltech.iti0202.reflection.runner.TestRunner;

import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        TestRunner runner = new TestRunner();

        TestReport report = runner.runTests(
                List.of(
                        "ee.taltech.iti0202.reflection.demo.calculator.CalculatorTests",
                        "ee.taltech.iti0202.reflection.demo.workflow.WorkflowTests",
                        "ee.taltech.iti0202.reflection.demo.rectangle.RectangleTests"
                ),
                Set.of("fast", "workflow", "data")
        );

        System.out.println(report.asText());
        /*
            Expected output:

            CalculatorTests.addsNumbers() - PASSED
            CalculatorTests.rejectsDivisionByZero() - PASSED
            CalculatorTests.willBeImplementedLater() - DISABLED: This test is not ready yet
            WorkflowTests.failingStep() - FAILED: AssertionError: Intentional failure
            WorkflowTests.skippedStep() - SKIPPED: Dependency did not pass: failingStep
            WorkflowTests.startingStep() - PASSED
            WorkflowTests.successfulDependentStep() - PASSED
            RectangleTests.calculatesRectangleArea[0]() - PASSED
            RectangleTests.calculatesRectangleArea[1]() - PASSED
            RectangleTests.calculatesRectangleArea[2]() - PASSED
            RectangleTests.calculatesRectangleArea[3]() - PASSED

            Summary: 8 passed, 1 failed, 1 skipped, 1 disabled
         */
    }
}
