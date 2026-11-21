package dev.kuruma.hooks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.GuiMessageTag;
import net.minecraft.network.chat.Component;
import org.junit.jupiter.api.Test;

class ChatStackingTest {

    @Test
    void copiedRowsTrackFullMessageBoundariesEvenInTheSameTick() {
        List<GuiMessage.Line> lines = List.of(row("newest", true), row("bottom", true),
            row("top", false), row("oldest", true));
        assertEquals(0, ChatStacking.messageAt(lines, 0));
        assertEquals(1, ChatStacking.messageAt(lines, 1));
        assertEquals(1, ChatStacking.messageAt(lines, 2));
        assertEquals(2, ChatStacking.messageAt(lines, 3));
        assertEquals(-1, ChatStacking.messageAt(lines, 4));
    }

    @Test
    void removesOnlyTheWrappedLinesOfTheGroupedMessage() {
        GuiMessage.Line latest = row("latest", true);
        GuiMessage.Line oldest = row("oldest", true);
        List<GuiMessage.Line> lines = new ArrayList<>(List.of(latest, row("bottom", true), row("top", false), oldest));
        ChatStacking.removeLines(lines, 1);
        assertEquals(List.of(latest, oldest), lines);
        ChatStacking.removeLines(lines, 9);
        assertEquals(List.of(latest, oldest), lines);
    }

    @Test
    void groupsIdenticalContentWithTheSameTrustMarker() {
        Component text = Component.literal("hello").withStyle(ChatFormatting.GOLD);
        GuiMessage previous = new GuiMessage(4, text, null, GuiMessageTag.system());
        assertTrue(ChatStacking.matches(new GuiMessage(9, text.copy(), null, GuiMessageTag.system()), previous, text));
        assertFalse(ChatStacking.matches(new GuiMessage(9, text, null, GuiMessageTag.systemSinglePlayer()), previous, text));
        assertFalse(ChatStacking.matches(new GuiMessage(9, Component.literal("hello"), null, GuiMessageTag.system()), previous, text));
    }

    private static GuiMessage.Line row(String text, boolean end) {
        return new GuiMessage.Line(10, Component.literal(text).getVisualOrderText(), null, end);
    }
}
