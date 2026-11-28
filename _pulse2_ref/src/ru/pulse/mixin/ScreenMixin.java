package ru.pulse.mixin;

import java.net.URI;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.ClickEvent.OpenUrl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.rm;

@Mixin({Screen.class})
public class ScreenMixin {
   @Inject(
      method = {"defaultHandleGameClickEvent"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void onHandleClickEvent(ClickEvent var0, Minecraft var1, Screen var2, CallbackInfo var3) {
      if (var0 instanceof OpenUrl var4) {
         URI var5 = var4.uri();
         if (var5 != null) {
            String var6 = var5.toString();
            if (var6.startsWith("pulse://")) {
               try {
                  String var7 = var6.substring("pulse://".length());
                  if (var7.startsWith("friendaccept/")) {
                     int var8 = Integer.parseInt(var7.substring("friendaccept/".length()));
                     rm.Q().a(var8, true);
                     var3.cancel();
                  } else if (var7.startsWith("frienddecline/")) {
                     int var10 = Integer.parseInt(var7.substring("frienddecline/".length()));
                     rm.Q().a(var10, false);
                     var3.cancel();
                  } else if (var7.startsWith("groupaccept/")) {
                     String var11 = var7.substring("groupaccept/".length());
                     rm.Q().a(var11, true);
                     var3.cancel();
                  } else if (var7.startsWith("groupdecline/")) {
                     String var12 = var7.substring("groupdecline/".length());
                     rm.Q().a(var12, false);
                     var3.cancel();
                  }
               } catch (NumberFormatException var9) {
               }
            }
         }
      }
   }
}
