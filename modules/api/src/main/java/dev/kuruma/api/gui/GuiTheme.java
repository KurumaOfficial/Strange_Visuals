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
}
