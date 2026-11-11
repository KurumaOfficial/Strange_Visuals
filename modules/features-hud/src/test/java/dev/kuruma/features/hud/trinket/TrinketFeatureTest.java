package dev.kuruma.features.hud.trinket;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class TrinketFeatureTest {
    @Test
    void featureExposesSoupDefaults() {
        TrinketFeature feature = new TrinketFeature(new TestTheme());

        assertEquals("trinket", feature.id());
        assertEquals(FeatureCategory.OTHER, feature.category());
        assertEquals(30, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertNotNull(feature.renderer());
    }

    @Test
    void enableAndDisableAreIdempotent() {
        TrinketFeature feature = new TrinketFeature(new TestTheme());

        feature.onEnable();
        feature.onEnable();
        assertFalse(feature.renderer().isDragging());

        feature.onDisable();
        feature.onDisable();
        assertFalse(feature.renderer().isDragging());
    }

    @Test
    void iconAssetsArePackaged() {
        for (TrinketIconType icon : TrinketIconType.values()) {
            assertResource(
                "/assets/kuruma_features_hud/textures/hud/trinket/"
                    + icon.name().toLowerCase(java.util.Locale.ROOT)
                    + ".png"
            );
        }
        assertResource(
            "/assets/kuruma_features_hud/textures/hud/targethud/particles/bloom.png"
        );
    }

    @Test
    void geometricBloomUsesSoupFiveTimesSize() {
        assertEquals(30, dev.kuruma.features.hud.HudPaint.geometricBloomSize(6.0f));
        assertEquals(1, dev.kuruma.features.hud.HudPaint.geometricBloomSize(0.0f));
    }

    @Test
    void particleTexturesArePackaged() {
        for (TrinketParticleMode mode : TrinketParticleMode.values()) {
            if (!mode.hasTexture()) {
                continue;
            }
            assertResource(
                "/assets/kuruma_features_hud/textures/hud/targethud/particles/"
                    + mode.texturePath()
            );
        }
    }

    private static void assertResource(String path) {
        try (InputStream stream = TrinketFeatureTest.class.getResourceAsStream(path)) {
            assertNotNull(stream, "missing asset " + path);
        } catch (java.io.IOException exception) {
            throw new AssertionError("cannot read " + path, exception);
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
        public void apply(
            ThemePalette palette,
            int[] clientColors,
            float fadeSpeed
        ) {
        }
    }
}
