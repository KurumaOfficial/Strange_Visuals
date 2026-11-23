package ru.method.linkenvisuals.punchy.client.render;

import net.minecraft.util.Hand;

public final class UseAnimationSuppressor {
  private static boolean mainHandSuppressed;
  private static boolean offHandSuppressed;
  private static boolean forced;
  private static boolean mainHandPendingReset;
  private static boolean offHandPendingReset;
  private static long mainHandReleaseStartTick = -1L;
  private static long offHandReleaseStartTick = -1L;
  private static int mainHandReleaseStartRemainingTicks = -1;
  private static int offHandReleaseStartRemainingTicks = -1;
  private static int mainHandMeshStartRemainingTicks = -1;
  private static int offHandMeshStartRemainingTicks = -1;

  private UseAnimationSuppressor() {
  }

  public static void suppress() {
    suppress(Hand.MAIN_HAND);
    suppress(Hand.OFF_HAND);
  }

  public static void suppress(Hand hand) {
    if (hand == Hand.OFF_HAND) {
      offHandSuppressed = true;
      offHandPendingReset = true;
      offHandReleaseStartTick = -1L;
      offHandReleaseStartRemainingTicks = -1;
    } else {
      mainHandSuppressed = true;
      mainHandPendingReset = true;
      mainHandReleaseStartTick = -1L;
      mainHandReleaseStartRemainingTicks = -1;
    }
  }

  public static void release(long gameTime, int remainingTicks) {
    release(Hand.MAIN_HAND, gameTime, remainingTicks);
    release(Hand.OFF_HAND, gameTime, remainingTicks);
  }

  public static void release(Hand hand, long gameTime, int remainingTicks) {
    if (hand == Hand.OFF_HAND) {
      offHandSuppressed = false;
      if (offHandPendingReset) {
        offHandReleaseStartTick = gameTime;
        offHandReleaseStartRemainingTicks = remainingTicks;
        offHandPendingReset = false;
      }
    } else {
      mainHandSuppressed = false;
      if (mainHandPendingReset) {
        mainHandReleaseStartTick = gameTime;
        mainHandReleaseStartRemainingTicks = remainingTicks;
        mainHandPendingReset = false;
      }
    }
  }

  public static void clear() {
    clear(Hand.MAIN_HAND);
    clear(Hand.OFF_HAND);
  }

  public static void clear(Hand hand) {
    if (hand == Hand.OFF_HAND) {
      offHandSuppressed = false;
      offHandPendingReset = false;
      offHandReleaseStartTick = -1L;
      offHandReleaseStartRemainingTicks = -1;
      offHandMeshStartRemainingTicks = -1;
    } else {
      mainHandSuppressed = false;
      mainHandPendingReset = false;
      mainHandReleaseStartTick = -1L;
      mainHandReleaseStartRemainingTicks = -1;
      mainHandMeshStartRemainingTicks = -1;
    }
  }

  public static boolean isSuppressed() {
    return mainHandSuppressed || offHandSuppressed;
  }

  public static boolean isSuppressed(Hand hand) {
    return hand == Hand.OFF_HAND ? offHandSuppressed : mainHandSuppressed;
  }

  public static void force(boolean value) {
    forced = value;
  }

  public static boolean isForced() {
    return forced;
  }

  public static long getReleaseStartTick() {
    return mainHandReleaseStartTick >= 0L ? mainHandReleaseStartTick : offHandReleaseStartTick;
  }

  public static long getReleaseStartTick(Hand hand) {
    return hand == Hand.OFF_HAND ? offHandReleaseStartTick : mainHandReleaseStartTick;
  }

  public static int getReleaseStartRemainingTicks() {
    return mainHandReleaseStartRemainingTicks >= 0 ? mainHandReleaseStartRemainingTicks : offHandReleaseStartRemainingTicks;
  }

  public static int getReleaseStartRemainingTicks(Hand hand) {
    return hand == Hand.OFF_HAND ? offHandReleaseStartRemainingTicks : mainHandReleaseStartRemainingTicks;
  }

  public static void clearReleaseStart() {
    clearReleaseStart(Hand.MAIN_HAND);
    clearReleaseStart(Hand.OFF_HAND);
  }

  public static void clearReleaseStart(Hand hand) {
    if (hand == Hand.OFF_HAND) {
      offHandReleaseStartTick = -1L;
      offHandReleaseStartRemainingTicks = -1;
    } else {
      mainHandReleaseStartTick = -1L;
      mainHandReleaseStartRemainingTicks = -1;
    }
  }

  public static void recordMeshStart(int remainingTicks) {
    recordMeshStart(Hand.MAIN_HAND, remainingTicks);
    recordMeshStart(Hand.OFF_HAND, remainingTicks);
  }

  public static void recordMeshStart(Hand hand, int remainingTicks) {
    if (remainingTicks >= 0) {
      if (hand == Hand.OFF_HAND) {
        if (offHandMeshStartRemainingTicks < 0) {
          offHandMeshStartRemainingTicks = remainingTicks;
        }
      } else {
        if (mainHandMeshStartRemainingTicks < 0) {
          mainHandMeshStartRemainingTicks = remainingTicks;
        }
      }
    }
  }

  public static int getMeshStartRemainingTicks() {
    return mainHandMeshStartRemainingTicks >= 0 ? mainHandMeshStartRemainingTicks : offHandMeshStartRemainingTicks;
  }

  public static int getMeshStartRemainingTicks(Hand hand) {
    return hand == Hand.OFF_HAND ? offHandMeshStartRemainingTicks : mainHandMeshStartRemainingTicks;
  }

  public static void clearMeshStart() {
    clearMeshStart(Hand.MAIN_HAND);
    clearMeshStart(Hand.OFF_HAND);
  }

  public static void clearMeshStart(Hand hand) {
    if (hand == Hand.OFF_HAND) {
      offHandMeshStartRemainingTicks = -1;
    } else {
      mainHandMeshStartRemainingTicks = -1;
    }
  }
}
