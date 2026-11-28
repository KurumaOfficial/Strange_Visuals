package ru.pulse.mixin;

import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.Submit;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.qn;

@Mixin({ModelFeatureRenderer.class})
public class ModelCommandRendererMixin {
   @Inject(
      method = {"prepareModel(Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer$Submit;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/Model;setupAnim(Ljava/lang/Object;)V",
         shift = Shift.AFTER
      )}
   )
   private void pulse$corpsePose(Submit<?> var1, CallbackInfo var2) {
      qn.a(var1.model(), var1.state());
   }

   @Inject(
      method = {"prepareModel(Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer$Submit;)V"},
      at = {@At("RETURN")}
   )
   private void pulse$corpseDone(Submit<?> var1, CallbackInfo var2) {
      qn.d();
   }
}
