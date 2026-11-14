package dev.kuruma.core.config;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureBindings;
import dev.kuruma.api.hud.HudPosition;
import dev.kuruma.api.setting.Setting;
import com.google.gson.JsonObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Loads and persists feature settings in {@code config/kuruma/client.json}.
 *
 * <p>The document is versioned with {@code schemaVersion}. Unknown keys and unknown feature
 * sections are preserved. Writes are debounced, serialized on a dedicated IO thread and performed
 * through a temporary file plus an atomic move; the render thread is never blocked.</p>
 */
public final class ConfigService implements AutoCloseable {
    /** Current configuration schema version. */
    public static final int SCHEMA_VERSION = 1;

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/config");

    private final Path file;
    private final ConfigDocument document;
    private final ReentrantLock lock = new ReentrantLock();
    private final ScheduledExecutorService executor;
    private final long debounceNanos;
    private final long minimumSaveIntervalNanos;
    private final AtomicBoolean closed = new AtomicBoolean();

    private boolean dirty;
    private long lastChangeNanos;
    private long lastSaveNanos;
    private Runnable afterSave = () -> {
    };

    /**
     * Creates a service with the production timings (1 s debounce, 4 s minimum save interval).
     *
     * @param file     target JSON file
     * @param features features whose settings are persisted
     */
    public ConfigService(Path file, List<Feature> features) {
        this(file, features, Duration.ofSeconds(1), Duration.ofSeconds(4), Duration.ofMillis(250));
    }

    ConfigService(
        Path file,
        List<Feature> features,
        Duration debounce,
        Duration minimumSaveInterval,
        Duration pollInterval
    ) {
        this.file = Objects.requireNonNull(file, "file").toAbsolutePath();
        ConfigIndex index = new ConfigIndex(features);
        this.document = new ConfigDocument(index);
        this.debounceNanos = requireNonNegative(debounce, "debounce").toNanos();
        this.minimumSaveIntervalNanos = requireNonNegative(minimumSaveInterval, "minimumSaveInterval").toNanos();
        long pollMillis = Math.max(10L, requireNonNegative(pollInterval, "pollInterval").toMillis());
        this.lastSaveNanos = System.nanoTime() - this.minimumSaveIntervalNanos;
        this.executor = Executors.newSingleThreadScheduledExecutor(runnable -> {
            Thread thread = new Thread(runnable, "kuruma-config-io");
            thread.setDaemon(true);
            return thread;
        });

        for (ConfigIndex.FeatureSettings feature : index.features()) {
            for (Setting<?> setting : feature.settings()) {
                setting.addChangeListener(this::markDirty);
            }
        }
        this.executor.scheduleAtFixedRate(this::tick, pollMillis, pollMillis, TimeUnit.MILLISECONDS);
    }

    /**
     * Loads the document and applies values to registered settings.
     *
     * <p>Missing files, invalid values and unknown keys are handled without throwing. A newer
     * schema makes the service read-only so a future configuration is never overwritten.</p>
     */
    public void load() {
        lock.lock();
        try {
            document.load(ConfigFile.read(file));
            dirty = document.isDirty();
            if (dirty) {
                lastChangeNanos = System.nanoTime();
            }
            if (document.isReadOnly()) {
                LOGGER.error("Config {} is read-only; it will not be overwritten", file);
            }
        } catch (RuntimeException exception) {
            document.failSafe();
            dirty = false;
            LOGGER.error("Failed to load config {}; keeping defaults and refusing to overwrite", file, exception);
        } finally {
            lock.unlock();
        }
    }

    /**
     * Marks the document dirty and restarts the debounce window.
     */
    public void markDirty() {
        lock.lock();
        try {
            if (document.isReadOnly() || closed.get()) {
                return;
            }
            dirty = true;
            lastChangeNanos = System.nanoTime();
        } finally {
            lock.unlock();
        }
    }

    /**
     * Returns a persisted feature enable state, or {@code null} when the user has not chosen one.
     *
     * @param featureId stable feature identifier
     * @return persisted state or {@code null}
     */
    public Boolean featureEnabled(String featureId) {
        lock.lock();
        try {
            return document.featureEnabled(featureId);
        } finally {
            lock.unlock();
        }
    }

    /**
     * Stores a feature enable state and schedules an atomic, debounced save.
     *
     * @param featureId stable feature identifier
     * @param enabled   new state
     */
    public void setFeatureEnabled(String featureId, boolean enabled) {
        lock.lock();
        try {
            if (document.isReadOnly() || closed.get()) {
                return;
            }
            if (document.setFeatureEnabled(featureId, enabled)) {
                dirty = true;
                lastChangeNanos = System.nanoTime();
            }
        } finally {
            lock.unlock();
        }
    }

    /**
     * Returns a persisted module-level bind, or {@code null} when the user has not chosen one.
     *
     * @param featureId stable feature identifier
     * @return persisted GLFW code or {@code null}
     */
    public Integer featureBind(String featureId) {
        lock.lock();
        try {
            return document.featureBind(featureId);
        } finally {
            lock.unlock();
        }
    }

    /**
     * Stores a module-level bind and schedules an atomic, debounced save.
     *
     * @param featureId stable feature identifier
     * @param key       GLFW key or mouse button code, or {@code -1} to clear
     */
    public void setFeatureBind(String featureId, int key) {
        lock.lock();
        try {
            if (document.isReadOnly() || closed.get()) {
                return;
            }
            if (document.setFeatureBind(featureId, key)) {
                dirty = true;
                lastChangeNanos = System.nanoTime();
            }
        } finally {
            lock.unlock();
        }
    }

    /**
     * Clears a persisted module-level bind and schedules an atomic, debounced save.
     *
     * @param featureId stable feature identifier
     */
    public void clearFeatureBind(String featureId) {
        setFeatureBind(featureId, FeatureBindings.UNBOUND);
    }

    /**
     * Returns a stored HUD position or the supplied defaults.
     *
     * @param elementId stable HUD element identifier
     * @param defaultX  default horizontal coordinate
     * @param defaultY  default vertical coordinate
     * @return stored or default position
     */
    public HudPosition hudPosition(String elementId, int defaultX, int defaultY) {
        lock.lock();
        try {
            return document.hudPosition(elementId, defaultX, defaultY);
        } finally {
            lock.unlock();
        }
    }

    /**
     * Stores a HUD position and schedules an atomic, debounced save.
     *
     * @param elementId stable HUD element identifier
     * @param x         horizontal coordinate
     * @param y         vertical coordinate
     */
    public void setHudPosition(String elementId, int x, int y) {
        lock.lock();
        try {
            if (document.isReadOnly() || closed.get()) {
                return;
            }
            if (document.setHudPosition(elementId, x, y)) {
                dirty = true;
                lastChangeNanos = System.nanoTime();
            }
        } finally {
            lock.unlock();
        }
    }

    /**
     * Returns a detached snapshot of the live document, including every known setting and the
     * preserved unknown keys.
     *
     * @return deep-copied config document
     */
    public JsonObject snapshot() {
        lock.lock();
        try {
            document.refresh();
            return document.snapshot();
        } finally {
            lock.unlock();
        }
    }

    /**
     * Replaces the live document with a saved profile and applies its settings immediately.
     *
     * <p>Feature enable states and bindings are applied by the profile service after this call.
     * Unknown keys are preserved. The write is performed by the normal debounced IO path.</p>
     *
     * @param snapshot saved profile document
     * @return {@code true} when the profile was accepted
     */
    public boolean applySnapshot(JsonObject snapshot) {
        lock.lock();
        try {
            if (document.isReadOnly() || closed.get()) {
                return false;
            }
            if (!document.applySnapshot(snapshot)) {
                return false;
            }
            dirty = true;
            lastChangeNanos = System.nanoTime();
            return true;
        } finally {
            lock.unlock();
        }
    }

    /**
     * Returns whether the live document is read-only because it came from a newer schema.
     *
     * @return {@code true} when writes are refused
     */
    public boolean isReadOnly() {
        lock.lock();
        try {
            return document.isReadOnly();
        } finally {
            lock.unlock();
        }
    }

    /**
     * Installs a listener invoked on the config IO thread after a successful client.json write.
     *
     * <p>The listener must not touch client-thread-confined state. It is used to keep the active
     * profile snapshot in sync without adding a second save path to the render thread.</p>
     *
     * @param listener after-save listener
     */
    public void setAfterSave(Runnable listener) {
        this.afterSave = Objects.requireNonNull(listener, "listener");
    }

    /**
     * Writes the document synchronously if it is dirty.
     *
     * <p>Intended for shutdown and tests; normal operation uses the debounced IO thread.</p>
     */
    public void saveNowBlocking() {
        lock.lock();
        try {
            if (!dirty || document.isReadOnly()) {
                return;
            }
            writeLocked();
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void close() {
        if (!closed.compareAndSet(false, true)) {
            return;
        }
        executor.shutdown();
        saveNowBlocking();
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                LOGGER.warn("Config IO executor did not terminate within 5 seconds");
                executor.shutdownNow();
            }
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            LOGGER.warn("Interrupted while waiting for config IO executor", exception);
        }
    }

    private void tick() {
        if (closed.get()) {
            return;
        }
        lock.lock();
        try {
            if (document.isReadOnly() || !dirty) {
                return;
            }
            long now = System.nanoTime();
            if (now - lastChangeNanos < debounceNanos) {
                return;
            }
            if (now - lastSaveNanos < minimumSaveIntervalNanos) {
                return;
            }
            writeLocked();
        } catch (RuntimeException exception) {
            LOGGER.error("Unexpected config save failure for {}", file, exception);
        } finally {
            lock.unlock();
        }
    }

    private void writeLocked() {
        long now = System.nanoTime();
        try {
            document.refresh();
            ConfigFile.write(file, document.root());
            dirty = false;
            lastSaveNanos = now;
            try {
                afterSave.run();
            } catch (RuntimeException exception) {
                LOGGER.error("Config after-save listener failed for {}", file, exception);
            }
        } catch (IOException | RuntimeException exception) {
            LOGGER.error("Failed to write config {}", file, exception);
            lastSaveNanos = now;
        }
    }

    private static Duration requireNonNegative(Duration duration, String name) {
        Objects.requireNonNull(duration, name);
        if (duration.isNegative()) {
            throw new IllegalArgumentException(name + " must not be negative");
        }
        return duration;
    }
}
