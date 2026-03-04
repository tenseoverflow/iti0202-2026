package ee.taltech.iti0202.abstraction.scanner;

/**
 * Factory that returns an appropriate scanner based on provided information.
 */
public class ScannerFactory {

    private final Scanner threatScanner;
    private final Scanner advancedScanner;

    public ScannerFactory(final Scanner threatScanner, final Scanner advancedScanner) {
        this.threatScanner = threatScanner;
        this.advancedScanner = advancedScanner;
    }

    /**
     * Return the appropriate scanner based on the environment.
     * In production mode, return the ThreatScanner for stable, tested scanning.
     * In development mode, return the AdvancedThreatScanner for more comprehensive checks.
     *
     * @param inProduction true for production environment, false for development environment
     * @return selected scanner
     */
    public Scanner getScanner(final boolean inProduction) {
        return inProduction ? threatScanner : advancedScanner;
    }
}

