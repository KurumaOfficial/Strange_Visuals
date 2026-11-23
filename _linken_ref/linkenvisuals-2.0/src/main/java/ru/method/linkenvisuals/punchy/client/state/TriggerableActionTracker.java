package ru.method.linkenvisuals.punchy.client.state;

import net.minecraft.util.Hand;

public final class TriggerableActionTracker {
  private static boolean triggered;
  private static Hand triggerHand;
  private static int triggerKeyCode = -1;

  private TriggerableActionTracker() {
  }

  public static void record(Hand hand, int keyCode) {
    triggered = true;
    triggerHand = hand;
    triggerKeyCode = keyCode;
  }

  public static TriggerableActionTracker.Trigger consumeTrigger() {
    if (!triggered) {
      return null;
    } else {
      triggered = false;
      return new TriggerableActionTracker.Trigger(triggerHand, triggerKeyCode);
    }
  }

  public static void clear() {
    triggered = false;
    triggerHand = null;
    triggerKeyCode = -1;
  }

  public record Trigger(Hand hand, int keyCode) {
  }
}
