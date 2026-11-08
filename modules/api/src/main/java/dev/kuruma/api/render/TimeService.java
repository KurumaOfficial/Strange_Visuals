package dev.kuruma.api.render;

/**
 * Client world-time bridge shared between the Time feature and the level hooks.
 *
 * <p>The feature publishes its enabled state and hour value; the hooks mixin replaces the day-time
 * argument on every client update. Values are plain volatiles so the render/tick threads never
 * block.</p>
 */
public interface TimeService {
    /**
     * Publishes the current time state.
     *
     * @param active whether the feature is enabled
     * @param hours  time of day in {@code [0, 24]}
     */
    void apply(boolean active, float hours);

    /**
     * Restores the server-driven time.
     */
    void reset();

    boolean active();

    float hours();
}
