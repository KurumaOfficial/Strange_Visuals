package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.client.render.entity.state.MinecartEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import ru.method.linkenvisuals.punchy.client.render.MinecartLightState;

@Mixin(MinecartEntityRenderState.class)
public class MinecartRenderStateMixin implements MinecartLightState {
  @Unique
  private int punchy$light = -1;

  public MinecartRenderStateMixin() {
  }

  @Override
  public void punchy$setLight(int light) {
    this.punchy$light = light;
  }

  @Override
  public int punchy$getLight() {
    return this.punchy$light;
  }
}
