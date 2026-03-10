package ee.taltech.iti0202.weatherapp.forecast.engine;

import ee.taltech.iti0202.weatherapp.forecast.Forecast;
import ee.taltech.iti0202.weatherapp.forecast.aggregator.Aggregator;

/**
 * A simple forecast engine that produces a forecast by taking arithmetic averages of the collected measurements.
 * It pulls data from the provided Aggregator. If no data is available, an exception is thrown.
 */
public class NaiveForecastEngine extends ForecastEngine {

    /**
     * Create the engine using the given aggregator as its input source.
     * Hint: the engine cannot work without an aggregator.
     *
     * @param aggregator source of measurement data
     */
    public NaiveForecastEngine(Aggregator aggregator) {
        // TODO solution goes here.

        // Replace null with something meaningful
        super(null);
    }

    /**
     * Produce a Forecast based on arithmetic means of the aggregated inputs.
     *
     * @return forecast with average temperature, humidity and pressure.
     * @throws RuntimeException if the aggregator returns an empty list.
     */
    @Override
    public Forecast forecast() throws RuntimeException {
        // TODO solution go here.
        throw new RuntimeException("Not supported yet.");
    }
}

