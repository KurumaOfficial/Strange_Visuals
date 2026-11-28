package ru.pulse.mixin.optimization;

import com.mojang.math.Transformation;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Display;
import net.minecraft.world.phys.AABB;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.nr;
import pulse.nw;

@Mixin({Display.class})
public abstract class DisplayCullMixin {
   @Shadow
   private boolean noCulling;
   @Unique
   private float pulse$radius;
   @Unique
   private float pulse$radiusBefore;
   @Unique
   private int pulse$holdUntil;
   @Unique
   private AABB pulse$box;
   @Unique
   private double pulse$boxX;
   @Unique
   private double pulse$boxY;
   @Unique
   private double pulse$boxZ;
   @Unique
   private float pulse$boxRadius;

   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void pulse$initDefaults(CallbackInfo var1) {
      this.pulse$radius = -1.0F;
   }

   @Inject(
      method = {"onSyncedDataUpdated(Lnet/minecraft/network/syncher/EntityDataAccessor;)V"},
      at = {@At("HEAD")}
   )
   private void pulse$boundsChanged(EntityDataAccessor<?> var1, CallbackInfo var2) {
      Display var3 = (Display)this;
      if (this.pulse$radius >= 0.0F) {
         this.pulse$radiusBefore = Math.max(this.pulse$radius, var3.tickCount < this.pulse$holdUntil ? this.pulse$radiusBefore : 0.0F);
         this.pulse$holdUntil = var3.tickCount + var3.getTransformationInterpolationDuration() + 2;
      }

      this.pulse$radius = -1.0F;
      this.pulse$box = null;
   }

   @Inject(
      method = {"affectedByCulling()Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$cullable(CallbackInfoReturnable<Boolean> var1) {
      if (this.noCulling && nw.d && this.pulse$box() != null) {
         var1.setReturnValue(true);
      }
   }

   @Inject(
      method = {"getInterpolatedBoundingBox(F)Lnet/minecraft/world/phys/AABB;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$box(float var1, CallbackInfoReturnable<AABB> var2) {
      if (this.noCulling && nw.d) {
         AABB var3 = this.pulse$box();
         if (var3 != null) {
            var2.setReturnValue(var3);
         }
      }
   }

   @Shadow
   private static Transformation createTransformation(SynchedEntityData var0) {
      throw new AssertionError();
   }

   @Unique
   private AABB pulse$box() {
      Display var1 = (Display)this;
      if (this.pulse$radius < 0.0F) {
         float var2 = nr.a(var1);
         if (Float.isNaN(var2)) {
            return null;
         }

         Transformation var3 = createTransformation(var1.getEntityData());
         Vector3fc var4 = var3.scale();
         Vector3fc var5 = var3.translation();
         float var6 = Math.max(Math.abs(var4.x()), Math.max(Math.abs(var4.y()), Math.abs(var4.z())));
         float var7 = var2 * var6 + var5.length() + 1.0F;
         if (Float.isNaN(var7) || Float.isInfinite(var7)) {
            return null;
         }

         this.pulse$radius = var7;
         this.pulse$box = null;
      }

      float var10 = var1.tickCount < this.pulse$holdUntil ? Math.max(this.pulse$radius, this.pulse$radiusBefore) : this.pulse$radius;
      double var11 = var1.getX();
      double var12 = var1.getY();
      double var13 = var1.getZ();
      AABB var9 = this.pulse$box;
      if (var9 == null || var11 != this.pulse$boxX || var12 != this.pulse$boxY || var13 != this.pulse$boxZ || this.pulse$boxRadius != var10) {
         var9 = new AABB(var11 - var10, var12 - var10, var13 - var10, var11 + var10, var12 + var10, var13 + var10);
         this.pulse$box = var9;
         this.pulse$boxX = var11;
         this.pulse$boxY = var12;
         this.pulse$boxZ = var13;
         this.pulse$boxRadius = var10;
      }

      return var9;
   }
}
