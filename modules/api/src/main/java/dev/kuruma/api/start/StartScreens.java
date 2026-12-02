package dev.kuruma.api.start;

import dev.kuruma.api.setting.SelectOption;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * The start screens the player chose: one installed {@link StartScreenStyle}, or vanilla's own.
 * Registered by the composition root; the choice is kept in the client config. Client thread.
 */
public interface StartScreens {

    /** The id of the choice that keeps vanilla's screens. */
    String VANILLA = "vanilla";

    /** Vanilla first, then every installed style; option id is the style id. */
    List<SelectOption> options();

    /** The chosen id: a style's, or {@link #VANILLA}. */
    String selectedId();

    /** Chooses {@code id}; an id that is not installed is refused with a warning and changes nothing. */
    void select(String id);

    /** Hears every change of the choice, with the new id. */
    void addListener(Consumer<String> listener);

    /** The chosen style's main menu, or {@code null} to keep vanilla's title screen. */
    Screen titleScreen();

    /** The chosen style's pause menu, or {@code null} to keep vanilla's. */
    Screen pauseScreen();

    /**
     * The chosen style's screen for a lost connection, or {@code null} to keep vanilla's; see
     * {@link StartScreenStyle#disconnectScreen}.
     */
    Screen disconnectScreen(Component title, Component reason, boolean toServerList, Runnable back, Runnable reconnect);

    /**
     * The chosen style's screen for the vanilla {@code screen} the game is about to show, when it is one of
     * the connecting, loading, server list, settings, resource pack, key binding, language or credits
     * screens and the style has its own; otherwise {@code null} to keep vanilla's. The vanilla screen is
     * handed to the style, which lets it keep connecting, loading and saving as vanilla does.
     */
    Screen replacement(Screen screen);

    /** The name key of the style vanilla's title screen offers to go back to, or {@code null} if none is installed. */
    String restorableNameKey();

    /** Chooses again the style used before vanilla, or the first installed one, and shows its main menu. */
    void restore();

    /** Leaves the world from {@code from}, asking first when the leave guard holds. */
    void leave(Screen from);

    /** Whether the chosen style paints the backdrop of {@code screen}, in place of vanilla's. */
    boolean paintsBackdrop(Screen screen);

    /** The chosen style's panorama behind {@code screen}; call only when {@link #paintsBackdrop} held for it. */
    void renderPanorama(GuiGraphics graphics, Screen screen, int width, int height, float partialTick);

    /** The chosen style's darkening over the backdrop of {@code screen}; call only when {@link #paintsBackdrop} held for it. */
    void renderDarkening(GuiGraphics graphics, Screen screen, int x, int y, int width, int height);

    /** Whether the chosen style paints the loading screen in place of vanilla's. */
    boolean paintsLoading();

    /** The chosen style's loading screen; see {@link StartScreenStyle#renderLoading}. */
    void renderLoading(GuiGraphics graphics, int width, int height, float progress, long millis, float alpha,
                       float backgroundAlpha, boolean reloading);

    /** Whether vanilla's blur goes over the chosen style's backdrop of {@code screen}; see {@link StartScreenStyle#blursBackdrop}. */
    boolean blursBackdrop(Screen screen);

    /** Whether the chosen style draws the status screen {@code screen}; see {@link StartScreenStyle#paintsStatus}. */
    boolean paintsStatus(Screen screen);

    /** The chosen style's status screen content; call only when {@link #paintsStatus} held for the screen. */
    void renderStatus(GuiGraphics graphics, int width, int height, StartStatus status, float partialTick);

    /** The backgrounds the chosen style offers (id and lang key), or none; the choice is {@link #backgroundId()}. */
    List<SelectOption> backgroundOptions();

    /** The chosen style's background: the player's choice, else the style's own default; empty when it offers none. */
    String backgroundId();

    /** Chooses {@code id} among {@link #backgroundOptions()}; an id the style does not offer is refused with a warning. */
    void selectBackground(String id);

    /** Hears every change of the backgrounds on offer or of the choice (a style chosen, a background chosen). */
    void addBackgroundListener(Runnable listener);
}
