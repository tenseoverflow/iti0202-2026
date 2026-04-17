package ee.taltech.iti0202.notification.client;

import ee.taltech.iti0202.notification.channel.EmailChannel;
import ee.taltech.iti0202.notification.channel.MessageChannel;
import ee.taltech.iti0202.notification.message.Email;
import ee.taltech.iti0202.notification.message.Priority;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Email notification client.
 *
 * <p>Extends {@link Client} to provide email-specific behavior:
 * email address validation, HTML message formatting,
 * CC recipient management, and priority settings.</p>
 *
 * <p>This client uses the {@link Email.Builder} to construct
 * structured email messages before sending.</p>
 */
public class EmailClient extends Client {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[\\w\\-.]+@([\\w\\-]+\\.)+[\\w\\-]{2,4}$");

    private final List<String> ccRecipients = new ArrayList<>();
    private Priority priority = Priority.NORMAL;

    /**
     * Adds a CC recipient for subsequent notifications.
     *
     * @param email the CC email address
     * @throws IllegalArgumentException if the email format is invalid
     */
    public void addCc(String email) {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Invalid CC email: " + email);
        }
        ccRecipients.add(email);
    }

    /**
     * Sets the priority level for subsequent notifications.
     *
     * @param priority the priority to use
     */
    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    /**
     * Returns the current priority setting.
     *
     * @return the priority
     */
    public Priority getPriority() {
        return priority;
    }

    /**
     * Returns a copy of the current CC recipients list.
     *
     * @return the CC recipients
     */
    public List<String> getCcRecipients() {
        return new ArrayList<>(ccRecipients);
    }

    @Override
    protected MessageChannel createChannel() {
        return new EmailChannel();
    }

    @Override
    protected void validateRecipient(String recipient) {
        if (recipient == null || recipient.isBlank() || !EMAIL_PATTERN.matcher(recipient).matches()) {
            throw new IllegalArgumentException("Invalid email address: " + recipient);
        }
    }

    /**
     * Formats the message using the {@link Email.Builder}.
     *
     * <p>Builds a structured {@link Email} object with the current priority
     * and CC settings, then returns the body wrapped in HTML tags.</p>
     *
     * @param message the raw message text
     * @return the HTML-formatted email body
     */
    @Override
    protected String formatMessage(String message) {
        Email.Builder buildy = Email.builder();

        ccRecipients.forEach(buildy::cc);

        Email emaily = buildy.html(true).to(ccRecipients.getFirst()).priority(priority).body(message).build();

        return "<html><body><p>" + emaily.getBody() + "</p></body></html>";
    }
}
