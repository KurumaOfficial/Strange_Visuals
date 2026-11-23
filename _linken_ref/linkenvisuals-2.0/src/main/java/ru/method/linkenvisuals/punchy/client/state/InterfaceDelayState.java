package ru.method.linkenvisuals.punchy.client.state;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;

public final class InterfaceDelayState {
  private static boolean pending;
  private static long delayUntilNanos;
  private static Screen queuedScreen;
  private static boolean bypass;

  private InterfaceDelayState() {
  }

  public static void schedule(float seconds) {
    if (!(seconds <= 0.0F)) {
      pending = true;
      queuedScreen = null;
      delayUntilNanos = System.nanoTime() + (long)(seconds * 1.0E9F);
    }
  }

  public static boolean shouldDelay(Screen screen) {
    if (bypass || !pending || screen == null) {
      return false;
    } else if (!isDelayableScreen(screen)) {
      return false;
    } else if (System.nanoTime() >= delayUntilNanos) {
      pending = false;
      return false;
    } else {
      return true;
    }
  }

  public static void queue(Screen screen) {
    queuedScreen = screen;
  }

  public static void tick(MinecraftClient client) {
    if (pending) {
      if (queuedScreen == null) {
        if (System.nanoTime() >= delayUntilNanos) {
          pending = false;
        }
      } else if (System.nanoTime() >= delayUntilNanos) {
        Screen screen = queuedScreen;
        queuedScreen = null;
        pending = false;
        openNow(client, screen);
      }
    }
  }

  public static void openNow(MinecraftClient client, Screen screen) {
    if (client != null) {
      bypass = true;
      client.setScreen(screen);
      bypass = false;
    }
  }

  private static boolean isDelayableScreen(Screen screen) {
    if (screen instanceof InventoryScreen) {
      return false;
    } else {
      return screen instanceof CreativeInventoryScreen ? false : screen instanceof HandledScreen;
    }
  }
}
