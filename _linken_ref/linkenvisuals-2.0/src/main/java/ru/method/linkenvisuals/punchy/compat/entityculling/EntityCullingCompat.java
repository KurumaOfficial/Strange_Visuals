package ru.method.linkenvisuals.punchy.compat.entityculling;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Function;
import java.util.function.Supplier;
import ru.method.linkenvisuals.punchy.platform.Services;

public final class EntityCullingCompat {
  private static final String MOD_ID = "entityculling";
  private static final String MOD_BASE = "dev.tr7zw.entityculling.EntityCullingModBase";
  private static volatile boolean initialized;
  private static volatile boolean applied;
  private static volatile boolean loaded;
  private static volatile Field configField;
  private static volatile Field frustumField;

  private EntityCullingCompat() {
  }

  public static void tick() {
    if (!applied) {
      if (!ensureLoaded()) {
        applied = true;
      } else {
        tryWhitelistEnchantingTable();
      }
    }
  }

  public static <T> T withBlockEntityFrustumCullingDisabled(Supplier<T> supplier) {
    if (supplier == null) {
      return null;
    } else if (!ensureLoaded()) {
      return supplier.get();
    } else {
      try {
        Object config = resolveConfig();
        if (config == null) {
          return supplier.get();
        } else {
          Field field = resolveFrustumField(config);
          if (field == null) {
            return supplier.get();
          } else {
            boolean prev = field.getBoolean(config);
            if (!prev) {
              return supplier.get();
            } else {
              field.setBoolean(config, false);

              Object var4;
              try {
                var4 = supplier.get();
              } finally {
                field.setBoolean(config, prev);
              }

              return (T)var4;
            }
          }
        }
      } catch (Throwable var9) {
        return supplier.get();
      }
    }
  }

  private static void tryWhitelistEnchantingTable() {
    try {
      Class<?> base = Class.forName("dev.tr7zw.entityculling.EntityCullingModBase");
      Object instance = base.getField("instance").get(null);
      if (instance == null) {
        return;
      }

      Method addWhitelist = base.getMethod("addDynamicBlockEntityWhitelist", Function.class);
      Function<Object, Boolean> whitelist = blockEntity -> {
        if (blockEntity == null) {
          return false;
        } else {
          String name = blockEntity.getClass().getName();
          return name.endsWith("EnchantmentTableBlockEntity") || name.endsWith("EnchantingTableBlockEntity");
        }
      };
      addWhitelist.invoke(instance, whitelist);
      applied = true;
    } catch (Throwable var4) {
    }
  }

  private static boolean ensureLoaded() {
    if (!initialized) {
      initialized = true;
      loaded = Services.PLATFORM.isModLoaded("entityculling");
    }

    return loaded;
  }

  private static Object resolveConfig() throws ReflectiveOperationException {
    Class<?> base = Class.forName("dev.tr7zw.entityculling.EntityCullingModBase");
    Object instance = base.getField("instance").get(null);
    if (instance == null) {
      return null;
    } else {
      Field field = configField;
      if (field == null) {
        field = base.getSuperclass().getField("config");
        configField = field;
      }

      return field.get(instance);
    }
  }

  private static Field resolveFrustumField(Object config) throws ReflectiveOperationException {
    if (config == null) {
      return null;
    } else {
      Field field = frustumField;
      if (field == null) {
        field = config.getClass().getField("blockEntityFrustumCulling");
        frustumField = field;
      }

      return field;
    }
  }
}
