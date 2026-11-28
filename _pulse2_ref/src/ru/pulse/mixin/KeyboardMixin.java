package ru.pulse.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.aU;
import pulse.bO;
import pulse.cb;
import pulse.dY;
import pulse.dl;
import pulse.ds;
import pulse.eb;
import pulse.kc;
import pulse.kg;
import pulse.rs;

@Environment(EnvType.CLIENT)
@Mixin({KeyboardHandler.class})
public class KeyboardMixin {
   @Inject(
      method = {"keyPress"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onKey(long var1, int var3, KeyEvent var4, CallbackInfo var5) {
      if (var1 == Minecraft.getInstance().getWindow().handle()) {
         kc.d(var4.key(), var3);
         if (rs.a().a(var4.key(), var3)) {
            var5.cancel();
         } else {
            dl var6 = eb.a();
            int var7 = var4.key();
            if (!var6.c() && dY.a(Minecraft.getInstance(), var7, var3)) {
               var5.cancel();
            } else {
               ds.a var8 = var6.c() ? ds.a() : null;
               boolean var9 = var8 != null && var8.f();
               if (var3 == 1 && !var9 && dY.a(var7)) {
                  var6.e();
                  var5.cancel();
               } else if (var6.c() && var7 != 59 && var7 != 68) {
                  if (var3 != 0) {
                     var6.a(var7, var4.keycode(), var4.modifiers());
                  } else {
                     var6.b(var7, var4.keycode(), var4.modifiers());
                  }

                  var5.cancel();
               } else {
                  bO.a.post(new cb(var7, var4.keycode(), var3, var4.modifiers()));
                  if (var3 == 1 && Minecraft.getInstance().gui.screen() == null) {
                     kg.a().e(var7);
                  }
               }
            }
         }
      }
   }

   @Inject(
      method = {"charTyped"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onChar(long var1, CharacterEvent var3, CallbackInfo var4) {
      if (var1 == Minecraft.getInstance().getWindow().handle()) {
         if (rs.a().j()) {
            var4.cancel();
         } else {
            dl var5 = eb.a();
            if (var5.c()) {
               var5.a(var3.codepoint(), aU.a());
               var4.cancel();
            }
         }
      }
   }
}
