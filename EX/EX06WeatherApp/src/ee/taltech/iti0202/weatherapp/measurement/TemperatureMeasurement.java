package ee.taltech.iti0202.weatherapp.measurement;

/**
 * Temperature measurement in degrees Celsius.
 *
 * The core system operates exclusively in Celsius
 * regardless of how external sensors represent temperature.
 */
public record TemperatureMeasurement(
        int temperature
) implements Measurement {
}

