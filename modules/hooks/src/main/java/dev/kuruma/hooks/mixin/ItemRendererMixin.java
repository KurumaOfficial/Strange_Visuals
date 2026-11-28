package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.hooks.HeldItemFade;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.entity.ItemRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Multiplies the alpha of the quads of a faded first-person item (ADR-0238), recognised by its tint
 * array ({@link HeldItemFade#mark}). Every other item keeps vanilla's alpha.
 */
@Mixin(ItemRenderer.class)
abstract class ItemRendererMixin {

    @WrapOperation(method = "renderQuadList", at = @At(value = "INVOKE",
        target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;putBulkData(Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lnet/minecraft/client/renderer/block/model/BakedQuad;FFFFII)V"))
    private static void kuruma$fade(VertexConsumer consumer, PoseStack.Pose pose, BakedQuad quad, float red,
                                    float green, float blue, float alpha, int light, int overlay,
                                    Operation<Void> original, @Local(argsOnly = true) int[] tints) {
        original.call(consumer, pose, quad, red, green, blue, alpha * HeldItemFade.opacityOf(tints), light, overlay);
    }
}
