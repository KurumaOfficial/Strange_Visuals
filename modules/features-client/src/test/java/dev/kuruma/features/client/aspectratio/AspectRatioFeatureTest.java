package dev.kuruma.features.client.aspectratio;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.AspectRatioService;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AspectRatioFeatureTest {
    @Test
    void featureRegistersDisabledWithSoupSettings() {
        AspectRatioFeature feature = new AspectRatioFeature(new RecordingProjection());

        assertEquals("aspectratio", feature.id());
        assertEquals(FeatureCategory.OTHER, feature.category());
        assertEquals(3, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertTrue(feature.showEnable());
    }

    @Test
    void enablePublishesSoupDefaultFactor() {
        RecordingProjection projection = new RecordingProjection();
        AspectRatioFeature feature = new AspectRatioFeature(projection);

        feature.onEnable();

        assertTrue(projection.active);
        assertEquals(1.0f, projection.ratio);
        assertEquals(1.0f, feature.ratio());
    }

    @Test
    void tickPublishesFactorAndPreset() {
        RecordingProjection projection = new RecordingProjection();
        AspectRatioFeature feature = new AspectRatioFeature(projection);

        set(feature, "factor", 1.25f);
        feature.onTick();
        assertEquals(1.25f, projection.ratio);

        set(feature, "usepreset", true);
        set(feature, "preset", AspectPreset.RATIO_21_9);
        feature.onTick();
        assertEquals(2.3333333f, projection.ratio);
        assertEquals(2.3333333f, feature.ratio());

        set(feature, "usepreset", false);
        set(feature, "factor", 0.75f);
        feature.onTick();
        assertEquals(0.75f, projection.ratio);
    }

    @Test
    void disableRestoresVanillaProjection() {
        RecordingProjection projection = new RecordingProjection();
        AspectRatioFeature feature = new AspectRatioFeature(projection);

        feature.onEnable();
        feature.onDisable();

        assertTrue(projection.resetCalled);
        assertFalse(projection.active);
    }

    @SuppressWarnings("unchecked")
    private static void set(AspectRatioFeature feature, String id, Object value) {
        Setting<Object> setting = (Setting<Object>) feature.settings().stream()
            .filter(candidate -> candidate.id().equals(id))
            .findFirst()
            .orElseThrow();
        setting.set(value);
    }

    private static final class RecordingProjection implements AspectRatioService {
        private boolean active;
        private float ratio;
        private boolean resetCalled;

        @Override
        public void apply(boolean active, float ratio) {
            this.active = active;
            this.ratio = ratio;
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
        public float ratio() {
            return ratio;
        }
    }
}
