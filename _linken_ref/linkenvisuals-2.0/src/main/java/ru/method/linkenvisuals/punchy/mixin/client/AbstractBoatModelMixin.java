package ru.method.linkenvisuals.punchy.mixin.client;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.AbstractBoatEntityModel;
import net.minecraft.client.render.entity.state.BoatEntityRenderState;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.punchy.client.render.BoatLidState;
import ru.method.linkenvisuals.punchy.client.render.InHandLidPhysics;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;

@Mixin(AbstractBoatEntityModel.class)
public class AbstractBoatModelMixin {
  @Shadow
  private ModelPart leftPaddle;
  @Shadow
  private ModelPart rightPaddle;
  @Unique
  private static final Map<Object, ModelPart> LID_CACHE = new IdentityHashMap<>();
  @Unique
  private static final String[] LID_NAMES = new String[]{"chest_lid", "lid", "chestlid", "chest_top", "chest", "top"};

  public AbstractBoatModelMixin() {
  }

  @Inject(method = "setAngles(Lnet/minecraft/client/render/entity/state/BoatEntityRenderState;)V", at = @At("TAIL"))
  private void punchy$applyPaddlePhysics(BoatEntityRenderState boat, CallbackInfo ci) {
    if (!PunchyConfig.disableBoatFirstPersonAnimations()) {
      if (boat instanceof BoatLidState lidState && lidState.punchy$isInHand()) {
        double vy = lidState.punchy$getVy();
        float fall = vy < -0.01 ? (float)(-vy) * 1.275F : 0.0F;
        float drift = 0.0F;
        float offset = MathHelper.clamp(fall + drift, -1.275F, 1.275F);
        this.leftPaddle.pitch += offset;
        this.rightPaddle.pitch += offset;
        ModelPart chestRoot = findChestRoot(this);
        if (chestRoot != null) {
          setPartVisible(chestRoot, false);
          lidState.punchy$setChestPose(
            chestRoot.pivotX, chestRoot.pivotY, chestRoot.pivotZ, chestRoot.pitch, chestRoot.yaw, chestRoot.roll
          );
          lidState.punchy$setChestPoseValid(true);
        } else {
          lidState.punchy$setChestPoseValid(false);
        }

        ModelPart lid = resolveLidPart(this);
        if (lid != null) {
          float target = InHandLidPhysics.computeFallTarget(MinecraftClient.getInstance().player);
          float current = lidState.punchy$getLidOpen();
          long now = System.nanoTime();
          float next = InHandLidPhysics.updateLid(current, target, lidState.punchy$getLidLastUpdateNanos(), now);
          lidState.punchy$setLidOpen(next);
          lidState.punchy$setLidLastUpdateNanos(now);
          lidState.punchy$setLidApplied(true);
          lid.pitch = -next * 1.5707964F;
        }
      }
    }
  }

  @Unique
  private static ModelPart resolveLidPart(Object model) {
    if (model == null) {
      return null;
    } else {
      ModelPart cached = LID_CACHE.get(model);
      if (cached != null) {
        return cached;
      } else {
        ModelPart lid = findLidField(model);
        if (lid != null) {
          LID_CACHE.put(model, lid);
          return lid;
        } else {
          ModelPart root = findRootPart(model);
          if (root == null) {
            return null;
          } else {
            for (String name : LID_NAMES) {
              lid = findChildRecursive(root, name);
              if (lid != null) {
                break;
              }
            }

            if (lid != null) {
              LID_CACHE.put(model, lid);
            }

            return lid;
          }
        }
      }
    }
  }

  @Unique
  private static ModelPart findLidField(Object model) {
    for (Class<?> type = model.getClass(); type != null && type != Object.class; type = type.getSuperclass()) {
      for (Field field : type.getDeclaredFields()) {
        if (ModelPart.class.isAssignableFrom(field.getType())) {
          String fieldName = field.getName().toLowerCase(Locale.ROOT);
          if (fieldName.contains("lid") || fieldName.contains("chest")) {
            try {
              field.setAccessible(true);
              ModelPart part = (ModelPart)field.get(model);
              if (part != null) {
                if (fieldName.contains("lid")) {
                  return part;
                }

                for (String lidName : LID_NAMES) {
                  ModelPart found = findChildRecursive(part, lidName);
                  if (found != null) {
                    return found;
                  }
                }
              }
            } catch (IllegalAccessException var13) {
            }
          }
        }
      }
    }

    return null;
  }

  @Unique
  private static ModelPart findChestRoot(Object model) {
    ModelPart root = findRootPart(model);
    if (root == null) {
      return null;
    } else {
      Map<?, ?> children = getChildren(root);
      if (children != null) {
        for (Entry<?, ?> entry : children.entrySet()) {
          if (entry.getKey() instanceof String key) {
            String lower = key.toLowerCase(Locale.ROOT);
            if (lower.contains("chest") && !lower.contains("lid") && entry.getValue() instanceof ModelPart part) {
              return part;
            }
          }
        }

        for (Entry<?, ?> entryx : children.entrySet()) {
          if (entryx.getValue() instanceof ModelPart part && findChildRecursive(part, "lid") != null) {
            return part;
          }
        }
      }

      return null;
    }
  }

  @Unique
  private static void setPartVisible(ModelPart part, boolean visible) {
    if (part != null) {
      try {
        Field field = ModelPart.class.getDeclaredField("visible");
        field.setAccessible(true);
        field.setBoolean(part, visible);
      } catch (Throwable var4) {
        try {
          Field fieldx = ModelPart.class.getDeclaredField("skipDraw");
          fieldx.setAccessible(true);
          fieldx.setBoolean(part, !visible);
        } catch (Throwable var3) {
        }
      }
    }
  }

  @Unique
  private static ModelPart findRootPart(Object model) {
    for (Class<?> type = model.getClass(); type != null && type != Object.class; type = type.getSuperclass()) {
      try {
        Method method = type.getDeclaredMethod("root");
        if (ModelPart.class.isAssignableFrom(method.getReturnType())) {
          method.setAccessible(true);
          return (ModelPart)method.invoke(model);
        }
      } catch (Throwable var7) {
      }

      for (Field field : type.getDeclaredFields()) {
        if (ModelPart.class.isAssignableFrom(field.getType())) {
          try {
            field.setAccessible(true);
            return (ModelPart)field.get(model);
          } catch (IllegalAccessException var8) {
          }
        }
      }
    }

    return null;
  }

  @Unique
  private static ModelPart findChildRecursive(ModelPart root, String name) {
    if (root != null && name != null) {
      try {
        ModelPart direct = root.getChild(name);
        if (direct != null) {
          return direct;
        }
      } catch (Throwable var9) {
      }

      Map<?, ?> children = getChildren(root);
      if (children != null && !children.isEmpty()) {
        for (Entry<?, ?> entry : children.entrySet()) {
          if (entry.getKey() instanceof String key && key.toLowerCase(Locale.ROOT).contains(name) && entry.getValue() instanceof ModelPart part) {
            return part;
          }
        }

        for (Object value : children.values()) {
          if (value instanceof ModelPart child) {
            ModelPart found = findChildRecursive(child, name);
            if (found != null) {
              return found;
            }
          }
        }

        return null;
      } else {
        return null;
      }
    } else {
      return null;
    }
  }

  @Unique
  private static Map<?, ?> getChildren(ModelPart part) {
    for (Class<?> type = part.getClass(); type != null && type != Object.class; type = type.getSuperclass()) {
      for (Field field : type.getDeclaredFields()) {
        if (Map.class.isAssignableFrom(field.getType())) {
          try {
            field.setAccessible(true);
            if (field.get(part) instanceof Map<?, ?> map) {
              return map;
            }
          } catch (IllegalAccessException var8) {
          }
        }
      }
    }

    return null;
  }
}
