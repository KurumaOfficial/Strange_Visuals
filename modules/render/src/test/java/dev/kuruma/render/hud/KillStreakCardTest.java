package dev.kuruma.render.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** The kill streak card's curves against the reference's numbers (ADR-0187). */
final class KillStreakCardTest {

    @Test
    void keyframesPassThroughTheirValues() {
        assertEquals(0.6f, k3(0, 0.6f, 1.12f, 1), 1e-6);
        assertEquals(1.12f, k3(0.5f, 0.6f, 1.12f, 1), 1e-6);
        assertEquals(1, k3(1, 0.6f, 1.12f, 1), 1e-6);
        assertEquals(1.06f, k4(0.5f, 0.7f, 1.06f, 0.98f, 1), 1e-6);
        assertEquals(0.98f, k4(0.75f, 0.7f, 1.06f, 0.98f, 1), 1e-6);
        assertEquals(1, k4(1, 0.7f, 1.06f, 0.98f, 1), 1e-6);
        // Smoothstep between: a quarter of the way to the middle key is 0.15625 of the step.
        assertEquals(0.6f + 0.52f * 0.15625f, k3(0.125f, 0.6f, 1.12f, 1), 1e-6);
    }

    @Test
    void theRiseCurveOvershootsAsTheReferenceCurve() {
        assertEquals(0, StreakMotion.cubicBezier(0.22f, 1.2f, 0.36f, 1, 0));
        assertEquals(1, StreakMotion.cubicBezier(0.22f, 1.2f, 0.36f, 1, 1));
        float peak = 0;
        for (int i = 1; i < 100; i++) {
            peak = Math.max(peak, StreakMotion.cubicBezier(0.22f, 1.2f, 0.36f, 1, i / 100f));
        }
        // cubic-bezier(0.22, 1.2, 0.36, 1) goes past 1 before it settles.
        assertEquals(true, peak > 1.0f && peak < 1.1f);
        // The straight curve is the identity.
        assertEquals(0.3f, StreakMotion.cubicBezier(1 / 3f, 1 / 3f, 2 / 3f, 2 / 3f, 0.3f), 1e-3);
    }

    private static float k3(float p, float a, float b, float c) {
        return StreakMotion.track(new float[] {0, 0.5f, 1}, new float[] {a, b, c}, p);
    }

    private static float k4(float p, float a, float b, float c, float d) {
        return StreakMotion.track(new float[] {0, 0.5f, 0.75f, 1}, new float[] {a, b, c, d}, p);
    }

    @Test
    void theMotionPopsUnderTheThirdTierAndSlamsFromIt() {
        StreakMotion motion = new StreakMotion();
        motion.at(0, 0, 0);
        assertEquals(0.7f, motion.scale, 1e-6);
        assertEquals(-7, motion.dy, 1e-6);
        assertEquals(2.5f, motion.ghost, 1e-6);
        motion.at(0, 480, 0);
        assertEquals(1, motion.scale, 1e-6);
        assertEquals(0, motion.dy, 1e-6);
        motion.at(2, 0, 0);
        assertEquals(0.6f, motion.scale, 1e-6);
        assertEquals(1.5f, motion.dy, 1e-6);
        assertEquals(0, motion.ghost);
        motion.at(2, 620, 0);
        assertEquals(1, motion.scale, 1e-6);
        assertEquals(0, motion.dx, 1e-6);
        // Rampage breathes by 2.5 % at the middle of its 1.6 s.
        motion.at(4, 10_000, 800);
        assertEquals(1.025f, motion.scale, 1e-5);
        assertEquals(0.5f, KillStreakCard.unit(240, 480));
        assertEquals(0, KillStreakCard.unit(-5, 480));
        assertEquals(1, KillStreakCard.unit(900, 480));
    }

    @Test
    void theShimmerRunsTitleAccentPeakAccentTitle() {
        int accent = 0xFF2BE886;
        int title = 0xFFEEFFF5;
        assertEquals(title, KillStreakCard.shimmer(0, accent, title, 0xFFFFFFFF));
        assertEquals(accent, KillStreakCard.shimmer(0.25f, accent, title, 0xFFFFFFFF));
        assertEquals(0xFFFFFFFF, KillStreakCard.shimmer(0.5f, accent, title, 0xFFFFFFFF));
        assertEquals(0xFF000000, KillStreakCard.shimmer(0.5f, accent, title, 0xFF000000));
        assertEquals(accent, KillStreakCard.shimmer(1.75f, accent, title, 0xFFFFFFFF));
    }

    @Test
    void theTurningEdgeHasTwoHeads() {
        assertEquals(1, ConicBorder.strength(1, 0, 0), 1e-6);
        assertEquals(1, ConicBorder.strength(-1, -1e-7f, 0), 1e-3);
        assertEquals(0.125f, ConicBorder.strength(0, 1, 0), 1e-6);
        // Turning by a quarter moves the head to the bottom.
        assertEquals(Math.pow(1 - 0.01 / Math.PI, 3), ConicBorder.strength(0, 1, (float) (Math.PI / 2 - 0.01)), 1e-4);
    }
}
