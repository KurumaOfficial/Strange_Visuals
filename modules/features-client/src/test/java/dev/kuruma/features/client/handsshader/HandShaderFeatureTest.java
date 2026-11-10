package dev.kuruma.features.client.handsshader;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HandShaderFeatureTest {
    @Test
    void featureExposesSoupMetadata() {
        HandShaderFeature feature = new HandShaderFeature();

        assertEquals("handsshader", feature.id());
        assertEquals(FeatureCategory.VISUALS, feature.category());
        assertEquals(43, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertFalse(feature.active());
    }

    @Test
    void shadersArePackaged() {
        for (String shader : new String[]{
            "solid", "chroma", "balatro", "smoke", "stripes", "snow", "glow", "glass", "blend",
            "composite"
        }) {
            String path = "/assets/kuruma_features_client/shaders/hand/" + shader + ".fsh";
            try (java.io.InputStream stream = HandShaderFeatureTest.class.getResourceAsStream(path)) {
                assertTrue(stream != null, "missing hand shader " + path);
            } catch (java.io.IOException exception) {
                throw new AssertionError("cannot read hand shader " + path, exception);
            }
        }
    }

    @Test
    void settingsMatchSoupDefaults() {
        Map<String, Setting<?>> settings = settings(new HandShaderFeature());

        assertEquals(true, value(settings, "dualshadermode"));
        assertEquals(HandShaderMode.GLASS, value(settings, "mainshader"));
        assertEquals(HandShaderMode.GLOW, value(settings, "shader1"));
        assertEquals(HandShaderMode.SMOKE, value(settings, "shader2"));
        assertEquals(HandShaderBlendMode.ADD, value(settings, "blendmode"));
        assertEquals(1.0f, value(settings, "blendintensity"));
        assertEquals(0xFFE91E63, value(settings, "solidcolor1"));
        assertEquals(0xFF9B59B6, value(settings, "solidcolor2"));
        assertEquals(0.3f, value(settings, "chromaspeed"));
        assertEquals(0xFF95A5A6, value(settings, "smokecolor"));
        assertEquals(0.3f, value(settings, "stripeswidth"));
        assertEquals(0xFFFFFFFF, value(settings, "snowcolor"));
        assertEquals(true, value(settings, "fillglow"));
        assertEquals(5.0f, value(settings, "glowdispersion"));
        assertEquals(50.0f, value(settings, "glassblursize"));
        assertEquals(true, value(settings, "glasschromatic"));
        assertEquals(false, value(settings, "glassdistortion"));
        assertEquals(true, value(settings, "glasshidehand"));
        assertEquals(70.0f, value(settings, "glassbackgroundblur"));
    }

    @Test
    void glassVisibilityFollowsTheHideHandToggle() {
        Map<String, Setting<?>> settings = settings(new HandShaderFeature());
        Setting<?> hideHand = settings.get("glasshidehand");
        Setting<?> blurSize = settings.get("glassblursize");
        Setting<?> backgroundBlur = settings.get("glassbackgroundblur");
        Setting<?> mainShader = settings.get("mainshader");

        assertTrue(hideHand.isVisible());
        assertFalse(blurSize.isVisible());
        assertTrue(backgroundBlur.isVisible());

        set(hideHand, false);
        assertTrue(blurSize.isVisible());
        assertFalse(backgroundBlur.isVisible());

        set(mainShader, HandShaderMode.SOLID);
        assertFalse(hideHand.isVisible());
        assertFalse(blurSize.isVisible());
        assertFalse(backgroundBlur.isVisible());
    }

    @Test
    void enableLifecycleTracksTheServiceBridge() {
        HandShaderFeature feature = new HandShaderFeature();

        assertFalse(feature.active());
        feature.onEnable();
        assertTrue(feature.active());
        feature.onDisable();
        assertFalse(feature.active());
    }

    private static Map<String, Setting<?>> settings(HandShaderFeature feature) {
        Map<String, Setting<?>> settings = new HashMap<>();
        for (Setting<?> setting : feature.settings()) {
            settings.put(setting.id(), setting);
        }
        return settings;
    }

    private static Object value(Map<String, Setting<?>> settings, String id) {
        return settings.get(id).value();
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
