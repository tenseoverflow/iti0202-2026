package ee.taltech.iti0202.weatherapp.adapter;

import ee.taltech.iti0202.weatherapp.measurement.TemperatureMeasurement;

/**
 * Adapter that converts raw temperature data (Fahrenheit) into a TemperatureMeasurement (Celsius).
 * <p>
 * Note: integer division is used, therefore the round-trip conversion
 * (Celsius -> Fahrenheit -> Celsius) may not always return the original value, tester knows it.
 */
public class TemperatureAdapter implements RawDataAdapter<Integer, TemperatureMeasurement> {

    /**
     * Convert the raw Fahrenheit reading into a Celsius temperature measurement.
     *
     * @param input temperature value received from the sensor in Fahrenheit
     * @return temperature measurement containing the value in Celsius
     */
    @Override
    public TemperatureMeasurement adapt(final Integer input) {
        return new TemperatureMeasurement((int) ((input - 32) / 1.8));
    }
}

