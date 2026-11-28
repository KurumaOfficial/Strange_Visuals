package ru.pulse.mixin.optimization;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.BaseAshSmokeParticle;
import net.minecraft.client.particle.BubbleColumnUpParticle;
import net.minecraft.client.particle.CampfireSmokeParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.nw;

@Mixin({Particle.class})
public class ParticleOptMixin {
   @Shadow
   protected boolean hasPhysics;
   @Shadow
   protected double x;
   @Shadow
   protected double y;
   @Shadow
   protected double z;
   @Unique
   private boolean pulse$collidesBefore;
   @Unique
   private long pulse$lightTick;
   @Unique
   private Integer pulse$light;

   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void pulse$initDefaults(CallbackInfo var1) {
      this.pulse$lightTick = Long.MIN_VALUE;
   }

   @Inject(
      method = {"getLightCoords"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$cachedLight(float var1, CallbackInfoReturnable<Integer> var2) {
      if (this.pulse$lightTick == nw.y && nw.b) {
         var2.setReturnValue(this.pulse$light);
      }
   }

   @Inject(
      method = {"getLightCoords"},
      at = {@At("RETURN")}
   )
   private void pulse$storeLight(float var1, CallbackInfoReturnable<Integer> var2) {
      this.pulse$light = (Integer)var2.getReturnValue();
      this.pulse$lightTick = nw.y;
   }

   @Inject(
      method = {"move(DDD)V"},
      at = {@At("HEAD")}
   )
   private void pulse$cheapPhysics(double var1, double var3, double var5, CallbackInfo var7) {
      this.pulse$collidesBefore = this.hasPhysics;
      if (this.hasPhysics && nw.q && this.pulse$skipCollision()) {
         this.hasPhysics = false;
      }
   }

   @Inject(
      method = {"move(DDD)V"},
      at = {@At("RETURN")}
   )
   private void pulse$restorePhysics(double var1, double var3, double var5, CallbackInfo var7) {
      this.hasPhysics = this.pulse$collidesBefore;
   }

   @Unique
   private boolean pulse$skipCollision() {
      if (!(this instanceof BaseAshSmokeParticle) && !(this instanceof CampfireSmokeParticle) && !(this instanceof BubbleColumnUpParticle)) {
         Vec3 var2 = Minecraft.getInstance().gameRenderer.mainCamera().position();
         double var3 = this.x - var2.x;
         double var5 = this.y - var2.y;
         double var7 = this.z - var2.z;
         return var3 * var3 + var5 * var5 + var7 * var7 > 256.0;
      } else {
         return true;
      }
   }
}
