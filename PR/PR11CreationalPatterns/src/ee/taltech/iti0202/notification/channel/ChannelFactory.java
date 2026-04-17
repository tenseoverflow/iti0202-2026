package ee.taltech.iti0202.notification.channel;

/**
 * Factory for creating {@link MessageChannel} instances based on a type string.
 *
 * <p>This class demonstrates the <b>Factory</b> pattern: a single static method
 * encapsulates the decision logic for which concrete channel to instantiate.</p>
 */
public class ChannelFactory {

    /**
     * Creates a {@link MessageChannel} for the given type.
     *
     * <p>Supported types (case-insensitive): "EMAIL", "SMS".</p>
     *
     * @param type the channel type
     * @return a new MessageChannel instance
     * @throws IllegalArgumentException if the type is unknown
     */
    public static MessageChannel getChannel(String type) {
        return switch (type.toLowerCase()) {
            case "email" -> new EmailChannel();
            case "sms" -> new SmsChannel();
            default -> throw new IllegalArgumentException();
        };
    }
}
