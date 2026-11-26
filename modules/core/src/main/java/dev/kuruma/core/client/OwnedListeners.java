package dev.kuruma.core.client;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.core.feature.FeatureFailures;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.slf4j.Logger;

/**
 * A dispatcher's listeners with the feature that added each (ADR-0146): a listener that fails is no
 * longer called, and its feature is reported to {@link FeatureFailures}, which turns it off visibly
 * on the next tick instead of leaving it on in the menu with nothing drawn. Client thread only.
 */
final class OwnedListeners<T> implements Iterable<T> {

    private final List<T> listeners = new CopyOnWriteArrayList<>();
    private final Map<T, Feature> owners = new IdentityHashMap<>();
    private final FeatureFailures failures;
    private final String where;
    private final Logger logger;

    /** @param where what the listeners do, for the log and the report: "hand pass" */
    OwnedListeners(FeatureFailures failures, String where, Logger logger) {
        this.failures = Objects.requireNonNull(failures, "failures");
        this.where = Objects.requireNonNull(where, "where");
        this.logger = Objects.requireNonNull(logger, "logger");
    }

    void add(T listener) {
        listeners.add(Objects.requireNonNull(listener, "listener"));
        Feature owner = failures.running();
        if (owner != null) {
            owners.put(listener, owner);
        }
    }

    void remove(T listener) {
        listeners.remove(listener);
        owners.remove(listener);
    }

    /** Stops calling {@code listener} and reports its feature. */
    void fail(T listener, RuntimeException failure) {
        listeners.remove(listener);
        Feature owner = owners.remove(listener);
        logger.error("A {} listener of {} failed and is no longer called", where,
            owner == null ? "no feature" : "'" + owner.id() + "'", failure);
        failures.failed(owner, where, failure);
    }

    @Override
    public Iterator<T> iterator() {
        return listeners.iterator();
    }
}
