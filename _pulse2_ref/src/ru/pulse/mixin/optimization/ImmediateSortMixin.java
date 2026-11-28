package ru.pulse.mixin.optimization;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.nw;
import ru.pulse.mixin.accessor.RenderLayerAccessor;

@Mixin(
   targets = {"net.minecraft.client.renderer.feature.RenderTypeFeatureRenderer$Group"}
)
public class ImmediateSortMixin {
   @ModifyExpressionValue(
      method = {"getOrAddDraw(Lnet/minecraft/client/renderer/rendertype/RenderType;)Lnet/minecraft/client/renderer/StagedVertexBuffer$Draw;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/rendertype/RenderType;sortOnUpload()Z"
      )}
   )
   private boolean pulse$skipSort(boolean var1, RenderType var2) {
      if (var1 && (nw.m || nw.n)) {
         String var3 = ((RenderLayerAccessor)var2).pulse$getName();
         return nw.m && var3.startsWith("item_translucent") ? false : !nw.n || !var3.startsWith("text");
      } else {
         return var1;
      }
   }
}
