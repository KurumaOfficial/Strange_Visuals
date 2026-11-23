package ru.method.linkenvisuals.punchy.compat;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import ru.method.linkenvisuals.punchy.client.state.AttackActionTracker;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;

public final class BetterCombatCompat {
  private static final String EVENTS_CLASS = "net.bettercombat.api.client.BetterCombatClientEvents";
  private static final String ATTACK_START_LISTENER = "net.bettercombat.api.client.BetterCombatClientEvents$PlayerAttackStart";
  private static final String ATTACK_HIT_LISTENER = "net.bettercombat.api.client.BetterCombatClientEvents$PlayerAttackHit";
  private static final String CLIENT_MOD_CLASS = "net.bettercombat.client.BetterCombatClientMod";
  private static final String PLAYER_ANIM_ACCESS = "com.zigythebird.playeranim.api.PlayerAnimationAccess";
  private static final String WEAPON_REGISTRY_CLASS = "net.bettercombat.logic.WeaponRegistry";
  private static boolean available = false;
  private static boolean initialized = false;
  private static Object previousFirstPersonMode;
  private static Boolean previousShowArms;
  private static Boolean previousShowOtherHand;
  private static Method weaponAttributesMethod;

  private BetterCombatCompat() {
  }

  public static void initialize() {
    if (!initialized) {
      initialized = true;
      available = isClassPresent("net.bettercombat.api.client.BetterCombatClientEvents");
      if (available) {
        applyVanillaItemDisplay(PunchyConfig.isBetterCombatCompatEnabled());

        try {
          Class<?> events = Class.forName("net.bettercombat.api.client.BetterCombatClientEvents");
          Field attackStartField = events.getField("ATTACK_START");
          Object startPublisher = attackStartField.get(null);
          Class<?> startListenerType = Class.forName("net.bettercombat.api.client.BetterCombatClientEvents$PlayerAttackStart");
          Method startRegister = findRegisterMethod(startPublisher, startListenerType);
          if (startRegister == null) {
            available = false;
            return;
          }

          Object startListener = Proxy.newProxyInstance(startListenerType.getClassLoader(), new Class[]{startListenerType}, (proxy, method, args) -> {
            if ("onPlayerAttackStart".equals(method.getName()) && args != null && args.length >= 2) {
              handleAttackStart(args[0], args[1]);
            }

            return null;
          });
          startRegister.invoke(startPublisher, startListener);
          Field attackHitField = events.getField("ATTACK_HIT");
          Object hitPublisher = attackHitField.get(null);
          Class<?> hitListenerType = Class.forName("net.bettercombat.api.client.BetterCombatClientEvents$PlayerAttackHit");
          Method hitRegister = findRegisterMethod(hitPublisher, hitListenerType);
          if (hitRegister == null) {
            available = false;
            return;
          }

          Object hitListener = Proxy.newProxyInstance(hitListenerType.getClassLoader(), new Class[]{hitListenerType}, (proxy, method, args) -> {
            if ("onPlayerAttackStart".equals(method.getName()) && args != null && args.length >= 2) {
              handleAttackHit(args[0], args[1]);
            }

            return null;
          });
          hitRegister.invoke(hitPublisher, hitListener);
        } catch (Exception var11) {
          available = false;
        }
      }
    }
  }

  public static boolean isAvailable() {
    return available;
  }

  public static boolean isWeaponStack(ItemStack stack) {
    if (available && stack != null && !stack.isEmpty()) {
      try {
        if (weaponAttributesMethod == null) {
          Class<?> registry = Class.forName("net.bettercombat.logic.WeaponRegistry");
          weaponAttributesMethod = registry.getMethod("getAttributes", ItemStack.class);
        }

        Object attrs = weaponAttributesMethod.invoke(null, stack);
        return attrs != null;
      } catch (Exception var2) {
        return false;
      }
    } else {
      return false;
    }
  }

  public static void forceStopAttackAnimation(ClientPlayerEntity player) {
    if (available && player != null) {
      if (PunchyConfig.isBetterCombatCompatEnabled()) {
        if (!FirstPersonModelCompat.isRenderingPlayer()) {
          if (!FirstPersonModelCompat.shouldApplyThirdPersonAnimations(MinecraftClient.getInstance())) {
            if (!isPlayerBlacklisted(player)) {
              stopBetterCombatAnimation(player);
            }
          }
        }
      }
    }
  }

  public static void suppressItemPoses(ClientPlayerEntity player) {
    if (available && player != null) {
      if (PunchyConfig.isBetterCombatCompatEnabled()) {
        if (!FirstPersonModelCompat.isRenderingPlayer()) {
          if (!FirstPersonModelCompat.shouldApplyThirdPersonAnimations(MinecraftClient.getInstance())) {
            if (!isPlayerBlacklisted(player)) {
              try {
                Class<?> access = Class.forName("com.zigythebird.playeranim.api.PlayerAnimationAccess");
                Method getLayer = findMethod(access, "getPlayerAnimationLayer", 2);
                if (getLayer == null) {
                  return;
                }

                Object attackLayer = getLayer.invoke(null, player, createIdentifier("bettercombat", "attack", getLayer));
                stopLayerAnimation(attackLayer);
                Object mainBody = getLayer.invoke(null, player, createIdentifier("bettercombat", "pose_main_hand_body", getLayer));
                Object mainItem = getLayer.invoke(null, player, createIdentifier("bettercombat", "pose_main_hand_item", getLayer));
                Object offBody = getLayer.invoke(null, player, createIdentifier("bettercombat", "pose_off_hand_body", getLayer));
                Object offItem = getLayer.invoke(null, player, createIdentifier("bettercombat", "pose_off_hand_item", getLayer));
                boolean leftHanded = player.getMainArm() == Arm.LEFT;
                clearPoseLayer(mainBody, leftHanded);
                clearPoseLayer(mainItem, leftHanded);
                clearPoseLayer(offBody, leftHanded);
                clearPoseLayer(offItem, leftHanded);
              } catch (Exception var9) {
              }
            }
          }
        }
      }
    }
  }

  public static void applyVanillaItemDisplay(boolean enabled) {
    if (available) {
      try {
        Class<?> clientMod = Class.forName("net.bettercombat.client.BetterCombatClientMod");
        Field configField = clientMod.getField("config");
        Object config = configField.get(null);
        if (config == null) {
          return;
        }

        Field firstPersonField = config.getClass().getField("firstPersonAnimations");
        Field showArmsField = config.getClass().getField("isShowingArmsInFirstPerson");
        Field showOtherHandField = config.getClass().getField("isShowingOtherHandFirstPerson");
        if (enabled) {
          if (previousFirstPersonMode == null) {
            previousFirstPersonMode = firstPersonField.get(config);
          }

          if (previousShowArms == null) {
            previousShowArms = showArmsField.get(config) instanceof Boolean value ? value : null;
          }

          if (previousShowOtherHand == null) {
            previousShowOtherHand = showOtherHandField.get(config) instanceof Boolean value ? value : null;
          }

          Object noValue = findEnumValue(firstPersonField.getType(), "NO");
          if (noValue != null) {
            firstPersonField.set(config, noValue);
          }

          showArmsField.set(config, false);
          showOtherHandField.set(config, true);
        } else if (previousFirstPersonMode != null) {
          firstPersonField.set(config, previousFirstPersonMode);
          previousFirstPersonMode = null;
          if (previousShowArms != null) {
            showArmsField.set(config, previousShowArms);
          }

          if (previousShowOtherHand != null) {
            showOtherHandField.set(config, previousShowOtherHand);
          }

          previousShowArms = null;
          previousShowOtherHand = null;
        }
      } catch (Exception var9) {
      }
    }
  }

  private static void handleAttackStart(Object playerObj, Object attackHandObj) {
    MinecraftClient client = MinecraftClient.getInstance();
    if (client != null && client.player != null) {
      if (PunchyConfig.isBetterCombatCompatEnabled()) {
        if (!isPlayerBlacklisted(client.player)) {
          if (client.options.getPerspective().isFirstPerson()) {
            AttackActionTracker.recordCriticalCandidate(client);
            if (!FirstPersonModelCompat.isRenderingPlayer()) {
              if (!FirstPersonModelCompat.shouldApplyThirdPersonAnimations(client)) {
                stopBetterCombatAnimation(client.player);
              }
            }
          }
        }
      }
    }
  }

  private static void handleAttackHit(Object playerObj, Object attackHandObj) {
    MinecraftClient client = MinecraftClient.getInstance();
    if (client != null && client.player != null) {
      if (PunchyConfig.isBetterCombatCompatEnabled()) {
        if (!isPlayerBlacklisted(client.player)) {
          if (client.options.getPerspective().isFirstPerson()) {
            Hand hand = readIsOffHand(attackHandObj) ? Hand.OFF_HAND : Hand.MAIN_HAND;
            AttackActionTracker.recordAttack(hand);
            if (!FirstPersonModelCompat.isRenderingPlayer()) {
              if (!FirstPersonModelCompat.shouldApplyThirdPersonAnimations(client)) {
                stopBetterCombatAnimation(client.player);
              }
            }
          }
        }
      }
    }
  }

  private static boolean isPlayerBlacklisted(PlayerEntity player) {
    return player == null ? false : PunchyConfig.isHandBlacklisted(player, Hand.MAIN_HAND) || PunchyConfig.isHandBlacklisted(player, Hand.OFF_HAND);
  }

  private static boolean readIsOffHand(Object attackHandObj) {
    if (attackHandObj == null) {
      return false;
    } else {
      try {
        Method isOffHand = attackHandObj.getClass().getMethod("isOffHand");
        return isOffHand.invoke(attackHandObj) instanceof Boolean value && value;
      } catch (Exception var4) {
        return false;
      }
    }
  }

  private static void stopBetterCombatAnimation(ClientPlayerEntity player) {
    try {
      Method stop = player.getClass().getMethod("stopAttackAnimation", float.class);
      stop.invoke(player, 0.0F);
    } catch (Exception var2) {
    }
  }

  private static Method findRegisterMethod(Object publisher, Class<?> listenerType) {
    if (publisher != null && listenerType != null) {
      for (Method method : publisher.getClass().getMethods()) {
        if (method.getParameterCount() == 1) {
          Class<?> param = method.getParameterTypes()[0];
          if (param.isAssignableFrom(listenerType) || listenerType.isAssignableFrom(param)) {
            return method;
          }
        }
      }

      return null;
    } else {
      return null;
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

  private static Object createIdentifier(String namespace, String path, Method getLayer) {
    if (getLayer == null) {
      return null;
    } else {
      Class<?> idType = getLayer.getParameterTypes()[1];

      try {
        if ("net.minecraft.resources.ResourceLocation".equals(idType.getName())) {
          return Identifier.of(namespace, path);
        }
      } catch (Exception var6) {
      }

      try {
        if ("net.minecraft.util.ResourceLocation".equals(idType.getName())) {
          Method of = idType.getMethod("of", String.class, String.class);
          return of.invoke(null, namespace, path);
        }
      } catch (Exception var5) {
      }

      return null;
    }
  }

  private static void clearPoseLayer(Object layer, boolean leftHanded) {
    if (layer != null) {
      try {
        Method setPose = findMethod(layer.getClass(), "setPose", 2);
        if (setPose != null) {
          setPose.invoke(layer, null, leftHanded);
        }
      } catch (Exception var3) {
      }
    }
  }

  private static void stopLayerAnimation(Object layer) {
    if (layer != null) {
      try {
        Method stop = findMethod(layer.getClass(), "stopTriggeredAnimation", 0);
        if (stop != null) {
          stop.invoke(layer);
        }
      } catch (Exception var2) {
      }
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
