package dev.kuruma.api.client;

import net.minecraft.client.gui.GuiGraphics;

/**
 * An intro played over the game's first loading screen in place of its logo, set through
 * {@link OverrideSlots#LOADING_INTRO} (ADR-0475). Only the loading screen the game opens with is asked, once per run;
 * reloads in a running game keep their own look. The loading screen stays until the intro has played to its end.
 * Render thread.
 */
public interface LoadingIntro {

    /** Whether this run's first loading screen is to play the intro: {@code true} once, then {@code false}. */
    boolean claim();

    /**
     * Draws the intro over the whole {@code width} by {@code height} screen, starting it on the first call.
     *
     * @param progress how far the game's loading is, 0 to 1, or a negative number once it is done
     * @param alpha    how opaque the intro is: 1 while it plays, falling to 0 as the loading screen fades out
     */
    void render(GuiGraphics graphics, int width, int height, float progress, float alpha);

    /** Whether the intro has played to its end, so the loading screen may fade out. */
    boolean finished();

    /** The loading screen is gone: the intro lets go of its pictures, threads and sound. */
    void release();
}
