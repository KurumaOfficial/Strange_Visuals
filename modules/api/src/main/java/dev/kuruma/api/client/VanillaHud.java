package dev.kuruma.api.client;

/**
 * Which parts of the vanilla HUD are drawn.
 *
 * <p>Features claim an element while they are on and release it while they are off; the hooks read
 * one bitmask instead of the feature catalog, so a frame costs a single masked read and never a
 * string lookup.
 */
public interface VanillaHud {

    /** Marks the element as taken over: vanilla stops drawing it. */
    void hide(VanillaHudElement element);

    /** Gives the element back to vanilla. */
    void show(VanillaHudElement element);

    boolean isHidden(VanillaHudElement element);
}
