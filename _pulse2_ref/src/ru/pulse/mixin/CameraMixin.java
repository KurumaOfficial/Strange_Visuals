package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.Camera;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kC;
import pulse.lO;
import pulse.lr;
import pulse.mp;
import pulse.mu;
import pulse.nf;
import pulse.pk;

@Mixin({Camera.class})
public abstract class CameraMixin {
   @Shadow
   private Entity entity;

   @Shadow
   protected abstract void setRotation(float var1, float var2);

   @Inject(
      method = {"alignWithEntity(F)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;setRotation(FF)V",
         ordinal = 1,
         shift = Shift.AFTER
      )}
   )
   public void onUpdate(float var1, CallbackInfo var2) {
      if (lr.g && this.entity instanceof LocalPlayer) {
         this.setRotation(lr.h, lr.i);
      }
   }

   @Unique
   private boolean isPerspectiveAnimationEnabled() {
      return kC.z != null && kC.z.l() && kC.z.k.d();
   }

   @Unique
   private boolean pulse$isMainCamera() {
      Minecraft var1 = Minecraft.getInstance();
      return var1.gameRenderer != null && this == var1.gameRenderer.mainCamera();
   }

   @Inject(
      method = {"alignWithEntity(F)V"},
      at = {@At("HEAD")}
   )
   private void onUpdateHead(float var1, CallbackInfo var2) {
      if (this.isPerspectiveAnimationEnabled() && this.pulse$isMainCamera()) {
         boolean var3 = !Minecraft.getInstance().options.getCameraType().isFirstPerson();
         nf var4 = mp.s();
         var4.a(var3, (long)(kC.z.l.c() * 1.5F));
         var4.a();
      }
   }

   @ModifyArg(
      method = {"alignWithEntity(F)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;getMaxZoom(F)F"
      )},
      index = 0
   )
   private float modifyCameraDistance(float var1) {
      if (this.isPerspectiveAnimationEnabled() && this.pulse$isMainCamera()) {
         Minecraft var2 = Minecraft.getInstance();
         if (var2.options.getCameraType() != CameraType.FIRST_PERSON) {
            return mp.s().b();
         }
      }

      return var1;
   }

   @ModifyReturnValue(
      method = {"calculateFov(F)F"},
      at = {@At("RETURN")}
   )
   private float pulse$effectFov(float var1) {
      return var1 * pk.a();
   }

   @ModifyArg(
      method = {"update(Lnet/minecraft/client/DeltaTracker;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;setupPerspective(FFFFF)V"
      )},
      index = 2
   )
   private float pulse$zoomFov(float var1) {
      return lO.c && this.pulse$isMainCamera() ? (float)lO.d : var1;
   }

   @ModifyArg(
      method = {"update(Lnet/minecraft/client/DeltaTracker;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;setupPerspective(FFFFF)V"
      )},
      index = 3
   )
   private float pulse$aspectWidth(float var1, float var2, float var3, float var4, float var5) {
      mu var6 = kC.g;
      return var6 != null && var6.l() && this.pulse$isMainCamera() ? var6.p() * var5 : var4;
   }

   @ModifyArg(
      method = {"createProjectionMatrixForCulling()Lorg/joml/Matrix4f;"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/joml/Matrix4f;perspective(FFFFZ)Lorg/joml/Matrix4f;"
      )},
      index = 0
   )
   private float pulse$cullingZoomFov(float var1) {
      return lO.c && this.pulse$isMainCamera() ? (float)(lO.d * (Math.PI / 180.0)) : var1;
   }

   @ModifyArg(
      method = {"createProjectionMatrixForCulling()Lorg/joml/Matrix4f;"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/joml/Matrix4f;perspective(FFFFZ)Lorg/joml/Matrix4f;"
      )},
      index = 1
   )
   private float pulse$cullingAspect(float var1) {
      mu var2 = kC.g;
      return var2 != null && var2.l() && this.pulse$isMainCamera() ? var2.p() : var1;
   }
}
