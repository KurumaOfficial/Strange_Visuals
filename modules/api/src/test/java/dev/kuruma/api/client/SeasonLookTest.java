package dev.kuruma.api.client;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots.AutumnWet;
import dev.kuruma.api.client.OverrideSlots.SeasonLook;
import org.junit.jupiter.api.Test;

/** When autumn gives the surfaces something to do (ADR-0449, ADR-0450). */
final class SeasonLookTest {

    private static SeasonLook look(boolean foliage, boolean litter, boolean tone, boolean lite) {
        return new SeasonLook(true, 0, 1.0f, foliage, litter, tone, lite, 1.0f, true, 0.55f, AutumnWet.INTERMITTENT);
    }

    @Test
    void theStandardAutumnWorksTheSurfaces() {
        assertTrue(SeasonLook.PLAIN.touchesSurface());
        assertFalse(SeasonLook.PLAIN.lite());
    }

    @Test
    void crownsAndLeavesOnTheGroundNeedTheSurfaceInAnyTone() {
        assertTrue(look(true, false, false, false).touchesSurface());
        assertTrue(look(false, true, true, true).touchesSurface());
    }

    @Test
    void theFullToneAloneNeedsTheSurfaceForTheLightOnTheFaces() {
        assertTrue(look(false, false, true, false).touchesSurface());
    }

    @Test
    void theLightToneWithNoPaintAndNoLeavesLeavesTheSurfacesAlone() {
        assertFalse(look(false, false, true, true).touchesSurface());
        assertFalse(look(false, false, false, false).touchesSurface());
        // lite means nothing without the tone
        assertFalse(look(false, false, false, true).touchesSurface());
    }
}
