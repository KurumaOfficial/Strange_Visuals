package dev.kuruma.api.setting;

/**
 * A typed, validated setting with a stable machine identifier.
 *
 * <p>Settings are client-thread confined for writes. The current value is published through a
 * volatile field so the configuration IO thread can read a consistent snapshot without blocking
 * the client thread.</p>
 *
 * @param <T> value type
 */
public interface Setting<T> {
    /**
     * Returns the stable machine identifier, unique within the owning feature.
     *
     * @return non-blank identifier without whitespace
     */
    String id();

    /**
     * Returns the serialization category.
     *
     * @return setting type
     */
    SettingType type();

    /**
     * Returns the concrete value class used by the configuration parser.
     *
     * @return value class
     */
    Class<?> valueType();

    /**
     * Returns the default value.
     *
     * @return default value
     */
    T defaultValue();

    /**
     * Returns the current value.
     *
     * @return current value
     */
    T value();

    /**
     * Sets the current value after validation.
     *
     * @param value new value
     * @throws IllegalArgumentException when the value violates the setting constraints
     */
    void set(T value);

    /**
     * Returns whether the current value equals the default value.
     *
     * @return {@code true} when the setting is at its default
     */
    default boolean isDefault() {
        return java.util.Objects.equals(value(), defaultValue());
    }

    /**
     * Restores the default value.
     */
    default void reset() {
        set(defaultValue());
    }

    /**
     * Registers the single change listener for this setting.
     *
     * <p>The listener is invoked on the thread that changes the value. Passing {@code null}
     * removes the listener.</p>
     *
     * @param listener change listener or {@code null}
     */
    void onChange(Runnable listener);

    /**
     * Returns the inclusive lower bound for numeric settings.
     *
     * @return lower bound, or {@code -Double.MAX_VALUE} when unbounded
     */
    default double minimum() {
        return -Double.MAX_VALUE;
    }

    /**
     * Returns the inclusive upper bound for numeric settings.
     *
     * @return upper bound, or {@code Double.MAX_VALUE} when unbounded
     */
    default double maximum() {
        return Double.MAX_VALUE;
    }
}
