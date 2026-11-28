package ru.pulse.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.environment.AtmosphericFogEnvironment;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.kC;
import pulse.mZ;

@Environment(EnvType.CLIENT)
@Mixin({AtmosphericFogEnvironment.class})
public abstract class AtmosphericFogModifierMixin {
   @Inject(
      method = {"getBaseColor(Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/client/Camera;IF)Lorg/joml/Vector3fc;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void pulse$customFogColor(ClientLevel var1, Camera var2, int var3, float var4, CallbackInfoReturnable<Vector3fc> var5) {
      mZ var6 = kC.k;
      if (var6 != null && var6.p()) {
         Vector3fc var7 = (Vector3fc)var5.getReturnValue();
         if (var7 != null) {
            var5.setReturnValue(var6.a(var7));
         }
      }
   }

   @Inject(
      method = {"setupFog(Lnet/minecraft/client/renderer/fog/FogData;Lnet/minecraft/client/Camera;Lnet/minecraft/client/multiplayer/ClientLevel;FLnet/minecraft/client/DeltaTracker;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$customFogDistance(FogData var1, Camera var2, ClientLevel var3, float var4, DeltaTracker var5, CallbackInfo var6) {
      mZ var7 = kC.k;
      if (var7 != null) {
         if (var7.r()) {
            var1.environmentalStart = Float.MAX_VALUE;
            var1.environmentalEnd = Float.MAX_VALUE;
            var1.renderDistanceStart = Float.MAX_VALUE;
            var1.renderDistanceEnd = Float.MAX_VALUE;
            var1.skyEnd = Float.MAX_VALUE;
            var1.cloudEnd = Float.MAX_VALUE;
            var6.cancel();
         } else if (var7.q()) {
            float var8 = var7.s();
            float var9 = var7.t();
            var1.environmentalStart = var8;
            var1.environmentalEnd = var9;
            var1.skyEnd = var9;
            var1.cloudEnd = var9;
            var6.cancel();
         }
      }
   }
}
