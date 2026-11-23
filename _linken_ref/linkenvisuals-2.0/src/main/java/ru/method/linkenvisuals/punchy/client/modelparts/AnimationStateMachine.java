package ru.method.linkenvisuals.punchy.client.modelparts;

import net.minecraft.client.MinecraftClient;
import ru.method.linkenvisuals.punchy.client.animation.ItemAnimationManager;

final class AnimationStateMachine {
  AnimationStateMachine() {
  }

  void tick(MinecraftClient client) {
    ItemAnimationManager.tick(client);
  }
}
