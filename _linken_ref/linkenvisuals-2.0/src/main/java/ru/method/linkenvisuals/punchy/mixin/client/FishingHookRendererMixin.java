package ru.method.linkenvisuals.punchy.mixin.client;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.entity.FishingBobberEntityRenderer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.FishingRodItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.method.linkenvisuals.punchy.client.access.TransformablePart;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.model.SimpleBedrockGeo;
import ru.method.linkenvisuals.punchy.client.render.CameraAnimationState;
import ru.method.linkenvisuals.punchy.client.render.FishingLineProxyTuning;
import ru.method.linkenvisuals.punchy.client.render.PunchyArmRenderer;
import ru.method.linkenvisuals.punchy.client.state.MovementStateMachine;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;

@Mixin(FishingBobberEntityRenderer.class)
public abstract class FishingHookRendererMixin {
  public FishingHookRendererMixin() {
  }

  @Inject(method = "getHandPos(Lnet/minecraft/entity/player/PlayerEntity;FF)Lnet/minecraft/util/math/Vec3d;", at = @At("HEAD"), cancellable = true)
  private void punchy$useAnimatedGrip(PlayerEntity player, float handAngle, float partialTick, CallbackInfoReturnable<Vec3d> cir) {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc != null && mc.player == player) {
      EntityRenderDispatcher dispatcher = mc.getEntityRenderDispatcher();
      if (dispatcher != null && dispatcher.gameOptions != null && dispatcher.gameOptions.getPerspective().isFirstPerson()) {
        if (SimpleBedrockGeo.loadedParts.isEmpty()
          || !SimpleBedrockGeo.loadedParts.containsKey("camera_animation") && !SimpleBedrockGeo.loadedParts.containsKey("camera")) {
          Identifier playerGeoId = Identifier.of("punchy", "geo/player.geo.json");
          SimpleBedrockGeo.load(playerGeoId);
        }

        ModelPart cameraAnim = SimpleBedrockGeo.loadedParts.get("camera_animation");
        ModelPart camera = SimpleBedrockGeo.loadedParts.get("camera");
        if (cameraAnim == null) {
          cameraAnim = camera;
        }

        ModelPart body = SimpleBedrockGeo.loadedParts.get("body");
        ModelPart rightArm = SimpleBedrockGeo.loadedParts.get("right_arm");
        ModelPart leftArm = SimpleBedrockGeo.loadedParts.get("left_arm");
        ModelPart rightItem = SimpleBedrockGeo.loadedParts.get("item_right");
        ModelPart leftItem = SimpleBedrockGeo.loadedParts.get("item_left");
        ModelPart rightGrip = SimpleBedrockGeo.loadedParts.get("itemgrip_right");
        ModelPart leftGrip = SimpleBedrockGeo.loadedParts.get("itemgrip_left");
        if (cameraAnim != null && camera != null && body != null) {
          resetPose(cameraAnim);
          resetPose(camera);
          resetPose(body);
          resetPose(rightArm);
          resetPose(leftArm);
          resetPose(rightItem);
          resetPose(leftItem);
          resetPose(rightGrip);
          resetPose(leftGrip);
          Map<String, ModelPart> geoMap = new HashMap<>();
          geoMap.put("camera_animation", cameraAnim);
          geoMap.put("camera", camera);
          geoMap.put("body", body);
          if (rightArm != null) {
            geoMap.put("right_arm", rightArm);
          }

          if (leftArm != null) {
            geoMap.put("left_arm", leftArm);
          }

          if (rightItem != null) {
            geoMap.put("item_right", rightItem);
          }

          if (leftItem != null) {
            geoMap.put("item_left", leftItem);
          }

          if (rightGrip != null) {
            geoMap.put("itemgrip_right", rightGrip);
          }

          if (leftGrip != null) {
            geoMap.put("itemgrip_left", leftGrip);
          }

          PunchyAnimationManager.POSE_HANDLER.applyTransformations(geoMap, partialTick);
          PunchyAnimationManager.SWIM_HANDLER.applyTransformations(geoMap, partialTick, false);
          CameraAnimationState.update(camera);
          Arm arm = resolveHoldingArm(player);
          ModelPart armPart = arm == Arm.LEFT ? leftArm : rightArm;
          ModelPart itemPart = arm == Arm.LEFT ? leftItem : rightItem;
          ModelPart gripPart = arm == Arm.LEFT ? leftGrip : rightGrip;
          if (armPart != null && itemPart != null && gripPart != null) {
            Matrix4f cameraTransform = resolveJointTransform(cameraAnim, camera);
            Matrix4f rootTransform = resolveJointTransform(cameraAnim, camera, body);
            Matrix4f armLocal = getLocalMatrix(armPart);
            Matrix4f itemLocal = getLocalMatrix(itemPart);
            Matrix4f gripLocal = getLocalMatrix(gripPart);
            Matrix4f itemTransform = null;
            Matrix4f cachedArmWorld = player == null ? null : PunchyArmRenderer.getCachedArmWorld(mc.player, arm);
            if (cachedArmWorld != null && itemLocal != null && gripLocal != null) {
              itemTransform = new Matrix4f(cachedArmWorld).mul(itemLocal).mul(gripLocal);
            } else if (rootTransform != null && armLocal != null && itemLocal != null && gripLocal != null) {
              itemTransform = new Matrix4f(rootTransform);
              MovementStateMachine movement = MovementStateMachine.get();
              if (!PunchyConfig.disableArmPhysics()) {
                movement.applyCameraLookToRoot(itemTransform);
              }

              if (!PunchyConfig.disableArmPhysics()) {
                movement.applyRootSpaceMotion(itemTransform, partialTick, arm);
                movement.applyShieldImpactToRoot(itemTransform, partialTick, arm);
              }

              itemTransform.mul(armLocal);
              if (MovementStateMachine.APPLY_TO_ARMS) {
                movement.applyToMatrix(itemTransform, partialTick, arm);
              }

              movement.applyCameraYawLagToArm(itemTransform);
              itemTransform.mul(itemLocal);
              itemTransform.mul(gripLocal);
            }

            if (cameraTransform != null && itemTransform != null) {
              Matrix4f cameraCenter = new Matrix4f().scale(0.0625F).scale(1.0F, -1.0F, -1.0F).mul(cameraTransform).translate(0.0F, 0.0F, -5.0F);
              Matrix4f itemGrip = new Matrix4f().scale(0.0625F).scale(1.0F, -1.0F, -1.0F).mul(itemTransform);
              float fovScale = ((Integer)dispatcher.gameOptions.getFov().getValue()).intValue();
              fovScale = 2.0408163E-4F * (fovScale * fovScale);
              Matrix4f blended = cameraCenter.lerp(itemGrip, fovScale);
              FishingLineProxyTuning.Profile lineProfile = FishingLineProxyTuning.get(FishingLineProxyTuning.Kind.ROD, arm == Arm.LEFT);
              if (lineProfile != null) {
                Matrix4f tuning = new Matrix4f()
                  .scale(lineProfile.scale)
                  .rotateX((float)Math.toRadians(lineProfile.rotX))
                  .rotateY((float)Math.toRadians(lineProfile.rotY))
                  .rotateZ((float)Math.toRadians(lineProfile.rotZ))
                  .translate(lineProfile.offX, lineProfile.offY, lineProfile.offZ);
                blended.mul(tuning);
              }

              float pitch = player.getPitch() * 0.017453292F;
              float yaw = player.getYaw() * -0.017453292F;
              Quaternionf playerRotation = new Quaternionf().rotateY(yaw).rotateX(pitch);
              Vec3d cameraPos = dispatcher.camera.getPos();
              Matrix4f playerTransform = new Matrix4f()
                .translate(new Vector3f((float)cameraPos.x, (float)cameraPos.y, (float)cameraPos.z))
                .rotate(playerRotation);
              Vector3f gripPos = playerTransform.translate(blended.getTranslation(new Vector3f()))
                .rotate(blended.getNormalizedRotation(new Quaternionf()))
                .getTranslation(new Vector3f());
              cir.setReturnValue(new Vec3d(gripPos));
            }
          }
        }
      }
    }
  }

  private static void resetPose(ModelPart part) {
    if (part != null) {
      part.resetTransform();
    }
  }

  private static Matrix4f resolveJointTransform(ModelPart... parts) {
    if (parts != null && parts.length != 0) {
      Matrix4f out = new Matrix4f();

      for (ModelPart part : parts) {
        if (part == null) {
          return null;
        }

        out.mul(getLocalMatrix(part));
      }

      return out;
    } else {
      return null;
    }
  }

  private static Matrix4f getLocalMatrix(ModelPart part) {
    if (part == null) {
      return null;
    } else {
      if (((Object)part) instanceof TransformablePart transformable) {
        Matrix4f explicit = transformable.punchy$getExplicitTransform();
        if (explicit != null) {
          return new Matrix4f(explicit);
        }
      }

      return new Matrix4f()
        .translate(part.pivotX, part.pivotY, part.pivotZ)
        .rotateZ(part.roll)
        .rotateY(part.yaw)
        .rotateX(part.pitch)
        .scale(part.xScale, part.yScale, part.zScale);
    }
  }

  private static Arm resolveHoldingArm(PlayerEntity player) {
    if (player == null) {
      return Arm.RIGHT;
    } else {
      ItemStack main = player.getMainHandStack();
      ItemStack off = player.getOffHandStack();
      boolean mainRod = isFishingRod(main);
      boolean offRod = isFishingRod(off);
      if (mainRod && !offRod) {
        return player.getMainArm();
      } else if (offRod && !mainRod) {
        return player.getMainArm() == Arm.RIGHT ? Arm.LEFT : Arm.RIGHT;
      } else {
        Hand used = player.getActiveHand();
        if (used == Hand.OFF_HAND) {
          return player.getMainArm() == Arm.RIGHT ? Arm.LEFT : Arm.RIGHT;
        } else {
          return player.getMainArm();
        }
      }
    }
  }

  private static boolean isFishingRod(ItemStack stack) {
    return stack != null && stack.getItem() instanceof FishingRodItem;
  }
}
