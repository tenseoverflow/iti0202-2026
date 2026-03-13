package ee.taltech.iti0202.weatherapp.forecast.engine;

import ee.taltech.iti0202.weatherapp.forecast.Forecast;
import ee.taltech.iti0202.weatherapp.forecast.aggregator.Aggregator;

import java.util.List;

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

        super(aggregator);
    }

    /**
     * Produce a Forecast based on arithmetic means of the aggregated inputs.
     *
     * @return forecast with average temperature, humidity and pressure.
     * @throws RuntimeException if the aggregator returns an empty list.
     */
    @Override
    public Forecast forecast() throws RuntimeException {
        List<EngineInput> engineInputList = aggregator.getData();

        if (engineInputList.isEmpty()) {
            throw new RuntimeException("Empty list");
        }

        int count = 0;
        int averageHumidity = 0;
        int averagePressure = 0;
        int averageTemp = 0;

        for (EngineInput engineInput : engineInputList) {
            averageHumidity += engineInput.humidity();
            averagePressure += engineInput.pressure();
            averageTemp += engineInput.temperature();
            count++;
        }

        averageHumidity /= count;
        averagePressure /= count;
        averageTemp /= count;

        return new Forecast(averageTemp, averageHumidity, averagePressure);
    }
}

