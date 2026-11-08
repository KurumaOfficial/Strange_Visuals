package dev.kuruma.features.client.bright;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.BrightService;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BrightFeatureTest {
    @Test
    void featureRegistersDisabledWithSoupSettings() {
        BrightFeature feature = new BrightFeature(new RecordingLightmap());

        assertEquals("bright", feature.id());
        assertEquals(FeatureCategory.WORLD, feature.category());
        assertEquals(1, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertTrue(feature.showEnable());
    }

    @Test
    void enablePublishesSoupDefault() {
        RecordingLightmap lightmap = new RecordingLightmap();
        BrightFeature feature = new BrightFeature(lightmap);

        feature.onEnable();

        assertTrue(lightmap.active);
        assertEquals(1.0f, lightmap.brightness);
    }

    @Test
    void tickPublishesSliderValue() {
        RecordingLightmap lightmap = new RecordingLightmap();
        BrightFeature feature = new BrightFeature(lightmap);

        set(feature, 0.25f);
        feature.onTick();

        assertTrue(lightmap.active);
        assertEquals(0.25f, lightmap.brightness);
    }

    @Test
    void disableRestoresVanillaGamma() {
        RecordingLightmap lightmap = new RecordingLightmap();
        BrightFeature feature = new BrightFeature(lightmap);

        feature.onEnable();
        feature.onDisable();

        assertTrue(lightmap.resetCalled);
        assertFalse(lightmap.active);
    }

    @SuppressWarnings("unchecked")
    private static void set(BrightFeature feature, float value) {
        ((Setting<Float>) feature.settings().get(0)).set(value);
    }

    private static final class RecordingLightmap implements BrightService {
        private boolean active;
        private float brightness;
        private boolean resetCalled;

        @Override
        public void apply(boolean active, float brightness) {
            this.active = active;
            this.brightness = brightness;
        }

        @Override
        public void reset() {
            active = false;
            resetCalled = true;
        }

        @Override
        public boolean active() {
            return active;
        }

        @Override
        public float brightness() {
            return brightness;
        }
    }
}
