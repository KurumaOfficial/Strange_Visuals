package ru.method.linkenvisuals.punchy.client.render;

import java.util.EnumMap;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;

public final class InHandLidPhysics {
  private static final float FALL_SPEED_MAX = 0.3F;
  private static final float FALL_DISTANCE_MAX = 2.0F;
  private static final float FALL_DISTANCE_FACTOR = 0.75F;
  private static final float LID_RISE_LERP = 0.05F;
  private static final float LID_DROP_LERP = 0.7F;

  private InHandLidPhysics() {
  }

  public static float computeFallTarget(PlayerEntity player) {
    if (player != null && !player.isOnGround()) {
      float fallSpeed = MathHelper.clamp((float)(-player.getVelocity().y), 0.0F, 0.3F);
      float speedFactor = fallSpeed / 0.3F;
      float distanceFactor = MathHelper.clamp((float)player.fallDistance / 2.0F, 0.0F, 1.0F);
      return MathHelper.clamp(speedFactor + distanceFactor * 0.75F, 0.0F, 1.0F);
    } else {
      return 0.0F;
    }
  }

  public static float updateLid(EnumMap<Hand, Float> openMap, EnumMap<Hand, Long> lastUpdateMap, Hand hand, float target) {
    if (hand != null && openMap != null && lastUpdateMap != null) {
      long now = System.nanoTime();
      long last = lastUpdateMap.getOrDefault(hand, 0L);
      float current = openMap.getOrDefault(hand, 0.0F);
      float next = updateLid(current, target, last, now);
      openMap.put(hand, next);
      lastUpdateMap.put(hand, now);
      return next;
    } else {
      return 0.0F;
    }
  }

  public static float updateLid(float current, float target, long lastNanos, long nowNanos) {
    float dt;
    if (lastNanos == 0L) {
      dt = 0.05F;
    } else {
      dt = (float)(nowNanos - lastNanos) / 1.0E9F;
    }

    if (dt <= 0.0F) {
      return current;
    } else {
      if (dt > 0.1F) {
        dt = 0.1F;
      }

      float tickLerp = dt * 20.0F;
      float riseLerp = 1.0F - (float)Math.pow(0.949999988079071, tickLerp);
      float dropLerp = 1.0F - (float)Math.pow(0.30000001192092896, tickLerp);
      float lerp = target > current ? riseLerp : dropLerp;
      return MathHelper.lerp(lerp, current, target);
    }
  }
}
