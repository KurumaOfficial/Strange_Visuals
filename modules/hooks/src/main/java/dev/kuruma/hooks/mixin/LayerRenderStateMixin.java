package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.hooks.HeldItemFade;
import java.util.List;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Hands a faded first-person item's layer to the collector with a marked tint array and a render type
 * that blends (ADR-0238); outside {@link HeldItemFade#begin} it passes everything on unchanged.
 */
@Mixin(ItemStackRenderState.LayerRenderState.class)
abstract class LayerRenderStateMixin {

    @WrapOperation(method = "submit", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitItem(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/item/ItemDisplayContext;III[ILjava/util/List;Lnet/minecraft/client/renderer/rendertype/RenderType;Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;)V"))
    private void kuruma$fade(SubmitNodeCollector collector, PoseStack pose, ItemDisplayContext context, int light,
                             int overlay, int outline, int[] tints, List<BakedQuad> quads, RenderType type,
                             ItemStackRenderState.FoilType foil, Operation<Void> original) {
        if (HeldItemFade.fading()) {
            original.call(collector, pose, context, light, overlay, outline, HeldItemFade.mark(tints), quads,
                HeldItemFade.blending(type), foil);
        } else {
            original.call(collector, pose, context, light, overlay, outline, tints, quads, type, foil);
        }
    }
}
