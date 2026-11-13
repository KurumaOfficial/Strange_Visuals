package dev.kuruma.api.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.state.LevelRenderState;

/**
 * Block-highlight bridge shared between the feature and the block-outline hook.
 *
 * <p>The 1.21.11 block outline is built into a local {@link MultiBufferSource.BufferSource} inside
 * {@code LevelRenderer.renderBlockOutline}; the Fabric {@code BEFORE_BLOCK_OUTLINE} event only
 * exposes the world render context, whose consumer is a different buffer. The hook therefore calls
 * this service with the exact outline buffer, and the feature can append its fill/outline before the
 * vanilla outline is cancelled.</p>
 */
public interface BlockHighlightService {
    /**
     * Returns whether the feature currently owns the block outline.
     *
     * @return {@code true} when the feature is enabled
     */
    boolean active();

    /**
     * Appends the themed highlight to the vanilla outline buffer.
     *
     * @param matrices  outline pose
     * @param consumers exact outline buffer source
     * @param state     current level render state
     * @return {@code true} when the vanilla outline should be cancelled
     */
    boolean render(
        PoseStack matrices,
        MultiBufferSource.BufferSource consumers,
        LevelRenderState state
    );
}
