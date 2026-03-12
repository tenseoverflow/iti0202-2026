package ee.taltech.iti0202.weatherapp.adapter;

import ee.taltech.iti0202.weatherapp.measurement.HumidityMeasurement;

/**
 * Adapter that converts raw humidity data (reversed string) into a HumidityMeasurement (integer).
 * <p>
 * The humidity sensor sends values as a reversed numeric string (e.g. "05" represents 50).
 * This adapter restores the original value and produces a domain measurement object.
 */
public class HumidityAdapter implements RawDataAdapter<String, HumidityMeasurement> {

    /**
     * Convert the raw humidity reading into a domain measurement.
     * Reverse the raw string and parse it into an integer.
     *
     * @param input reversed numeric string received from the humidity sensor
     * @return humidity measurement containing the decoded value
     */
    @Override
    public HumidityMeasurement adapt(String input) {
        var newStringBuilder = new StringBuilder(input);

        var measurmentReversed = newStringBuilder.reverse().toString();

        return new HumidityMeasurement(Integer.parseInt(measurmentReversed));
    }
}

