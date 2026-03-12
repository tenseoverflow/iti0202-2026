package ee.taltech.iti0202.weatherapp.sensor;

/**
 * Pressure sensor that simulates a hardware device which reports pressure
 * relative to a baseline. The sensor subtracts 10_000 from the provided sample.
 * <p>
 * The original value is later restored by PressureAdapter.
 */
public class OffsetPressureSensor implements Sensor<Integer> {

    /**
     * Subtract 10_000 from the provided pressure sample.
     *
     * @param data pressure sample in millibars
     * @return the processed pressure value with the offset applied (sample - 10_000)
     */
    @Override
    public Integer readData(int data) {
        return data - 10_000;
    }
}

