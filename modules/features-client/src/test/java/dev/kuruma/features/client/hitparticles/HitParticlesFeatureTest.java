package dev.kuruma.features.client.hitparticles;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.features.client.particles.ParticleGlyphs;
import dev.kuruma.features.client.particles.SyncCustomColorMode;
import org.junit.jupiter.api.Test;

import java.util.concurrent.ThreadLocalRandom;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HitParticlesFeatureTest {
    @Test
    void featureMirrorsSoupMetadata() {
        HitParticlesFeature feature = new HitParticlesFeature(new TestTheme());

        assertEquals("hitparticles", feature.id());
        assertEquals(FeatureCategory.PARTICLES, feature.category());
        assertEquals(17, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
    }

    @Test
    void colorAndSpawnLabelsAreLocalizable() {
        assertEquals(
            "setting.particles.colormode.sync.name",
            SyncCustomColorMode.SYNC.translationKey()
        );
        assertEquals(
            "setting.particles.colormode.custom.name",
            SyncCustomColorMode.CUSTOM.translationKey()
        );
        assertEquals(
            "setting.hitparticles.spawnloc.center.name",
            HitSpawnLocation.CENTER.translationKey()
        );
    }

    @Test
    void glyphPoolsMatchSoupAssets() {
        ThreadLocalRandom random = ThreadLocalRandom.current();

        for (int index = 0; index < 64; index++) {
            String glyph = ParticleGlyphs.randomGlyph(random);
            String thing = ParticleGlyphs.randomThing(random);
            assertNotNull(glyph);
            assertNotNull(thing);
            assertTrue(glyph.endsWith(".png"));
            assertTrue(thing.endsWith(".png"));
        }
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
