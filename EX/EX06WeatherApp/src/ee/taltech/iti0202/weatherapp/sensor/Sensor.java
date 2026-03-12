package ee.taltech.iti0202.weatherapp.sensor;

/**
 * Represents a raw data source in the system.
 * <p>
 * A sensor produces non-normalised values that must be converted by an Adapter
 * into domain-specific Measurement objects before entering the core system.
 *
 * @param <T> type of raw value produced by the sensor
 */
public interface Sensor<T> {

    /**
     * Produce a raw reading based on the provided sample.
     * The meaning of the sample depends on the concrete sensor implementation.
     *
     * @param data sample value provided by the tester/environment
     * @return raw sensor output
     */
    T readData(int data);
}

