package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Style7TargetEspTest {

    @Test
    void hitFlashRisesOverSeventyMillisAndFallsOverTheRest() {
        assertEquals(0.0f, Style7TargetEsp.hitFlash(0L), 1e-6f);
        assertEquals(0.5f, Style7TargetEsp.hitFlash(35L), 1e-6f);
        assertEquals(1.0f, Style7TargetEsp.hitFlash(70L), 1e-6f);
        assertEquals(0.5f, Style7TargetEsp.hitFlash(295L), 1e-6f);
        assertEquals(0.0f, Style7TargetEsp.hitFlash(520L), 1e-6f);
    }

    @Test
    void hitRedBlendsPerChannelAndTruncates() {
        assertEquals(0xFFFFFF, Style7TargetEsp.blend(0xFFFFFFFF, Style7TargetEsp.DAMAGE_RED, 0.0f));
        assertEquals(0xFF2323, Style7TargetEsp.blend(0xFFFFFFFF, Style7TargetEsp.DAMAGE_RED, 1.0f));
        int half = Style7TargetEsp.blend(0xFFFFFFFF, Style7TargetEsp.DAMAGE_RED, 0.5f);
        assertEquals(0xFF9191, half);
    }

    @Test
    void ringSweepsUpThenDownWithATrailingTail() {
        Style7TargetEsp esp = new Style7TargetEsp();
        esp.sweep(0L, 1.8, 1.0f);
        assertEquals(1.8, esp.sweepEdge(), 1e-9);
        assertEquals(0.0, esp.sweepTail(), 1e-9);
        esp.sweep(500L, 1.8, 1.0f);
        assertEquals(0.9, esp.sweepEdge(), 1e-9);
        assertEquals(0.75, esp.sweepTail(), 1e-9);
        esp.sweep(1500L, 1.8, 1.0f);
        assertEquals(0.9, esp.sweepEdge(), 1e-9);
        assertEquals(-0.75, esp.sweepTail(), 1e-9);
        esp.sweep(100L, 1.8, 10.0f);
        assertEquals(1.8 * Style7TargetEsp.easeInOutQuad(1.0 - 100.0 / 175.0), esp.sweepEdge(), 1e-9);
    }

    @Test
    void fadeEasesOutAndIgnoresARepeatWhileRunning() {
        Style7TargetEsp.Fade fade = new Style7TargetEsp.Fade();
        fade.run(1.0f, 120L, 1000L);
        fade.update(1060L);
        assertEquals((float) Math.sin(0.5 * Math.PI / 2), fade.value(), 1e-6f);
        fade.run(0.0f, 120L, 1060L);
        fade.update(1120L);
        assertEquals(1.0f, fade.value(), 1e-6f);
        fade.run(0.0f, 120L, 1130L);
        fade.update(1250L);
        assertEquals(0.0f, fade.value(), 1e-6f);
        assertTrue(Style7TargetEsp.marker(Style7TargetEsp.Look.MODERN));
        assertFalse(Style7TargetEsp.marker(Style7TargetEsp.Look.RING));
        assertEquals(224, Style7TargetEsp.ringAlpha(0.88f));
        assertEquals(2, Style7TargetEsp.ringAlpha(0.01f));
    }
}
