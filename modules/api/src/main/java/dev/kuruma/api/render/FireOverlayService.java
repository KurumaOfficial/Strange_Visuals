package dev.kuruma.api.render;

/**
 * Fire-overlay control shared between the NoFire feature and the render hooks.
 *
 * <p>The feature publishes its current settings; the hooks mixin reads them while rendering the
 * vanilla fire overlay. Values are plain volatiles so the render thread never blocks.</p>
 */
public interface FireOverlayService {
    /**
     * Publishes the current NoFire state.
     *
     * @param active  whether the feature is enabled
     * @param hidden  whether the overlay is fully hidden
     * @param yOffset extra vertical offset applied to the overlay
     * @param alpha   alpha applied to the overlay quads
     */
    void apply(boolean active, boolean hidden, float yOffset, float alpha);

    /**
     * Restores vanilla rendering.
     */
    void reset();

    boolean active();

    boolean hidden();

    float yOffset();

    float alpha();
}
