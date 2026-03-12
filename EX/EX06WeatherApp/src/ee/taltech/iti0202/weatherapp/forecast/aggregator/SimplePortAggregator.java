package ee.taltech.iti0202.weatherapp.forecast.aggregator;

import ee.taltech.iti0202.weatherapp.forecast.engine.EngineInput;
import ee.taltech.iti0202.weatherapp.measurement.HumidityMeasurement;
import ee.taltech.iti0202.weatherapp.measurement.PressureMeasurement;
import ee.taltech.iti0202.weatherapp.measurement.TemperatureMeasurement;
import ee.taltech.iti0202.weatherapp.observer.Observer;
import ee.taltech.iti0202.weatherapp.port.InputPort;

import java.util.List;

/**
 * Aggregator that listens to three input ports (temperature, humidity, pressure) and groups
 * their latest values into EngineInput objects.
 * <p>
 * The class is both an Aggregator (data source for the engine) and an Observer
 * (it reacts to new data arriving to any of the ports).
 */
public class SimplePortAggregator implements Aggregator, Observer {

    InputPort<TemperatureMeasurement> temperatureMeasurementInputPort;
    InputPort<HumidityMeasurement> humidityMeasurementInputPort;
    InputPort<PressureMeasurement> pressureMeasurementInputPort;

    /**
     * Construct an aggregator bound to the three input ports.
     * <p>
     * The aggregator registers itself as an observer on all provided ports
     * so that onDataAvailable() is called when any port receives new data.
     *
     * @param temperaturePort port providing temperature measurements
     * @param humidityPort    port providing humidity measurements
     * @param pressurePort    port providing pressure measurements
     */
    public SimplePortAggregator(final InputPort<TemperatureMeasurement> temperaturePort,
                                final InputPort<HumidityMeasurement> humidityPort,
                                final InputPort<PressureMeasurement> pressurePort) {
        this.temperatureMeasurementInputPort = temperaturePort;
        this.humidityMeasurementInputPort = humidityPort;
        this.pressureMeasurementInputPort = pressurePort;

        // register this aggregator as observer to all ports immediately
        register();
    }

    /**
     * Register this aggregator as an observer for all three ports.
     */
    private void register() {
    }

    /**
     * Return data that has been aggregated from
     * the ports so far. After returning the list,
     * the aggregator is empty.
     *
     * @return data records for forecast engine.
     */
    @Override
    public List<EngineInput> getData() {
        // TODO solution goes here.
        return null;
    }

    /**
     * Method that is called by the observable objects
     * when their state changes. Creates a new data
     * record and stores it.
     */
    @Override
    public void onDataAvailable() {
        // TODO solution goes here.
    }
}

