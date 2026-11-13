package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.render.BlockHighlightService;
import dev.kuruma.core.KurumaCore;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.state.LevelRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Routes the block-outline pass through the BlockHighlight service.
 *
 * <p>Fabric's {@code BEFORE_BLOCK_OUTLINE} event exposes the world render context, but the vanilla
 * outline is built into a separate local {@code BufferSource}. This hook receives that exact
 * buffer, lets the feature append its fill/outline to it, and cancels the vanilla outline only
 * after the feature successfully drew.</p>
 */
@Mixin(LevelRenderer.class)
public abstract class LevelRendererBlockHighlightMixin {
    @Inject(method = "renderBlockOutline", at = @At("HEAD"), cancellable = true)
    private void kuruma$blockHighlight(
        MultiBufferSource.BufferSource consumers,
        PoseStack matrices,
        boolean renderOutline,
        LevelRenderState state,
        CallbackInfo callbackInfo
    ) {
        BlockHighlightService service = KurumaCore.blockHighlightService();
        if (service == null || !service.active()) {
            return;
        }
        if (service.render(matrices, consumers, state)) {
            callbackInfo.cancel();
        }
    }
}
