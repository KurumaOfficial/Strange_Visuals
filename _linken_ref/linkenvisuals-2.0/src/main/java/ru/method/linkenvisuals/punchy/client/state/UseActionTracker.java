package ru.method.linkenvisuals.punchy.client.state;

import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;

public final class UseActionTracker {
  private static final long TRIGGER_VALID_NANOS = 1250000000L;
  private static final long FALLBACK_VALID_NANOS = 900000000L;
  private static UseActionTracker.Trigger mainConfirmed;
  private static UseActionTracker.Trigger offConfirmed;
  private static UseActionTracker.Trigger mainFallback;
  private static UseActionTracker.Trigger offFallback;
  private static Hand triggerHand = Hand.MAIN_HAND;
  private static long triggerEpoch;
  private static long lastRecordNano;
  private static long lastMainUseNano;
  private static long lastOffUseNano;

  private UseActionTracker() {
  }

  public static void recordUse(Hand hand, UseActionTracker.TriggerType type) {
    recordUse(hand, type, null);
  }

  public static void recordUse(Hand hand, UseActionTracker.TriggerType type, BlockHitResult blockHit) {
    if (!ConsumeStateMachine.isUseSuppressedAfterConsume()) {
      long now = System.nanoTime();
      Hand resolvedHand = hand == null ? Hand.MAIN_HAND : hand;
      UseActionTracker.Trigger trigger = new UseActionTracker.Trigger(
        resolvedHand, type == null ? UseActionTracker.TriggerType.USE_ITEM : type, blockHit, false, now
      );
      setConfirmed(resolvedHand, trigger);
      discardFallbackForHand(resolvedHand);
      triggerEpoch++;
      triggerHand = resolvedHand;
      lastRecordNano = now;
      markRecentUse(resolvedHand, now);
    }
  }

  public static void recordFallbackUse(Hand hand, UseActionTracker.TriggerType type, BlockHitResult blockHit) {
    if (!ConsumeStateMachine.isUseSuppressedAfterConsume()) {
      long now = System.nanoTime();
      Hand resolvedHand = hand == null ? Hand.MAIN_HAND : hand;
      UseActionTracker.Trigger fallback = new UseActionTracker.Trigger(
        resolvedHand, type == null ? UseActionTracker.TriggerType.USE_ITEM : type, blockHit, true, now
      );
      setFallback(resolvedHand, fallback);
      markRecentUse(resolvedHand, now);
    }
  }

  public static UseActionTracker.Trigger peekTrigger() {
    trimExpired();
    return latest(mainConfirmed, offConfirmed);
  }

  public static Hand peekLastHand() {
    return triggerHand;
  }

  public static long peekEpoch() {
    return triggerEpoch;
  }

  public static boolean wasRecentUse(long windowNanos) {
    return windowNanos > 0L && lastRecordNano > 0L ? System.nanoTime() - lastRecordNano <= windowNanos : false;
  }

  public static UseActionTracker.Trigger consumeTrigger() {
    trimExpired();
    UseActionTracker.Trigger latestConfirmed = latest(mainConfirmed, offConfirmed);
    if (latestConfirmed == null) {
      return null;
    } else {
      clearConfirmed(latestConfirmed.hand());
      return latestConfirmed;
    }
  }

  public static UseActionTracker.Trigger consumeLatestTrigger() {
    trimExpired();
    UseActionTracker.Trigger latestConfirmed = latest(mainConfirmed, offConfirmed);
    UseActionTracker.Trigger latestFallback = latest(mainFallback, offFallback);
    if (latestFallback == null || latestConfirmed != null && latestFallback.recordNano() < latestConfirmed.recordNano()) {
      if (latestConfirmed != null) {
        clearConfirmed(latestConfirmed.hand());
      }

      return latestConfirmed;
    } else {
      clearFallback(latestFallback.hand());
      return latestFallback;
    }
  }

  public static void pushBack(UseActionTracker.Trigger trigger) {
    if (trigger != null) {
      if (trigger.fallback()) {
        setFallback(trigger.hand(), trigger);
      } else {
        setConfirmed(trigger.hand(), trigger);
      }
    }
  }

  public static UseActionTracker.Trigger consumeFallbackTrigger() {
    trimExpired();
    UseActionTracker.Trigger latestFallback = latest(mainFallback, offFallback);
    if (latestFallback == null) {
      return null;
    } else {
      clearFallback(latestFallback.hand());
      return latestFallback;
    }
  }

  public static void discardOppositeOlderThan(Hand hand, long recordNano) {
    if (hand != null && recordNano > 0L) {
      Hand opposite = hand == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND;
      UseActionTracker.Trigger oppositeConfirmed = getConfirmed(opposite);
      if (oppositeConfirmed != null && oppositeConfirmed.recordNano() <= recordNano) {
        clearConfirmed(opposite);
      }

      UseActionTracker.Trigger oppositeFallback = getFallback(opposite);
      if (oppositeFallback != null && oppositeFallback.recordNano() <= recordNano) {
        clearFallback(opposite);
      }
    }
  }

  public static void discardFallbackForHand(Hand hand) {
    if (hand != null) {
      clearFallback(hand);
    }
  }

  public static boolean wasRecentUseForHand(Hand hand, long windowNanos) {
    if (hand != null && windowNanos > 0L) {
      long stamp = hand == Hand.OFF_HAND ? lastOffUseNano : lastMainUseNano;
      return stamp <= 0L ? false : System.nanoTime() - stamp <= windowNanos;
    } else {
      return false;
    }
  }

  public static void clear() {
    mainConfirmed = null;
    offConfirmed = null;
    mainFallback = null;
    offFallback = null;
  }

  private static void trimExpired() {
    long now = System.nanoTime();
    mainConfirmed = keepIfFresh(mainConfirmed, now, 1250000000L);
    offConfirmed = keepIfFresh(offConfirmed, now, 1250000000L);
    mainFallback = keepIfFresh(mainFallback, now, 900000000L);
    offFallback = keepIfFresh(offFallback, now, 900000000L);
  }

  private static UseActionTracker.Trigger keepIfFresh(UseActionTracker.Trigger trigger, long now, long window) {
    if (trigger == null) {
      return null;
    } else if (trigger.recordNano() <= 0L) {
      return null;
    } else {
      return now - trigger.recordNano() <= window ? trigger : null;
    }
  }

  private static UseActionTracker.Trigger latest(UseActionTracker.Trigger first, UseActionTracker.Trigger second) {
    if (first == null) {
      return second;
    } else if (second == null) {
      return first;
    } else {
      return second.recordNano() >= first.recordNano() ? second : first;
    }
  }

  private static void setConfirmed(Hand hand, UseActionTracker.Trigger trigger) {
    if (hand == Hand.OFF_HAND) {
      offConfirmed = newer(offConfirmed, trigger);
    } else {
      mainConfirmed = newer(mainConfirmed, trigger);
    }
  }

  private static void clearConfirmed(Hand hand) {
    if (hand == Hand.OFF_HAND) {
      offConfirmed = null;
    } else {
      mainConfirmed = null;
    }
  }

  private static UseActionTracker.Trigger getConfirmed(Hand hand) {
    return hand == Hand.OFF_HAND ? offConfirmed : mainConfirmed;
  }

  private static void setFallback(Hand hand, UseActionTracker.Trigger trigger) {
    if (hand == Hand.OFF_HAND) {
      offFallback = newer(offFallback, trigger);
    } else {
      mainFallback = newer(mainFallback, trigger);
    }
  }

  private static void clearFallback(Hand hand) {
    if (hand == Hand.OFF_HAND) {
      offFallback = null;
    } else {
      mainFallback = null;
    }
  }

  private static UseActionTracker.Trigger getFallback(Hand hand) {
    return hand == Hand.OFF_HAND ? offFallback : mainFallback;
  }

  private static UseActionTracker.Trigger newer(UseActionTracker.Trigger current, UseActionTracker.Trigger incoming) {
    if (incoming == null) {
      return current;
    } else if (current == null) {
      return incoming;
    } else {
      return incoming.recordNano() >= current.recordNano() ? incoming : current;
    }
  }

  private static void markRecentUse(Hand hand, long nanos) {
    if (hand != null && nanos > 0L) {
      if (hand == Hand.OFF_HAND) {
        lastOffUseNano = nanos;
      } else {
        lastMainUseNano = nanos;
      }
    }
  }

  public record Trigger(Hand hand, UseActionTracker.TriggerType type, BlockHitResult blockHit, boolean fallback, long recordNano) {
  }

  public static enum TriggerType {
    USE_ITEM,
    USE_ITEM_ON,
    DROP_ITEM,
    INTERACT,
    INTERACT_AT;

    private TriggerType() {
    }
  }
}
