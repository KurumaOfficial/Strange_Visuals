package dev.kuruma.core.client;

import dev.kuruma.api.client.ClientTick;
import dev.kuruma.core.config.ConfigService;
import dev.kuruma.core.feature.FeatureManager;
import java.util.Objects;

/**
 * Runs one client tick: services the features read (such as landed attacks), the features, then the
 * jobs that observe what they changed.
 *
 * <p>{@link ConfigService#tick()} only acts when a change has been quiet long enough, and it is the
 * only place that turns a change into a file write. Features come first so that a write sees the
 * state of the tick it belongs to.
 */
public final class ClientTicker implements ClientTick {

    private final FeatureManager features;
    private final ConfigService config;
    private final Runnable beforeFeatures;

    public ClientTicker(FeatureManager features, ConfigService config) {
        this(features, config, () -> { });
    }

    /** @param beforeFeatures runs first each tick: services whose news the features read this tick */
    public ClientTicker(FeatureManager features, ConfigService config, Runnable beforeFeatures) {
        this.features = Objects.requireNonNull(features, "features");
        this.config = Objects.requireNonNull(config, "config");
        this.beforeFeatures = Objects.requireNonNull(beforeFeatures, "beforeFeatures");
    }

    @Override
    public void tick() {
        beforeFeatures.run();
        features.tick();
        config.tick();
    }
}
