package ee.taltech.iti0202.abstraction.encryptor;


import ee.taltech.iti0202.abstraction.data.Data;

/**
 * Defines how a Data object should be transformed into an encrypted string.
 * Each implementation may use its own encryption or encoding method.
 */
public interface Encryptor {

    /**
     * Encrypt the provided record.
     *
     * @param data data record to encrypt
     * @return encrypted representation
     */
    String encrypt(Data data);
}

