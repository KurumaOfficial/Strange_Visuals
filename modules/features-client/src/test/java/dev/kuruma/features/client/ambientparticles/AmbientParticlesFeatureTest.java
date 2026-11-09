package dev.kuruma.features.client.ambientparticles;

import dev.kuruma.api.feature.FeatureCategory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class AmbientParticlesFeatureTest {
    @Test
    void featureMirrorsSoupMetadata() {
        AmbientParticlesFeature feature = new AmbientParticlesFeature(new TestTheme());

        assertEquals("ambientparticles", feature.id());
        assertEquals(FeatureCategory.PARTICLES, feature.category());
        assertEquals(17, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
    }

    private static final class TestTheme implements dev.kuruma.api.theme.ThemeService {
        @Override
        public dev.kuruma.api.theme.ThemePalette palette() {
            return dev.kuruma.api.theme.ThemePalettes.DARK;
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
            dev.kuruma.api.theme.ThemePalette palette,
            int[] clientColors,
            float fadeSpeed
        ) {
        }
    }
}
