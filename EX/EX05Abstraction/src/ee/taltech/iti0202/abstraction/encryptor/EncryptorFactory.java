package ee.taltech.iti0202.abstraction.encryptor;

/**
 * Factory responsible for providing an Encryptor.
 */
public class EncryptorFactory {

    private final Encryptor customEncryptor;

    public EncryptorFactory(final Encryptor customEncryptor) {
        this.customEncryptor = customEncryptor;
    }

    /**
     * Return the encryptor instance used by the service.
     *
     * @return encryptor implementation
     */
    public Encryptor getEncryptor() {
        // TODO solution goes here.
        return null;
    }
}

