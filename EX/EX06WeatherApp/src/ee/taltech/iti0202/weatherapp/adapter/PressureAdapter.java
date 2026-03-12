package ee.taltech.iti0202.weatherapp.adapter;

import ee.taltech.iti0202.weatherapp.measurement.PressureMeasurement;

/**
 * Adapter that converts raw pressure data into a PressureMeasurement.
 * <p>
 * The pressure sensor sends values with a fixed offset removed (actual pressure - 10_000).
 * This adapter restores the real pressure value and produces a domain measurement object.
 */
public class PressureAdapter implements RawDataAdapter<Integer, PressureMeasurement> {
    private static final int OFFSET = 10_000;

    /**
     * Adapt the raw pressure by adding back the fixed offset.
     *
     * @param input pressure value received from the sensor with the offset removed
     * @return pressure measurement containing the actual pressure value
     */
    @Override
    public PressureMeasurement adapt(Integer input) {
        return new PressureMeasurement(input + 10000);
    }
}

