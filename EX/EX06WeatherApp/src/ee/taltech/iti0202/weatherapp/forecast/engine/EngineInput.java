package ee.taltech.iti0202.weatherapp.forecast.engine;

/**
 * Immutable input data for the forecast engine.
 *
 * @param temperature air temperature in Celsius
 * @param humidity relative humidity
 * @param pressure atmospheric pressure
 */
public record EngineInput(
        int temperature,
        int humidity,
        int pressure
) {
}

