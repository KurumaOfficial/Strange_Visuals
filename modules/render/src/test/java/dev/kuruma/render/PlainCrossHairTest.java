package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.api.hud.CrossHairView;
import org.junit.jupiter.api.Test;

/** The sixth style's cross: the gap and its spread while the attack recharges. */
final class PlainCrossHairTest {

    @Test
    void aDynamicCrossSpreadsByUpToEightUnits() {
        var still = new CrossHairView.PlainCross(3, 1, 2, true, false, true, false, -1);
        var dynamic = new CrossHairView.PlainCross(3, 1, 2, true, false, true, true, -1);
        assertEquals(2.0f, PlainCrossHair.gap(still, 0.0f));
        assertEquals(10.0f, PlainCrossHair.gap(dynamic, 0.0f));
        assertEquals(6.0f, PlainCrossHair.gap(dynamic, 0.5f));
        assertEquals(2.0f, PlainCrossHair.gap(dynamic, 1.0f));
        assertEquals(0xFFFF4040, PlainCrossHair.TARGET);
    }
}
