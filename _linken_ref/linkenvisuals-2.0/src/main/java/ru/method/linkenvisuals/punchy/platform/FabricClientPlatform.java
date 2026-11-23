package ru.method.linkenvisuals.punchy.platform;

import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.Identifier;
import ru.method.linkenvisuals.punchy.platform.services.IClientPlatform;

public class FabricClientPlatform implements IClientPlatform {
  public FabricClientPlatform() {
  }

  @Override
  public void registerKeyMapping(KeyBinding mapping) {
    KeyBindingHelper.registerKeyBinding(mapping);
  }

  @Override
  public void registerClientTickEnd(Consumer<MinecraftClient> handler) {
    ClientTickEvents.END_CLIENT_TICK.register(handler::accept);
  }

  @Override
  public void registerReloadListener(Identifier id, Consumer<ResourceManager> handler) {
    ResourceManagerHelper.get(ResourceType.CLIENT_RESOURCES).registerReloadListener(new SimpleSynchronousResourceReloadListener() {
      public Identifier getFabricId() {
        return id;
      }

      public void reload(ResourceManager resourceManager) {
        handler.accept(resourceManager);
      }
    });
  }
}
