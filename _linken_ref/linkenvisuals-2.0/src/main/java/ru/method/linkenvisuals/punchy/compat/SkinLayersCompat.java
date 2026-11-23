package ru.method.linkenvisuals.punchy.compat;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import ru.method.linkenvisuals.punchy.platform.Services;

public final class SkinLayersCompat {
  private static final String MOD_ID = "skinlayers3d";
  private static boolean checkedAvailability;
  private static boolean available;
  private static boolean reflectionReady;
  private static boolean reflectionFailed;
  private static Class<?> playerSettingsClass;
  private static Class<?> modelPartInjectorClass;
  private static Method setup3dLayersMethod;
  private static Method setInjectedMeshMethod;
  private static Method getLeftArmMeshMethod;
  private static Method getRightArmMeshMethod;
  private static Field configField;
  private static Field enableLeftSleeveField;
  private static Field enableRightSleeveField;
  private static Field fpLeftArmField;
  private static Field fpLeftArmSlimField;
  private static Field fpRightArmField;
  private static Field fpRightArmSlimField;

  private SkinLayersCompat() {
  }

  public static boolean isAvailable() {
    if (!checkedAvailability) {
      checkedAvailability = true;
      available = Services.PLATFORM != null && Services.PLATFORM.isModLoaded("skinlayers3d");
    }

    return available;
  }

  public static void applyFirstPersonSleeves(
    AbstractClientPlayerEntity player, PlayerEntityModel playerModel, boolean slim, boolean renderLeft, boolean renderRight
  ) {
    if (playerModel != null) {
      clearInjectedMesh(playerModel.leftSleeve);
      clearInjectedMesh(playerModel.rightSleeve);
      if (isAvailable() && player != null && ensureReflection()) {
        if (playerSettingsClass.isInstance(player)) {
          try {
            if (!(setup3dLayersMethod.invoke(null, player, player, slim) instanceof Boolean ok && ok)) {
              return;
            }

            if (renderLeft && isSleeveEnabled(true)) {
              Object leftMesh = getLeftArmMeshMethod.invoke(player);
              Object leftOffset = (slim ? fpLeftArmSlimField : fpLeftArmField).get(null);
              setInjectedMeshMethod.invoke(playerModel.leftSleeve, leftMesh, leftOffset);
            }

            if (renderRight && isSleeveEnabled(false)) {
              Object rightMesh = getRightArmMeshMethod.invoke(player);
              Object rightOffset = (slim ? fpRightArmSlimField : fpRightArmField).get(null);
              setInjectedMeshMethod.invoke(playerModel.rightSleeve, rightMesh, rightOffset);
            }
          } catch (Throwable var10) {
          }
        }
      }
    }
  }

  private static void clearInjectedMesh(ModelPart sleeve) {
    if (sleeve != null && isAvailable() && ensureReflection() && modelPartInjectorClass.isInstance(sleeve)) {
      try {
        setInjectedMeshMethod.invoke(sleeve, null, null);
      } catch (Throwable var2) {
      }
    }
  }

  private static boolean ensureReflection() {
    if (reflectionReady) {
      return true;
    } else if (reflectionFailed) {
      return false;
    } else {
      try {
        playerSettingsClass = Class.forName("dev.tr7zw.skinlayers.accessor.PlayerSettings");
        modelPartInjectorClass = Class.forName("dev.tr7zw.skinlayers.accessor.ModelPartInjector");
        Class<?> skinUtilClass = Class.forName("dev.tr7zw.skinlayers.SkinUtil");
        Class<?> skinLayersModBaseClass = Class.forName("dev.tr7zw.skinlayers.SkinLayersModBase");
        Class<?> offsetProviderClass = Class.forName("dev.tr7zw.skinlayers.api.OffsetProvider");
        setup3dLayersMethod = findSetup3dLayers(skinUtilClass);
        if (setup3dLayersMethod == null) {
          throw new NoSuchMethodException("setup3dLayers(player, settings, slim)");
        } else {
          setInjectedMeshMethod = modelPartInjectorClass.getMethod("setInjectedMesh", Class.forName("dev.tr7zw.skinlayers.api.Mesh"), offsetProviderClass);
          getLeftArmMeshMethod = playerSettingsClass.getMethod("getLeftArmMesh");
          getRightArmMeshMethod = playerSettingsClass.getMethod("getRightArmMesh");
          configField = skinLayersModBaseClass.getField("config");
          Class<?> configClass = configField.getType();
          enableLeftSleeveField = configClass.getField("enableLeftSleeve");
          enableRightSleeveField = configClass.getField("enableRightSleeve");
          fpLeftArmField = offsetProviderClass.getField("FIRSTPERSON_LEFT_ARM");
          fpLeftArmSlimField = offsetProviderClass.getField("FIRSTPERSON_LEFT_ARM_SLIM");
          fpRightArmField = offsetProviderClass.getField("FIRSTPERSON_RIGHT_ARM");
          fpRightArmSlimField = offsetProviderClass.getField("FIRSTPERSON_RIGHT_ARM_SLIM");
          reflectionReady = true;
          return true;
        }
      } catch (Throwable var4) {
        reflectionFailed = true;
        return false;
      }
    }
  }

  private static Method findSetup3dLayers(Class<?> skinUtilClass) {
    for (Method method : skinUtilClass.getMethods()) {
      if ("setup3dLayers".equals(method.getName())) {
        Class<?>[] params = method.getParameterTypes();
        if (params.length == 3
          && params[1].getName().equals("dev.tr7zw.skinlayers.accessor.PlayerSettings")
          && (params[2] == boolean.class || params[2] == Boolean.class)) {
          return method;
        }
      }
    }

    return null;
  }

  private static boolean isSleeveEnabled(boolean left) throws IllegalAccessException {
    Object config = configField.get(null);
    if (config == null) {
      return true;
    } else {
      return left ? enableLeftSleeveField.getBoolean(config) : enableRightSleeveField.getBoolean(config);
    }
  }
}
