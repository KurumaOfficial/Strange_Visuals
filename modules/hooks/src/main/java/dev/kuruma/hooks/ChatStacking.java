package dev.kuruma.hooks;

import dev.kuruma.api.client.Notifications;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.hooks.mixin.ChatComponentAccessor;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.minecraft.ChatFormatting;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.ArrayListDeque;
import net.minecraft.world.entity.player.ChatVisiblity;
import org.lwjgl.glfw.GLFW;

/** Optional chat history, grouping and copying for vanilla's chat component. Client thread. */
public final class ChatStacking {

    private static final int VANILLA_LIMIT = 100;
    private static final int EXTENDED_LIMIT = 4096;
    private static final int GROUP_WINDOW = 5;

    private record Repeat(GuiMessage shown, Component original, int count) {
    }

    private static final ArrayDeque<Repeat> REPEATS = new ArrayDeque<>(GROUP_WINDOW);
    private static List<String> history;

    private ChatStacking() {
    }

    /** Enlarges vanilla's chat limits when requested. */
    public static int historyLimit(int vanilla) {
        OverrideSlots.ChatValue value = RuntimeBridge.override(OverrideSlots.CHAT);
        return value != null && value.extendedHistory() ? EXTENDED_LIMIT : vanilla;
    }

    /** Restores the sent-message cap if extended history was switched off. */
    public static void trimSentHistory(ArrayListDeque<String> sent) {
        int limit = historyLimit(VANILLA_LIMIT);
        while (sent.size() > limit) {
            sent.removeFirst();
        }
    }

    /** Groups a message before vanilla inserts it, retaining the signature, tag and text formatting. */
    public static GuiMessage group(ChatComponent chat, GuiMessage incoming) {
        OverrideSlots.ChatValue value = RuntimeBridge.override(OverrideSlots.CHAT);
        if (value == null || !value.stackRepeats() || incoming.content().getString().isEmpty()) {
            return incoming;
        }

        ChatComponentAccessor access = (ChatComponentAccessor) chat;
        List<GuiMessage> history = access.kuruma$allMessages();
        int candidates = Math.min(history.size(), value.groupRecent() ? GROUP_WINDOW : 1);
        for (int i = 0; i < candidates; i++) {
            GuiMessage previous = history.get(i);
            Repeat repeat = findRepeat(previous);
            Component original = repeat == null ? previous.content() : repeat.original();
            if (matches(incoming, previous, original)) {
                return replace(chat, access, incoming, original, repeat, i);
            }
        }
        return incoming;
    }

    private static Repeat findRepeat(GuiMessage message) {
        for (Repeat repeat : REPEATS) {
            if (repeat.shown() == message) {
                return repeat;
            }
        }
        return null;
    }

    static boolean matches(GuiMessage incoming, GuiMessage previous, Component original) {
        return Objects.equals(incoming.signature(), previous.signature()) && Objects.equals(incoming.tag(), previous.tag())
            && incoming.content().equals(original);
    }

    private static GuiMessage replace(ChatComponent chat, ChatComponentAccessor access, GuiMessage incoming,
                                      Component original, Repeat previousRepeat, int index) {
        int count = previousRepeat == null ? 2 : previousRepeat.count() + 1;
        GuiMessage grouped = new GuiMessage(incoming.addedTime(),
            original.copy().append(Component.literal(" [x" + count + "]").withStyle(ChatFormatting.GRAY)),
            incoming.signature(), incoming.tag());
        access.kuruma$allMessages().remove(index);
        removeLines(access.kuruma$trimmedMessages(), index);
        chat.resetChatScroll();
        if (previousRepeat != null) {
            REPEATS.remove(previousRepeat);
        }
        if (REPEATS.size() == GROUP_WINDOW) {
            REPEATS.removeLast();
        }
        REPEATS.addFirst(new Repeat(grouped, original, count));
        return grouped;
    }

    static void removeLines(List<GuiMessage.Line> lines, int messageIndex) {
        int start = 0;
        while (start < lines.size() && messageIndex > 0) {
            if (lines.get(start++).endOfEntry()) {
                messageIndex--;
            }
        }
        if (start >= lines.size()) {
            return;
        }
        while (start < lines.size() && !lines.get(start).endOfEntry()) {
            start++;
        }
        int end = start + 1;
        while (end < lines.size() && !lines.get(end).endOfEntry()) {
            end++;
        }
        if (start < lines.size()) {
            lines.subList(start, end).clear();
        }
    }

    /** Automatic clear, distinguished from the player's explicit F3+D. */
    public static boolean keepReceived(boolean automatic) {
        OverrideSlots.ChatValue value = RuntimeBridge.override(OverrideSlots.CHAT);
        return automatic && value != null && value.keepMessages();
    }

    /** Saves sent messages immediately before vanilla clears them. */
    public static void beforeClear(ChatComponent chat, boolean clearHistory) {
        if (!keepReceived(clearHistory)) {
            REPEATS.clear();
        }
        OverrideSlots.ChatValue value = RuntimeBridge.override(OverrideSlots.CHAT);
        history = clearHistory && value != null && value.keepHistory() ? new ArrayList<>(chat.getRecentChat()) : null;
    }

    /** Restores the saved sent-message history after vanilla's clear. */
    public static void afterClear(ChatComponent chat) {
        if (history != null) {
            ArrayListDeque<String> sent = chat.getRecentChat();
            sent.clear();
            sent.addAll(history);
            trimSentHistory(sent);
            history = null;
        }
    }

    /** Copies the message owning the clicked wrapped line, with the same bounds as the focused chat. */
    public static boolean copyClicked(double x, double y, int button, int guiHeight) {
        OverrideSlots.ChatValue value = RuntimeBridge.override(OverrideSlots.CHAT);
        if (button != GLFW.GLFW_MOUSE_BUTTON_RIGHT || value == null || !value.copyMessage()) {
            return false;
        }
        Minecraft minecraft = Minecraft.getInstance();
        ChatComponent chat = minecraft.gui.getChat();
        if (!chat.isChatFocused() || minecraft.options.hideGui || minecraft.options.chatVisibility().get() == ChatVisiblity.HIDDEN) {
            return false;
        }
        ChatComponentAccessor access = (ChatComponentAccessor) chat;
        float scale = (float) access.kuruma$scale();
        if (scale <= 0) {
            return false;
        }
        int lineHeight = access.kuruma$lineHeight();
        double chatY = Math.floor((guiHeight - 40) / scale) - y / scale;
        int row = (int) (chatY / lineHeight);
        if (x < 0 || x / scale > Math.ceil(access.kuruma$width() / scale) + 12
            || chatY <= 0 || row >= chat.getLinesPerPage()) {
            return false;
        }
        List<GuiMessage> messages = access.kuruma$allMessages();
        int messageIndex = messageAt(access.kuruma$trimmedMessages(), row + access.kuruma$scrollbarPos());
        if (messageIndex < 0 || messageIndex >= messages.size()) {
            return false;
        }
        String text = messages.get(messageIndex).content().getString();
        if (text.isEmpty()) {
            return false;
        }
        minecraft.keyboardHandler.setClipboard(RuntimeBridge.filterText(text).toString());
        String notice = KurumaRuntime.services().require(LocalizationService.class).get("chathelper.copied");
        KurumaRuntime.services().require(Notifications.class).push(Component.literal(notice), 1500);
        return true;
    }

    static int messageAt(List<GuiMessage.Line> lines, int row) {
        if (row < 0 || row >= lines.size()) {
            return -1;
        }
        int message = -1;
        for (int i = 0; i <= row; i++) {
            if (lines.get(i).endOfEntry()) {
                message++;
            }
        }
        return message;
    }
}
