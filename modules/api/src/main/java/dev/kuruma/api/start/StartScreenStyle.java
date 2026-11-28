package dev.kuruma.api.start;

import dev.kuruma.api.style.Style;
import net.minecraft.client.gui.screens.Screen;

/**
 * A look for the screens around the game: the main menu in place of vanilla's title screen, the
 * pause menu in place of vanilla's, and the prompt before leaving a world. The player picks one in
 * the shared appearance settings, or vanilla's own screens ({@link StartScreens#VANILLA}).
 *
 * <p>Each call builds a new screen. A style draws, lays out and animates; leaving, the leave guard,
 * the chosen background and the switch back to vanilla go through the {@link StartScreenContext}.
 */
public interface StartScreenStyle extends Style {

    /** The main menu, shown wherever vanilla would show its title screen. */
    Screen titleScreen(StartScreenContext context);

    /**
     * The pause menu, shown wherever vanilla would show its pause menu with buttons; {@code null}
     * keeps vanilla's, for a style that has none of its own.
     */
    Screen pauseScreen(StartScreenContext context);

    /**
     * The question before leaving the world while the leave guard holds.
     *
     * @param back the screen to return to when the player stays
     * @param leave leaves the world when the player confirms
     * @return the style's question, or {@code null} for vanilla's, for a style that has none of its own
     */
    Screen leaveScreen(StartScreenContext context, Screen back, Runnable leave);
}
