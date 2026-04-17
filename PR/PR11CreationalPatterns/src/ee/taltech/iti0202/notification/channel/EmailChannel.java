package ee.taltech.iti0202.notification.channel;

import java.util.logging.Logger;

/**
 * Email delivery channel.
 *
 * <p>Sends messages via email and logs the operation
 * using Java's built-in {@link Logger}.</p>
 */
public class EmailChannel implements MessageChannel {

    private static final Logger LOGGER = Logger.getLogger(EmailChannel.class.getName());
    private static final int MAX_PREVIEW_LENGTH = 30;

    /**
     * Sends an email message to the recipient.
     * Logs the operation with a truncated message preview.
     *
     * @param recipient the email address of the recipient
     * @param message   the message content
     */
    @Override
    public void send(String recipient, String message) {
        String preview = message.length() > MAX_PREVIEW_LENGTH
                ? message.substring(0, MAX_PREVIEW_LENGTH) + "..."
                : message;
        LOGGER.info("Sending email to " + recipient + ": " + preview);
    }

    /**
     * Returns the channel type identifier.
     *
     * @return "EMAIL"
     */
    @Override
    public String getChannelType() {
        return "EMAIL";
    }
}
