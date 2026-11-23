package ru.method.linkenvisuals.punchy.client.state;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.Hand;

public final class AttackActionTracker {
  private static boolean triggered;
  private static Hand lastHand = Hand.MAIN_HAND;
  private static boolean lastCritical;
  private static boolean pendingCritical;
  private static long triggerEpoch;

  private AttackActionTracker() {
  }

  public static void recordCriticalCandidate(MinecraftClient client) {
    if (client != null && client.player != null) {
      pendingCritical = isCriticalHit(client);
    } else {
      pendingCritical = false;
    }
  }

  public static void clearPendingCritical() {
    pendingCritical = false;
  }

  public static void recordAttack() {
    boolean wasTriggered = triggered;
    triggered = true;
    if (!wasTriggered) {
      triggerEpoch++;
      lastHand = Hand.MAIN_HAND;
      lastCritical = pendingCritical;
      pendingCritical = false;
    }
  }

  public static void recordAttack(Hand hand) {
    boolean wasTriggered = triggered;
    triggered = true;
    if (hand != null) {
      lastHand = hand;
    }

    if (!wasTriggered) {
      triggerEpoch++;
      lastCritical = pendingCritical;
      pendingCritical = false;
    }
  }

  public static boolean isTriggered() {
    return triggered;
  }

  public static boolean consumeTrigger() {
    if (!triggered) {
      return false;
    } else {
      triggered = false;
      return true;
    }
  }

  public static Hand peekHand() {
    return !triggered ? null : lastHand;
  }

  public static long peekEpoch() {
    return triggerEpoch;
  }

  public static Hand peekLastRecordedHand() {
    return lastHand;
  }

  public static Hand consumeHand() {
    if (!triggered) {
      return null;
    } else {
      triggered = false;
      return lastHand;
    }
  }

  public static boolean consumeCritical() {
    boolean critical = lastCritical;
    lastCritical = false;
    return critical;
  }

  public static void clear() {
    triggered = false;
    lastHand = Hand.MAIN_HAND;
    lastCritical = false;
    pendingCritical = false;
  }

  private static boolean isCriticalHit(MinecraftClient client) {
    if (client != null && client.player != null) {
      if (client.player.getAttackCooldownProgress(1.0F) < 0.9F) {
        return false;
      } else if (client.player.isOnGround()) {
        return false;
      } else if (client.player.fallDistance <= 0.0) {
        return false;
      } else if (client.player.isTouchingWater() || client.player.isInLava()) {
        return false;
      } else if (client.player.isClimbing()) {
        return false;
      } else if (client.player.hasVehicle()) {
        return false;
      } else {
        return client.player.isSprinting() ? false : !client.player.hasStatusEffect(StatusEffects.BLINDNESS);
      }
    } else {
      return false;
    }
  }
}
