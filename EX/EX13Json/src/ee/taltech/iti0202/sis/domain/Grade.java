package ee.taltech.iti0202.sis.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a grade for a specific subject.
 */
public class Grade {

    private final String subject;
    private final int value;

    /**
     * Creates a new grade.
     *
     * @param subject the subject name
     * @param value   the grade value (must be between 0 and 5)
     * @throws IllegalArgumentException if subject is null or blank, or if value is not between 0 and 5
     */
    @JsonCreator
    public Grade(@JsonProperty("subject") String subject, @JsonProperty("value") int value) {
        if (subject == null || subject.isBlank()) {
            throw new IllegalArgumentException("Subject cannot be empty.");
        }
        if (value < 0.0 || value > 5.0) {
            throw new IllegalArgumentException("Grade must be between 0.0 and 5.0.");
        }

        this.subject = subject;
        this.value = value;
    }

    /**
     * Gets the subject name.
     *
     * @return the subject name
     */
    public String getSubject() {
        return subject;
    }

    /**
     * Gets the grade value.
     *
     * @return the grade value
     */
    public int getValue() {
        return value;
    }

}
