package ee.taltech.iti0202.abstraction.scanner;

import ee.taltech.iti0202.abstraction.data.Data;

/**
 * Perform validation and security checks on data records.
 */
public interface Scanner {

    /**
     * Scan the provided record and returns whether it is safe to process.
     *
     * @param data record to validate
     * @return true if the record is acceptable, false otherwise
     */
    boolean scan(Data data);
}

