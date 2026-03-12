package ee.taltech.iti0202.weatherapp.adapter;

/**
 * Port adapter that converts external/raw data into a domain representation.
 * <p>
 * Implementations translate data received from external systems (sensors, APIs, etc.)
 * into internal domain objects used by the application core.
 *
 * @param <I> external input type (infrastructure/raw representation)
 * @param <O> internal domain type (application representation)
 */
public interface Adapter<I, O> {

    /**
     * Adapt the external input (I) into a domain object (O).
     *
     * @param input external data to convert
     * @return domain representation of the input data
     */
    O adapt(I input);
}

