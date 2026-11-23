package ru.method.linkenvisuals.punchy.client.input;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil.Type;
import ru.method.linkenvisuals.punchy.client.state.InspectActionTracker;
import ru.method.linkenvisuals.punchy.platform.Services;

public final class AnimationKeybinds {
  private static final String CATEGORY = "key.categories.punchy.tuning";
  private static KeyBinding inspectKey;
  private static boolean registered;

  private AnimationKeybinds() {
  }

  public static void register() {
    if (!registered) {
      inspectKey = new KeyBinding("key.punchy.inspect", Type.KEYSYM, 73, "key.categories.punchy.tuning");
      Services.CLIENT.registerKeyMapping(inspectKey);
      registered = true;
      Services.CLIENT.registerClientTickEnd(AnimationKeybinds::handleClientTick);
    }
  }

  private static void handleClientTick(MinecraftClient client) {
    if (registered && client != null && client.player != null) {
      if (client.currentScreen == null) {
        while (inspectKey.wasPressed()) {
          InspectActionTracker.record();
        }
      }
    }
  }
}
