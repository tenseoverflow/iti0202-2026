package ee.taltech.iti0202.weatherapp.port;

import ee.taltech.iti0202.weatherapp.forecast.Forecast;

/**
 * Output port for forecasts.
 * Stores the latest Forecast produced by the core.
 */
public interface OutputPort extends Port<Forecast> {
}

