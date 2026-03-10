package ee.taltech.iti0202.weatherapp.port;

import ee.taltech.iti0202.weatherapp.measurement.Measurement;
import ee.taltech.iti0202.weatherapp.observer.Observable;

/**
 * Input port for measurements in the hexagonal architecture.
 *
 * An input port represents an entry point into the core system.
 * It stores only the latest written value and acts as an Observable
 * — whenever new data is written, observers are notified automatically.
 * Ports do not process data themselves; they only transfer it into the system.
 */
public interface InputPort<T extends Measurement> extends Port<T>, Observable {
}

