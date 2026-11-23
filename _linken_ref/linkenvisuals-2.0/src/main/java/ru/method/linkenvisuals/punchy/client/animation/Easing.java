package ru.method.linkenvisuals.punchy.client.animation;

public final class Easing {
  private static final float C1 = 1.9F;
  private static final float C3 = 2.9F;

  private Easing() {
  }

  public static float easeInBack(float t) {
    return 2.9F * t * t * t - 1.9F * t * t;
  }

  public static float easeOutBack(float t) {
    float x = t - 1.0F;
    return 1.0F + 2.9F * x * x * x + 1.9F * x * x;
  }

  public static float easeOutBackStrong(float t) {
    float strongC1 = 3.61F;
    float strongC3 = strongC1 + 1.0F;
    float x = t - 1.0F;
    return 1.0F + strongC3 * x * x * x + strongC1 * x * x;
  }

  public static float smoothStep(float t) {
    float clamped = Math.max(0.0F, Math.min(1.0F, t));
    return clamped * clamped * (3.0F - 2.0F * clamped);
  }
}
