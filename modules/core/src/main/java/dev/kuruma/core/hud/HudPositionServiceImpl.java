package dev.kuruma.core.hud;

import dev.kuruma.api.hud.HudPosition;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.core.config.ConfigService;

import java.util.Objects;

/**
 * HUD position facade backed by the atomic client config.
 *
 * <p>The core attaches the config service before default features are enabled, so features may
 * read positions from {@code onEnable} without an initialization race.</p>
 */
public final class HudPositionServiceImpl implements HudPositionService {
    private volatile ConfigService configService;

    /**
     * Attaches the config service. Called once by the composition root.
     *
     * @param configService loaded config service
     */
    public void attach(ConfigService configService) {
        Objects.requireNonNull(configService, "configService");
        if (this.configService != null) {
            throw new IllegalStateException("HUD position service is already attached");
        }
        this.configService = configService;
    }

    @Override
    public HudPosition position(String elementId, int defaultX, int defaultY) {
        return requireConfig().hudPosition(elementId, defaultX, defaultY);
    }

    @Override
    public void setPosition(String elementId, int x, int y) {
        requireConfig().setHudPosition(elementId, x, y);
    }

    private ConfigService requireConfig() {
        ConfigService current = configService;
        if (current == null) {
            throw new IllegalStateException("HUD position service is not attached to the config");
        }
        return current;
    }
}
