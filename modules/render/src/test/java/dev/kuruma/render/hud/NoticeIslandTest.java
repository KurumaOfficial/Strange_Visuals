package dev.kuruma.render.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.Notifications.Kind;
import dev.kuruma.api.client.Notifications.Notice;
import dev.kuruma.api.client.Notifications.Presentation;
import net.minecraft.network.chat.Component;
import org.junit.jupiter.api.Test;

/** Style 5's island against the reference's numbers (ADR-0186). */
final class NoticeIslandTest {

    @Test
    void theWidthStartsAtSixTenthsAndEasesFrameRateIndependently() {
        assertEquals(60, NoticeIsland.follow(0, 100, 1 / 60f), 1e-4);
        // 1 - e^(-7.5 / 60) is above the floor of 0.08 at 60 frames a second.
        float share = (float) (1 - Math.exp(-7.5 / 60));
        assertEquals(60 + 40 * share, NoticeIsland.follow(60, 100, 1 / 60f), 1e-4);
        // At 1000 frames a second the floor of 0.08 of the distance holds.
        assertEquals(60 + 40 * 0.08f, NoticeIsland.follow(60, 100, 1 / 1000f), 1e-4);
        // A frame longer than a second counts as one.
        assertEquals(NoticeIsland.follow(60, 100, 1), NoticeIsland.follow(60, 100, 5), 1e-6);
    }

    @Test
    void theEndPaddingWidensBesideAStatusDot() {
        assertEquals(2.3f * 1.35f, NoticeIsland.endPadding(false), 1e-6);
        assertEquals(2.3f * 3.3f, NoticeIsland.endPadding(true), 1e-6);
        assertEquals(19, NoticeIsland.HEIGHT);
        assertEquals(1, NoticeIsland.TOP);
    }

    @Test
    void switchesReadAsNameAndStateWithTheirDotColours() {
        Notice on = notice(Kind.ENABLED, "Zoom", "Enabled");
        Notice off = notice(Kind.DISABLED, "Zoom", "Выключен");
        assertEquals("Zoom enabled", NoticeIsland.line(on));
        assertEquals("Zoom выключен", NoticeIsland.line(off));
        assertEquals(0xFF00FF00, NoticeIsland.status(on));
        assertEquals(0xFFFF0000, NoticeIsland.status(off));
        assertEquals(0xFFFFD352, NoticeIsland.status(notice(Kind.WARNING, "Helmet", "10%")));
        assertEquals(0xFF00FF00, NoticeIsland.status(notice(Kind.EFFECT, "Speed", "")));
        Notice plain = new Notice(Component.literal("Config saved"), 0, 1000);
        assertEquals("Config saved", NoticeIsland.line(plain));
        assertEquals(0xFF00FF00, NoticeIsland.status(plain));
        // Other notices keep their complete message.
        assertEquals("Helmet", NoticeIsland.line(notice(Kind.WARNING, "Helmet", "10%")));
    }

    @Test
    void theSideTextTurnsWithHysteresis() {
        assertTrue(NoticeIsland.prefersWhite(true, 0.58f));
        assertFalse(NoticeIsland.prefersWhite(true, 0.581f));
        assertFalse(NoticeIsland.prefersWhite(false, 0.42f));
        assertTrue(NoticeIsland.prefersWhite(false, 0.419f));
        assertEquals(255, NoticeIsland.tone(0.995f));
        assertEquals(0, NoticeIsland.tone(0.005f));
        assertEquals(128, NoticeIsland.tone(0.5f));
        float share = (float) (1 - Math.exp(-7.5 * 0.05));
        assertEquals(0.5f + 0.5f * share, NoticeIsland.smooth(0.5f, 1, 0.05f), 1e-6);
        assertEquals(1, ScenePicker.luminance(0xFFFFFFFF), 1e-6);
        assertEquals(0.299f, ScenePicker.luminance(0xFFFF0000), 1e-6);
    }

    @Test
    void aFadeTurnsBackFromWhereItIs() {
        IslandFade fade = new IslandFade(300);
        assertEquals(0, fade.value(0));
        fade.set(true, 1000);
        assertEquals(0.5f, fade.value(1150), 1e-6);
        assertEquals(1, fade.value(1300));
        fade.set(false, 1400);
        assertEquals(1, fade.value(1400), 1e-6);
        assertEquals(0.5f, fade.value(1550), 1e-6);
        // Turning again at the middle goes on from the middle.
        fade.set(true, 1550);
        assertEquals(0.5f, fade.value(1550), 1e-6);
        assertEquals(1, fade.value(1700), 1e-6);
        fade.restart(2000);
        assertEquals(0, fade.value(2000), 1e-6);
    }

    @Test
    void aChangedTextSwapsOnlyItsMiddle() {
        SwapText text = new SwapText(220);
        text.set("Zoom enabled", 0);
        text.set("Zoom disabled", 1000);
        assertEquals("Zoom ", text.prefix());
        assertEquals("en", text.oldMiddle());
        assertEquals("dis", text.newMiddle());
        assertEquals("abled", text.suffix());
        assertTrue(text.swapping(1100));
        assertEquals(1 - Math.pow(1 - 100 / 220.0, 3), text.progress(1100), 1e-6);
        assertFalse(text.swapping(1220));
        assertEquals("Zoom disabled", text.previous());
        assertEquals(1, text.progress(1300));
        // The common end never overlaps the common start.
        assertEquals(1, SwapText.commonPrefix("aa", "aaa") - 1);
        assertEquals(0, SwapText.commonSuffix("aa", "aaa", 2));
    }

    private static Notice notice(Kind kind, String title, String detail) {
        return new Notice(Component.literal(title), 0, 1000,
            new Presentation(kind, "module." + title, Component.literal(title), Component.literal(detail)));
    }
}
