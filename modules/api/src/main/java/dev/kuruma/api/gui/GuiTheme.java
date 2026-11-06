package dev.kuruma.api.gui;

import net.minecraft.client.gui.screens.Screen;

/**
 * A GUI theme factory registered through {@code kuruma:theme_gui}.
 *
 * <p>The factory is called whenever the client opens the menu. Implementations must not keep the
 * screen instance in static state.</p>
 */
public interface GuiTheme {
    /**
     * Returns the stable theme identifier.
     *
     * @return stable identifier
     */
    String id();

    /**
     * Returns the localization key of the display name.
     *
     * @return translation key
     */
    String nameKey();

    /**
     * Creates a new menu screen for this theme.
     *
     * @param context live GUI services
     * @return menu screen
     */
    Screen createScreen(GuiThemeContext context);
}
