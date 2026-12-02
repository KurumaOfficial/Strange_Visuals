package dev.kuruma.api.start;

import dev.kuruma.api.setting.SelectOption;
import dev.kuruma.api.style.Style;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * A look for the screens around the game: the main menu in place of vanilla's title screen, the
 * pause menu in place of vanilla's, and the prompt before leaving a world. The player picks one in
 * the shared appearance settings, or vanilla's own screens ({@link StartScreens#VANILLA}).
 *
 * <p>Each call builds a new screen. A style draws, lays out and animates; leaving, the leave guard,
 * the chosen background and the switch back to vanilla go through the {@link StartScreenContext}.
 *
 * <p>A style gives a vanilla screen its look in one of three ways, and chooses per screen:
 * <ul>
 * <li><b>its own screen</b> in place of vanilla's ({@link #titleScreen}, {@link #pauseScreen}, {@link #leaveScreen},
 * {@link #disconnectScreen}, and for a screen vanilla opens itself {@link #connectScreen}, {@link #loadingScreen},
 * {@link #serverListScreen}, {@link #settingsScreen}, {@link #packsScreen}, {@link #keybindsScreen},
 * {@link #languageScreen}, {@link #creditsScreen}): the style owns layout, widgets and input, and hands vanilla's
 * screen the lifecycle it must keep;</li>
 * <li><b>a painted backdrop</b> behind vanilla's screen ({@link #paintsBackdrop}, {@link #renderPanorama},
 * {@link #renderDarkening}, {@link #blursBackdrop}) and the loading overlay ({@link #paintsLoading});</li>
 * <li><b>a painted status</b> on vanilla's connecting, progress and level loading screens ({@link #paintsStatus},
 * {@link #renderStatus}): the style draws the heading, step and bar, and vanilla's own widgets (cancel) stay.</li>
 * </ul>
 * Where a style has its own screen for a vanilla screen, that screen is shown and vanilla's is never drawn, so its
 * painted status is never asked: a style answers for one way or the other, and the own screen wins.
 */
public interface StartScreenStyle extends Style {

    /** The main menu, shown wherever vanilla would show its title screen. */
    Screen titleScreen(StartScreenContext context);

    /**
     * The pause menu, shown wherever vanilla would show its pause menu with buttons; {@code null}
     * keeps vanilla's, which is the default for a style that has none of its own.
     */
    default Screen pauseScreen(StartScreenContext context) {
        return null;
    }

    /**
     * The question before leaving the world while the leave guard holds.
     *
     * @param back the screen to return to when the player stays
     * @param leave leaves the world when the player confirms
     * @return the style's question, or {@code null} for vanilla's, which is the default for a style that has none
     *     of its own
     */
    default Screen leaveScreen(StartScreenContext context, Screen back, Runnable leave) {
        return null;
    }

    // --- backdrop and loading screen (ADR-0232) -------------------------------------------------------

    /**
     * Whether the style paints the backdrop of {@code screen} (its panorama and darkening) in place of
     * vanilla's. The default leaves every screen to vanilla.
     */
    default boolean paintsBackdrop(Screen screen) {
        return false;
    }

    /**
     * The panorama behind {@code screen}, a menu the style {@linkplain #paintsBackdrop claims}, over the whole
     * {@code width} by {@code height} GUI pixels; vanilla's blur follows it. The screen is the one that was asked
     * about, so a style keeps no state between the question and the drawing.
     */
    default void renderPanorama(GuiGraphics graphics, Screen screen, int width, int height, float partialTick) {
    }

    /** The darkening over the backdrop of the claimed {@code screen}, in the box {@code x, y, width, height}. */
    default void renderDarkening(GuiGraphics graphics, Screen screen, int x, int y, int width, int height) {
    }

    /** Whether the style paints the loading screen (the game starting, a resource reload) in place of vanilla's. */
    default boolean paintsLoading() {
        return false;
    }

    /**
     * The loading screen, drawn over everything: {@code progress} of the reload 0 to 1,
     * {@code millis} the animation clock, {@code alpha} the opacity of the logo, bar and texts,
     * {@code backgroundAlpha} the opacity of the backdrop (lower while a menu shows through),
     * {@code reloading} whether it is a reload in a running game and not the start.
     */
    default void renderLoading(GuiGraphics graphics, int width, int height, float progress, long millis, float alpha,
                               float backgroundAlpha, boolean reloading) {
    }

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

    // --- blur, status screens and the background choice (ADR-0289) --------------------------------------

    /**
     * Whether vanilla's blur goes over the backdrop of a screen the style
     * {@linkplain #paintsBackdrop claims}. The default keeps it; a style whose backdrop is already a finished
     * picture (a shader) says no.
     */
    default boolean blursBackdrop(Screen screen) {
        return true;
    }

    /**
     * Whether the style draws the status screen {@code screen} (a connection being made, a world being
     * loaded or saved: vanilla's connect, progress and level loading screens) in place of vanilla's texts and
     * bar. The widgets of the screen (the cancel button) stay vanilla's.
     */
    default boolean paintsStatus(Screen screen) {
        return false;
    }

    /** The status screen's content, over its {@linkplain #paintsBackdrop backdrop}; see {@link StartStatus}. */
    default void renderStatus(GuiGraphics graphics, int width, int height, StartStatus status, float partialTick) {
    }

    /**
     * The backgrounds the player may choose for this style in the shared appearance settings (id and lang key of
     * each), or none. The id is stored through {@link StartScreenContext#chooseBackground}.
     */
    default List<SelectOption> backgroundOptions() {
        return List.of();
    }

    /** The id of the background the style uses before any choice; one of {@link #backgroundOptions()}. */
    default String defaultBackground() {
        return "";
    }
}
