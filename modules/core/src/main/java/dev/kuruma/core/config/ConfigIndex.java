package dev.kuruma.core.config;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.setting.Setting;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Immutable index of feature settings used by the config document.
 */
final class ConfigIndex {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/config");

    private final List<FeatureSettings> features;

    ConfigIndex(List<Feature> features) {
        this.features = index(features);
    }

    List<FeatureSettings> features() {
        return features;
    }

    private static List<FeatureSettings> index(List<Feature> features) {
        Objects.requireNonNull(features, "features");
        Map<String, FeatureSettings> indexed = new LinkedHashMap<>();
        for (Feature feature : features) {
            if (feature == null) {
                LOGGER.error("Null feature in config index");
                continue;
            }
            String featureId = feature.id();
            if (featureId == null || featureId.isBlank()) {
                LOGGER.error("Feature with a blank id cannot be configured");
                continue;
            }
            if (indexed.containsKey(featureId)) {
                LOGGER.error("Duplicate feature id '{}' in config index", featureId);
                continue;
            }

            List<Setting<?>> declared;
            try {
                declared = feature.settings();
            } catch (RuntimeException exception) {
                LOGGER.error("Feature '{}' failed to expose settings", featureId, exception);
                declared = List.of();
            }
            if (declared == null) {
                LOGGER.error("Feature '{}' returned a null setting list", featureId);
                declared = List.of();
            }

            Map<String, Setting<?>> settings = new LinkedHashMap<>();
            for (Setting<?> setting : declared) {
                if (setting == null) {
                    LOGGER.error("Feature '{}' has a null setting", featureId);
                    continue;
                }
                Setting<?> previous = settings.putIfAbsent(setting.id(), setting);
                if (previous != null) {
                    LOGGER.error("Feature '{}' has duplicate setting id '{}'", featureId, setting.id());
                }
            }
            indexed.put(featureId, new FeatureSettings(featureId, List.copyOf(settings.values())));
        }
        return List.copyOf(indexed.values());
    }

    record FeatureSettings(String id, List<Setting<?>> settings) {
    }
}
