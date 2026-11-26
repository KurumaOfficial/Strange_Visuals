package dev.kuruma.api.gui;

import dev.kuruma.api.style.Style;
import net.minecraft.client.gui.screens.Screen;

/**
 * A complete style of the client's own screen.
 *
 * <p>{@link #createScreen(GuiThemeContext)} is called for every open; a theme must not cache the
 * screen or keep renderer state in static fields.
 */
public interface GuiTheme extends Style {

    /** Localisation key of the description shown in the style picker. */
    String descriptionKey();

    /** Creates a new screen for one open of the menu. */
    Screen createScreen(GuiThemeContext context);

    /** Draws the client's parts outside the menu (the chat translator's bar, item previews) in this style. */
    GuiOverlayRenderer overlays();

    /** Whether a key manager can be opened for this style. */
    default boolean supportsKeysScreen() {
        return false;
    }

    /**
     * A screen that shows every key with the features bound to it and binds them by a click on the
     * key, opened from the pause menu; {@code null} when the style has none. The screen returns to
     * {@code parent} when it closes.
     */
    default Screen createKeysScreen(GuiThemeContext context, Screen parent) {
        return null;
    }
}
