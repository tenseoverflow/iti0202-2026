package ee.taltech.iti0202.notification.channel;

import java.util.logging.Logger;

/**
 * SMS delivery channel.
 *
 * <p>Sends messages via SMS and logs the operation
 * using Java's built-in {@link Logger}.</p>
 */
public class SmsChannel implements MessageChannel {

    private static final Logger LOGGER = Logger.getLogger(SmsChannel.class.getName());
    private static final int MAX_PREVIEW_LENGTH = 40;

    /**
     * Sends an SMS message to the recipient.
     * Logs the operation with a truncated message preview.
     *
     * @param recipient the phone number of the recipient
     * @param message   the message content
     */
    @Override
    public void send(String recipient, String message) {
        String preview = message.length() > MAX_PREVIEW_LENGTH
                ? message.substring(0, MAX_PREVIEW_LENGTH) + "..."
                : message;
        LOGGER.info("Sending SMS to " + recipient + ": " + preview);
    }

    /**
     * Returns the channel type identifier.
     *
     * @return "SMS"
     */
    @Override
    public String getChannelType() {
        return "SMS";
    }
}
