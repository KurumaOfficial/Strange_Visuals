package ru.pulse.mixin;

import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kh;
import pulse.kq;
import pulse.kw;

@Mixin({TitleScreen.class})
public class TitleScreenMixin {
   @Inject(
      method = {"init"},
      at = {@At("TAIL")}
   )
   private void onInit(CallbackInfo var1) {
      TitleScreen var2 = (TitleScreen)this;
      Screens.getWidgets(var2).add(Button.builder(Component.literal(kh.a("PulseVisuals меню")), var0 -> {
         kq.a(true);
         Minecraft.getInstance().gui.setScreen(new kw());
      }).bounds(var2.width - 110 - 4, 4, 110, 20).build());
   }
}
