package ee.taltech.iti0202.abstraction.scanner;

import ee.taltech.iti0202.abstraction.data.Data;

/**
 * Scanner that rejects records containing simple threat patterns.
 */
public class ThreatScanner extends BaseScanner {

    /**
     * Perform the simple threat checks.
     * Reject records with owner "hacker", name "malware", or content containing "virus". (case-insensitive)
     *
     * @param data record to validate
     * @return true if no threats are detected, false otherwise
     */
    @Override
    protected boolean doScan(final Data data) {
        // TODO solution goes here.
        return false;
    }
}

