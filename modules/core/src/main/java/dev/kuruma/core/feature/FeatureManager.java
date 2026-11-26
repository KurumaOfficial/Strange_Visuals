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
 * <p>Feature code is contained: a feature that throws while turning on stays off; one that throws
 * on {@value #MAX_CONSECUTIVE_TICK_FAILURES} consecutive ticks, or whose listener fails in a
 * dispatcher ({@link FeatureFailures}), is <em>suspended</em>: turned off, announced through
 * {@link #onSuspended}, and still stored as on, because the user did not turn it off (ADR-0146).
 * Turning it on or off again ends the suspension. Client-thread only.
 */
public final class FeatureManager implements FeatureRegistry, FeatureCatalog, FeatureFailures {

    static final int MAX_CONSECUTIVE_TICK_FAILURES = 3;

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/features");

    private static final class Entry {
        private final Feature feature;
        private boolean enabled;
        private boolean requested;
        private boolean hasRequest;
        private int bind = KeyBindSetting.UNBOUND;
        private int tickFailures;
        private boolean suspended;
        private boolean listenerFailed;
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
    /** Features whose listeners failed since the last tick; turned off at the start of the next. */
    private final List<Entry> pendingSuspensions = new ArrayList<>();
    private java.util.function.Consumer<Feature> suspendedListener = feature -> { };
    private Entry running;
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
            Entry entry = entries.get(index);
            Entry outer = running;
            running = entry;
            try {
                entry.feature.onInstalled(services);
            } catch (RuntimeException e) {
                LOGGER.error("Feature '{}' failed to install its listeners", entry.feature.id(), e);
            } finally {
                running = outer;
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

    /**
     * Suspends the features whose listeners failed since the last tick, then ticks every enabled
     * feature. Allocation-free unless a feature fails.
     */
    public void tick() {
        for (int index = 0; index < pendingSuspensions.size(); index++) {
            Entry entry = pendingSuspensions.get(index);
            if (entry.listenerFailed) {
                entry.listenerFailed = false;
                suspend(entry);
            }
        }
        pendingSuspensions.clear();
        for (int index = 0; index < entries.size(); index++) {
            Entry entry = entries.get(index);
            if (!entry.enabled) {
                continue;
            }
            long started = dev.kuruma.core.perf.Timings.start();
            Entry outer = running;
            running = entry;
            try {
                entry.feature.onTick(services);
                entry.tickFailures = 0;
                if (dev.kuruma.core.perf.Timings.ENABLED) {
                    dev.kuruma.core.perf.Timings.end(entry.profileKey, started);
                }
            } catch (RuntimeException e) {
                onTickFailure(entry, e);
            } finally {
                running = outer;
            }
        }
    }

    @Override
    public Feature running() {
        return running == null ? null : running.feature;
    }

    @Override
    public void failed(Feature owner, String where, RuntimeException failure) {
        if (owner == null) {
            return;
        }
        Entry entry = byId.get(owner.id());
        if (entry != null && entry.feature == owner && entry.enabled && !entry.listenerFailed) {
            LOGGER.error("Feature '{}' failed in {} and is turned off on the next tick", owner.id(), where, failure);
            entry.listenerFailed = true;
            pendingSuspensions.add(entry);
        }
    }

    /**
     * Whether the client turned the feature off after its code failed, while the user's choice is
     * still on; {@link #isEnabled} is then false and what is stored is on.
     */
    @Override
    public boolean isSuspended(String id) {
        return entry(id).suspended;
    }

    /** Called with each feature the client turns off after a failure, to tell the user. */
    public void onSuspended(java.util.function.Consumer<Feature> listener) {
        suspendedListener = Objects.requireNonNull(listener, "listener");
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
        if (!enabled && entry.suspended) {
            entry.suspended = false;
            notifyEnabled(entry);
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
        Entry outer = running;
        running = entry;
        try {
            entry.feature.onEnable(services);
        } catch (RuntimeException e) {
            LOGGER.error("Feature '{}' failed to turn on and stays off", entry.feature.id(), e);
            disable(entry);
            return false;
        } finally {
            running = outer;
        }
        entry.enabled = true;
        entry.suspended = false;
        entry.tickFailures = 0;
        return true;
    }

    private void disable(Entry entry) {
        entry.enabled = false;
        entry.listenerFailed = false;
        Entry outer = running;
        running = entry;
        try {
            entry.feature.onDisable(services);
        } catch (RuntimeException e) {
            LOGGER.error("Feature '{}' failed while turning off", entry.feature.id(), e);
        } finally {
            running = outer;
        }
    }

    /** Turns a failed feature off without telling the listeners: the stored choice stays on. */
    private void suspend(Entry entry) {
        if (!entry.enabled) {
            return;
        }
        disable(entry);
        entry.suspended = true;
        try {
            suspendedListener.accept(entry.feature);
        } catch (RuntimeException e) {
            LOGGER.error("Could not announce that '{}' was turned off", entry.feature.id(), e);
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
        suspend(entry);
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
