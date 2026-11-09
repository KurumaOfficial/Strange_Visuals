package dev.kuruma.features.client.chinahat;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.theme.ThemeService;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible ChinaHat feature.
 *
 * <p>Disabled by default. Draws a spinning translucent gradient hat at every visible player's
 * head, including the client-side FakePlayer dummy.</p>
 */
public final class ChinaHatFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "chinahat";

    private final ChinaHatSettings settings;
    private final ChinaHatRenderer renderer;
    private boolean active;

    /**
     * Creates the ChinaHat feature.
     *
     * @param theme   active theme service
     * @param friends friend lookup
     */
    public ChinaHatFeature(ThemeService theme, FriendService friends) {
        this.settings = new ChinaHatSettings();
        this.renderer = new ChinaHatRenderer(
            settings,
            Objects.requireNonNull(theme, "theme"),
            Objects.requireNonNull(friends, "friends")
        );
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.VISUALS;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onRegister() {
        WorldRenderEvents.AFTER_ENTITIES.register(this::render);
    }

    @Override
    public void onEnable() {
        active = true;
    }

    @Override
    public void onDisable() {
        active = false;
    }

    private void render(WorldRenderContext context) {
        if (active) {
            renderer.render(context, System.currentTimeMillis());
        }
    }
}
