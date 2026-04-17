package ee.taltech.iti0202.notification.message;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Represents an immutable email message, constructed via the {@link Builder} pattern.
 *
 * <p>Usage example:</p>
 * <pre>{@code
 * Email email = Email.builder()
 *     .to("student@taltech.ee")
 *     .subject("Welcome")
 *     .body("Hello!")
 *     .priority(Priority.HIGH)
 *     .build();
 * }</pre>
 */
public final class Email {

    /**
     * Default sender address used when no custom {@code from} is specified.
     */
    private static final String DEFAULT_FROM = "noreply@taltech.ee";

    /**
     * Regex pattern for basic email address validation.
     */
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[\\w\\-.]+@([\\w\\-]+\\.)+[\\w\\-]{2,4}$");

    private final String to;
    private final String subject;
    private final String body;
    private final String from;
    private final List<String> cc;
    private final Priority priority;
    private final boolean html;

    private Email(Builder builder) {
        this.to = builder.to;
        this.subject = builder.subject;
        this.body = builder.body;
        this.from = builder.from;
        this.cc = List.copyOf(builder.cc);
        this.priority = builder.priority;
        this.html = builder.html;
    }

    /**
     * Creates a new {@link Builder} instance.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Returns the recipient address.
     *
     * @return the "to" address
     */
    public String getTo() {
        return to;
    }

    /**
     * Returns the email subject.
     *
     * @return the subject
     */
    public String getSubject() {
        return subject;
    }

    /**
     * Returns the email body.
     *
     * @return the body
     */
    public String getBody() {
        return body;
    }

    /**
     * Returns the sender address.
     *
     * @return the "from" address
     */
    public String getFrom() {
        return from;
    }

    /**
     * Returns an unmodifiable view of the CC recipients.
     *
     * @return the CC list
     */
    public List<String> getCc() {
        return Collections.unmodifiableList(cc);
    }

    /**
     * Returns the email priority.
     *
     * @return the priority level
     */
    public Priority getPriority() {
        return priority;
    }

    /**
     * Returns whether the email body is HTML.
     *
     * @return true if HTML body, false if plain text
     */
    public boolean isHtml() {
        return html;
    }

    @Override
    public String toString() {
        return "Email{" + "to='" + to + '\'' + ", subject='" + subject + '\'' + ", from='" + from + '\'' + ", priority="
                + priority + ", html=" + html + ", cc=" + cc + '}';
    }

    /**
     * Builder for constructing {@link Email} instances.
     *
     * <p>Required fields: {@code to}, {@code subject}, {@code body}.
     * All other fields have sensible defaults.</p>
     */
    public static final class Builder {

        private String to;
        private String subject;
        private String body;
        private String from = DEFAULT_FROM;
        private final List<String> cc = new ArrayList<>();
        private Priority priority = Priority.NORMAL;
        private boolean html = false;

        private Builder() {
        }

        /**
         * Sets the recipient email address.
         *
         * @param to the recipient address
         * @return this builder
         * @throws IllegalArgumentException if the email format is invalid
         */
        public Builder to(String to) {
            validateEmail(to);
            this.to = to;
            return this;
        }

        /**
         * Sets the email subject.
         *
         * @param subject the subject line
         * @return this builder
         */
        public Builder subject(String subject) {
            this.subject = subject;
            return this;
        }

        /**
         * Sets the email body.
         *
         * @param body the message body
         * @return this builder
         */
        public Builder body(String body) {
            this.body = body;
            return this;
        }

        /**
         * Sets a custom sender address. Defaults to {@value DEFAULT_FROM}.
         *
         * @param from the sender address
         * @return this builder
         * @throws IllegalArgumentException if the email format is invalid
         */
        public Builder from(String from) {
            validateEmail(from);
            this.from = from;
            return this;
        }

        /**
         * Adds a CC recipient.
         *
         * @param email the CC recipient address
         * @return this builder
         * @throws IllegalArgumentException if the email format is invalid
         */
        public Builder cc(String email) {
            validateEmail(email);
            this.cc.add(email);
            return this;
        }

        /**
         * Sets the email priority. Defaults to {@link Priority#NORMAL}.
         *
         * @param priority the priority level
         * @return this builder
         */
        public Builder priority(Priority priority) {
            this.priority = priority;
            return this;
        }

        /**
         * Sets whether the email body is HTML. Defaults to {@code false}.
         *
         * @param html true for HTML body, false for plain text
         * @return this builder
         */
        public Builder html(boolean html) {
            this.html = html;
            return this;
        }

        /**
         * Builds and returns the {@link Email} instance.
         *
         * @return the constructed email
         * @throws IllegalStateException if required fields (to, subject, body) are missing or empty
         */
        public Email build() {
            if (to == null || to.isBlank()) {
                throw new IllegalStateException();
            }
            if (subject == null || subject.isBlank()) {
                throw new IllegalStateException();
            }
            if (body == null || body.isBlank()) {
                throw new IllegalStateException();
            }

            return new Email(this);
        }

        /**
         * Validates that the given string is a well-formed email address.
         *
         * @param email the email address to validate
         * @throws IllegalArgumentException if the format is invalid
         */
        private void validateEmail(String email) {
            if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
                throw new IllegalArgumentException("Invalid email address: " + email);
            }
        }
    }
}
