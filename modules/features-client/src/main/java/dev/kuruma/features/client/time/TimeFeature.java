package dev.kuruma.features.client.time;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.TimeService;
import dev.kuruma.api.setting.Setting;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible Time feature.
 *
 * <p>Disabled by default. While enabled the hour value is published to the client-world bridge
 * each client tick; disabling restores the server-driven time.</p>
 */
public final class TimeFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "time";

    private final TimeService clientTime;
    private final TimeSettings settings;

    /**
     * Creates the Time feature.
     *
     * @param clientTime client-world time bridge
     */
    public TimeFeature(TimeService clientTime) {
        this.clientTime = Objects.requireNonNull(clientTime, "clientTime");
        this.settings = new TimeSettings();
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.WORLD;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onEnable() {
        publish();
    }

    @Override
    public void onTick() {
        publish();
    }

    @Override
    public void onDisable() {
        clientTime.reset();
    }

    private void publish() {
        clientTime.apply(true, settings.time());
    }
}
