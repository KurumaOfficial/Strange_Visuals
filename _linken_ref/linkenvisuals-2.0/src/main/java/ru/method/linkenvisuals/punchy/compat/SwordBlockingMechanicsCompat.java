package ru.method.linkenvisuals.punchy.compat;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import ru.method.linkenvisuals.punchy.client.state.UseItemStateMachine;

public final class SwordBlockingMechanicsCompat {
  private static final String[] HANDLER_CLASSES = new String[]{
    "fuzs.swordblockingmechanics.handler.SwordBlockingHandler", "fuzs.swordblockingmechanics.common.handler.SwordBlockingHandler"
  };
  private static final String EVENT_RESULT_CLASS = "fuzs.puzzleslib.api.event.v1.core.EventResult";
  private static boolean available = false;
  private static boolean initialized = false;
  private static Method isActiveItemStackBlocking;
  private static Method getParryStrengthScale;
  private static Object eventResultPass;
  private static Hand callbackBlockingHand;

  private SwordBlockingMechanicsCompat() {
  }

  public static void initialize() {
    if (!initialized) {
      initialized = true;
      Class<?> handler = findClass(HANDLER_CLASSES);
      available = handler != null;
      if (handler != null) {
        try {
          isActiveItemStackBlocking = findMethod(handler, "isActiveItemStackBlocking", 1);
          getParryStrengthScale = findMethod(handler, "getParryStrengthScale", 1);
        } catch (Exception var2) {
        }
      }
    }
  }

  public static boolean isAvailable() {
    return available;
  }

  public static boolean shouldUseBlockingAnimation(Hand hand) {
    return hand != null && callbackBlockingHand == hand;
  }

  public static void recordBlockingStart(PlayerEntity player, Hand hand) {
    MinecraftClient client = MinecraftClient.getInstance();
    if (client != null && client.player != null && player == client.player && hand != null) {
      callbackBlockingHand = hand;
      UseItemStateMachine.requestSwordBlockingCompat(hand);
    }
  }

  public static void recordBlockingStop(PlayerEntity player, Hand hand) {
    if (player != null && hand != null) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client != null && client.player != null && player == client.player) {
        if (callbackBlockingHand == hand) {
          callbackBlockingHand = null;
        }
      }
    }
  }

  public static boolean isBlocking(LivingEntity livingEntity) {
    if (!available || livingEntity == null) {
      return false;
    } else if (isActiveItemStackBlocking == null) {
      return false;
    } else {
      try {
        return isActiveItemStackBlocking.invoke(null, livingEntity) instanceof Boolean value && value;
      } catch (Exception var3) {
        return false;
      }
    }
  }

  public static double getParryStrengthScale(LivingEntity livingEntity) {
    if (!available || livingEntity == null) {
      return 1.0;
    } else if (getParryStrengthScale == null) {
      return 1.0;
    } else {
      try {
        Object result = getParryStrengthScale.invoke(null, livingEntity);
        if (result instanceof Double value) {
          return value;
        }

        if (result instanceof Float value) {
          return value.doubleValue();
        }
      } catch (Exception var3) {
      }

      return 1.0;
    }
  }

  public static Object getEventResultPass() {
    if (!available) {
      return null;
    } else if (eventResultPass != null) {
      return eventResultPass;
    } else {
      try {
        Class<?> result = Class.forName("fuzs.puzzleslib.api.event.v1.core.EventResult");
        Field passField = result.getField("PASS");
        eventResultPass = passField.get(null);
        return eventResultPass;
      } catch (Exception var2) {
        return null;
      }
    }
  }

  private static Class<?> findClass(String... names) {
    if (names == null) {
      return null;
    } else {
      for (String name : names) {
        try {
          return Class.forName(name);
        } catch (ClassNotFoundException var6) {
        }
      }

      return null;
    }
  }

  private static Method findMethod(Class<?> type, String name, int paramCount) {
    if (type != null && name != null) {
      for (Method method : type.getMethods()) {
        if (method.getName().equals(name) && method.getParameterCount() == paramCount) {
          return method;
        }
      }

      return null;
    } else {
      return null;
    }
  }
}
