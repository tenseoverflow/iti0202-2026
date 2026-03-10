package ee.taltech.iti0202.weatherapp.measurement;

/**
 * Relative humidity measurement in percentage (0–100).
 */
public record HumidityMeasurement(
        int humidity
) implements Measurement {
}

