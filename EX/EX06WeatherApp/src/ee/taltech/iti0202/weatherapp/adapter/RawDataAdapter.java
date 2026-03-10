package ee.taltech.iti0202.weatherapp.adapter;

import ee.taltech.iti0202.weatherapp.measurement.Measurement;

/**
 * Adapter for translating raw sensor data into domain Measurement objects.
 * Represents an inbound adapter in the hexagonal architecture that converts
 * external sensor representations into values understood by the application core.
 *
 * @param <I> raw sensor data type (external representation)
 * @param <O> domain measurement type
 */
public interface RawDataAdapter<I, O extends Measurement> extends Adapter<I, O> {
}

