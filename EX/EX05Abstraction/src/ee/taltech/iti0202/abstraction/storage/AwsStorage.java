package ee.taltech.iti0202.abstraction.storage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * AWS-like bucket storage.
 * Each uploaded payload is stored under an auto-generated key.
 */
public class AwsStorage implements Storage {

    private final Map<String, String> bucket = new HashMap<>();

    /**
     * Store the payload under a generated object key.
     * Format: "aws-object-{n}", where n starts from 0 and
     * increases by 1 for each uploaded object.
     *
     * @param data payload to store in the bucket
     */
    @Override
    public void upload(final String data) {
        bucket.put("aws-object-" + bucket.size(), data);
    }

    /**
     * Return an unmodifiable view of the stored objects
     * Used only for testing - DO NOT MODIFY!
     *
     * @return map containing object keys and their stored payloads
     */
    public Map<String, String> getBucket() {
        return Collections.unmodifiableMap(bucket);
    }
}

