package ru.method.linkenvisuals.punchy.client.render;

import java.util.EnumMap;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;

public final class InHandFallPhysics {
  private static final float FLOAT_MAX = 0.65F;
  private static final float RISE_LERP = 0.1F;
  private static final float FALL_LERP = 0.12F;
  private static final EnumMap<Hand, Float> OFFSETS = new EnumMap<>(Hand.class);

  private InHandFallPhysics() {
  }

  public static float update(ClientPlayerEntity player, Hand hand) {
    if (player != null && hand != null) {
      float current = OFFSETS.getOrDefault(hand, 0.0F);
      float target = 0.0F;
      if (!player.isOnGround()) {
        float fallSpeed = MathHelper.clamp((float)(-player.getVelocity().y), 0.0F, 0.3F);
        float speedFactor = fallSpeed / 0.3F;
        float distanceFactor = MathHelper.clamp((float)player.fallDistance / 2.0F, 0.0F, 1.0F);
        target = 0.65F * MathHelper.clamp(speedFactor + distanceFactor * 0.75F, 0.0F, 1.0F);
      }

      float lerp = target > current ? 0.1F : 0.12F;
      float next = MathHelper.lerp(lerp, current, target);
      OFFSETS.put(hand, next);
      return next;
    } else {
      return 0.0F;
    }
  }

  public static void reset(Hand hand) {
    if (hand != null) {
      OFFSETS.put(hand, 0.0F);
    }
  }
}
