package ee.taltech.iti0202.weatherapp.port;

import ee.taltech.iti0202.weatherapp.forecast.Forecast;

/**
 * Default implementation of OutputPort.
 * Stores the last produced Forecast. Unlike input ports, output ports do not implement the observer pattern.
 */
public class OutputPortImpl implements OutputPort {

    Forecast lastProducedForecast;

    /**
     * Write data to the port.
     *
     * @param data to be written
     */
    @Override
    public void writeTo(final Forecast data) {
        lastProducedForecast = data;
    }

    /**
     * Read data from the port.
     *
     * @return previously written data.
     */
    @Override
    public Forecast readFrom() {
        return lastProducedForecast;
    }
}

