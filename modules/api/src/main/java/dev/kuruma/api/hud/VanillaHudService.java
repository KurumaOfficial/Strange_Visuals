package dev.kuruma.api.hud;

/**
 * Runtime control over vanilla HUD layers that Kuruma replaces.
 *
 * <p>Features set a flag when they take over a layer and clear it in {@code onDisable}. The service
 * is client-thread confined; reads happen on the render thread and are safe through a volatile
 * mask. A hidden layer performs zero vanilla rendering work.</p>
 */
public interface VanillaHudService {
    /**
     * Sets whether a vanilla layer is hidden.
     *
     * @param element layer to control
     * @param hidden  {@code true} to suppress the vanilla rendering
     */
    void setHidden(VanillaHudElement element, boolean hidden);

    /**
     * Returns whether a vanilla layer is hidden.
     *
     * @param element layer to query
     * @return {@code true} when the layer is suppressed
     */
    boolean isHidden(VanillaHudElement element);
}
