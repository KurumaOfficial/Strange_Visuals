package dev.kuruma.core;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;

import java.util.List;
import java.util.Objects;

/**
 * Live feature catalog backed by {@link FeatureManager}.
 */
final class FeatureCatalogImpl implements FeatureCatalog {
    private final FeatureManager featureManager;

    FeatureCatalogImpl(FeatureManager featureManager) {
        this.featureManager = Objects.requireNonNull(featureManager, "featureManager");
    }

    @Override
    public List<Feature> features() {
        return featureManager.features();
    }

    @Override
    public boolean isEnabled(String id) {
        return featureManager.isEnabled(id);
    }

    @Override
    public boolean setEnabled(String id, boolean enabled) {
        return enabled ? featureManager.enable(id) : featureManager.disable(id);
    }
}
