package dev.kuruma.features.client.blockhighlight;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible Block Highlight feature.
 *
 * <p>Disabled by default. While enabled the vanilla block outline is replaced by the themed fill
 * and outline rendered from the same {@code BEFORE_BLOCK_OUTLINE} pass.</p>
 */
public final class BlockHighLightFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "blockhighlight";

    private final BlockHighLightRenderer renderer;

    /**
     * Creates the Block Highlight feature.
     *
     * @param theme active theme service
     */
    public BlockHighLightFeature(ThemeService theme) {
        this.renderer = new BlockHighLightRenderer(Objects.requireNonNull(theme, "theme"));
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
        return List.of();
    }

    @Override
    public void onRegister() {
        WorldRenderEvents.BEFORE_BLOCK_OUTLINE.register((context, outline) -> {
            if (!renderer.active()) {
                return true;
            }
            renderer.render(context);
            return false;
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
