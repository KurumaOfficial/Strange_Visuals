package dev.kuruma.features.client.endcrystal;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.EndCrystalService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.renderer.LightTexture;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible EndCrystal feature.
 *
 * <p>Disabled by default. The feature owns the custom crystal renderer and registers the
 * after-entities pass used for break phantoms.</p>
 */
public final class EndCrystalFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "endcrystal";

    private final EndCrystalSettings settings;
    private final EndCrystalRenderService renderer;

    /**
     * Creates the EndCrystal feature.
     *
     * @param theme active theme service
     */
    public EndCrystalFeature(ThemeService theme) {
        Objects.requireNonNull(theme, "theme");
        this.settings = new EndCrystalSettings();
        this.renderer = new EndCrystalRenderService(settings, theme);
    }

    /**
     * Returns the bridge consumed by the render hooks.
     *
     * @return end-crystal service
     */
    public EndCrystalService bridge() {
        return renderer;
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.OTHER;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onRegister() {
        WorldRenderEvents.AFTER_ENTITIES.register(context -> {
            if (!renderer.active()) {
                return;
            }
            renderer.renderPhantoms(
                context.matrices(),
                context.commandQueue(),
                context.gameRenderer().getMainCamera().position(),
                LightTexture.FULL_BRIGHT
            );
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
