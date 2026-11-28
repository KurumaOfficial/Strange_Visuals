package ru.pulse.mixin;

import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.kC;
import pulse.lC;
import pulse.mR;
import pulse.nw;

@Mixin({ParticleEngine.class})
public class ParticleManagerMixin {
   @Inject(
      method = {"tick"},
      at = {@At("HEAD")}
   )
   private void pulse$countParticleTick(CallbackInfo var1) {
      nw.y++;
   }

   @Inject(
      method = {"add(Lnet/minecraft/client/particle/Particle;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$limitParticle(Particle var1, CallbackInfo var2) {
      if (var1 != null) {
         lC var3 = kC.aC;
         if (var3 != null && var3.p()) {
            Vec3 var4 = var1.getBoundingBox().getCenter();
            if (var3.a(var4.x, var4.y, var4.z)) {
               var2.cancel();
            }
         }
      }
   }

   @Inject(
      method = {"createParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)Lnet/minecraft/client/particle/Particle;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onAddParticle(
      ParticleOptions var1, double var2, double var4, double var6, double var8, double var10, double var12, CallbackInfoReturnable<Particle> var14
   ) {
      mR var15 = kC.h;
      if (var15 != null
         && var15.w()
         && (
            var1.getType() == ParticleTypes.BUBBLE
               || var1.getType() == ParticleTypes.BUBBLE_COLUMN_UP
               || var1.getType() == ParticleTypes.BUBBLE_POP
               || var1.getType() == ParticleTypes.CURRENT_DOWN
               || var1.getType() == ParticleTypes.UNDERWATER
         )) {
         var14.setReturnValue(null);
      }
   }
}
