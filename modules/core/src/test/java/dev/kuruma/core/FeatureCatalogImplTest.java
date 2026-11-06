package dev.kuruma.core;

import dev.kuruma.api.feature.Feature;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FeatureCatalogImplTest {
    @Test
    void readsAndChangesFeatureState() {
        FeatureManager manager = new FeatureManager();
        manager.register(new TestFeature("alpha"));
        manager.freeze();
        FeatureCatalogImpl catalog = new FeatureCatalogImpl(manager);

        assertFalse(catalog.isEnabled("alpha"));
        assertTrue(catalog.setEnabled("alpha", true));
        assertTrue(catalog.isEnabled("alpha"));
        assertTrue(catalog.setEnabled("alpha", false));
        assertFalse(catalog.isEnabled("alpha"));
    }

    private static final class TestFeature implements Feature {
        private final String id;

        private TestFeature(String id) {
            this.id = id;
        }

        @Override
        public String id() {
            return id;
        }
    }
}
