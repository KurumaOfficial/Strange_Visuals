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
 * after the feature successfully drew. The injection sits at the {@code CameraRenderState.pos}
 * read, after vanilla's null and translucent-pass guards; vanilla invokes the outline method twice
 * per frame (opaque and translucent), and only the matching call reaches the feature. Injecting at
 * {@code HEAD} instead drew the fill on both calls and double-blended its alpha.</p>
 */
@Mixin(LevelRenderer.class)
public abstract class LevelRendererBlockHighlightMixin {
    @Inject(
        method = "renderBlockOutline",
        at = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/renderer/state/CameraRenderState;pos:Lnet/minecraft/world/phys/Vec3;"
        ),
        cancellable = true
    )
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
