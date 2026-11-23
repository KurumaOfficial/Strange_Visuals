package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

final class LinkenZoomMotionTest {
    private static final float STRENGTH = 0.80f;
    private static final float SMOOTHNESS = 0.89f;
    private static final float EPSILON = 1e-6f;

    @Test
    void interpolatesBetweenTicksAndReversesFromTheCurrentProgress() {
        var zoom = new LinkenZoomMotion();
        zoom.advance(true, SMOOTHNESS);
        assertEquals(1.0f, zoom.factor(0.0f, STRENGTH));
        assertEquals(0.955f, zoom.factor(0.5f, STRENGTH), EPSILON);
        assertEquals(0.91f, zoom.factor(1.0f, STRENGTH), EPSILON);

        zoom.advance(true, SMOOTHNESS);
        assertEquals(0.865f, zoom.factor(0.5f, STRENGTH), EPSILON);
        assertEquals(0.82f, zoom.factor(1.0f, STRENGTH), EPSILON);
        zoom.advance(false, SMOOTHNESS);
        assertEquals(0.865f, zoom.factor(0.5f, STRENGTH), EPSILON);
        zoom.advance(false, SMOOTHNESS);
        assertEquals(1.0f, zoom.factor(1.0f, STRENGTH));
    }

    @Test
    void reachesBothEndpointsAndClearsTickHistoryOnReset() {
        var zoom = new LinkenZoomMotion();
        zoom.advance(true, LinkenZoomMotion.MIN_SMOOTHNESS);
        assertEquals(0.05f, zoom.factor(1.0f, LinkenZoomMotion.MAX_STRENGTH), EPSILON);
        assertEquals(1.0f, zoom.factor(1.0f, LinkenZoomMotion.MIN_STRENGTH));

        zoom.advance(false, LinkenZoomMotion.MAX_SMOOTHNESS);
        assertEquals(0.2575f, zoom.factor(1.0f, STRENGTH), EPSILON);
        zoom.reset();
        assertEquals(1.0f, zoom.factor(0.5f, STRENGTH));
        for (int tick = 0; tick < 10; tick++) {
            zoom.advance(true, SMOOTHNESS);
        }
        assertEquals(0.25f, zoom.factor(0.0f, STRENGTH), EPSILON);
        assertEquals(0.25f, zoom.factor(1.0f, STRENGTH), EPSILON);
    }

    @Test
    void swapsModeControlsAndKeepsTheSystemAndLinkenValues() {
        var feature = new ZoomFeature();
        var overrides = new FakeOverrides();
        var services = new TestServices();
        services.put(Overrides.class, overrides);
        Setting<ZoomFeature.Mode> mode = setting(feature, "mode");
        Setting<Integer> key = setting(feature, "key");
        Setting<Integer> fov = setting(feature, "fov");
        Setting<Integer> wheelStep = setting(feature, "wheelstep");
        Setting<Float> strength = setting(feature, "linkenstrength");
        Setting<Float> smoothness = setting(feature, "linkensmoothness");

        feature.onEnable(services);
        assertEquals(feature, overrides.get(OverrideSlots.ZOOM_CAMERA));
        assertEquals(ZoomFeature.Mode.SYSTEM, mode.value());
        assertEquals(GLFW.GLFW_KEY_C, key.value());
        assertEquals(30, fov.value());
        assertEquals(5, wheelStep.value());
        assertTrue(fov.isVisible());
        assertTrue(wheelStep.isVisible());
        assertFalse(strength.isVisible());
        fov.set(35);

        mode.set(ZoomFeature.Mode.LINKEN);
        assertEquals(STRENGTH, strength.value());
        assertEquals(SMOOTHNESS, smoothness.value());
        assertTrue(key.isVisible());
        assertTrue(strength.isVisible());
        assertTrue(smoothness.isVisible());
        assertFalse(fov.isVisible());
        assertFalse(wheelStep.isVisible());
        assertFalse(feature.scroll(1.0));
        strength.set(0.35f);

        mode.set(ZoomFeature.Mode.SYSTEM);
        assertEquals(35, fov.value());
        assertTrue(wheelStep.isVisible());
        mode.set(ZoomFeature.Mode.LINKEN);
        assertEquals(0.35f, strength.value());
        assertEquals(1.0f, feature.factor());
        feature.onDisable(services);
        assertNull(overrides.get(OverrideSlots.ZOOM_CAMERA));
    }

    @SuppressWarnings("unchecked")
    private static <T> Setting<T> setting(ZoomFeature feature, String id) {
        return (Setting<T>) feature.setting(id).orElseThrow();
    }
}
