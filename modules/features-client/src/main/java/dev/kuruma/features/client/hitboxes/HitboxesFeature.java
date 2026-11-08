package dev.kuruma.features.client.hitboxes;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.theme.ThemeService;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible Hitboxes feature.
 *
 * <p>Disabled by default. While enabled the after-entities pass draws Soup-style boxes around all
 * rendered entities. Soup styles vanilla {@code F3+B} hitboxes; Kuruma does not require the debug
 * flag because 1.21.11 no longer exposes the same {@code EntityRenderDispatcher.renderHitbox}
 * hook.</p>
 */
public final class HitboxesFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "hitboxes";

    private final HitboxesSettings settings;
    private final HitboxesRenderer renderer;

    /**
     * Creates the Hitboxes feature.
     *
     * @param theme   active theme service
     * @param friends friend lookup
     */
    public HitboxesFeature(ThemeService theme, FriendService friends) {
        this.settings = new HitboxesSettings();
        this.renderer = new HitboxesRenderer(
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
        WorldRenderEvents.END_EXTRACTION.register(context -> {
            if (renderer.active()) {
                renderer.captureFrustum(context);
            }
        });
        WorldRenderEvents.AFTER_ENTITIES.register(context -> {
            if (renderer.active()) {
                renderer.render(context);
            }
        });
    }

    @Override
    public void onEnable() {
        renderer.setActive(true);
    }

    @Override
    public void onDisable() {
        renderer.setActive(false);
    }
}
