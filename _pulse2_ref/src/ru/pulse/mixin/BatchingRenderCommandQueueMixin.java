package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer.Submit;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.lB;
import pulse.pe;

@Environment(EnvType.CLIENT)
@Mixin({SubmitNodeCollection.class})
public abstract class BatchingRenderCommandQueueMixin {
   @ModifyExpressionValue(
      method = {"submitItem(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/item/ItemDisplayContext;III[ILnet/minecraft/client/resources/model/geometry/ItemQuads;Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;)V"},
      at = {@At(
         value = "NEW",
         target = "Lnet/minecraft/client/renderer/feature/ItemFeatureRenderer$Submit;"
      )}
   )
   private Submit pulse$stampMaceTint(Submit var1) {
      int var2 = lB.p();
      if (var2 != 0) {
         ((pe)var1).pulse$setTint(var2);
      }

      return var1;
   }
}
