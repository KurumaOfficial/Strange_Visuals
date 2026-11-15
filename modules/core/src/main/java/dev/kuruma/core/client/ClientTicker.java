package dev.kuruma.core.client;

import dev.kuruma.api.client.ClientTick;
import dev.kuruma.core.config.ConfigService;
import dev.kuruma.core.feature.FeatureManager;
import dev.kuruma.render.KurumaRender;
import java.util.Objects;

/**
 * Runs one client tick: the features first, then the jobs that observe what they changed.
 *
 * <p>{@link ConfigService#tick()} only acts when a change has been quiet long enough, and it is the
 * only place that turns a change into a file write. Features come first so that a write sees the
 * state of the tick it belongs to.
 *
 * <p>The last step is the render warm-up: it compiles the GUI pipelines once the GPU device exists,
 * so the first screen that opens never pays for a shader compile in the middle of a frame. Once warm
 * it is a boolean check.
 */
public final class ClientTicker implements ClientTick {

    private final FeatureManager features;
    private final ConfigService config;

    public ClientTicker(FeatureManager features, ConfigService config) {
        this.features = Objects.requireNonNull(features, "features");
        this.config = Objects.requireNonNull(config, "config");
    }

    @Override
    public void tick() {
        features.tick();
        config.tick();
        KurumaRender.warmUp();
    }
}
