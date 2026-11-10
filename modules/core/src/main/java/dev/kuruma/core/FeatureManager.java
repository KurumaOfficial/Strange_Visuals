package dev.kuruma.core;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureRegistry;
import dev.kuruma.api.feature.FeatureStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;

/**
 * Owns feature registration and lifecycle transitions.
 *
 * <p>The manager is client-thread confined. Registration is open until {@link #freeze()} is called;
 * after that the feature set is immutable for the lifetime of the client session.</p>
 */
public final class FeatureManager implements FeatureRegistry {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/core");
    private static final int MAX_CONSECUTIVE_FAILURES = 3;

    private final Map<String, ManagedFeature> features = new LinkedHashMap<>();
    private final List<ManagedFeature> tickOrder = new ArrayList<>();
    private List<Feature> featureSnapshot = List.of();
    private BiConsumer<String, Boolean> stateListener;
    private BiConsumer<String, Boolean> notificationListener;
    private boolean registrationClosed;

    @Override
    public void register(Feature feature) {
        Objects.requireNonNull(feature, "feature");
        if (registrationClosed) {
            throw new IllegalStateException("Feature registration is closed");
        }

        String id = Objects.requireNonNull(feature.id(), "feature.id()");
        if (id.isBlank()) {
            throw new IllegalArgumentException("Feature id must not be blank");
        }
        if (features.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate feature id: " + id);
        }

        ManagedFeature managed = new ManagedFeature(feature);
        features.put(id, managed);
        tickOrder.add(managed);
        try {
            feature.onRegister();
        } catch (RuntimeException exception) {
            managed.status = FeatureStatus.FAILED;
            LOGGER.error("Feature '{}' failed during registration", id, exception);
        }
    }

    /**
     * Closes registration and enables features whose default state is enabled.
     *
     * <p>Calling this method more than once is a no-op.</p>
     */
    public void freeze() {
        if (registrationClosed) {
            return;
        }
        registrationClosed = true;
        for (int i = 0; i < tickOrder.size(); i++) {
            ManagedFeature managed = tickOrder.get(i);
            if (managed.status == FeatureStatus.REGISTERED && managed.feature.isEnabledByDefault()) {
                enable(managed.feature.id());
            }
        }

        List<Feature> snapshot = new ArrayList<>(tickOrder.size());
        for (int i = 0; i < tickOrder.size(); i++) {
            snapshot.add(tickOrder.get(i).feature);
        }
        featureSnapshot = List.copyOf(snapshot);
    }

    /**
     * Returns an immutable snapshot of the registered features.
     *
     * <p>Unlike {@link #features()}, this method is available before {@link #freeze()} and is used
     * by the composition root to create the config service before default features are enabled.</p>
     *
     * @return immutable registered feature snapshot
     */
    public List<Feature> registeredFeatures() {
        List<Feature> snapshot = new ArrayList<>(tickOrder.size());
        for (int i = 0; i < tickOrder.size(); i++) {
            snapshot.add(tickOrder.get(i).feature);
        }
        return List.copyOf(snapshot);
    }

    /**
     * Returns an immutable snapshot of the registered features.
     *
     * <p>The snapshot is populated by {@link #freeze()} and is empty before registration closes.</p>
     *
     * @return immutable feature snapshot
     */
    public List<Feature> features() {
        return featureSnapshot;
    }

    /**
     * Applies a persisted initial state before {@link #freeze()} resolves defaults.
     *
     * <p>An explicit enabled state calls {@link Feature#onEnable()} immediately, matching the
     * default-enable timing. An explicit disabled state prevents a default-on feature from being
     * enabled by {@link #freeze()}.</p>
     *
     * @param id      stable feature identifier
     * @param enabled persisted state
     */
    public void applyInitialState(String id, boolean enabled) {
        ManagedFeature managed = require(id);
        if (managed.status == FeatureStatus.FAILED) {
            return;
        }
        if (enabled) {
            enable(id);
            return;
        }
        if (managed.status == FeatureStatus.ENABLED) {
            disable(id);
            return;
        }
        managed.status = FeatureStatus.DISABLED;
    }

    /**
     * Installs the state listener used to persist user toggles.
     *
     * <p>The listener must be installed after startup defaults are resolved so initial default
     * states are not written back as user choices.</p>
     *
     * @param listener state listener, called with the stable id and the new enabled state
     */
    public void setStateListener(BiConsumer<String, Boolean> listener) {
        this.stateListener = Objects.requireNonNull(listener, "listener");
    }

    /**
     * Installs the runtime notification listener.
     *
     * <p>Unlike the persistence listener, this listener is only called for user-driven toggles
     * after startup defaults have been resolved.</p>
     *
     * @param listener notification listener, called with the stable id and the new enabled state
     */
    public void setNotificationListener(BiConsumer<String, Boolean> listener) {
        this.notificationListener = Objects.requireNonNull(listener, "listener");
    }

    /**
     * Enables a feature.
     *
     * @param id stable feature identifier
     * @return {@code true} when the feature is enabled after the call
     */
    public boolean enable(String id) {
        ManagedFeature managed = require(id);
        if (managed.status == FeatureStatus.ENABLED) {
            return true;
        }
        if (managed.status == FeatureStatus.FAILED) {
            LOGGER.warn("Feature '{}' is failed and cannot be enabled", id);
            return false;
        }

        try {
            managed.feature.onEnable();
            managed.status = FeatureStatus.ENABLED;
            managed.consecutiveFailures = 0;
            notifyStateChange(id, true);
            return true;
        } catch (RuntimeException exception) {
            managed.status = FeatureStatus.FAILED;
            LOGGER.error("Feature '{}' failed to enable", id, exception);
            safeDisable(managed);
            return false;
        }
    }

    /**
     * Disables a feature and runs its cleanup.
     *
     * @param id stable feature identifier
     * @return {@code true} only when cleanup completed successfully
     */
    public boolean disable(String id) {
        ManagedFeature managed = require(id);
        if (managed.status == FeatureStatus.DISABLED) {
            return true;
        }
        if (managed.status != FeatureStatus.ENABLED) {
            return false;
        }

        try {
            managed.feature.onDisable();
            managed.status = FeatureStatus.DISABLED;
            notifyStateChange(id, false);
            return true;
        } catch (RuntimeException exception) {
            managed.status = FeatureStatus.FAILED;
            LOGGER.error("Feature '{}' failed to disable", id, exception);
            return false;
        }
    }

    /**
     * Toggles a feature and returns its actual state after the operation.
     *
     * @param id stable feature identifier
     * @return {@code true} when the feature is enabled after the operation
     */
    public boolean toggle(String id) {
        if (isEnabled(id)) {
            disable(id);
        } else {
            enable(id);
        }
        return isEnabled(id);
    }

    /**
     * Returns the registered feature with the specified identifier.
     *
     * <p>This lookup is available before {@link #freeze()} and is used by startup services that
     * need feature metadata while registration is still open.</p>
     *
     * @param id stable feature identifier
     * @return feature, or {@code null} when no feature with that identifier is registered
     */
    public Feature findFeature(String id) {
        Objects.requireNonNull(id, "id");
        ManagedFeature managed = features.get(id);
        return managed == null ? null : managed.feature;
    }

    /**
     * Returns whether a feature is currently enabled.
     *
     * @param id stable feature identifier
     * @return {@code true} when the feature is enabled
     */
    public boolean isEnabled(String id) {
        return require(id).status == FeatureStatus.ENABLED;
    }

    /**
     * Returns the current lifecycle status of a feature.
     *
     * @param id stable feature identifier
     * @return current status
     */
    public FeatureStatus status(String id) {
        return require(id).status;
    }

    /**
     * Returns the number of registered features.
     *
     * @return registered feature count
     */
    public int size() {
        return features.size();
    }

    /**
     * Ticks all enabled features.
     *
     * <p>This method is allocation-free in the normal path: it uses an indexed loop and no
     * iterators, lambdas or boxing. A feature that fails three consecutive ticks is isolated and
     * disabled.</p>
     */
    public void tick() {
        for (int i = 0; i < tickOrder.size(); i++) {
            ManagedFeature managed = tickOrder.get(i);
            if (managed.status != FeatureStatus.ENABLED) {
                continue;
            }
            try {
                managed.feature.onTick();
                managed.consecutiveFailures = 0;
            } catch (RuntimeException exception) {
                managed.consecutiveFailures++;
                LOGGER.error(
                    "Feature '{}' failed during tick ({}/{})",
                    managed.feature.id(),
                    managed.consecutiveFailures,
                    MAX_CONSECUTIVE_FAILURES,
                    exception
                );
                if (managed.consecutiveFailures >= MAX_CONSECUTIVE_FAILURES) {
                    LOGGER.error(
                        "Disabling feature '{}' after {} consecutive failures",
                        managed.feature.id(),
                        MAX_CONSECUTIVE_FAILURES
                    );
                    managed.status = FeatureStatus.FAILED;
                    safeDisable(managed);
                }
            }
        }
    }

    private void notifyStateChange(String id, boolean enabled) {
        notifyListener(stateListener, id, enabled, "state");
        notifyListener(notificationListener, id, enabled, "notification");
    }

    private void notifyListener(
        BiConsumer<String, Boolean> listener,
        String id,
        boolean enabled,
        String kind
    ) {
        if (listener == null) {
            return;
        }
        try {
            listener.accept(id, enabled);
        } catch (RuntimeException exception) {
            LOGGER.error("Feature '{}' {} listener failed", id, kind, exception);
        }
    }

    private void safeDisable(ManagedFeature managed) {
        try {
            managed.feature.onDisable();
        } catch (RuntimeException exception) {
            LOGGER.error("Feature '{}' failed during cleanup", managed.feature.id(), exception);
        }
    }

    private ManagedFeature require(String id) {
        Objects.requireNonNull(id, "id");
        ManagedFeature managed = features.get(id);
        if (managed == null) {
            throw new IllegalArgumentException("Unknown feature id: " + id);
        }
        return managed;
    }

    private static final class ManagedFeature {
        private final Feature feature;
        private FeatureStatus status = FeatureStatus.REGISTERED;
        private int consecutiveFailures;

        private ManagedFeature(Feature feature) {
            this.feature = feature;
        }
    }
}
