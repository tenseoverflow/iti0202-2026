package ee.taltech.iti0202.weatherapp;

import ee.taltech.iti0202.weatherapp.adapter.HumidityAdapter;
import ee.taltech.iti0202.weatherapp.adapter.PressureAdapter;
import ee.taltech.iti0202.weatherapp.adapter.TemperatureAdapter;
import ee.taltech.iti0202.weatherapp.forecast.ForecastSystem;
import ee.taltech.iti0202.weatherapp.forecast.aggregator.Aggregator;
import ee.taltech.iti0202.weatherapp.forecast.aggregator.SimplePortAggregator;
import ee.taltech.iti0202.weatherapp.forecast.engine.NaiveForecastEngine;
import ee.taltech.iti0202.weatherapp.measurement.HumidityMeasurement;
import ee.taltech.iti0202.weatherapp.measurement.PressureMeasurement;
import ee.taltech.iti0202.weatherapp.measurement.TemperatureMeasurement;
import ee.taltech.iti0202.weatherapp.port.InputPort;
import ee.taltech.iti0202.weatherapp.port.InputPortImpl;
import ee.taltech.iti0202.weatherapp.port.OutputPort;
import ee.taltech.iti0202.weatherapp.port.OutputPortImpl;
import ee.taltech.iti0202.weatherapp.sensor.FahrenheitTemperatureSensor;
import ee.taltech.iti0202.weatherapp.sensor.OffsetPressureSensor;
import ee.taltech.iti0202.weatherapp.sensor.ReversedStringHumiditySensor;

import java.util.List;

public class Main {

    /**
     * You don't need to change here anything.
     * It is only for local testing.
     *
     * @param args not used
     */
    static void main(final String[] args) {
        final FahrenheitTemperatureSensor temperatureSensor = new FahrenheitTemperatureSensor();
        final ReversedStringHumiditySensor humiditySensor = new ReversedStringHumiditySensor();
        final OffsetPressureSensor pressureSensor = new OffsetPressureSensor();

        final TemperatureAdapter temperatureAdapter = new TemperatureAdapter();
        final HumidityAdapter humidityAdapter = new HumidityAdapter();
        final PressureAdapter pressureAdapter = new PressureAdapter();

        final InputPort<TemperatureMeasurement> temperaturePort = new InputPortImpl<>();
        final InputPort<HumidityMeasurement> humidityPort = new InputPortImpl<>();
        final InputPort<PressureMeasurement> pressurePort = new InputPortImpl<>();
        final OutputPort outputPort = new OutputPortImpl();

        final Aggregator aggregator = new SimplePortAggregator(temperaturePort, humidityPort, pressurePort);

        final NaiveForecastEngine forecastEngine = new NaiveForecastEngine(aggregator);
        final ForecastSystem system = new ForecastSystem(forecastEngine, outputPort);

        // temperature in celsius
        final List<Integer> temperatureData = List.of(19, 20, 21, 22, 21);
        // humidity is in range 0 to 100
        final List<Integer> humidityData = List.of(87, 92, 89, 93, 90);
        // pressure in millibars
        final List<Integer> pressureData = List.of(1013, 1010, 1016, 1015, 1018);

        for (int i = 0; i < 5; i++) {
            // Sensors produce weird data
            final var rawTemp = temperatureSensor.readData(temperatureData.get(i));
            final var rawHumidity = humiditySensor.readData(humidityData.get(i));
            final var rawPressure = pressureSensor.readData(pressureData.get(i));

            System.out.println("rawTemp = " + rawTemp);

            // Adapters normalise the data
            final var temp = temperatureAdapter.adapt(rawTemp);
            final var humidity = humidityAdapter.adapt(rawHumidity);
            final var pressure = pressureAdapter.adapt(rawPressure);

            System.out.println("temp = " + temp);

            // Write normalized data to input ports
            temperaturePort.writeTo(temp);
            humidityPort.writeTo(humidity);
            pressurePort.writeTo(pressure);
        }

        // Trigger forecast calculation
        system.forecast();

        // Print the data from the output port
        final var forecast = outputPort.readFrom();
        System.out.println(forecast.temperature()); // 20
        System.out.println(forecast.humidity());    // 90
        System.out.println(forecast.pressure());    // 1013
    }
}
