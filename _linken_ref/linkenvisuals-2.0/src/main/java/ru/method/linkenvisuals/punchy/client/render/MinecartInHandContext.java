package ru.method.linkenvisuals.punchy.client.render;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;

public final class MinecartInHandContext {
  private static final ThreadLocal<MinecartInHandContext.State> STATE = ThreadLocal.withInitial(MinecartInHandContext.State::new);

  private MinecartInHandContext() {
  }

  public static void push() {
    STATE.get().depth++;
  }

  public static void pop() {
    MinecartInHandContext.State state = STATE.get();
    state.depth = Math.max(0, state.depth - 1);
    if (state.depth == 0) {
      state.vy = 0.0;
      state.tntOffset = 0.0F;
      state.type = null;
    }
  }

  public static boolean isActive() {
    return STATE.get().depth > 0;
  }

  public static void setVy(double vy) {
    STATE.get().vy = vy;
  }

  public static double getVy() {
    return STATE.get().vy;
  }

  public static void setTntOffset(float offset) {
    STATE.get().tntOffset = offset;
  }

  public static float getTntOffset() {
    return STATE.get().tntOffset;
  }

  public static void setType(EntityType<? extends AbstractMinecartEntity> type) {
    STATE.get().type = type;
  }

  public static EntityType<? extends AbstractMinecartEntity> getType() {
    return STATE.get().type;
  }

  private static final class State {
    int depth;
    double vy;
    float tntOffset;
    EntityType<? extends AbstractMinecartEntity> type;

    private State() {
    }
  }
}
