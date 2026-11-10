package dev.kuruma.features.hud.scoreboard;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ScoreBoardSpansTest {
    @Test
    void keepsExplicitColorsAndBoldPerSpan() {
        Component line = Component.literal("Red ")
            .withStyle(ChatFormatting.RED)
            .append(Component.literal("Gold").withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD));

        List<ScoreBoardSpan> spans = ScoreBoardSpans.of(line);

        assertEquals(2, spans.size());
        assertEquals("Red ", spans.get(0).text());
        assertEquals(0xFFFF5555, spans.get(0).color());
        assertFalse(spans.get(0).bold());
        assertEquals("Gold", spans.get(1).text());
        assertEquals(0xFFFFAA00, spans.get(1).color());
        assertTrue(spans.get(1).bold());
    }

    @Test
    void inheritsParentColorIntoSiblings() {
        Component line = Component.literal("A")
            .withStyle(ChatFormatting.AQUA)
            .append(Component.literal("B"));

        List<ScoreBoardSpan> spans = ScoreBoardSpans.of(line);

        assertEquals(1, spans.size());
        assertEquals("AB", spans.get(0).text());
        assertEquals(0xFF55FFFF, spans.get(0).color());
    }

    @Test
    void teamRootColorDoesNotOverrideExplicitSuffixColor() {
        Component line = Component.empty()
            .append(Component.literal("R ").withStyle(ChatFormatting.RED))
            .append(Component.literal("Alpha"))
            .append(Component.literal("!").withStyle(ChatFormatting.GOLD))
            .withStyle(ChatFormatting.RED);

        List<ScoreBoardSpan> spans = ScoreBoardSpans.of(line);

        assertEquals(2, spans.size());
        assertEquals("R Alpha", spans.get(0).text());
        assertEquals(0xFFFF5555, spans.get(0).color());
        assertEquals("!", spans.get(1).text());
        assertEquals(0xFFFFAA00, spans.get(1).color());
    }

    @Test
    void unstyledTextUsesTheDefaultColorMarker() {
        List<ScoreBoardSpan> spans = ScoreBoardSpans.of(Component.literal("Plain"));

        assertEquals(1, spans.size());
        assertEquals("Plain", spans.get(0).text());
        assertEquals(ScoreBoardSpans.DEFAULT_COLOR, spans.get(0).color());
        assertFalse(spans.get(0).bold());
    }
}
