package ru.method.linkenvisuals.punchy.mixin.client;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.AbstractBoatEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.BoatEntityRenderState;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.entity.vehicle.AbstractChestBoatEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.punchy.client.render.BoatInHandContext;
import ru.method.linkenvisuals.punchy.client.render.BoatLidState;

@Mixin(AbstractBoatEntityRenderer.class)
public abstract class AbstractBoatRendererMixin {
  @Unique
  private static final Map<Object, ModelPart> RENDERER_LID_CACHE = new IdentityHashMap<>();
  @Unique
  private static final String[] LID_NAMES = new String[]{"chest_lid", "lid", "chestlid", "chest_top", "chest", "top"};

  public AbstractBoatRendererMixin() {
  }

  @Shadow
  protected abstract EntityModel<?> getModel();

  @Inject(method = "updateRenderState(Lnet/minecraft/entity/vehicle/AbstractBoatEntity;Lnet/minecraft/client/render/entity/state/BoatEntityRenderState;F)V", at = @At("TAIL"))
  private void punchy$storeBoatState(AbstractBoatEntity boat, BoatEntityRenderState state, float tickDelta, CallbackInfo ci) {
    if (state instanceof BoatLidState lidState) {
      lidState.punchy$setInHand(BoatInHandContext.isActive());
      lidState.punchy$setVy(boat.getVelocity().y);
      lidState.punchy$setChestBoat(boat instanceof AbstractChestBoatEntity);
      lidState.punchy$setLidApplied(false);
    }
  }

  @Unique
  private static ModelPart resolveRendererLid(Object renderer) {
    if (renderer == null) {
      return null;
    } else {
      ModelPart cached = RENDERER_LID_CACHE.get(renderer);
      if (cached != null) {
        return cached;
      } else {
        for (Class<?> type = renderer.getClass(); type != null && type != Object.class; type = type.getSuperclass()) {
          for (Field field : type.getDeclaredFields()) {
            field.setAccessible(true);

            Object value;
            try {
              value = field.get(renderer);
            } catch (IllegalAccessException var12) {
              continue;
            }

            String fieldName = field.getName().toLowerCase(Locale.ROOT);
            if (value instanceof EntityModel<?> model) {
              ModelPart lid = findLidInModel(model);
              if (lid != null) {
                RENDERER_LID_CACHE.put(renderer, lid);
                return lid;
              }
            } else if (value instanceof ModelPart part) {
              ModelPart lid = findLidInPart(part, fieldName);
              if (lid != null) {
                RENDERER_LID_CACHE.put(renderer, lid);
                return lid;
              }
            }
          }
        }

        return null;
      }
    }
  }

  @Unique
  private static ModelPart findLidInModel(EntityModel<?> model) {
    if (model == null) {
      return null;
    } else {
      ModelPart root = findRootPart(model);
      if (root == null) {
        return null;
      } else {
        for (String name : LID_NAMES) {
          ModelPart lid = findChildRecursive(root, name);
          if (lid != null) {
            return lid;
          }
        }

        return null;
      }
    }
  }

  @Unique
  private static ModelPart findLidInPart(ModelPart part, String fieldName) {
    if (part == null) {
      return null;
    } else {
      if (fieldName != null) {
        String name = fieldName.toLowerCase(Locale.ROOT);
        if (name.contains("lid")) {
          return part;
        }
      }

      for (String lidName : LID_NAMES) {
        ModelPart found = findChildRecursive(part, lidName);
        if (found != null) {
          return found;
        }
      }

      return null;
    }
  }

  @Unique
  private static ModelPart findRootPart(EntityModel<?> model) {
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
