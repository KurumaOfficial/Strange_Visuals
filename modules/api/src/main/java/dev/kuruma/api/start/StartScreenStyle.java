package dev.kuruma.api.start;

import dev.kuruma.api.style.Style;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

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

    /**
     * The screen shown when the server ends the connection, in place of vanilla's; {@code null} keeps
     * vanilla's. The default keeps it, so a style that has no such screen needs no code.
     *
     * @param title the title the game gave ("Connection Lost" and the like)
     * @param reason the server's reason
     * @param toServerList whether the way back leads to the server list (else the main menu)
     * @param back goes back to where the player came from
     * @param reconnect joins the same server again, or {@code null} when there is none to join
     */
    default Screen disconnectScreen(StartScreenContext context, Component title, Component reason, boolean toServerList,
                                    Runnable back, Runnable reconnect) {
        return null;
    }

    /**
     * The screen shown in place of vanilla's connecting screen; {@code null} keeps vanilla's. The style
     * draws; vanilla's screen stays the one that connects, ticks and cancels, so a style forwards
     * {@code tick}, {@code init} and {@code removed} to {@code vanilla} and leaves through its Cancel button.
     */
    default Screen connectScreen(StartScreenContext context, Screen vanilla) {
        return null;
    }

    /** As {@link #connectScreen}, for the screen that shows a world or dimension loading; {@code null} keeps vanilla's. */
    default Screen loadingScreen(StartScreenContext context, Screen vanilla) {
        return null;
    }

    /** As {@link #connectScreen}, for the multiplayer server list; {@code null} keeps vanilla's. */
    default Screen serverListScreen(StartScreenContext context, Screen vanilla) {
        return null;
    }

    /** As {@link #connectScreen}, for the settings hub (vanilla's options screen); {@code null} keeps vanilla's. */
    default Screen settingsScreen(StartScreenContext context, Screen vanilla) {
        return null;
    }

    /** As {@link #connectScreen}, for the resource pack list; {@code null} keeps vanilla's. */
    default Screen packsScreen(StartScreenContext context, Screen vanilla) {
        return null;
    }

    /** As {@link #connectScreen}, for the key bindings list; {@code null} keeps vanilla's. */
    default Screen keybindsScreen(StartScreenContext context, Screen vanilla) {
        return null;
    }

    /** As {@link #connectScreen}, for the language list; {@code null} keeps vanilla's. */
    default Screen languageScreen(StartScreenContext context, Screen vanilla) {
        return null;
    }

    /** As {@link #connectScreen}, for the credits and attribution screen; {@code null} keeps vanilla's. */
    default Screen creditsScreen(StartScreenContext context, Screen vanilla) {
        return null;
    }
}
