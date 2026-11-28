package ru.pulse.mixin.handanim;

import java.util.HashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.FishingHookRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.fE;
import pulse.fG;
import pulse.fL;
import pulse.gA;
import pulse.gU;
import pulse.gq;
import pulse.gr;
import pulse.hT;
import pulse.hW;
import pulse.hb;
import pulse.hc;
import pulse.he;

@Mixin({FishingHookRenderer.class})
public abstract class FishingHookRendererMixin {
   @Shadow
   public static HumanoidArm getHoldingArm(Player var0) {
      return null;
   }

   @Inject(
      method = {"getPlayerHandPos(Lnet/minecraft/world/entity/player/Player;FF)Lnet/minecraft/world/phys/Vec3;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void handanim$useAnimatedGrip(Player var1, float var2, float var3, CallbackInfoReturnable<Vec3> var4) {
      Minecraft var5 = Minecraft.getInstance();
      if (var5 != null && var5.player == var1 && gq.l()) {
         EntityRenderDispatcher var6 = var5.getEntityRenderDispatcher();
         if (var6 != null && var6.options != null && var6.options.getCameraType().isFirstPerson()) {
            HumanoidArm var7 = getHoldingArm(var1);
            if (gr.a(var7 == HumanoidArm.LEFT)) {
               Vec3 var8 = hb.a(var5.player, var7);
               if (var8 != null) {
                  var4.setReturnValue(var8);
                  return;
               }
            }

            if (gA.a.isEmpty() || !gA.a.containsKey("camera_animation") && !gA.a.containsKey("camera")) {
               Identifier var39 = Identifier.fromNamespaceAndPath("handanim", "geo/player.geo.json");
               gA.a(var39);
            }

            ModelPart var40 = gA.a.get("camera_animation");
            ModelPart var9 = gA.a.get("camera");
            if (var40 == null) {
               var40 = var9;
            }

            ModelPart var10 = gA.a.get("body");
            ModelPart var11 = gA.a.get("right_arm");
            ModelPart var12 = gA.a.get("left_arm");
            ModelPart var13 = gA.a.get("item_right");
            ModelPart var14 = gA.a.get("item_left");
            ModelPart var15 = gA.a.get("itemgrip_right");
            ModelPart var16 = gA.a.get("itemgrip_left");
            if (var40 != null && var9 != null && var10 != null) {
               resetPose(var40);
               resetPose(var9);
               resetPose(var10);
               resetPose(var11);
               resetPose(var12);
               resetPose(var13);
               resetPose(var14);
               resetPose(var15);
               resetPose(var16);
               HashMap var17 = new HashMap();
               var17.put("camera_animation", var40);
               var17.put("camera", var9);
               var17.put("body", var10);
               if (var11 != null) {
                  var17.put("right_arm", var11);
               }

               if (var12 != null) {
                  var17.put("left_arm", var12);
               }

               if (var13 != null) {
                  var17.put("item_right", var13);
               }

               if (var14 != null) {
                  var17.put("item_left", var14);
               }

               if (var15 != null) {
                  var17.put("itemgrip_right", var15);
               }

               if (var16 != null) {
                  var17.put("itemgrip_left", var16);
               }

               fL.a.a(var17, var3);
               fL.b.a(var17, var3, false);
               gU.a(var9);
               HumanoidArm var18 = getHoldingArm(var1);
               ModelPart var19 = var18 == HumanoidArm.LEFT ? var12 : var11;
               ModelPart var20 = var18 == HumanoidArm.LEFT ? var14 : var13;
               ModelPart var21 = var18 == HumanoidArm.LEFT ? var16 : var15;
               if (var19 != null && var20 != null && var21 != null) {
                  Matrix4f var22 = resolveJointTransform(var40, var9);
                  Matrix4f var23 = resolveJointTransform(var40, var9, var10);
                  Matrix4f var24 = getLocalMatrix(var19);
                  Matrix4f var25 = getLocalMatrix(var20);
                  Matrix4f var26 = getLocalMatrix(var21);
                  Matrix4f var27 = null;
                  Matrix4f var28 = var1 == null ? null : he.a(var5.player, var18);
                  if (var28 != null && var25 != null && var26 != null) {
                     var27 = new Matrix4f(var28).mul(var25).mul(var26);
                  } else if (var23 != null && var24 != null && var25 != null && var26 != null) {
                     var27 = new Matrix4f(var23);
                     hW var29 = hW.a();
                     hT var30 = fE.c();
                     float var31 = var30.a(var3);
                     if (!gq.n()) {
                        var29.a(var27, var3);
                     }

                     if (!gq.n()) {
                        var29.b(var27, var3, var18, var31);
                        var29.d(var27, var3, var18);
                     }

                     fE.c().a(var27, var3, var18, new Vector3f(var19.x, var19.y, var19.z));
                     var27.mul(var24);
                     if (hW.a) {
                        var29.a(var27, var3, var18, var31);
                     }

                     var29.b(var27, var3);
                     var27.mul(var25);
                     var27.mul(var26);
                  }

                  if (var22 != null && var27 != null) {
                     Matrix4f var41 = new Matrix4f().scale(0.0625F).scale(1.0F, -1.0F, -1.0F).mul(var22).translate(0.0F, 0.0F, -5.0F);
                     Matrix4f var42 = new Matrix4f().scale(0.0625F).scale(1.0F, -1.0F, -1.0F).mul(var27);
                     float var43 = ((Integer)var6.options.fov().get()).intValue();
                     var43 = 2.0408163E-4F * (var43 * var43);
                     Matrix4f var32 = var41.lerp(var42, var43);
                     hc.b var33 = hc.a(hc.a.a, var18 == HumanoidArm.LEFT);
                     if (var33 != null) {
                        Matrix4f var34 = new Matrix4f()
                           .scale(var33.g)
                           .rotateX((float)Math.toRadians(var33.d))
                           .rotateY((float)Math.toRadians(var33.e))
                           .rotateZ((float)Math.toRadians(var33.f))
                           .translate(var33.a, var33.b, var33.c);
                        var32.mul(var34);
                     }

                     float var45 = var1.getXRot(var3) * (float) (Math.PI / 180.0);
                     float var35 = var1.getYRot(var3) * (float) (-Math.PI / 180.0);
                     Quaternionf var36 = new Quaternionf().rotateY(var35).rotateX(var45);
                     Matrix4f var37 = new Matrix4f().translate(var6.camera.position().toVector3f()).rotate(var36);
                     Vector3f var38 = var37.translate(var32.getTranslation(new Vector3f()))
                        .rotate(var32.getNormalizedRotation(new Quaternionf()))
                        .getTranslation(new Vector3f());
                     var4.setReturnValue(new Vec3(var38));
                  }
               }
            }
         }
      }
   }

   private static void resetPose(ModelPart var0) {
      if (var0 != null) {
         var0.resetPose();
      }
   }

   private static Matrix4f resolveJointTransform(ModelPart... var0) {
      if (var0 != null && var0.length != 0) {
         Matrix4f var1 = new Matrix4f();

         for (ModelPart var5 : var0) {
            if (var5 == null) {
               return null;
            }

            var1.mul(getLocalMatrix(var5));
         }

         return var1;
      } else {
         return null;
      }
   }

   private static Matrix4f getLocalMatrix(ModelPart var0) {
      if (var0 == null) {
         return null;
      } else {
         if (var0 instanceof fG var1) {
            Matrix4f var2 = var1.handanim$getExplicitTransform();
            if (var2 != null) {
               return new Matrix4f(var2);
            }
         }

         return new Matrix4f()
            .translate(var0.x, var0.y, var0.z)
            .rotateZ(var0.zRot)
            .rotateY(var0.yRot)
            .rotateX(var0.xRot)
            .scale(var0.xScale, var0.yScale, var0.zScale);
      }
   }
}
