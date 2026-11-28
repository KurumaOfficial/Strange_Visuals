package ru.pulse.mixin.handanim;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.fG;

@Mixin({ModelPart.class})
public class ModelPartMixin implements fG {
   @Unique
   private Matrix4f handanim$explicitMatrix;
   @Unique
   private Matrix4f handanim$blendedGripMatrix;
   @Unique
   private boolean handanim$hasDirectPoseBase;
   @Unique
   private float handanim$directPoseBaseX;
   @Unique
   private float handanim$directPoseBaseY;
   @Unique
   private float handanim$directPoseBaseZ;
   @Unique
   private float handanim$directPoseBaseXRot;
   @Unique
   private float handanim$directPoseBaseYRot;
   @Unique
   private float handanim$directPoseBaseZRot;
   @Unique
   private float handanim$directPoseBaseXScale;
   @Unique
   private float handanim$directPoseBaseYScale;
   @Unique
   private float handanim$directPoseBaseZScale;

   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void pulse$initDefaults(CallbackInfo var1) {
      this.handanim$directPoseBaseXScale = 1.0F;
      this.handanim$directPoseBaseYScale = 1.0F;
      this.handanim$directPoseBaseZScale = 1.0F;
   }

   @Override
   public void handanim$setExplicitTransform(Matrix4f var1) {
      this.handanim$explicitMatrix = var1;
      this.handanim$blendedGripMatrix = null;
   }

   @Override
   public Matrix4f handanim$getExplicitTransform() {
      return this.handanim$explicitMatrix;
   }

   @Override
   public void handanim$setBlendedGripTransform(Matrix4f var1) {
      this.handanim$blendedGripMatrix = var1;
   }

   @Override
   public Matrix4f handanim$getBlendedGripTransform() {
      return this.handanim$blendedGripMatrix;
   }

   @Override
   public void handanim$setDirectPoseBase(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      this.handanim$hasDirectPoseBase = true;
      this.handanim$directPoseBaseX = var1;
      this.handanim$directPoseBaseY = var2;
      this.handanim$directPoseBaseZ = var3;
      this.handanim$directPoseBaseXRot = var4;
      this.handanim$directPoseBaseYRot = var5;
      this.handanim$directPoseBaseZRot = var6;
      this.handanim$directPoseBaseXScale = var7;
      this.handanim$directPoseBaseYScale = var8;
      this.handanim$directPoseBaseZScale = var9;
   }

   @Override
   public boolean handanim$hasDirectPoseBase() {
      return this.handanim$hasDirectPoseBase;
   }

   @Override
   public float handanim$getDirectPoseBaseX() {
      return this.handanim$directPoseBaseX;
   }

   @Override
   public float handanim$getDirectPoseBaseY() {
      return this.handanim$directPoseBaseY;
   }

   @Override
   public float handanim$getDirectPoseBaseZ() {
      return this.handanim$directPoseBaseZ;
   }

   @Override
   public float handanim$getDirectPoseBaseXRot() {
      return this.handanim$directPoseBaseXRot;
   }

   @Override
   public float handanim$getDirectPoseBaseYRot() {
      return this.handanim$directPoseBaseYRot;
   }

   @Override
   public float handanim$getDirectPoseBaseZRot() {
      return this.handanim$directPoseBaseZRot;
   }

   @Override
   public float handanim$getDirectPoseBaseXScale() {
      return this.handanim$directPoseBaseXScale;
   }

   @Override
   public float handanim$getDirectPoseBaseYScale() {
      return this.handanim$directPoseBaseYScale;
   }

   @Override
   public float handanim$getDirectPoseBaseZScale() {
      return this.handanim$directPoseBaseZScale;
   }

   @Override
   public void handanim$clearDirectPoseBase() {
      this.handanim$hasDirectPoseBase = false;
      this.handanim$directPoseBaseX = 0.0F;
      this.handanim$directPoseBaseY = 0.0F;
      this.handanim$directPoseBaseZ = 0.0F;
      this.handanim$directPoseBaseXRot = 0.0F;
      this.handanim$directPoseBaseYRot = 0.0F;
      this.handanim$directPoseBaseZRot = 0.0F;
      this.handanim$directPoseBaseXScale = 1.0F;
      this.handanim$directPoseBaseYScale = 1.0F;
      this.handanim$directPoseBaseZScale = 1.0F;
   }

   @Inject(
      method = {"translateAndRotate(Lcom/mojang/blaze3d/vertex/PoseStack;)V"},
      at = {@At("TAIL")}
   )
   private void handanim$applyExplicitTransformAtTail(PoseStack var1, CallbackInfo var2) {
      if (this.handanim$explicitMatrix != null) {
         ModelPart var3 = (ModelPart)this;
         Matrix4f var4 = new Matrix4f(this.handanim$explicitMatrix);
         Vector3f var5 = var4.getTranslation(new Vector3f());
         var5.div(16.0F);
         var4.setTranslation(var5);
         Matrix4f var6 = new Matrix4f()
            .translate(var3.x / 16.0F, var3.y / 16.0F, var3.z / 16.0F)
            .rotateZ(var3.zRot)
            .rotateY(var3.yRot)
            .rotateX(var3.xRot)
            .scale(var3.xScale, var3.yScale, var3.zScale);
         Matrix4f var7 = var6.invert(new Matrix4f()).mul(var4);
         var1.mulPose(var7);
      }
   }
}
