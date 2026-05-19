package ee.taltech.iti0202.reflection.report;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Collects all invocation results and  formats them as one final report.
 */
public class TestReport {
    private final List<TestResult> results = new ArrayList<>();

    /**
     * Adds one test result to the report.
     *
     * @param result the result to add
     */
    public void add(TestResult result) {
        results.add(result);
    }

    /**
     * Returns all collected results in insertion order.
     *
     * @return an unmodifiable view of the collected results
     */
    public List<TestResult> getResults() {
        return Collections.unmodifiableList(results);
    }

    /**
     * Counts how many collected results have the given status.
     *
     * @param status the status to count
     * @return the number of matching results
     */
    public long countByStatus(TestStatus status) {
        return results.stream()
                .filter(result -> result.status() == status)
                .count();
    }

    /**
     * Formats the full report as human-readable text.
     *
     * @return the report as text
     */
    public String asText() {
        List<String> lines = new ArrayList<>();
        for (TestResult result : results) {
            lines.add(result.asText());
        }

        lines.add("");
        lines.add("Summary: %d passed, %d failed, %d skipped, %d disabled"
                .formatted(
                        countByStatus(TestStatus.PASSED),
                        countByStatus(TestStatus.FAILED),
                        countByStatus(TestStatus.SKIPPED),
                        countByStatus(TestStatus.DISABLED)));

        return String.join("\n", lines);
    }
}
