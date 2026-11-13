package dev.kuruma.features.client.blockhighlight;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.BlockHighlightService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.state.LevelRenderState;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible Block Highlight feature.
 *
 * <p>Disabled by default. While enabled the vanilla block outline is replaced by the themed fill
 * and outline. The 1.21.11 hook passes the exact outline buffer from
 * {@code LevelRenderer.renderBlockOutline}, so the feature does not rely on the Fabric world
 * context's separate consumer.</p>
 */
public final class BlockHighLightFeature implements Feature, BlockHighlightService {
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
    public void onEnable() {
        renderer.setActive(true);
    }

    @Override
    public void onDisable() {
        renderer.setActive(false);
    }

    @Override
    public boolean active() {
        return renderer.active();
    }

    @Override
    public boolean render(
        PoseStack matrices,
        MultiBufferSource.BufferSource consumers,
        LevelRenderState state
    ) {
        return renderer.render(matrices, consumers, state);
    }
}
