package ee.taltech.iti0202.abstraction.scanner;

import ee.taltech.iti0202.abstraction.data.Data;

/**
 * Base implementation that provides common null/field validation before running a concrete scan.
 */
public abstract class BaseScanner implements Scanner {

    /**
     * Run a scan for null/field validation.
     * Any of the fields can't be null.
     * After null scan calls specific scan method.
     *
     * @param data record to validate
     * @return true if the record passes validation and the delegated scan, false otherwise
     */
    @Override
    public boolean scan(final Data data) {
        // Common logic for all scanners.
        if (data == null || data.owner() == null || data.name() == null || data.content() == null || data.id() == null
                || data.priority() == null || data.createdAt() == null) {
            return false;
        }

        return doScan(data);
    }

    /**
     * Perform scanner-specific checks.
     *
     * @param data record to validate
     * @return true if the record passes the checks, false otherwise
     */
    protected abstract boolean doScan(Data data);

    /**
     * Check for simple threat indicators based on record fields.
     * Simple threats:
     * Owner name - "hacker". (must be case-insensitive)
     * Data name - "malware". (must be case-insensitive)
     * Data content contains "virus"
     *
     * @param data record to validate
     * @return true if a simple threat is present, false otherwise
     */
    protected boolean containsSimpleThreats(final Data data) {
        // Pay attention to the "protected" modifier.
        // Why is it used here?
        return data.owner().equalsIgnoreCase("hacker") || data.name().equalsIgnoreCase("malware") || data.content()
                .toLowerCase().contains("virus");
    }
}

