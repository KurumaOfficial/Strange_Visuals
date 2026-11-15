package dev.kuruma.core.client;

import dev.kuruma.api.client.ClientTick;
import dev.kuruma.core.config.ConfigService;
import dev.kuruma.core.feature.FeatureManager;
import java.util.Objects;

/**
 * Runs one client tick: the features first, then the jobs that observe what they changed.
 *
 * <p>{@link ConfigService#tick()} only acts when a change has been quiet long enough, and it is the
 * only place that turns a change into a file write. Features come first so that a write sees the
 * state of the tick it belongs to.
 */
public final class ClientTicker implements ClientTick {

    private final FeatureManager features;
    private final ConfigService config;
    private final NotificationService notifications;

    public ClientTicker(FeatureManager features, ConfigService config, NotificationService notifications) {
        this.features = Objects.requireNonNull(features, "features");
        this.config = Objects.requireNonNull(config, "config");
        this.notifications = Objects.requireNonNull(notifications, "notifications");
    }

    @Override
    public void tick() {
        features.tick();
        notifications.tick();
        config.tick();
    }
}
