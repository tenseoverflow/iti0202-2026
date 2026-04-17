package ee.taltech.iti0202.notification.client;

import ee.taltech.iti0202.notification.channel.MessageChannel;

/**
 * Abstract base class for notification clients.
 *
 * <p>This class demonstrates the <b>Factory Method</b> pattern combined with
 * the <b>Template Method</b> pattern. The {@link #sendNotification} method
 * defines the fixed algorithm (validate, format, create channel, send),
 * while subclasses provide the varying parts through factory and hook methods.</p>
 *
 * <p>Subclasses must implement:</p>
 * <ul>
 *   <li>{@link #createChannel()} — decides which channel to create (factory method)</li>
 *   <li>{@link #validateRecipient(String)} — validates the recipient format</li>
 * </ul>
 *
 * <p>Subclasses may override:</p>
 * <ul>
 *   <li>{@link #formatMessage(String)} — transforms the message before sending</li>
 * </ul>
 */
public abstract class Client {

    /**
     * Factory method — subclasses decide which {@link MessageChannel} to create.
     *
     * @return a new MessageChannel instance
     */
    protected abstract MessageChannel createChannel();

    /**
     * Validates the recipient address format.
     * Subclasses implement format-specific validation (e.g. email regex, phone format).
     *
     * @param recipient the recipient address to validate
     * @throws IllegalArgumentException if the recipient format is invalid
     */
    protected abstract void validateRecipient(String recipient);

    /**
     * Formats the message before sending.
     * Default implementation returns the message unchanged.
     * Subclasses can override to apply transformations (e.g. HTML wrapping, truncation).
     *
     * @param message the raw message
     * @return the formatted message
     */
    protected String formatMessage(String message) {
        return message;
    }

    /**
     * Template method: validates the recipient, formats the message,
     * creates the appropriate channel, and sends.
     *
     * <p>This method is {@code final} — subclasses customize behavior
     * by overriding the factory and hook methods, not the algorithm itself.</p>
     *
     * @param recipient the recipient address
     * @param message   the message to send
     */
    public final void sendNotification(String recipient, String message) {
        validateRecipient(recipient);

        message = formatMessage(message);

        var channel = createChannel();

        channel.send(recipient, message);
    }
}
