package ee.taltech.iti0202.weatherapp.measurement;

/**
 * Atmospheric pressure measurement in millibars.
 */
public record PressureMeasurement(
        int pressure
) implements Measurement {
}

