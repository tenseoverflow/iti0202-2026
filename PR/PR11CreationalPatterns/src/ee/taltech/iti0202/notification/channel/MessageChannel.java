package ee.taltech.iti0202.notification.channel;

/**
 * Interface for a message delivery channel.
 *
 * <p>Each channel implementation handles the actual sending
 * of a message to the recipient through a specific medium
 * (e.g. email, SMS).</p>
 */
public interface MessageChannel {

    /**
     * Sends a message to the given recipient.
     *
     * @param recipient the recipient address
     * @param message   the message content
     */
    void send(String recipient, String message);

    /**
     * Returns the type identifier of this channel (e.g. "EMAIL", "SMS").
     *
     * @return the channel type string
     */
    String getChannelType();
}
