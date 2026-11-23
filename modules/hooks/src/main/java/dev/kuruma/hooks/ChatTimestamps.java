package dev.kuruma.hooks;

import com.google.common.collect.MapMaker;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.runtime.KurumaRuntime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.GuiMessage;
import net.minecraft.network.chat.Component;

/** Adds local arrival times when Minecraft wraps received messages for the chat display. */
public final class ChatTimestamps {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("'['HH:mm:ss'] '", Locale.ROOT);
    // Weak identity keys keep display metadata for as long as vanilla retains the message.
    private static final Map<GuiMessage, GuiMessage> DISPLAY = new MapMaker().weakKeys().makeMap();

    private ChatTimestamps() {
    }

    /** Captures the time once, after repeats have been grouped and before vanilla wraps the text. */
    public static void remember(GuiMessage message) {
        OverrideSlots.ChatValue chat = RuntimeBridge.override(OverrideSlots.CHAT);
        if (chat != null && chat.showTime()) {
            int accent = KurumaRuntime.services().require(ClientTheme.class).accent();
            remember(message, LocalTime.now(), accent);
        }
    }

    static void remember(GuiMessage message, LocalTime time, int accent) {
        Component prefix = Component.literal(FORMAT.format(time)).withColor(accent & 0xFFFFFF);
        Component display = Component.empty().append(prefix).append(message.content());
        DISPLAY.put(message, new GuiMessage(message.addedTime(), display, message.signature(), message.tag()));
    }

    /** Returns the display form for wrapping, including when chat is resized. */
    public static GuiMessage display(GuiMessage message) {
        return DISPLAY.getOrDefault(message, message);
    }
}
