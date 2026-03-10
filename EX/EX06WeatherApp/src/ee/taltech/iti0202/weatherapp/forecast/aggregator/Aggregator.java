package ee.taltech.iti0202.weatherapp.forecast.aggregator;

import ee.taltech.iti0202.weatherapp.forecast.engine.EngineInput;

import java.util.List;

/**
 * Collects synchronized input data for the forecast engine.
 * Implementations buffer incoming measurements and provide them
 * to the engine in batches.
 */
public interface Aggregator {

    /**
     * Return all currently buffered inputs and clear the internal buffer.
     * The returned list is a snapshot of the data available at the time of the call.
     *
     * @return list of collected engine inputs
     */
    List<EngineInput> getData();
}

