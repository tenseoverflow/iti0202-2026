package ee.taltech.iti0202.reflection.report;

/**
 * Describes the outcome of one concrete test invocation.
 * <p>
 * One parameterized test method may therefore produce multiple {@code TestResult} objects.
 */
public record TestResult(String className, String methodName, TestStatus status, String message) {

    /**
     * Formats this result as one report line.
     *
     * @return this result as text
     */
    public String asText() {
        String base = "%s.%s() - %s".formatted(className, methodName, status);
        return message == null || message.isBlank() ? base : base + ": " + message;
    }
}
