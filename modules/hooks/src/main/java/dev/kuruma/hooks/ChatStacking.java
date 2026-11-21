package dev.kuruma.hooks;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.mixin.ChatComponentAccessor;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.minecraft.ChatFormatting;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.GuiMessageTag;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MessageSignature;

/**
 * Strange Visuals' chat helper ({@link OverrideSlots#CHAT}): a message equal to the last one -
 * same text, signature and tag - replaces it as the first one with " [x2]", " [x3]"... after it;
 * the sent-message history is kept when the chat is cleared on leaving a world. Client thread.
 */
public final class ChatStacking {

    private static String lastText;
    private static Component lastMessage;
    private static MessageSignature lastSignature;
    private static GuiMessageTag lastTag;
    private static int count = 1;
    private static boolean adding;
    private static List<String> history;

    private ChatStacking() {
    }

    /** Whether the message being added is a stacked copy of one already seen, not a new message. */
    public static boolean restacking() {
        return adding;
    }

    /** Handles a new message; {@code true} when it was stacked and vanilla must not add it. */
    public static boolean message(ChatComponent chat, Component message, MessageSignature signature, GuiMessageTag tag) {
        OverrideSlots.ChatValue value = RuntimeBridge.override(OverrideSlots.CHAT);
        if (value == null || !value.stackRepeats() || message == null || adding) {
            return false;
        }
        String text = message.getString();
        if (text.isEmpty()) {
            return false;
        }
        if (text.equals(lastText) && Objects.equals(signature, lastSignature) && Objects.equals(tag, lastTag)) {
            count++;
            Component stacked = lastMessage.copy().append(Component.literal(" [x" + count + "]").withStyle(ChatFormatting.GRAY));
            removeLatest((ChatComponentAccessor) chat);
            chat.resetChatScroll();
            adding = true;
            try {
                chat.addMessage(stacked, lastSignature, lastTag);
            } finally {
                adding = false;
            }
            return true;
        }
        lastText = text;
        lastMessage = message.copy();
        lastSignature = signature;
        lastTag = tag;
        count = 1;
        return false;
    }

    private static void removeLatest(ChatComponentAccessor chat) {
        List<GuiMessage> messages = chat.kuruma$allMessages();
        if (!messages.isEmpty()) {
            messages.remove(0);
        }
        List<GuiMessage.Line> lines = chat.kuruma$trimmedMessages();
        while (!lines.isEmpty()) {
            if (lines.remove(0).endOfEntry()) {
                break;
            }
        }
    }

    /** Before the chat is cleared: forgets the last message and keeps the history if asked. */
    public static void beforeClear(ChatComponent chat, boolean clearHistory) {
        lastText = null;
        lastMessage = null;
        lastSignature = null;
        lastTag = null;
        count = 1;
        OverrideSlots.ChatValue value = RuntimeBridge.override(OverrideSlots.CHAT);
        history = clearHistory && value != null && value.keepHistory() ? new ArrayList<>(chat.getRecentChat()) : null;
    }

    /** After the chat is cleared: puts the kept history back. */
    public static void afterClear(ChatComponent chat) {
        if (history != null) {
            for (String sent : history) {
                chat.getRecentChat().add(sent);
            }
            history = null;
        }
    }
}
