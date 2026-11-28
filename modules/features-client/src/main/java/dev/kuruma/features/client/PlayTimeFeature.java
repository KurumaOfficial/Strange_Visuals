package dev.kuruma.features.client;

import dev.kuruma.api.client.ActivityLog;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import net.minecraft.client.Minecraft;

/**
 * Play time (ADR-0237): feeds the activity log once per client tick with whether the player is in a
 * world and the game is not paused. The log keeps the days in one local file; the menus draw them.
 * Turning the feature off stops the counting and keeps what was counted.
 */
public final class PlayTimeFeature extends Feature {

    private ActivityLog log;

    public PlayTimeFeature() {
        super("playtime", FeatureCategory.CLIENT);
    }

    @Override
    public boolean enabledByDefault() {
        return true;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        log = services.require(ActivityLog.class);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        log.sample(minecraft.level != null && !minecraft.isPaused());
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (log != null) {
            log.sample(false);
            log.flush();
            log = null;
        }
    }
}
