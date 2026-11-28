package ru.pulse.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.resources.sounds.AbstractSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.client.sounds.SoundEngine.PlayResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.bO;
import pulse.bw;
import pulse.cg;
import pulse.nJ;
import ru.pulse.mixin.accessor.AbstractSoundInstanceAccessor;

@Environment(EnvType.CLIENT)
@Mixin({SoundEngine.class})
public class SoundSystemMixin {
   private static final float EPS = 1.0E-6F;

   @Inject(
      method = {"reload"},
      at = {@At("TAIL")}
   )
   private void pulse$onSoundEngineReload(CallbackInfo var1) {
      nJ.a();
      bw.a();
   }

   @Inject(
      method = {"play(Lnet/minecraft/client/resources/sounds/SoundInstance;)Lnet/minecraft/client/sounds/SoundEngine$PlayResult;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$onPlaySound(SoundInstance var1, CallbackInfoReturnable<PlayResult> var2) {
      if (var1 != null) {
         cg var3 = new cg(var1);
         bO.a.post(var3);
         if (var3.c()) {
            var2.setReturnValue(PlayResult.NOT_STARTED);
         } else {
            if (var1 instanceof AbstractSoundInstance) {
               AbstractSoundInstanceAccessor var4 = (AbstractSoundInstanceAccessor)var1;
               if (var3.g() != var3.e()) {
                  float var5 = var3.e();
                  if (var5 > 1.0E-6F) {
                     var4.pulse$setVolume(var4.pulse$getVolume() * (var3.g() / var5));
                  } else {
                     var4.pulse$setVolume(var3.g());
                  }
               }

               if (var3.i() != var3.f()) {
                  float var6 = var3.f();
                  if (var6 > 1.0E-6F) {
                     var4.pulse$setPitch(var4.pulse$getPitch() * (var3.i() / var6));
                  } else {
                     var4.pulse$setPitch(var3.i());
                  }
               }
            }
         }
      }
   }
}
