package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.punchy.client.access.TransformablePart;

@Mixin(ModelPart.class)
public class ModelPartMixin implements TransformablePart {
  @Unique
  private Matrix4f punchy$explicitMatrix;
  @Unique
  private boolean punchy$hasDirectPoseBase;
  @Unique
  private float punchy$directPoseBaseX;
  @Unique
  private float punchy$directPoseBaseY;
  @Unique
  private float punchy$directPoseBaseZ;
  @Unique
  private float punchy$directPoseBaseXRot;
  @Unique
  private float punchy$directPoseBaseYRot;
  @Unique
  private float punchy$directPoseBaseZRot;

  public ModelPartMixin() {
  }

  @Override
  public void punchy$setExplicitTransform(Matrix4f matrix) {
    this.punchy$explicitMatrix = matrix;
  }

  @Override
  public Matrix4f punchy$getExplicitTransform() {
    return this.punchy$explicitMatrix;
  }

  @Override
  public void punchy$setDirectPoseBase(float x, float y, float z, float xRot, float yRot, float zRot) {
    this.punchy$hasDirectPoseBase = true;
    this.punchy$directPoseBaseX = x;
    this.punchy$directPoseBaseY = y;
    this.punchy$directPoseBaseZ = z;
    this.punchy$directPoseBaseXRot = xRot;
    this.punchy$directPoseBaseYRot = yRot;
    this.punchy$directPoseBaseZRot = zRot;
  }

  @Override
  public boolean punchy$hasDirectPoseBase() {
    return this.punchy$hasDirectPoseBase;
  }

  @Override
  public float punchy$getDirectPoseBaseX() {
    return this.punchy$directPoseBaseX;
  }

  @Override
  public float punchy$getDirectPoseBaseY() {
    return this.punchy$directPoseBaseY;
  }

  @Override
  public float punchy$getDirectPoseBaseZ() {
    return this.punchy$directPoseBaseZ;
  }

  @Override
  public float punchy$getDirectPoseBaseXRot() {
    return this.punchy$directPoseBaseXRot;
  }

  @Override
  public float punchy$getDirectPoseBaseYRot() {
    return this.punchy$directPoseBaseYRot;
  }

  @Override
  public float punchy$getDirectPoseBaseZRot() {
    return this.punchy$directPoseBaseZRot;
  }

  @Override
  public void punchy$clearDirectPoseBase() {
    this.punchy$hasDirectPoseBase = false;
    this.punchy$directPoseBaseX = 0.0F;
    this.punchy$directPoseBaseY = 0.0F;
    this.punchy$directPoseBaseZ = 0.0F;
    this.punchy$directPoseBaseXRot = 0.0F;
    this.punchy$directPoseBaseYRot = 0.0F;
    this.punchy$directPoseBaseZRot = 0.0F;
  }

  @Inject(method = "rotate(Lnet/minecraft/client/util/math/MatrixStack;)V", at = @At("TAIL"))
  private void punchy$applyExplicitTransformAtTail(MatrixStack poseStack, CallbackInfo ci) {
    if (this.punchy$explicitMatrix != null) {
      ModelPart self = (ModelPart)(Object)this;
      Matrix4f explicit = new Matrix4f(this.punchy$explicitMatrix);
      Vector3f translation = explicit.getTranslation(new Vector3f());
      translation.div(16.0F);
      explicit.setTranslation(translation);
      Matrix4f vanilla = new Matrix4f()
        .translate(self.pivotX / 16.0F, self.pivotY / 16.0F, self.pivotZ / 16.0F)
        .rotateZ(self.roll)
        .rotateY(self.yaw)
        .rotateX(self.pitch)
        .scale(self.xScale, self.yScale, self.zScale);
      Matrix4f correction = vanilla.invert(new Matrix4f()).mul(explicit);
      poseStack.multiplyPositionMatrix(correction);
    }
  }
}
