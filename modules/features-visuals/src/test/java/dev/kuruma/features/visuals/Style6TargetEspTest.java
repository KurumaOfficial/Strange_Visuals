package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The sixth style's Target ESP against the reference's fades, curves and trail history (ADR-0120). */
final class Style6TargetEspTest {

    @Test
    void aFadeRunsHalfASecondLinearlyFromWhereItStands() {
        Style6TargetEsp.Fade fade = new Style6TargetEsp.Fade();
        assertFalse(fade.running(0));
        fade.toward(1.0, 1000);
        fade.update(1250);
        assertEquals(0.5, fade.value(), 1e-9);
        fade.update(1500);
        assertEquals(1.0, fade.value(), 1e-9);
        assertFalse(fade.running(1500));
        fade.toward(0.0, 2000);
        fade.update(2100);
        assertEquals(0.8, fade.value(), 1e-9);
    }

    @Test
    void aFadeInUnderWayIsNotTurnedBackAsInTheReference() {
        Style6TargetEsp.Fade fade = new Style6TargetEsp.Fade();
        fade.toward(1.0, 0);
        fade.update(100);
        fade.toward(0.0, 100);
        fade.update(300);
        assertEquals(0.6, fade.value(), 1e-9);
        assertEquals(1.0, fade.target());
        fade.update(500);
        fade.toward(0.0, 600);
        fade.update(850);
        assertEquals(0.5, fade.value(), 1e-9);
    }

    @Test
    void aHitSpeedsUpWithinItsFirstSixthAndEasesBack() {
        assertEquals(0.0f, Style6TargetEsp.hitCurve(0.0f), 1e-6f);
        assertEquals(0.5f, Style6TargetEsp.hitCurve(0.075f), 1e-6f);
        assertEquals(1.0f, Style6TargetEsp.hitCurve(0.15f), 1e-6f);
        assertEquals(0.5f, Style6TargetEsp.hitCurve(0.575f), 1e-6f);
        assertEquals(0.0f, Style6TargetEsp.hitCurve(1.0f), 1e-6f);
    }

    @Test
    void theHurtTintMovesEachChannelTowardTheDamageColourTruncated() {
        assertEquals(0xFFFFFFFF, Style6TargetEsp.blend(0xFFFFFFFF, 0xFFFF3232, 0.0f));
        assertEquals(0xFFFF3232, Style6TargetEsp.blend(0xFFFFFFFF, 0xFFFF3232, 1.0f));
        int half = Style6TargetEsp.blend(0xFFFFFFFF, 0xFFFF3232, 0.5f);
        assertEquals(0xFFFF9898, half);
    }

    @Test
    void theCircleEasesFromTheHeadToTheFeetAndBack() {
        assertEquals(1.0, Style6TargetEsp.circleHeight(0.0), 1e-9);
        assertEquals(0.5, Style6TargetEsp.circleHeight(Math.PI / 2), 1e-6);
        assertEquals(0.0, Style6TargetEsp.circleHeight(Math.PI - 1e-9), 1e-6);
        assertTrue(Style6TargetEsp.falling(Math.PI + 0.1));
        assertFalse(Style6TargetEsp.falling(Math.PI - 0.1));
        assertEquals(0.125, Style6TargetEsp.circleHeight(Math.PI + Math.PI / 4), 1e-6);
    }

    @Test
    void theRibbonHashIsTheReferencesFractionalSine() {
        float value = (float) (Math.sin(8 * 12.9898F + 1.7F) * 43758.56F);
        assertEquals(value - (float) Math.floor(value), Style6TargetEsp.hash(8));
        assertTrue(Style6TargetEsp.hash(1) >= 0.0f && Style6TargetEsp.hash(1) < 1.0f);
        assertEquals(0.5f, Style6TargetEsp.smoothstep(0.5f), 1e-6f);
        assertEquals(1.0f, Style6TargetEsp.smoothstep(2.0f));
    }

    @Test
    void theTrailHistoryInterpolatesKeepsFourMillisecondsApartAndRestartsOnAJump() {
        Style6TargetEsp.RibbonHistory history = new Style6TargetEsp.RibbonHistory();
        history.add(1.0, 0.0, 0.0, 0.0);
        history.add(1.1, 1.0, 2.0, 3.0);
        history.at(1.05);
        assertEquals(0.5, history.x, 1e-9);
        assertEquals(1.0, history.y, 1e-9);
        history.at(0.5);
        assertEquals(0.0, history.x, 1e-9);
        history.at(2.0);
        assertEquals(1.0, history.x, 1e-9);
        history.add(1.102, 5.0, 2.0, 3.0);
        history.at(1.2);
        assertEquals(5.0, history.x, 1e-9);
        history.add(1.3, 20.0, 2.0, 3.0);
        history.at(0.0);
        assertEquals(20.0, history.x, 1e-9);
    }

    @Test
    void theSmoothedTrailWeighsFiveReadsOneTwoThreeTwoOne() {
        Style6TargetEsp.RibbonHistory history = new Style6TargetEsp.RibbonHistory();
        history.add(0.0, 0.0, 0.0, 0.0);
        history.add(1.0, 1.0, 0.0, 0.0);
        history.smoothed(0.5);
        assertEquals(0.5, history.x, 1e-9);
        history.smoothed(0.0);
        double expected = (2 * 0.025 + 1 * 0.05) / 9.0;
        assertEquals(expected, history.x, 1e-6);
    }

    @Test
    void scannerStandsAtTheFeetAndTurnsAtTheHead() {
        assertEquals(0.0f, Style6TargetEsp.scannerPhase(0.0), 1e-6f);
        assertEquals(0.5f, Style6TargetEsp.scannerPhase(Math.PI / 2.0), 1e-6f);
        assertEquals(1.0f, Style6TargetEsp.scannerPhase(Math.PI), 1e-6f);
        assertEquals(0.0f, Style6TargetEsp.scannerPhase(2.0 * Math.PI), 1e-6f);
        assertEquals("SCANNER", Style6TargetEsp.Mode.values()[Style6TargetEsp.Mode.values().length - 1].name());
    }
}
