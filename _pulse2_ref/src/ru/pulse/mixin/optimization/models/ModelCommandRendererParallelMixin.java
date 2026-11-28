package ru.pulse.mixin.optimization.models;

import java.util.List;
import net.minecraft.client.renderer.feature.FeatureFrameContext;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.Submit;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.nz;

@Mixin({ModelFeatureRenderer.class})
public class ModelCommandRendererParallelMixin {
   @Inject(
      method = {"buildGroup(Lnet/minecraft/client/renderer/feature/FeatureFrameContext;Ljava/util/List;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$parallel(FeatureFrameContext var1, List<Submit<?>> var2, CallbackInfo var3) {
      if (nz.a((ModelFeatureRenderer)this, var2)) {
         var3.cancel();
      }
   }
}
