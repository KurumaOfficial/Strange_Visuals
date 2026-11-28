package ru.pulse.mixin.optimization;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.entity.state.ItemClusterRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.nw;

@Mixin({ItemClusterRenderState.class})
public class ItemStackEntityRenderStateMixin {
   @ModifyExpressionValue(
      method = {"extractItemGroupRenderState"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/state/ItemClusterRenderState;getRenderedAmount(I)I"
      )}
   )
   private int pulse$singleCopy(int var1) {
      return nw.l ? 1 : var1;
   }
}
