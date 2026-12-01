package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import dev.kuruma.api.hud.HudElements;
import org.junit.jupiter.api.Test;

class GraphFeatureTest {

    @Test
    void levelsSpanTheWindowFromLowestToHighest() {
        float[] out = new float[4];
        float span = GraphFeature.normalise(new float[] {60, 90, 120, 90}, 4, out);
        assertEquals(60, span, 1e-6);
        assertEquals(0, out[0], 1e-6);
        assertEquals(0.5f, out[1], 1e-6);
        assertEquals(1, out[2], 1e-6);
        assertEquals(0.5f, out[3], 1e-6);
    }

    @Test
    void aFlatRunSitsInTheMiddle() {
        float[] out = new float[3];
        assertEquals(0, GraphFeature.normalise(new float[] {30, 30, 30}, 3, out), 1e-6);
        assertEquals(0.5f, out[0], 1e-6);
        assertEquals(0.5f, out[2], 1e-6);
    }

    @Test
    void anEmptyGraphHasNoContent() {
        var feature = new GraphFeature();
        assertFalse(feature.hasContent());
        assertEquals("graph", HudElements.GRAPH.id());
        assertEquals(100, feature.capacity());
    }
}
