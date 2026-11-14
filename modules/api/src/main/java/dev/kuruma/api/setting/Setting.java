package dev.kuruma.api.setting;

import java.util.function.BooleanSupplier;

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
     * Adds a change listener.
     *
     * <p>Listeners are invoked on the thread that changes the value. Registration and removal are
     * safe while listeners are running.</p>
     *
     * @param listener change listener
     */
    void addChangeListener(Runnable listener);

    /**
     * Removes a previously added change listener.
     *
     * @param listener listener to remove
     */
    void removeChangeListener(Runnable listener);

    /**
     * Sets the visibility condition used by settings GUIs.
     *
     * @param condition visibility condition
     * @return this setting for chaining
     */
    Setting<T> visibleWhen(BooleanSupplier condition);

    /**
     * Returns whether this setting should be visible in a settings GUI.
     *
     * @return {@code true} when visible
     */
    boolean isVisible();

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

    /**
     * Returns the maximum stored length for string settings.
     *
     * <p>Used by settings editors to stop input at the same boundary the setting enforces, so a
     * full buffer never looks editable when it is already at the limit.</p>
     *
     * @return maximum length, or {@link Integer#MAX_VALUE} when not a string setting
     */
    default int maxLength() {
        return Integer.MAX_VALUE;
    }
}
