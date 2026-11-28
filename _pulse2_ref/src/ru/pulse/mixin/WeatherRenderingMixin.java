package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kC;
import pulse.mR;
import pulse.mY;
import pulse.mv;

@Environment(EnvType.CLIENT)
@Mixin({WeatherEffectRenderer.class})
public class WeatherRenderingMixin {
   @ModifyExpressionValue(
      method = {"extractRenderState(Lnet/minecraft/client/multiplayer/ClientLevel;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/state/level/WeatherRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;getRainLevel(F)F"
      )}
   )
   private float pulse$snowGradient(float var1) {
      mv var2 = kC.u;
      mR var3 = kC.h;
      boolean var4 = var3 != null && var3.p();
      return var2 != null && var2.r() && !var4 ? var2.u() : var1;
   }

   @Inject(
      method = {"extractRenderState(Lnet/minecraft/client/multiplayer/ClientLevel;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/state/level/WeatherRenderState;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$weatherPrecipitation(CallbackInfo var1) {
      mR var2 = kC.h;
      if (var2 != null && var2.p()) {
         var1.cancel();
      } else {
         mY var3 = kC.x;
         if (var3 != null && var3.t()) {
            var1.cancel();
         }
      }
   }
}
