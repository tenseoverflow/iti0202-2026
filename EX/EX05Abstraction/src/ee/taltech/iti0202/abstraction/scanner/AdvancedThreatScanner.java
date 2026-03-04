package ee.taltech.iti0202.abstraction.scanner;

import ee.taltech.iti0202.abstraction.data.Data;

/**
 * Extended scanner that performs multiple checks such as content length limits and blacklisted terms.
 */
public class AdvancedThreatScanner extends BaseScanner {

    private static final int MAX_CONTENT_LENGTH = 1024;
    private static final String[] BLACKLISTED_TERMS =
            {"password", "secret", "confidential", "private", "credentials", "root", "admin"};

    /**
     * Check for simple threats, content length limit (max 1024 characters), and blacklisted terms in content.
     *
     * @param data record to validate
     * @return true if the record passes all checks, false otherwise
     */
    @Override
    protected boolean doScan(final Data data) {
        String dataLower = data.content().toLowerCase();

        boolean containsTerm = false;
        for (String term : BLACKLISTED_TERMS) {
            if (dataLower.contains(term)) {
                containsTerm = true;
                break;
            }
        }

        return !containsTerm && data.content().length() <= MAX_CONTENT_LENGTH && !this.containsSimpleThreats(data);
    }
}

