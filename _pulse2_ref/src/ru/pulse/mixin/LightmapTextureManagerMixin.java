package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kC;
import pulse.mE;

@Mixin({LightmapRenderStateExtractor.class})
public class LightmapTextureManagerMixin {
   @Shadow
   private boolean needsUpdate;
   @Unique
   private boolean pulse$fullBrightApplied;

   @Inject(
      method = {"tick()V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$throttleLightmap(CallbackInfo var1) {
      if (kC.aC != null && kC.aC.r()) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"extract(Lnet/minecraft/client/renderer/state/LightmapRenderState;F)V"},
      at = {@At("HEAD")}
   )
   private void pulse$fullBrightRefresh(LightmapRenderState var1, float var2, CallbackInfo var3) {
      mE var4 = kC.a;
      boolean var5 = var4 != null && var4.l();
      if (var5 != this.pulse$fullBrightApplied) {
         this.pulse$fullBrightApplied = var5;
         this.needsUpdate = true;
      }
   }

   @ModifyExpressionValue(
      method = {"extract(Lnet/minecraft/client/renderer/state/LightmapRenderState;F)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/OptionInstance;get()Ljava/lang/Object;",
         ordinal = 1
      )}
   )
   private Object pulse$fullBrightGamma(Object var1) {
      mE var2 = kC.a;
      return var2 != null && var2.l() ? 9999.0 : var1;
   }
}
