package dev.kuruma.core.feature;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureListener;
import dev.kuruma.api.feature.FeatureRegistry;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.KeyBindSetting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Owns the features and drives their lifecycle.
 *
 * <p>The manager has two phases. Until {@link #freeze()} features are registered and the persisted
 * state is recorded without running any feature code. {@code freeze()} then turns on every feature
 * that should be on. After it, state changes take effect at once and are reported to listeners.
 *
 * <p>Feature code is contained: a feature that throws while turning on stays off, and one that
 * throws on {@value #MAX_CONSECUTIVE_TICK_FAILURES} consecutive ticks is turned off. Client-thread only.
 */
public final class FeatureManager implements FeatureRegistry, FeatureCatalog {

    static final int MAX_CONSECUTIVE_TICK_FAILURES = 3;

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/features");

    private static final class Entry {
        private final Feature feature;
        private boolean enabled;
        private boolean requested;
        private boolean hasRequest;
        private int bind = KeyBindSetting.UNBOUND;
        private int tickFailures;
        private final String profileKey;

        private Entry(Feature feature) {
            this.feature = feature;
            this.profileKey = "tick/" + feature.id();
        }
    }

    private final ServiceRegistry services;
    private final Map<String, Entry> byId = new HashMap<>();
    private final List<Entry> entries = new ArrayList<>();
    private final List<Feature> features = new ArrayList<>();
    private final List<Feature> featuresView = Collections.unmodifiableList(features);
    private final CopyOnWriteArrayList<FeatureListener> listeners = new CopyOnWriteArrayList<>();
    private boolean frozen;

    /** @param services handed to every feature lifecycle call */
    public FeatureManager(ServiceRegistry services) {
        this.services = Objects.requireNonNull(services, "services");
    }

    @Override
    public void register(Feature feature) {
        Objects.requireNonNull(feature, "feature");
        if (frozen) {
            throw new IllegalStateException("Feature registration is over, cannot register '" + feature.id() + "'");
        }
        Entry entry = new Entry(feature);
        if (byId.putIfAbsent(feature.id(), entry) != null) {
            throw new IllegalArgumentException("Duplicate feature id: " + feature.id());
        }
        entries.add(entry);
        features.add(feature);
    }

    public boolean isFrozen() {
        return frozen;
    }

    /**
     * Ends registration, tells every feature it is {@linkplain Feature#onInstalled installed}, and
     * turns on, in registration order, every feature that is always enabled, was requested on, or
     * defaults to on without a request. Listeners are not notified: nothing here is a user choice.
     * Calling it again does nothing.
     */
    public void freeze() {
        if (frozen) {
            return;
        }
        frozen = true;
        for (int index = 0; index < entries.size(); index++) {
            Feature feature = entries.get(index).feature;
            try {
                feature.onInstalled(services);
            } catch (RuntimeException e) {
                LOGGER.error("Feature '{}' failed to install its listeners", feature.id(), e);
            }
        }
        for (int index = 0; index < entries.size(); index++) {
            Entry entry = entries.get(index);
            Feature feature = entry.feature;
            boolean target = entry.hasRequest ? entry.requested : feature.enabledByDefault();
            if (feature.alwaysEnabled() || target) {
                enable(entry);
            }
        }
    }

    /** Ticks every enabled feature. Allocation-free unless a feature fails. */
    public void tick() {
        for (int index = 0; index < entries.size(); index++) {
            Entry entry = entries.get(index);
            if (!entry.enabled) {
                continue;
            }
            long started = dev.kuruma.core.perf.Timings.start();
            try {
                entry.feature.onTick(services);
                entry.tickFailures = 0;
                if (dev.kuruma.core.perf.Timings.ENABLED) {
                    dev.kuruma.core.perf.Timings.end(entry.profileKey, started);
                }
            } catch (RuntimeException e) {
                onTickFailure(entry, e);
            }
        }
    }

    /**
     * Turns every enabled feature off in reverse registration order, for shutdown. Listeners are not
     * notified, so the all-off state is never mistaken for a user choice and persisted.
     */
    public void disableAll() {
        for (int index = entries.size() - 1; index >= 0; index--) {
            Entry entry = entries.get(index);
            if (entry.enabled) {
                disable(entry);
            }
        }
    }

    @Override
    public List<Feature> all() {
        return featuresView;
    }

    @Override
    public Optional<Feature> find(String id) {
        Entry entry = byId.get(Objects.requireNonNull(id, "id"));
        return entry == null ? Optional.empty() : Optional.of(entry.feature);
    }

    @Override
    public boolean isEnabled(String id) {
        return entry(id).enabled;
    }

    @Override
    public boolean setEnabled(String id, boolean enabled) {
        Entry entry = entry(id);
        if (entry.feature.alwaysEnabled() && !enabled) {
            return false;
        }
        if (!frozen) {
            entry.hasRequest = true;
            entry.requested = enabled;
            return true;
        }
        if (entry.enabled == enabled) {
            return true;
        }
        if (enabled) {
            if (!enable(entry)) {
                return false;
            }
        } else {
            disable(entry);
        }
        notifyEnabled(entry);
        return true;
    }

    @Override
    public boolean toggle(String id) {
        Entry entry = entry(id);
        setEnabled(id, !entry.enabled);
        return entry.enabled;
    }

    @Override
    public int bind(String id) {
        return entry(id).bind;
    }

    @Override
    public void setBind(String id, int code) {
        Entry entry = entry(id);
        if (!entry.feature.bindable()) {
            throw new IllegalArgumentException("Feature '" + id + "' cannot be bound to a key");
        }
        if (!KeyBindSetting.isValidCode(code)) {
            throw new IllegalArgumentException(code + " is not a key or mouse button code");
        }
        if (entry.bind == code) {
            return;
        }
        entry.bind = code;
        if (frozen) {
            for (FeatureListener listener : listeners) {
                try {
                    listener.onBindChanged(entry.feature, code);
                } catch (RuntimeException e) {
                    LOGGER.error("Listener failed on bind change of '{}'", id, e);
                }
            }
        }
    }

    @Override
    public void addListener(FeatureListener listener) {
        listeners.addIfAbsent(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public void removeListener(FeatureListener listener) {
        listeners.remove(Objects.requireNonNull(listener, "listener"));
    }

    private Entry entry(String id) {
        Entry entry = byId.get(Objects.requireNonNull(id, "id"));
        if (entry == null) {
            throw new IllegalArgumentException("Unknown feature: " + id);
        }
        return entry;
    }

    /** @return whether the feature is on afterwards */
    private boolean enable(Entry entry) {
        try {
            entry.feature.onEnable(services);
        } catch (RuntimeException e) {
            LOGGER.error("Feature '{}' failed to turn on and stays off", entry.feature.id(), e);
            disable(entry);
            return false;
        }
        entry.enabled = true;
        entry.tickFailures = 0;
        return true;
    }

    private void disable(Entry entry) {
        entry.enabled = false;
        try {
            entry.feature.onDisable(services);
        } catch (RuntimeException e) {
            LOGGER.error("Feature '{}' failed while turning off", entry.feature.id(), e);
        }
    }

    private void onTickFailure(Entry entry, RuntimeException failure) {
        entry.tickFailures++;
        if (entry.tickFailures < MAX_CONSECUTIVE_TICK_FAILURES) {
            LOGGER.warn("Feature '{}' failed a tick ({} in a row)", entry.feature.id(), entry.tickFailures, failure);
            return;
        }
        LOGGER.error("Feature '{}' failed {} ticks in a row and was turned off",
            entry.feature.id(), entry.tickFailures, failure);
        disable(entry);
        notifyEnabled(entry);
    }

    private void notifyEnabled(Entry entry) {
        for (FeatureListener listener : listeners) {
            try {
                listener.onEnabledChanged(entry.feature, entry.enabled);
            } catch (RuntimeException e) {
                LOGGER.error("Listener failed on state change of '{}'", entry.feature.id(), e);
            }
        }
    }
}
