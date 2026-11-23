package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.punchy.client.render.CameraAnimationState;

@Mixin(Camera.class)
public abstract class CameraMixin {
  @Shadow
  @Final
  private static Vector3f HORIZONTAL;
  @Shadow
  @Final
  private static Vector3f VERTICAL;
  @Shadow
  @Final
  private static Vector3f DIAGONAL;
  @Shadow
  private Vec3d pos;
  @Shadow
  @Final
  private Quaternionf rotation;
  @Shadow
  @Final
  private Vector3f horizontalPlane;
  @Shadow
  @Final
  private Vector3f verticalPlane;
  @Shadow
  @Final
  private Vector3f diagonalPlane;
  @Shadow
  private Entity focusedEntity;

  public CameraMixin() {
  }

  @Shadow
  protected abstract void setPos(Vec3d var1);

  @Inject(method = "update(Lnet/minecraft/world/BlockView;Lnet/minecraft/entity/Entity;ZZF)V", at = @At("TAIL"))
  private void punchy$applyCameraAnimation(BlockView level, Entity entity, boolean detached, boolean thirdPersonReverse, float partialTicks, CallbackInfo ci) {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc != null && mc.options != null && mc.options.getPerspective().isFirstPerson()) {
      if (this.focusedEntity instanceof ClientPlayerEntity && mc.player == this.focusedEntity) {
        if (CameraAnimationState.isActive()) {
          Vector3f viewOffset = CameraAnimationState.offset();
          if (viewOffset.lengthSquared() > 0.0F) {
            viewOffset.rotate(this.rotation);
            this.setPos(this.pos.add(viewOffset.x, viewOffset.y, viewOffset.z));
          }

          Quaternionf animRot = CameraAnimationState.rotation();
          if (Math.abs(animRot.w - 1.0F) > 1.0E-4F || animRot.x != 0.0F || animRot.y != 0.0F || animRot.z != 0.0F) {
            Quaternionf newRot = new Quaternionf(this.rotation).mul(animRot);
            this.rotation.set(newRot);
            this.horizontalPlane.set(HORIZONTAL).rotate(this.rotation);
            this.verticalPlane.set(VERTICAL).rotate(this.rotation);
            this.diagonalPlane.set(DIAGONAL).rotate(this.rotation);
          }
        }
      }
    }
  }
}
