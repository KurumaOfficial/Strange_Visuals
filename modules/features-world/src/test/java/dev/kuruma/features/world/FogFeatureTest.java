package dev.kuruma.features.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.FogTint;
import org.junit.jupiter.api.Test;

class FogFeatureTest {

    /** Records what the hook would read. */
    private static final class StubTint implements FogTint {
        private boolean active;
        private int color;

        @Override
        public boolean isActive() {
            return active;
        }

        @Override
        public int color() {
            return color;
        }

        @Override
        public void set(boolean active, int color) {
            this.active = active;
            this.color = color;
        }
    }

    private final StubTint tint = new StubTint();
    private final TestServices registry = new TestServices();
    private final FogFeature feature = new FogFeature();

    private FogFeature enabled() {
        registry.put(FogTint.class, tint);
        feature.onEnable(registry);
        return feature;
    }

    @Test
    void theTintFollowsTheSetting() {
        enabled();
        assertFalse(tint.isActive(), "off by default: the hook must stay vanilla");

        feature.customColor().set(true);
        assertTrue(tint.isActive());
        assertEquals(0xFF8AA6C8, tint.color());

        feature.color().set(0xFF102030);
        assertEquals(0xFF102030, tint.color());
    }

    @Test
    void disablingRestoresVanillaFog() {
        enabled();
        feature.customColor().set(true);

        feature.onDisable(registry);

        assertFalse(tint.isActive());
    }

    @Test
    void changingTheColourWhileOffKeepsTheTintOff() {
        enabled();
        feature.color().set(0xFF445566);

        assertFalse(tint.isActive(), "a hidden colour must not turn the tint on");
    }
}
