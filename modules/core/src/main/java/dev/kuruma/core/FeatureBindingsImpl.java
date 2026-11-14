package dev.kuruma.core;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureBindings;
import org.lwjgl.glfw.GLFW;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;

/**
 * Client-thread confined module-bind registry.
 *
 * <p>Bind values live outside feature implementations so feature code stays focused on behavior and
 * the config service can persist one value per feature. The registry validates against the live
 * {@link FeatureManager} feature set and reports accepted changes to a persistence listener.</p>
 */
public final class FeatureBindingsImpl implements FeatureBindings {
    private final FeatureManager features;
    private final Map<String, Integer> binds = new HashMap<>();
    private BiConsumer<String, Integer> changeListener = (featureId, key) -> {
    };

    /**
     * Creates an empty bind registry.
     *
     * @param features live feature manager
     */
    public FeatureBindingsImpl(FeatureManager features) {
        this.features = Objects.requireNonNull(features, "features");
    }

    @Override
    public int bind(String featureId) {
        requireFeature(featureId);
        return binds.getOrDefault(featureId, UNBOUND);
    }

    @Override
    public boolean bindable(String featureId) {
        Feature feature = requireFeature(featureId);
        return feature.showEnable() && feature.bindable();
    }

    @Override
    public void setBind(String featureId, int key) {
        Feature feature = requireFeature(featureId);
        if (!feature.showEnable() || !feature.bindable()) {
            throw new IllegalArgumentException("Feature is not bindable: " + featureId);
        }
        if (key < UNBOUND || key > GLFW.GLFW_KEY_LAST) {
            throw new IllegalArgumentException(
                "Bind for " + featureId + " is outside the GLFW range: " + key
            );
        }
        int previous = binds.getOrDefault(featureId, UNBOUND);
        if (previous == key) {
            return;
        }
        binds.put(featureId, key);
        changeListener.accept(featureId, key);
    }

    /**
     * Applies a profile's binds without notifying the persistence listener.
     *
     * <p>Unknown, non-bindable and out-of-range entries are skipped so a profile written by
     * another client version cannot break startup.</p>
     *
     * @param values feature id to GLFW code
     */
    public void applyBindsSilently(Map<String, Integer> values) {
        Objects.requireNonNull(values, "values");
        for (Map.Entry<String, Integer> entry : values.entrySet()) {
            Feature feature = features.findFeature(entry.getKey());
            if (feature == null) {
                continue;
            }
            if (!feature.showEnable() || !feature.bindable()) {
                continue;
            }
            int key = entry.getValue();
            if (key < UNBOUND || key > GLFW.GLFW_KEY_LAST) {
                continue;
            }
            binds.put(entry.getKey(), key);
        }
    }

    /**
     * Installs the listener used to persist accepted bind changes.
     *
     * <p>The listener is installed after the initial config load so startup values are not written
     * back as user changes.</p>
     *
     * @param listener bind change listener
     */
    public void setChangeListener(BiConsumer<String, Integer> listener) {
        this.changeListener = Objects.requireNonNull(listener, "listener");
    }

    private Feature requireFeature(String featureId) {
        Objects.requireNonNull(featureId, "featureId");
        Feature feature = features.findFeature(featureId);
        if (feature == null) {
            throw new IllegalArgumentException("Unknown feature id: " + featureId);
        }
        return feature;
    }
}
