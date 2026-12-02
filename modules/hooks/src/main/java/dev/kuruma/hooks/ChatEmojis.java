package dev.kuruma.hooks;

import dev.kuruma.api.client.ChatEmoji;
import dev.kuruma.api.client.OverrideSlots;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

/** Bridges the chat component and the chat screen to the emoji feature, when it is on. Client thread. */
public final class ChatEmojis {

    private ChatEmojis() {
    }

    /** The message with its emoji codes replaced for wrapping and display; the message itself when none is. */
    public static GuiMessage display(GuiMessage message) {
        ChatEmoji emoji = RuntimeBridge.override(OverrideSlots.CHAT_EMOJI);
        if (emoji == null) {
            return message;
        }
        Component shown = emoji.display(message.content());
        return shown == message.content() ? message
            : new GuiMessage(message.addedTime(), shown, message.signature(), message.tag());
    }

    /** GUI units the chat input gives up to the palette's button. */
    public static int inputReserve() {
        ChatEmoji emoji = RuntimeBridge.override(OverrideSlots.CHAT_EMOJI);
        return emoji == null ? 0 : emoji.inputReserve();
    }

    public static void draw(GuiGraphics graphics, int mouseX, int mouseY, int width, int height, EditBox input) {
        ChatEmoji emoji = RuntimeBridge.override(OverrideSlots.CHAT_EMOJI);
        if (emoji != null) {
            emoji.draw(graphics, mouseX, mouseY, width, height, input);
        }
    }

    /** The input's text or cursor may have changed. */
    public static void edited(EditBox input) {
        ChatEmoji emoji = RuntimeBridge.override(OverrideSlots.CHAT_EMOJI);
        if (emoji != null) {
            emoji.edited(input);
        }
    }

    public static boolean click(double mouseX, double mouseY, int button, int width, int height, EditBox input) {
        ChatEmoji emoji = RuntimeBridge.override(OverrideSlots.CHAT_EMOJI);
        return emoji != null && emoji.click(mouseX, mouseY, button, width, height, input);
    }

    public static boolean key(int key, boolean control, EditBox input) {
        ChatEmoji emoji = RuntimeBridge.override(OverrideSlots.CHAT_EMOJI);
        return emoji != null && emoji.key(key, control, input);
    }

    public static boolean scroll(double mouseX, double mouseY, double amount, int width, int height) {
        ChatEmoji emoji = RuntimeBridge.override(OverrideSlots.CHAT_EMOJI);
        return emoji != null && emoji.scroll(mouseX, mouseY, amount, width, height);
    }

    public static void closed() {
        ChatEmoji emoji = RuntimeBridge.override(OverrideSlots.CHAT_EMOJI);
        if (emoji != null) {
            emoji.closed();
        }
    }
}
