package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.render.EndCrystalService;
import dev.kuruma.core.KurumaCore;
import net.minecraft.client.model.object.crystal.EndCrystalModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EndCrystalRenderer;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Replaces the vanilla end-crystal model submission with the EndCrystal renderer.
 *
 * <p>With the feature disabled the vanilla submission runs unchanged.</p>
 */
@Mixin(EndCrystalRenderer.class)
public abstract class EndCrystalRendererMixin {
    @Shadow
    @Final
    private EndCrystalModel model;

    @Inject(
        method = "submit(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void kuruma$customCrystal(
        EndCrystalRenderState state,
        PoseStack pose,
        SubmitNodeCollector collector,
        CameraRenderState camera,
        CallbackInfo callbackInfo
    ) {
        EndCrystalService service = KurumaCore.endCrystalService();
        if (service != null && service.active()) {
            service.renderCrystal(state, pose, collector, model);
            callbackInfo.cancel();
        }
    }
}
