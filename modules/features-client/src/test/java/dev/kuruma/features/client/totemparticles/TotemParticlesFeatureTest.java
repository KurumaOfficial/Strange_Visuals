package dev.kuruma.features.client.totemparticles;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.features.client.particles.ParticleMode;
import dev.kuruma.features.client.particles.ParticlePhysics;
import dev.kuruma.features.client.particles.ParticleRenderer;
import dev.kuruma.features.client.particles.WorldParticle;
import dev.kuruma.features.client.render.PaletteColor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class TotemParticlesFeatureTest {
    @Test
    void featureMirrorsSoupMetadata() {
        TotemParticlesFeature feature = new TotemParticlesFeature(new TestTheme());

        assertEquals("totemparticles", feature.id());
        assertEquals(FeatureCategory.PARTICLES, feature.category());
        assertEquals(12, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
    }

    @Test
    void particleUpdatesAndExpires() {
        WorldParticle particle = new WorldParticle(
            0.0f,
            0.0f,
            0.0f,
            0xFFFFFFFF,
            0.0f,
            5.0f,
            0.0f,
            ParticleMode.STARS,
            ParticlePhysics.FLY,
            null,
            0.05f,
            1.0f,
            0.01f
        );

        assertFalse(particle.update());
        assertEquals(1.0f, particle.scale());
        assertEquals(ParticleMode.STARS, particle.mode());
    }

    @Test
    void colorHelpersMatchSoup() {
        assertEquals(0xFF7F007F, PaletteColor.mix(0xFFFF0000, 0xFF0000FF, 0.5f));
        assertEquals(0x80FF0000, PaletteColor.multiplyAlpha(0xFFFF0000, 0.5f));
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
