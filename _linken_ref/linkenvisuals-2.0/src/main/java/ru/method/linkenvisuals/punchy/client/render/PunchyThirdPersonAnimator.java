package ru.method.linkenvisuals.punchy.client.render;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import ru.method.linkenvisuals.punchy.client.access.TransformablePart;
import ru.method.linkenvisuals.punchy.client.animation.PunchyThirdPersonAnimationManager;
import ru.method.linkenvisuals.punchy.client.model.SimpleBedrockGeoThirdPerson;
import ru.method.linkenvisuals.punchy.compat.FirstPersonModelCompat;

public final class PunchyThirdPersonAnimator {
  private static final String GEO_PATH = "geo/player_3_per.geo.json";

  private PunchyThirdPersonAnimator() {
  }

  public static void apply(AbstractClientPlayerEntity player, PlayerEntityModel model, float partialTicks) {
    if (player != null && model != null) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc != null && mc.options != null) {
        if (mc.options.getPerspective().isFirstPerson()) {
          if (FirstPersonModelCompat.shouldApplyThirdPersonAnimations(mc)) {
            clearModel(model);
          } else {
            clearModel(model);
          }
        } else if (mc.player != player) {
          clearModel(model);
        } else {
          ensureGeoLoaded();
          Map<String, ModelPart> geoMap = SimpleBedrockGeoThirdPerson.loadedParts;
          if (geoMap.isEmpty()) {
            clearModel(model);
          } else {
            PunchyThirdPersonAnimationManager.POSE_HANDLER.applyTransformations(geoMap, partialTicks);
            ModelPart geoHead = geoMap.get("head");
            ModelPart geoBody = geoMap.get("body");
            ModelPart geoLeftArm = geoMap.get("left_arm");
            ModelPart geoRightArm = geoMap.get("right_arm");
            ModelPart geoLeftLeg = geoMap.get("left_leg");
            ModelPart geoRightLeg = geoMap.get("right_leg");
            applyWorldPart("head", model.head, geoHead, geoMap);
            applyWorldPart("body", model.body, geoBody, geoMap);
            applyWorldPart("left_arm", model.leftArm, geoLeftArm, geoMap);
            applyWorldPart("right_arm", model.rightArm, geoRightArm, geoMap);
            applyWorldPart("left_leg", model.leftLeg, geoLeftLeg, geoMap);
            applyWorldPart("right_leg", model.rightLeg, geoRightLeg, geoMap);
            applyLocalPart("hat", "head", model.hat, geoMap);
            applyLocalPart("jacket", "body", model.jacket, geoMap);
            applyLocalPart("left_sleeve", "left_arm", model.leftSleeve, geoMap);
            applyLocalPart("right_sleeve", "right_arm", model.rightSleeve, geoMap);
            applyLocalPart("left_pants", "left_leg", model.leftPants, geoMap);
            applyLocalPart("right_pants", "right_leg", model.rightPants, geoMap);
          }
        }
      }
    }
  }

  private static void ensureGeoLoaded() {
    if (SimpleBedrockGeoThirdPerson.loadedParts.isEmpty()) {
      Identifier geoId = Identifier.of("punchy", "geo/player_3_per.geo.json");
      SimpleBedrockGeoThirdPerson.load(geoId);
    }
  }

  private static void applyWorldPart(String boneName, ModelPart target, ModelPart source, Map<String, ModelPart> geoMap) {
    if (target != null) {
      boolean[] hasExplicit = new boolean[1];
      Matrix4f world = buildWorldMatrix(boneName, geoMap, new HashSet<>(), hasExplicit);
      Matrix4f restWorld = SimpleBedrockGeoThirdPerson.restWorldByName.get(boneName);
      if (world != null && restWorld != null && hasExplicit[0]) {
        Matrix4f delta = new Matrix4f(restWorld).invert().mul(world);
        Matrix4f base = getVanillaBaseMatrix(target);
        Matrix4f finalWorld = base.mul(delta);
        if (((Object)target) instanceof TransformablePart transformable) {
          transformable.punchy$setExplicitTransform(finalWorld);
        }
      } else {
        clearPart(target);
      }
    }
  }

  private static void applyLocalPart(String boneName, String parentBone, ModelPart target, Map<String, ModelPart> geoMap) {
    if (target != null) {
      boolean[] hasExplicit = new boolean[1];
      Matrix4f localDelta = buildLocalDeltaMatrix(boneName, parentBone, geoMap, hasExplicit);
      if (localDelta != null && hasExplicit[0]) {
        Matrix4f base = getVanillaBaseMatrix(target);
        Matrix4f finalLocal = base.mul(localDelta);
        if (((Object)target) instanceof TransformablePart transformable) {
          transformable.punchy$setExplicitTransform(finalLocal);
        }
      } else {
        clearPart(target);
      }
    }
  }

  private static Matrix4f getExplicitTransform(ModelPart part) {
    if (part == null) {
      return null;
    } else {
      if (((Object)part) instanceof TransformablePart transformable) {
        Matrix4f explicit = transformable.punchy$getExplicitTransform();
        if (explicit != null) {
          return new Matrix4f(explicit);
        }
      }

      return null;
    }
  }

  private static Matrix4f buildWorldMatrix(String boneName, Map<String, ModelPart> geoMap, Set<String> visited, boolean[] hasExplicit) {
    if (boneName != null && geoMap != null && !visited.contains(boneName)) {
      visited.add(boneName);
      ModelPart part = geoMap.get(boneName);
      if (part == null) {
        return null;
      } else {
        Matrix4f local = getLocalMatrix(part, hasExplicit);
        String parent = SimpleBedrockGeoThirdPerson.parentByName.get(boneName);
        if (parent == null) {
          return local;
        } else {
          Matrix4f parentWorld = buildWorldMatrix(parent, geoMap, visited, hasExplicit);
          return parentWorld == null ? local : parentWorld.mul(local, new Matrix4f());
        }
      }
    } else {
      return null;
    }
  }

  private static Matrix4f buildLocalDeltaMatrix(String boneName, String parentBone, Map<String, ModelPart> geoMap, boolean[] hasExplicit) {
    if (boneName != null && parentBone != null && geoMap != null) {
      boolean[] childExplicit = new boolean[1];
      boolean[] parentExplicit = new boolean[1];
      Matrix4f childWorld = buildWorldMatrix(boneName, geoMap, new HashSet<>(), childExplicit);
      Matrix4f parentWorld = buildWorldMatrix(parentBone, geoMap, new HashSet<>(), parentExplicit);
      Matrix4f childRest = SimpleBedrockGeoThirdPerson.restWorldByName.get(boneName);
      Matrix4f parentRest = SimpleBedrockGeoThirdPerson.restWorldByName.get(parentBone);
      boolean explicit = childExplicit[0] || parentExplicit[0];
      if (hasExplicit != null) {
        hasExplicit[0] = explicit;
      }

      if (childWorld != null && parentWorld != null && childRest != null && parentRest != null) {
        Matrix4f localAnim = new Matrix4f(parentWorld).invert().mul(childWorld);
        Matrix4f localRest = new Matrix4f(parentRest).invert().mul(childRest);
        return new Matrix4f(localRest).invert().mul(localAnim);
      } else {
        return null;
      }
    } else {
      return null;
    }
  }

  private static Matrix4f getLocalMatrix(ModelPart part, boolean[] hasExplicit) {
    Matrix4f explicit = getExplicitTransform(part);
    if (explicit != null) {
      if (hasExplicit != null) {
        hasExplicit[0] = true;
      }

      return new Matrix4f(explicit);
    } else {
      return new Matrix4f()
        .translate(part.pivotX, part.pivotY, part.pivotZ)
        .rotateZ(part.roll)
        .rotateY(part.yaw)
        .rotateX(part.pitch)
        .scale(part.xScale, part.yScale, part.zScale);
    }
  }

  private static Matrix4f getVanillaBaseMatrix(ModelPart part) {
    return new Matrix4f()
      .translate(part.pivotX, part.pivotY, part.pivotZ)
      .rotateZ(part.roll)
      .rotateY(part.yaw)
      .rotateX(part.pitch)
      .scale(part.xScale, part.yScale, part.zScale);
  }

  private static void clearPart(ModelPart part) {
    if (part != null && ((Object)part) instanceof TransformablePart transformable) {
      transformable.punchy$setExplicitTransform(null);
    }
  }

  private static void clearModel(PlayerEntityModel model) {
    if (model != null) {
      clearPart(model.head);
      clearPart(model.body);
      clearPart(model.leftArm);
      clearPart(model.rightArm);
      clearPart(model.leftLeg);
      clearPart(model.rightLeg);
      clearPart(model.hat);
      clearPart(model.jacket);
      clearPart(model.leftSleeve);
      clearPart(model.rightSleeve);
      clearPart(model.leftPants);
      clearPart(model.rightPants);
    }
  }
}
