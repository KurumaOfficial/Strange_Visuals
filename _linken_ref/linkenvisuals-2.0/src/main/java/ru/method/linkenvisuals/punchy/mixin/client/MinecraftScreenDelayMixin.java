package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.punchy.client.state.InterfaceDelayState;

@Mixin(MinecraftClient.class)
public class MinecraftScreenDelayMixin {
  public MinecraftScreenDelayMixin() {
  }

  @Inject(method = "setScreen(Lnet/minecraft/client/gui/screen/Screen;)V", at = @At("HEAD"), cancellable = true)
  private void punchy$delayInterface(Screen screen, CallbackInfo ci) {
    if (InterfaceDelayState.shouldDelay(screen)) {
      InterfaceDelayState.queue(screen);
      ci.cancel();
    }
  }
}
