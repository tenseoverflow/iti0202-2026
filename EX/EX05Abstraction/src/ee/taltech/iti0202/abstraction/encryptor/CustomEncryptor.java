package ee.taltech.iti0202.abstraction.encryptor;

import ee.taltech.iti0202.abstraction.data.Data;
import ee.taltech.iti0202.abstraction.data.Priority;

import java.time.LocalDateTime;
import java.util.Base64;
import java.util.UUID;

/**
 * Encryptor implementation.
 */
public class CustomEncryptor implements Encryptor {

    private static final int SHIFT = 3;
    private static final String SEPARATOR = "::";

    /**
     * Encrypt the given data record all Data fields using "::",
     * apply a Caesar cipher with a shift of 3 to each character,
     * then encode the result using Base64.
     *
     * @param data data record to encrypt
     * @return encrypted string
     */
    @Override
    public String encrypt(final Data data) {

        String dataGot =
                data.id() + SEPARATOR + data.name() + SEPARATOR + data.owner() + SEPARATOR + data.content() + SEPARATOR
                        + data.createdAt() + SEPARATOR + data.priority();

        StringBuilder encrypted = new StringBuilder(dataGot);

        for (int i = 0; i < encrypted.length(); i++) {
            encrypted.setCharAt(i, (char) (encrypted.charAt(i) + SHIFT));
        }

        return Base64.getEncoder().encodeToString(encrypted.toString().getBytes());

    }

    /**
     * Restore a Data object from an encrypted string.
     * Used only for testing - DO NOT MODIFY!
     * <p>
     * The method:
     * - decodes Base64
     * - reverses the Caesar cipher shift (-3)
     * - parses the fields separated by "::"
     *
     * @param encryptedData encrypted string created by encrypt
     * @return decrypted Data object
     * @throws IllegalStateException if the encoded data cannot be parsed into a valid Data record
     */
    public Data decrypt(final String encryptedData) {
        byte[] decodedBytes = Base64.getDecoder().decode(encryptedData);
        final String decoded = new String(decodedBytes);

        final StringBuilder decrypted = new StringBuilder();
        for (char c : decoded.toCharArray()) {
            decrypted.append((char) (c - SHIFT));
        }

        final String[] parts = decrypted.toString().split(SEPARATOR);
        if (parts.length != 6) {
            throw new IllegalStateException("wrong split");
        }

        return new Data(UUID.fromString(parts[0]), parts[1], parts[2], parts[3], LocalDateTime.parse(parts[4]),
                Priority.valueOf(parts[5]));
    }
}

