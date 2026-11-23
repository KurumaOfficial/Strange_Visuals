package ru.method.linkenvisuals.punchy.platform.services;

import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;

public interface IClientPlatform {
  void registerKeyMapping(KeyBinding var1);

  void registerClientTickEnd(Consumer<MinecraftClient> var1);

  void registerReloadListener(Identifier var1, Consumer<ResourceManager> var2);
}
