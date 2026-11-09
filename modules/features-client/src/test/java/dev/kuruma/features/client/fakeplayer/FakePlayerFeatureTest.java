package dev.kuruma.features.client.fakeplayer;

import dev.kuruma.api.feature.FeatureCategory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FakePlayerFeatureTest {
    @Test
    void featureMirrorsSoupMetadata() {
        FakePlayerFeature feature = new FakePlayerFeature();

        assertEquals("fakeplayer", feature.id());
        assertEquals(FeatureCategory.CLIENT, feature.category());
        assertEquals("module.fakeplayer.name", feature.nameKey());
        assertEquals("module.fakeplayer.desc", feature.descriptionKey());
        assertEquals(4, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertTrue(feature.showEnable());
    }
}
