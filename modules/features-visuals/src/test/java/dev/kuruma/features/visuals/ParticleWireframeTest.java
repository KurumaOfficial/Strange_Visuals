package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import java.util.HashSet;
import org.junit.jupiter.api.Test;

final class ParticleWireframeTest {
    @Test
    @SuppressWarnings("unchecked")
    void classicShapesExtendTheExistingChoiceAndKeepTheirOwnRotationSetting() {
        var ambient = new AmbientParticlesFeature();
        var variant = (EnumSetting<AmbientParticlesFeature.Variant>) ambient.setting("variant").orElseThrow();
        variant.set(AmbientParticlesFeature.Variant.STYLE6);
        var type = (EnumSetting<Style6WorldParticles.ClassicType>) ambient.setting("style6texture").orElseThrow();
        var rotation = (FloatSetting) ambient.setting("style6rotation").orElseThrow();
        assertEquals("CIRCLE", type.value().name());
        assertFalse(rotation.isVisible());
        for (TexturedParticles.Texture texture : TexturedParticles.Texture.values()) {
            var existing = Style6WorldParticles.ClassicType.valueOf(texture.name());
            assertEquals(texture, existing.texture);
            assertNull(existing.wireframe);
        }
        type.set(Style6WorldParticles.ClassicType.CUBE);
        assertTrue(rotation.isVisible());
        assertEquals(ParticleWireframe.Shape.CUBE, type.value().wireframe);
        type.set(Style6WorldParticles.ClassicType.DIAMOND);
        assertTrue(rotation.isVisible());
        assertEquals(ParticleWireframe.Shape.DIAMOND, type.value().wireframe);
        assertEquals(1.0f, rotation.get());
        rotation.set(0.0f);
        assertEquals(0.0f, rotation.get());
    }

    @Test
    void bothShapesHaveTwelveDistinctEdgesAndKeepColorAlpha() {
        assertEquals(8, ParticleWireframe.Shape.CUBE.vertices.length / 3);
        assertEquals(6, ParticleWireframe.Shape.DIAMOND.vertices.length / 3);
        for (var shape : ParticleWireframe.Shape.values()) {
            var edges = new HashSet<Integer>();
            for (int i = 0; i < shape.edges.length; i += 2) {
                int a = shape.edges[i];
                int b = shape.edges[i + 1];
                assertTrue(a >= 0 && a < shape.vertices.length / 3);
                assertTrue(b >= 0 && b < shape.vertices.length / 3 && a != b);
                assertTrue(edges.add(Math.min(a, b) * 8 + Math.max(a, b)));
            }
            assertEquals(12, edges.size());
        }
        assertEquals(0x4DFFFFFF, ParticleWireframe.shaded(0x4DFFFFFF, -1.0f));
        assertEquals(0x4D737373, ParticleWireframe.shaded(0x4DFFFFFF, 1.0f));
    }

    @Test
    void rotationInterpolatesAndZeroSpeedKeepsTheInitialAngle() {
        assertEquals(2.0f, ParticleWireframe.turn(2.0f, -0.25f, 1, 0.0f), 1e-6f);
        assertEquals(1.875f, ParticleWireframe.turn(2.0f, -0.25f, 1, 0.5f), 1e-6f);
        assertEquals(2.0f, ParticleWireframe.turn(2.0f, 0.0f, 40, 0.5f), 1e-6f);
    }
}
