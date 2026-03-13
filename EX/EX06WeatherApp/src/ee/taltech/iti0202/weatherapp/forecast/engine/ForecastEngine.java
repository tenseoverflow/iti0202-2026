package ee.taltech.iti0202.weatherapp.forecast.engine;

import ee.taltech.iti0202.weatherapp.forecast.Forecast;
import ee.taltech.iti0202.weatherapp.forecast.aggregator.Aggregator;

/**
 * Base class for all forecast engines.
 * <p>
 * The engine retrieves aggregated measurement data from the Aggregator and produces a Forecast.
 * <p>
 * The aggregator acts as a buffered data source — each forecast call consumes
 * the currently available data batch.
 */
public abstract class ForecastEngine {

    protected final Aggregator aggregator;


    protected ForecastEngine(final Aggregator aggregator) {
        this.aggregator = aggregator;
    }

    /**
     * Produces a forecast using currently available aggregated data.
     *
     * @return calculated weather forecast
     */
    public abstract Forecast forecast();
}

