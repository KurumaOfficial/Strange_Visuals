package dev.kuruma.features.client.fakeplayer;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FakePlayerFeatureTest {
    @Test
    void featureMirrorsSoupMetadata() {
        FakePlayerFeature feature = new FakePlayerFeature(new TestCatalog());

        assertEquals("fakeplayer", feature.id());
        assertEquals(FeatureCategory.CLIENT, feature.category());
        assertEquals("module.fakeplayer.name", feature.nameKey());
        assertEquals("module.fakeplayer.desc", feature.descriptionKey());
        assertEquals(4, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertTrue(feature.showEnable());
    }

    @Test
    void dummyDeathDisablesTheModule() {
        TestCatalog catalog = new TestCatalog();
        FakePlayerFeature feature = new FakePlayerFeature(catalog);

        feature.handleDeath();

        assertTrue(catalog.disabled);
    }

    @Test
    void clientEntityIdsStayNegativeAndDescending() {
        int first = FakePlayerFeature.allocateClientEntityId();
        int second = FakePlayerFeature.allocateClientEntityId();

        assertTrue(first < 0);
        assertTrue(second < first);
    }

    private static final class TestCatalog implements FeatureCatalog {
        private boolean disabled;

        @Override
        public List<Feature> features() {
            return List.of();
        }

        @Override
        public boolean isEnabled(String id) {
            return !disabled;
        }

        @Override
        public boolean setEnabled(String id, boolean enabled) {
            disabled = !enabled;
            return true;
        }
    }
}
