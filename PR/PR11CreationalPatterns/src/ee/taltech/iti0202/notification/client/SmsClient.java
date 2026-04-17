package ee.taltech.iti0202.notification.client;

import ee.taltech.iti0202.notification.channel.MessageChannel;
import ee.taltech.iti0202.notification.channel.SmsChannel;

import java.util.regex.Pattern;

/**
 * SMS notification client.
 *
 * <p>Extends {@link Client} to provide SMS-specific behavior:
 * phone number validation, HTML tag stripping, and message
 * truncation to the SMS character limit.</p>
 */
public class SmsClient extends Client {

    /**
     * Maximum allowed length for an SMS message.
     */
    private static final int MAX_SMS_LENGTH = 160;

    /**
     * Pattern for validating phone numbers (must start with +, followed by digits).
     */
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\+\\d+$");

    /**
     * Pattern for matching HTML tags.
     */
    private static final Pattern HTML_TAG_PATTERN = Pattern.compile("<[^>]*>");

    /**
     * Suffix appended to truncated messages.
     */
    private static final String TRUNCATION_SUFFIX = "...";

    @Override
    protected MessageChannel createChannel() {
        return new SmsChannel();
    }

    @Override
    protected void validateRecipient(String recipient) {
        if (recipient == null || !PHONE_PATTERN.matcher(recipient).matches()) {
            throw new IllegalArgumentException("Invalid phone address: " + recipient);
        }
    }

    /**
     * Formats the message for SMS delivery.
     *
     * <p>Strips any HTML tags from the input and truncates the result
     * to {@value MAX_SMS_LENGTH} characters. If truncation occurs,
     * "..." is appended.</p>
     *
     * @param message the raw message text
     * @return the cleaned and possibly truncated message
     */
    @Override
    protected String formatMessage(String message) {
        message = message.replaceAll(HTML_TAG_PATTERN.pattern(), "");

        if (message.length() > MAX_SMS_LENGTH) {
            return message.substring(0, MAX_SMS_LENGTH - 3) + TRUNCATION_SUFFIX;
        } else {
            return message;
        }
    }
}
