package dev.kuruma.features.client.particles;

import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ParticleGlyphsTest {
    @Test
    void glyphPoolMatchesPackagedAssets() {
        List<String> names = ParticleGlyphs.glyphNames();

        assertEquals(11, names.size());
        assertResourcesExist("glyph", names);
    }

    @Test
    void thingsPoolMatchesPackagedAssets() {
        List<String> names = ParticleGlyphs.thingNames();

        assertEquals(14, names.size());
        assertResourcesExist("glyph_alt", names);
    }

    @Test
    void randomPoolsOnlyReturnListedNames() {
        ThreadLocalRandom random = ThreadLocalRandom.current();

        for (int index = 0; index < 256; index++) {
            assertTrue(ParticleGlyphs.glyphNames().contains(
                ParticleGlyphs.randomGlyph(random)
            ));
            assertTrue(ParticleGlyphs.thingNames().contains(
                ParticleGlyphs.randomThing(random)
            ));
        }
    }

    private static void assertResourcesExist(String folder, List<String> names) {
        for (String name : names) {
            String path = "/assets/kuruma_features_client/textures/particles/"
                + folder
                + "/"
                + name;
            try (InputStream stream = ParticleGlyphs.class.getResourceAsStream(path)) {
                assertNotNull(stream, "missing asset " + path);
            } catch (java.io.IOException exception) {
                throw new AssertionError("cannot read " + path, exception);
            }
        }
    }
}
