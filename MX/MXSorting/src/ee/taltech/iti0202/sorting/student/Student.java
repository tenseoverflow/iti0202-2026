package ee.taltech.iti0202.sorting.student;

public record Student(String name, Integer grade) {
    /**
     * TODO:
     * Validate constructor arguments.
     * - The name must not be null or blank.
     *   If invalid, throw IllegalArgumentException
     * - The grade must not be null and must be between 0 and 5 (inclusive).
     *   If invalid, throw IllegalArgumentException
     */
}

