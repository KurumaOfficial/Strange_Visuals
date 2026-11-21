package dev.kuruma.api.client;

import net.minecraft.client.gui.GuiGraphics;

/**
 * The chat translator's bar over the chat line: it switches translation on and off and picks the
 * languages, and while it is on what the player sends is translated before it goes out (and, if
 * chosen, others' messages are translated into the player's language). Client thread.
 */
public interface ChatTranslation {

    /** Draws the bar over the chat line of a {@code width} by {@code height} chat screen. */
    void drawBar(GuiGraphics graphics, int mouseX, int mouseY, int width, int height, String typed);

    /** A press on the chat screen; returns whether the bar took it. */
    boolean clickBar(double mouseX, double mouseY, int button, int width, int height, String typed);

    /** A key on the chat screen ({@code control} held or not); returns whether the bar took it. */
    boolean key(int key, boolean control);

    /**
     * A message the player is sending from the chat line; returns whether the translator takes it
     * (it then sends the translation itself, or says why it could not).
     */
    boolean send(String message, boolean addToHistory);
}
