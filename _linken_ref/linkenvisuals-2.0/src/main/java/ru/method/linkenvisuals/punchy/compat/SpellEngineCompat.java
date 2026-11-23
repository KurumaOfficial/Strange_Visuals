package ru.method.linkenvisuals.punchy.compat;

import java.lang.reflect.Field;

public final class SpellEngineCompat {
  private static final String CLIENT_CLASS = "net.spell_engine.client.SpellEngineClient";
  private static final String CONFIG_FIELD = "config";
  private static final String FIRST_PERSON_FIELD = "firstPersonAnimations";
  private static boolean available = false;
  private static boolean initialized = false;
  private static Object previousFirstPersonMode;

  private SpellEngineCompat() {
  }

  public static void initialize() {
    if (!initialized) {
      initialized = true;
      available = isClassPresent("net.spell_engine.client.SpellEngineClient");
    }
  }

  public static boolean isAvailable() {
    return available;
  }

  public static void applyFirstPersonAnimations(boolean enabled) {
    if (available) {
      try {
        Class<?> client = Class.forName("net.spell_engine.client.SpellEngineClient");
        Field configField = client.getField("config");
        Object config = configField.get(null);
        if (config == null) {
          return;
        }

        Field firstPersonField = config.getClass().getField("firstPersonAnimations");
        if (enabled) {
          if (previousFirstPersonMode == null) {
            previousFirstPersonMode = firstPersonField.get(config);
          }

          Object noValue = findEnumValue(firstPersonField.getType(), "NO");
          if (noValue != null) {
            firstPersonField.set(config, noValue);
          }
        } else if (previousFirstPersonMode != null) {
          firstPersonField.set(config, previousFirstPersonMode);
          previousFirstPersonMode = null;
        }
      } catch (Exception var6) {
      }
    }
  }

  private static boolean isClassPresent(String name) {
    try {
      Class.forName(name);
      return true;
    } catch (ClassNotFoundException var2) {
      return false;
    }
  }

  private static Object findEnumValue(Class<?> type, String name) {
    if (type != null && name != null && !name.isEmpty()) {
      if (!type.isEnum()) {
        return null;
      } else {
        Object[] constants = type.getEnumConstants();
        if (constants == null) {
          return null;
        } else {
          for (Object constant : constants) {
            if (constant != null && name.equalsIgnoreCase(constant.toString())) {
              return constant;
            }
          }

          return null;
        }
      }
    } else {
      return null;
    }
  }
}
