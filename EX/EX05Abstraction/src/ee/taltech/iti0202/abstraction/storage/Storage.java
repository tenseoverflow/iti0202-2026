package ee.taltech.iti0202.abstraction.storage;

/**
 * Upload target for storing encrypted data.
 */
public interface Storage {

    /**
     * Upload the provided data.
     *
     * @param data payload to store
     */
    void upload(String data);
}

