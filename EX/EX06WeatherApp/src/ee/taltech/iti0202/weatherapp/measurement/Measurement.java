package ee.taltech.iti0202.weatherapp.measurement;

/**
 * Marker interface for all measurements used inside the forecast system core.
 * <p>
 * This interface does not declare any methods. Its purpose is to restrict
 * the types that can enter the system through ports and adapters.
 * By using a marker interface instead of Object, the architecture
 * ensures that only domain-specific measurement types (temperature, humidity,
 * pressure, etc.) can flow into the core.
 */
public interface Measurement { }
