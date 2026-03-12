package ee.taltech.iti0202.weatherapp.sensor;

/**
 * Humidity sensor that returns the incoming sample as a reversed string.
 */
public class ReversedStringHumiditySensor implements Sensor<String> {

    /**
     * Convert the numeric humidity sample to a string and reverse its character order.
     * Example: input 50 becomes "05".
     *
     * @param data humidity sample as an integer.
     * @return reversed string representation of {@code data}.
     */
    @Override
    public String readData(int data) {
        return new StringBuilder(Integer.toString(data)).reverse().toString();
    }
}

