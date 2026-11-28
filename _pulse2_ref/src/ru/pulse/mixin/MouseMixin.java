package ru.pulse.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.aU;
import pulse.bO;
import pulse.cb;
import pulse.cd;
import pulse.ce;
import pulse.dY;
import pulse.dl;
import pulse.ds;
import pulse.eb;
import pulse.kc;
import pulse.kg;
import pulse.rs;

@Environment(EnvType.CLIENT)
@Mixin({MouseHandler.class})
public class MouseMixin {
   @Shadow
   @Final
   private Minecraft minecraft;

   @Inject(
      method = {"onButton"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onMouseButton(long var1, MouseButtonInfo var3, int var4, CallbackInfo var5) {
      if (var1 == this.minecraft.getWindow().handle()) {
         kc.d(1450 + aU.a(var3), var4);
         if (rs.a().b(aU.a(var3), var4)) {
            var5.cancel();
         } else {
            dl var6 = eb.a();
            if (var4 == 1 && aU.a(var3) >= 2) {
               ds.a var7 = var6.c() ? ds.a() : null;
               boolean var8 = var7 != null && var7.f();
               if (!var8 && dY.a(1450 + aU.a(var3))) {
                  var6.e();
                  var5.cancel();
                  return;
               }
            }

            if (var6.c()) {
               if (var4 == 1) {
                  var6.b(aU.a(var3));
               } else if (var4 == 0) {
                  var6.c(aU.a(var3));
               }

               var5.cancel();
            } else {
               double var12 = this.minecraft.mouseHandler.xpos() * this.minecraft.getWindow().getGuiScaledWidth() / this.minecraft.getWindow().getScreenWidth();
               double var9 = this.minecraft.mouseHandler.ypos()
                  * this.minecraft.getWindow().getGuiScaledHeight()
                  / this.minecraft.getWindow().getScreenHeight();
               cd var11 = new cd(aU.a(var3), var4, var3.modifiers(), var12, var9);
               bO.a.post(var11);
               if (var11.c()) {
                  var5.cancel();
               }
            }
         }
      }
   }

   @Inject(
      method = {"onScroll"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onMouseScroll(long var1, double var3, double var5, CallbackInfo var7) {
      if (var1 == this.minecraft.getWindow().handle()) {
         if (rs.a().k()) {
            var7.cancel();
         } else if (eb.a().c()) {
            eb.a().a(var5);
            var7.cancel();
         } else {
            ce var8 = new ce(var3, var5);
            bO.a.post(var8);
            if (var8.c()) {
               var7.cancel();
            }
         }
      }
   }

   @Inject(
      method = {"onButton"},
      at = {@At("TAIL")}
   )
   private void onMouseButtonTail(long var1, MouseButtonInfo var3, int var4, CallbackInfo var5) {
      bO.a.post(new cb(1450 + aU.a(var3), 0, var4, var3.modifiers()));
      if (var4 == 1 && this.minecraft.gui.screen() == null && this.minecraft.player != null && this.minecraft.level != null) {
         kg.a().e(1450 + aU.a(var3));
      }
   }
}
