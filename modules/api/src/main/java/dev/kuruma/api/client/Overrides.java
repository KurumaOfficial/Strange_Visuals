package dev.kuruma.api.client;

/**
 * The vanilla values features currently take over. Implemented by the core; client thread only.
 *
 * <p>Reading allocates nothing. A value is replaced only when a setting changes, so the objects a
 * hook reads are created at user speed, not at frame rate.
 */
public interface Overrides {

    /** Takes the value over; replaces any value set before. */
    <T> void set(OverrideSlot<T> slot, T value);

    /** Gives the value back to vanilla. */
    void clear(OverrideSlot<?> slot);

    /** The overriding value, or {@code null} while vanilla's applies. */
    <T> T get(OverrideSlot<T> slot);
}
