package ee.taltech.iti0202.abstraction.storage;

import java.util.Map;

/**
 * Factory that selects a storage implementation based on the provided credential map.
 */
public class StorageFactory {

    private final Storage awsStorage;
    private final Storage sftpStorage;
    private final Storage webDavStorage;

    public StorageFactory(final Storage awsStorage, final Storage sftpStorage, final Storage webDavStorage) {
        this.awsStorage = awsStorage;
        this.sftpStorage = sftpStorage;
        this.webDavStorage = webDavStorage;
    }

    /**
     * Select a storage implementation by checking which expected credential fields are present.
     * AwsStorage - "accessKeyId", "secretAccessKey", "bucketName".
     * SftpStorage - "host", "port", "username", "password", "remotePath".
     * WebDavStorage - "url", "username", "password", "folderPath".
     *
     * @param credentials map of credentials to check
     * @return matching storage implementation
     * @throws IllegalStateException if credentials do not match any supported storage type
     */
    public Storage getStorage(final Map<String, String> credentials) {
        if (credentials.containsKey("accessKeyId") && credentials.containsKey("secretAccessKey")
                && credentials.containsKey("bucketName")) {
            return awsStorage;
        } else if (credentials.containsKey("host") && credentials.containsKey("port") && credentials.containsKey(
                "username") && credentials.containsKey("password") && credentials.containsKey("remotePath")) {
            return sftpStorage;
        } else if (credentials.containsKey("url") && credentials.containsKey("username") && credentials.containsKey(
                "password") && credentials.containsKey("folderPath")) {
            return webDavStorage;
        } else {
            throw new IllegalStateException("Unsupported storage type: missing required credential fields");
        }
    }
}

