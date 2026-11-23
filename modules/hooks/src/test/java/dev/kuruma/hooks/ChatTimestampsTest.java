package dev.kuruma.hooks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.URI;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.ChatFormatting;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.GuiMessageTag;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MessageSignature;
import net.minecraft.network.chat.Style;
import org.junit.jupiter.api.Test;

class ChatTimestampsTest {

    @Test
    void addsAStyledPrefixWhilePreservingOriginalTextLinksAndMetadata() {
        Style link = Style.EMPTY.withColor(ChatFormatting.AQUA).withBold(true)
            .withClickEvent(new ClickEvent.OpenUrl(URI.create("https://example.com")))
            .withHoverEvent(new HoverEvent.ShowText(Component.literal("Open link")));
        Component original = Component.literal("example").withStyle(link);
        MessageSignature signature = new MessageSignature(new byte[MessageSignature.BYTES]);
        GuiMessageTag tag = GuiMessageTag.system();
        GuiMessage message = new GuiMessage(27, original, signature, tag);

        ChatTimestamps.remember(message, LocalTime.of(3, 4, 5), 0xFFAABBCC);
        GuiMessage display = ChatTimestamps.display(message);

        assertEquals("[03:04:05] example", display.content().getString());
        List<Style> styles = new ArrayList<>();
        display.content().visit((style, text) -> {
            if (!text.isEmpty()) {
                styles.add(style);
            }
            return Optional.empty();
        }, Style.EMPTY);
        assertEquals(List.of(Style.EMPTY.withColor(0xAABBCC), link), styles);
        assertSame(original, message.content());
        assertEquals("example", message.content().getString());
        assertEquals(message.addedTime(), display.addedTime());
        assertSame(signature, display.signature());
        assertSame(tag, display.tag());
    }

    @Test
    void duplicateMessagesKeepSeparateDisplayMetadataAndStillMatchForGrouping() {
        Component original = Component.literal("repeat");
        GuiMessageTag tag = GuiMessageTag.system();
        GuiMessage first = new GuiMessage(27, original, null, tag);
        GuiMessage second = new GuiMessage(27, original.copy(), null, tag);
        assertEquals(first, second);

        ChatTimestamps.remember(first, LocalTime.of(3, 4, 5), 0xAABBCC);
        assertSame(second, ChatTimestamps.display(second));
        assertTrue(ChatStacking.matches(second, first, first.content()));

        ChatTimestamps.remember(second, LocalTime.of(3, 4, 6), 0xAABBCC);
        assertEquals("[03:04:05] repeat", ChatTimestamps.display(first).content().getString());
        assertEquals("[03:04:06] repeat", ChatTimestamps.display(second).content().getString());
    }
}
