package ee.taltech.iti0202.abstraction;

import ee.taltech.iti0202.abstraction.data.Data;
import ee.taltech.iti0202.abstraction.encryptor.Encryptor;
import ee.taltech.iti0202.abstraction.encryptor.EncryptorFactory;
import ee.taltech.iti0202.abstraction.scanner.Scanner;
import ee.taltech.iti0202.abstraction.scanner.ScannerFactory;
import ee.taltech.iti0202.abstraction.storage.Storage;
import ee.taltech.iti0202.abstraction.storage.StorageFactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;


/**
 * Service that validates, encrypts, and uploads client data to the selected storage.
 */
public class Service {

    private final StorageFactory storageFactory;
    private final ScannerFactory scannerFactory;
    private final EncryptorFactory encryptorFactory;

    private boolean inProduction = false;

    public Service(final StorageFactory storageFactory, final ScannerFactory scannerFactory,
                   final EncryptorFactory encryptorFactory) {
        this.storageFactory = storageFactory;
        this.scannerFactory = scannerFactory;
        this.encryptorFactory = encryptorFactory;
    }

    /**
     * Validate, encrypt, and upload the provided data records.
     * The method perform the following steps:
     * - Select a storage implementation based on the provided credentials.
     * - Select a scanner based on the current environment mode (inProduction).
     * - Reject the whole batch if any record fails the security scan.
     * - Sort records so that higher-priority items are uploaded first.
     * - Encrypt each record and uploads the encrypted payload.
     *
     * @param credentials map of credentials used to select the target storage
     * @param dataList    list of Data records to process; this list is not modified by the method
     * @throws IllegalStateException if at least one record fails the security scan
     */
    public void uploadClientData(final Map<String, String> credentials, final List<Data> dataList)
            throws IllegalStateException {
        final Storage storage = storageFactory.getStorage(credentials);
        final Scanner scanner = scannerFactory.getScanner(inProduction);
        final Encryptor encryptor = encryptorFactory.getEncryptor();

        for (final Data data : dataList) {
            if (!scanner.scan(data)) {
                throw new IllegalStateException("Data contains a threat!");
            }
        }

        // Sort data by priority before uploading.
        final List<Data> sortedData = new ArrayList<>(dataList);
        Collections.sort(sortedData);

        for (final Data data : sortedData) {
            System.out.println("Data was uploaded: " + data);
            storage.upload(encryptor.encrypt(data));
        }

    }

    /**
     * Set the operating mode used when choosing the scanner.
     *
     * @param value true to use production scanner selection, false to use development scanner selection
     */
    public void setInProduction(final boolean value) {
        inProduction = value;
    }
}

