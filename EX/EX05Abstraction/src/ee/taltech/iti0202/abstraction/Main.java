package ee.taltech.iti0202.abstraction;


import ee.taltech.iti0202.abstraction.data.Data;
import ee.taltech.iti0202.abstraction.encryptor.CustomEncryptor;
import ee.taltech.iti0202.abstraction.encryptor.Encryptor;
import ee.taltech.iti0202.abstraction.encryptor.EncryptorFactory;
import ee.taltech.iti0202.abstraction.scanner.AdvancedThreatScanner;
import ee.taltech.iti0202.abstraction.scanner.Scanner;
import ee.taltech.iti0202.abstraction.scanner.ScannerFactory;
import ee.taltech.iti0202.abstraction.scanner.ThreatScanner;
import ee.taltech.iti0202.abstraction.storage.AwsStorage;
import ee.taltech.iti0202.abstraction.storage.SftpStorage;
import ee.taltech.iti0202.abstraction.storage.Storage;
import ee.taltech.iti0202.abstraction.storage.StorageFactory;
import ee.taltech.iti0202.abstraction.storage.WebDavStorage;

import java.util.List;
import java.util.Map;

/**
 * Entry point that demonstrates how to use the service.
 * The class wires together factories and implementations, then uploads a few sample records.
 */
public class Main {

    public static void main(String[] args) {
        // We start from bottom up creating the low-level dependencies first.

        // Storages
        final Storage aws = new AwsStorage();
        final Storage sftp = new SftpStorage();
        final Storage webDav = new WebDavStorage();

        // Scanners
        final Scanner threatScanner = new ThreatScanner();
        final Scanner advancedScanner = new AdvancedThreatScanner();

        // Encryptor
        final Encryptor customEncryptor = new CustomEncryptor();

        // And then we inject them into higher-level components of our system.

        // Factories
        final StorageFactory storageFactory = new StorageFactory(aws, sftp, webDav);
        final ScannerFactory scannerFactory = new ScannerFactory(threatScanner, advancedScanner);
        final EncryptorFactory encryptorFactory = new EncryptorFactory(customEncryptor);

        // And finally into the Service
        final Service service = new Service(storageFactory, scannerFactory, encryptorFactory);

        // If you later need to add any new Storages, Scanners or Encryptors,
        // you can simply implement and inject them as the ones above.
        // The service is abstract enough to handle any Storage-Scanner-Encryptor trio.

        // The architecture of this service follows two key design principles:
        //
        // 1. Dependency Injection:
        //    Rather than having components create their dependencies internally,
        //    we create them externally and pass them in. This makes our code more
        //    modular, easier to test, and allows us to swap implementations without
        //    changing the consuming code.
        //
        // 2. Dependency Inversion:
        //    High-level components depend on abstractions (interface / abstract class)
        //    rather than concrete implementations. This is evident in the Service class
        //    where uploadClientData works with Storage, Scanner, and Encryptor without
        //    knowing how they actually work internally.
        //
        // These principles together create a loosely coupled system where components
        // can be developed, tested, and maintained independently. New implementations
        // of any component can be added without modifying existing code, making the
        // system both stable and extensible.

        // In real-world applications, developers rarely implement dependency injection manually
        // as shown in this example. Instead, they use frameworks like Spring to automate the
        // injection process. The manual approach shown here helps understand the core concepts,
        // but in production systems, frameworks significantly reduce boilerplate code and provide
        // more robust dependency management.

        // Example
        final Data data = Data.create("example", "task creator", "Lorem ipsum");
        final Map<String, String> credentials =
                Map.of("accessKeyId", "value1", "secretAccessKey", "value2", "bucketName",
                        "value3"); // These credentials are used with the AwsStorage.

        service.uploadClientData(credentials, List.of(data));

        // Checking that the data was saved
        System.out.println(((AwsStorage) aws).getBucket()); // {aws-object-0=some_encrypted_text}
        final String encryptedText = ((AwsStorage) aws).getBucket().get("aws-object-0");
        // name, owner, and content should be the same
        System.out.println(((CustomEncryptor) customEncryptor).decrypt(encryptedText));
    }
}

