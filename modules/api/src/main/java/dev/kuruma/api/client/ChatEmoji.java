package dev.kuruma.api.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

/**
 * Emoji in the chat, set through {@link OverrideSlots#CHAT_EMOJI}: the codes between colons that stand in
 * received messages become pictures when the chat shows them, and the chat screen gets a palette that
 * puts a code into the input line. Nothing that is sent changes except the code the player inserts.
 * Client thread.
 */
public interface ChatEmoji {

    /**
     * The message as the chat shows it, codes replaced by pictures; the same instance when nothing is
     * replaced. Only the display form: the message the chat keeps, copies and groups is not changed.
     */
    Component display(Component message);

    /** How many GUI units the chat input is made shorter by, for the palette's button at its end. */
    int inputReserve();

    /** Draws the palette's button and, while it is open, the palette, on a {@code width} by {@code height} chat screen. */
    void draw(GuiGraphics graphics, int mouseX, int mouseY, int width, int height);

    /** A press on the chat screen; returns whether the button or the palette took it. */
    boolean click(double mouseX, double mouseY, int button, int width, int height, EditBox input);

    /** A key on the chat screen ({@code control} held or not); returns whether the palette took it. */
    boolean key(int key, boolean control);

    /** The wheel over the chat screen; returns whether the palette took it. */
    boolean scroll(double mouseX, double mouseY, double amount, int width, int height);

    /** The chat screen was closed: the palette closes with it. */
    void closed();
}
