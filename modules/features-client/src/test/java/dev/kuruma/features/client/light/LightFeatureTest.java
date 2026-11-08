package dev.kuruma.features.client.light;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.LightService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LightFeatureTest {
    @Test
    void featureRegistersDisabledWithSoupSettings() {
        LightFeature feature = new LightFeature(new RecordingLightmap(), new TestTheme());

        assertEquals("light", feature.id());
        assertEquals(FeatureCategory.WORLD, feature.category());
        assertEquals(2, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertTrue(feature.showEnable());
    }

    @Test
    void enablePublishesSyncColor() {
        RecordingLightmap lightmap = new RecordingLightmap();
        LightFeature feature = new LightFeature(lightmap, new TestTheme());

        feature.onEnable();

        assertTrue(lightmap.active);
        assertEquals(0xFFE91E63, lightmap.color);
    }

    @Test
    void tickPublishesCustomColor() {
        RecordingLightmap lightmap = new RecordingLightmap();
        LightFeature feature = new LightFeature(lightmap, new TestTheme());

        set(feature, "customlightcolor", true);
        set(feature, "lightcolor", 0xFF112233);
        feature.onTick();

        assertTrue(lightmap.active);
        assertEquals(0xFF112233, lightmap.color);
    }

    @Test
    void disableRestoresVanillaLightColors() {
        RecordingLightmap lightmap = new RecordingLightmap();
        LightFeature feature = new LightFeature(lightmap, new TestTheme());

        feature.onEnable();
        feature.onDisable();

        assertTrue(lightmap.resetCalled);
        assertFalse(lightmap.active);
    }

    @SuppressWarnings("unchecked")
    private static void set(LightFeature feature, String id, Object value) {
        Setting<Object> setting = (Setting<Object>) feature.settings().stream()
            .filter(candidate -> candidate.id().equals(id))
            .findFirst()
            .orElseThrow();
        setting.set(value);
    }

    private static final class RecordingLightmap implements LightService {
        private boolean active;
        private int color;
        private boolean resetCalled;

        @Override
        public void apply(boolean active, int color) {
            this.active = active;
            this.color = color;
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
        public int color() {
            return color;
        }
    }

    private static final class TestTheme implements ThemeService {
        @Override
        public ThemePalette palette() {
            return ThemePalettes.DARK;
        }

        @Override
        public int[] clientColors() {
            return new int[]{0xFFE91E63};
        }

        @Override
        public int primaryClientColor() {
            return 0xFFE91E63;
        }

        @Override
        public float fadeSpeed() {
            return 1.0f;
        }

        @Override
        public void apply(ThemePalette palette, int[] clientColors, float fadeSpeed) {
        }
    }
}
