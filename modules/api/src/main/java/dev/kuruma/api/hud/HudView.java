package dev.kuruma.api.hud;

/**
 * Read-only data of one HUD element, as a style sees it.
 *
 * <p>Each element type has its own view interface. The feature implements it with fields it updates
 * on the client tick, so reading a view during a frame allocates nothing and sees a consistent tick.
 */
public interface HudView {
}
