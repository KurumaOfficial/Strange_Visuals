package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

final class HaloFeatureTest {

    @Test
    void settingsKeepTheReferenceDefaultsRangesAndSteps() {
        var feature = new HaloFeature();
        var thickness = (FloatSetting) feature.setting("thickness").orElseThrow();
        var radius = (FloatSetting) feature.setting("radius").orElseThrow();
        var height = (FloatSetting) feature.setting("height").orElseThrow();
        var clientColor = (BooleanSetting) feature.setting("clientcolor").orElseThrow();
        var color = (ColorSetting) feature.setting("color").orElseThrow();

        assertEquals(0.05f, thickness.get());
        assertEquals(0.5f, radius.get());
        assertEquals(-0.1f, height.get());
        assertTrue(clientColor.get());
        assertEquals(0xFFFFFFFF, color.get());
        assertFalse(color.isVisible());
        clientColor.set(false);
        assertTrue(color.isVisible());
        thickness.set(0.5f);
        assertEquals(0.2f, thickness.get());
        radius.set(0.31f);
        assertEquals(0.3f, radius.get(), 1e-6f);
        height.set(-2f);
        assertEquals(-1f, height.get());
        assertFalse(feature.visibleInMenu());
    }

    @Test
    void aHelmetLowersTheHalo() {
        assertEquals(-0.1f, HaloRing.lift(-0.1f, false));
        assertEquals(-0.1f - 0.08f, HaloRing.lift(-0.1f, true));
    }

    @Test
    void facesAreATopAndABottomRingWithWallsFadingBetween() {
        List<float[]> vertices = new ArrayList<>();
        HaloRing.faces(0.5f, 0.05f, (x, y, z, alpha) -> vertices.add(new float[] {x, y, z, alpha}));
        // Eight triangles a segment: two on top, two below, two on each wall.
        assertEquals(HaloRing.SEGMENTS * 8 * 3, vertices.size());
        for (float[] vertex : vertices) {
            float distance = (float) Math.sqrt(vertex[0] * vertex[0] + vertex[2] * vertex[2]);
            assertTrue(Math.abs(distance - 0.5f) < 1e-5f || Math.abs(distance - 0.55f) < 1e-5f);
            if (vertex[1] == HaloRing.TOP) {
                assertEquals(180f / 255f, vertex[3], 1e-6f);
            } else {
                assertEquals(HaloRing.BOTTOM, vertex[1]);
                assertEquals(120f / 255f, vertex[3], 1e-6f);
            }
        }
        // The first segment starts on the positive z axis and turns five degrees a segment.
        assertEquals(0f, vertices.get(0)[0]);
        assertEquals(0.5f, vertices.get(0)[2]);
        assertEquals((float) Math.sin(Math.toRadians(5)) * 0.55f, vertices.get(2)[0], 1e-7f);
    }

    @Test
    void edgesAreFourCirclesOpaqueOnTop() {
        List<float[]> lines = new ArrayList<>();
        HaloRing.edges(0.5f, 0.05f,
            (x0, y0, z0, x1, y1, z1, dx, dz, alpha) -> lines.add(new float[] {x0, y0, z0, dx, dz, alpha}));
        assertEquals(HaloRing.SEGMENTS * 4, lines.size());
        for (int circle = 0; circle < 4; circle++) {
            float[] first = lines.get(circle * HaloRing.SEGMENTS);
            assertEquals(circle % 2 == 0 ? 0.5f : 0.55f, first[2], 1e-6f);
            assertEquals(circle < 2 ? HaloRing.TOP : HaloRing.BOTTOM, first[1]);
            assertEquals(circle < 2 ? 1f : 120f / 255f, first[5], 1e-6f);
            assertEquals(1f, first[3] * first[3] + first[4] * first[4], 1e-5f);
        }
    }
}
