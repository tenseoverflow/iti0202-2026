package ee.taltech.iti0202.weatherapp.forecast;

/**
 * Represents the final weather forecast produced by the system.
 * Unlike EngineInput, this is not raw sensor data but the processed
 * result returned to the outside world via the output port.
 */
public record Forecast(
        int temperature,
        int humidity,
        int pressure
) {
}

