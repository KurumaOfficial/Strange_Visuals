package dev.kuruma.api.hud;

/**
 * Persisted top-left position of a HUD element in GUI coordinates.
 *
 * @param x horizontal GUI coordinate
 * @param y vertical GUI coordinate
 */
public record HudPosition(int x, int y) {
}
