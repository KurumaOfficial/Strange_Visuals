package dev.kuruma.features.client.time;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.TimeService;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TimeFeatureTest {
    @Test
    void featureRegistersDisabledWithSoupSettings() {
        TimeFeature feature = new TimeFeature(new RecordingTime());

        assertEquals("time", feature.id());
        assertEquals(FeatureCategory.WORLD, feature.category());
        assertEquals(1, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertTrue(feature.showEnable());
    }

    @Test
    void enablePublishesSoupDefault() {
        RecordingTime time = new RecordingTime();
        TimeFeature feature = new TimeFeature(time);

        feature.onEnable();

        assertTrue(time.active);
        assertEquals(12.0f, time.hours);
    }

    @Test
    void tickPublishesSliderValue() {
        RecordingTime time = new RecordingTime();
        TimeFeature feature = new TimeFeature(time);

        set(feature, 6.0f);
        feature.onTick();

        assertTrue(time.active);
        assertEquals(6.0f, time.hours);
    }

    @Test
    void disableRestoresServerTime() {
        RecordingTime time = new RecordingTime();
        TimeFeature feature = new TimeFeature(time);

        feature.onEnable();
        feature.onDisable();

        assertTrue(time.resetCalled);
        assertFalse(time.active);
    }

    @SuppressWarnings("unchecked")
    private static void set(TimeFeature feature, float value) {
        ((Setting<Float>) feature.settings().get(0)).set(value);
    }

    private static final class RecordingTime implements TimeService {
        private boolean active;
        private float hours;
        private boolean resetCalled;

        @Override
        public void apply(boolean active, float hours) {
            this.active = active;
            this.hours = hours;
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
        public float hours() {
            return hours;
        }
    }
}
