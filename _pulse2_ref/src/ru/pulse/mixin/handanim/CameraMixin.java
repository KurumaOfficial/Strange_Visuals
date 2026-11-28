package ru.pulse.mixin.handanim;

import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.fE;
import pulse.gU;
import pulse.hO;

@Mixin({Camera.class})
public abstract class CameraMixin {
   private static int handanim$lastMountTraceBucket = Integer.MIN_VALUE;
   @Shadow
   @Final
   private static Vector3fc FORWARDS;
   @Shadow
   @Final
   private static Vector3fc UP;
   @Shadow
   @Final
   private static Vector3fc LEFT;
   @Shadow
   private Vec3 position;
   @Shadow
   @Final
   private Quaternionf rotation;
   @Shadow
   @Final
   private Vector3f forwards;
   @Shadow
   @Final
   private Vector3f up;
   @Shadow
   @Final
   private Vector3f left;
   @Shadow
   private Entity entity;
   @Shadow
   private int matrixPropertiesDirty;

   @Shadow
   protected abstract void setPosition(Vec3 var1);

   @Inject(
      method = {"alignWithEntity(F)V"},
      at = {@At("TAIL")}
   )
   private void handanim$applyCameraAnimation(float var1, CallbackInfo var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3 != null
         && var3.options != null
         && var3.options.getCameraType().isFirstPerson()
         && this.entity instanceof LocalPlayer
         && var3.player == this.entity) {
         if (!gU.b()) {
            traceMountCameraState(var1, "inactive");
         } else {
            traceMountCameraState(var1, "apply");
            Vector3f var4 = gU.d();
            if (var4.lengthSquared() > 0.0F) {
               var4.rotate(this.rotation);
               this.setPosition(this.position.add(var4.x, var4.y, var4.z));
            }

            Quaternionf var5 = gU.c();
            if (Math.abs(var5.w - 1.0F) > 1.0E-4F || var5.x != 0.0F || var5.y != 0.0F || var5.z != 0.0F) {
               Quaternionf var6 = new Quaternionf(this.rotation).mul(var5);
               this.rotation.set(var6);
               FORWARDS.rotate(this.rotation, this.forwards);
               UP.rotate(this.rotation, this.up);
               LEFT.rotate(this.rotation, this.left);
               this.matrixPropertiesDirty |= 3;
            }
         }
      }
   }

   private static void traceMountCameraState(float var0, String var1) {
      hO var2 = fE.b();
      if (var2.b()) {
         float var3 = var2.a(var0);
         int var4 = (int)Math.floor(var3 * 20.0F);
         if (var4 != handanim$lastMountTraceBucket && var4 >= 18) {
            handanim$lastMountTraceBucket = var4;
            Quaternionf var5 = gU.c();
            Vector3f var6 = gU.d();
         }
      }
   }
}
