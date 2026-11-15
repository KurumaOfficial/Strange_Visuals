package dev.kuruma.features.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import dev.kuruma.api.client.BrightOverride;
import org.junit.jupiter.api.Test;

class BrightFeatureTest {

    /** Records what the lightmap hook would read. */
    private static final class StubBright implements BrightOverride {
        private float brightness;

        @Override
        public float brightness() {
            return brightness;
        }

        @Override
        public void set(float brightness) {
            this.brightness = brightness;
        }
    }

    private final StubBright bright = new StubBright();
    private final TestServices registry = new TestServices();
    private final BrightFeature feature = new BrightFeature();

    private void enable() {
        registry.put(BrightOverride.class, bright);
        feature.onEnable(registry);
    }

    @Test
    void enablingStartsAtTheFullBoost() {
        enable();

        assertEquals(BrightFeature.DEFAULT_BRIGHTNESS, bright.brightness(), 1.0e-6f);
        assertFalse(feature.enabledByDefault(), "a world-wide brightness change must be opt-in");
    }

    @Test
    void theSliderDrivesTheOverride() {
        enable();

        feature.brightness().set(0.4f);
        assertEquals(0.4f, bright.brightness(), 1.0e-6f);

        feature.brightness().set(0.0f);
        assertEquals(0.0f, bright.brightness(), 1.0e-6f);
    }

    @Test
    void disablingRestoresVanillaBrightness() {
        enable();
        feature.brightness().set(0.7f);

        feature.onDisable(registry);

        assertEquals(0.0f, bright.brightness(), 1.0e-6f);
    }
}
