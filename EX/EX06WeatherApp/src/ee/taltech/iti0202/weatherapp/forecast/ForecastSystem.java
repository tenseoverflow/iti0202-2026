package ee.taltech.iti0202.weatherapp.forecast;

import ee.taltech.iti0202.weatherapp.forecast.engine.ForecastEngine;
import ee.taltech.iti0202.weatherapp.port.OutputPort;

/**
 * Application core that coordinates forecasting.
 * The system delegates calculations to a ForecastEngine and writes the result to an OutputPort.
 */
public class ForecastSystem {

    ForecastEngine engine;
    OutputPort outputPort;

    /**
     * Create the forecast system.
     *
     * @param engine     forecast engine that performs calculations
     * @param outputPort output port where the resulting forecast is written
     */
    public ForecastSystem(ForecastEngine engine, OutputPort outputPort) {
        this.engine = engine;
        this.outputPort = outputPort;
    }

    /**
     * Run the forecasting pipeline: invoke the engine and write the produced forecast to the output port.
     */
    public void forecast() {
        Forecast forecast = engine.forecast();

        outputPort.writeTo(forecast);
    }
}

