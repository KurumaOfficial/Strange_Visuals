package ru.pulse.mixin.optimization;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.List;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer.Submit;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.world.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.ns;
import pulse.nw;

@Mixin({ItemFeatureRenderer.class})
public class ItemRendererLodMixin {
   @ModifyExpressionValue(
      method = {"prepareMainSubmit(Lnet/minecraft/client/renderer/feature/ItemFeatureRenderer$Submit;)V", "prepareOutlineSubmit(Lnet/minecraft/client/renderer/feature/ItemFeatureRenderer$Submit;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/ItemFeatureRenderer$Submit;quads()Ljava/util/List;"
      )}
   )
   private List<BakedQuad> pulse$lod(List<BakedQuad> var1, @Local(argsOnly = true) Submit var2) {
      ItemDisplayContext var3 = var2.displayContext();
      if (nw.k && !var3.firstPerson() && var3 != ItemDisplayContext.GUI) {
         return var2.distanceToCameraSq() > nw.v ? ns.a(var1) : var1;
      } else {
         return var1;
      }
   }
}
