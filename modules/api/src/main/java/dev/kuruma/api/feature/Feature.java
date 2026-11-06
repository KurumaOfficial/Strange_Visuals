package dev.kuruma.api.feature;

/**
 * A client feature with a stable identifier and an explicit lifecycle.
 *
 * <p>Implementations must be client-thread confined. {@link #onRegister()} is called once during
 * registration, {@link #onEnable()} and {@link #onDisable()} may be called repeatedly, and
 * {@link #onTick()} is called only while the feature is enabled.</p>
 */
public interface Feature {
    /**
     * Returns the stable machine identifier of this feature.
     *
     * <p>The identifier is used by configuration, keybinds and diagnostics. It must not change when
     * a display name or localization changes.</p>
     *
     * @return non-blank stable identifier
     */
    String id();

    /**
     * Returns whether the feature should be enabled automatically after registration.
     *
     * @return {@code true} when the feature is enabled by default
     */
    default boolean isEnabledByDefault() {
        return false;
    }

    /**
     * Called once when the feature is registered.
     *
     * <p>Heavy resources and world-dependent state must not be allocated here.</p>
     */
    default void onRegister() {
    }

    /**
     * Called when the feature transitions to enabled.
     */
    default void onEnable() {
    }

    /**
     * Called when the feature transitions to disabled.
     *
     * <p>Implementations must release subscriptions, caches and other resources here.</p>
     */
    default void onDisable() {
    }

    /**
     * Called once per client tick while the feature is enabled.
     */
    default void onTick() {
    }
}
