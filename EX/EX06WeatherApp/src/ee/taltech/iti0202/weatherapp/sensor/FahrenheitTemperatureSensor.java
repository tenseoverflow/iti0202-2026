package ee.taltech.iti0202.weatherapp.sensor;

/**
 * Temperature sensor that converts a raw sample from Celsius to Fahrenheit.
 * This is a "raw data producer" in the pipeline. The value produced by this sensor is later
 * converted back to a TemperatureMeasurement by TemperatureAdapter.
 */
public class FahrenheitTemperatureSensor implements Sensor<Integer> {

    /**
     * Convert the provided temperature sample from Celsius to Fahrenheit.
     *
     * @param data temperature in Celsius
     * @return temperature in Fahrenheit (fractional part discarded due to integer division)
     */
    @Override
    public Integer readData(int data) {
        // TODO solution goes here.
        return 0;
    }
}

