package dev.kuruma.features.client.fog;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.FogService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FogFeatureTest {
    @Test
    void featureRegistersDisabledWithSoupSettings() {
        FogFeature feature = new FogFeature(new RecordingFogService(), new TestTheme());

        assertEquals("fog", feature.id());
        assertEquals(FeatureCategory.WORLD, feature.category());
        assertEquals(3, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertTrue(feature.showEnable());
    }

    @Test
    void enablePublishesSyncColorAndDefaultDistance() {
        RecordingFogService service = new RecordingFogService();
        FogFeature feature = new FogFeature(service, new TestTheme());

        feature.onEnable();

        assertTrue(service.active);
        assertEquals(100.0f, service.distance);
        assertEquals(0xFFE91E63, service.color);
    }

    @Test
    void tickPublishesCustomDistanceAndColor() {
        RecordingFogService service = new RecordingFogService();
        FogFeature feature = new FogFeature(service, new TestTheme());

        set(feature, "fogdistance", 64.0f);
        set(feature, "customfogcolor", true);
        set(feature, "fogcolor", 0xFF112233);
        feature.onTick();

        assertTrue(service.active);
        assertEquals(64.0f, service.distance);
        assertEquals(0xFF112233, service.color);
    }

    @Test
    void disableRestoresVanillaFog() {
        RecordingFogService service = new RecordingFogService();
        FogFeature feature = new FogFeature(service, new TestTheme());

        feature.onEnable();
        feature.onDisable();

        assertTrue(service.resetCalled);
        assertFalse(service.active);
    }

    @SuppressWarnings("unchecked")
    private static void set(FogFeature feature, String id, Object value) {
        Setting<Object> setting = (Setting<Object>) feature.settings().stream()
            .filter(candidate -> candidate.id().equals(id))
            .findFirst()
            .orElseThrow();
        setting.set(value);
    }

    private static final class RecordingFogService implements FogService {
        private boolean active;
        private float distance;
        private int color;
        private boolean resetCalled;

        @Override
        public void apply(boolean active, float distance, int color) {
            this.active = active;
            this.distance = distance;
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
        public float distance() {
            return distance;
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
