package dev.kuruma.features.hud.hotbar;

/**
 * HotBar status-bar modes.
 *
 * <p>Values match Soup's public {@code Default}/{@code Bars} option names. {@code Default} keeps
 * the vanilla health/armor/food/air rows; {@code Bars} replaces them with the Soup bar renderer.</p>
 */
enum HotBarStatusMode {
    DEFAULT,
    BARS
}
