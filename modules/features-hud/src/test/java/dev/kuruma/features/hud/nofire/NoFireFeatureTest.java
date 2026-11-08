package dev.kuruma.features.hud.nofire;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.FireOverlayService;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NoFireFeatureTest {
    @Test
    void publishesSettingsAndResetsOnDisable() {
        TestFire fire = new TestFire();
        NoFireFeature feature = new NoFireFeature(fire);

        assertFalse(feature.isEnabledByDefault());
        assertEquals("nofire", feature.id());
        assertEquals(FeatureCategory.HUD, feature.category());
        assertEquals(3, feature.settings().size());

        feature.onEnable();
        assertTrue(fire.active);
        assertFalse(fire.hidden);
        assertEquals(-0.2f, fire.yOffset, 0.0001f);
        assertEquals(0.5f, fire.alpha, 0.0001f);

        set(feature.settings().get(0), true);
        feature.onTick();
        assertTrue(fire.active);
        assertTrue(fire.hidden);

        feature.onDisable();
        assertTrue(fire.reset);
        assertFalse(fire.active);
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }

    private static final class TestFire implements FireOverlayService {
        private boolean active;
        private boolean hidden;
        private float yOffset;
        private float alpha = 1.0f;
        private boolean reset;

        @Override
        public void apply(boolean active, boolean hidden, float yOffset, float alpha) {
            this.active = active;
            this.hidden = hidden;
            this.yOffset = yOffset;
            this.alpha = alpha;
        }

        @Override
        public void reset() {
            reset = true;
            active = false;
            hidden = false;
            yOffset = 0.0f;
            alpha = 1.0f;
        }

        @Override
        public boolean active() {
            return active;
        }

        @Override
        public boolean hidden() {
            return hidden;
        }

        @Override
        public float yOffset() {
            return yOffset;
        }

        @Override
        public float alpha() {
            return alpha;
        }
    }
}
