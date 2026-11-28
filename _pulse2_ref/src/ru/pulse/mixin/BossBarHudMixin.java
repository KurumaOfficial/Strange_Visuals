package ru.pulse.mixin;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.BossHealthOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.jo;
import pulse.jr;
import pulse.kC;
import pulse.mR;

@Mixin({BossHealthOverlay.class})
public class BossBarHudMixin {
   @Unique
   private boolean pulseBossBarMatrixPushed = false;

   @Inject(
      method = {"extractRenderState"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRender(GuiGraphicsExtractor var1, CallbackInfo var2) {
      mR var3 = kC.h;
      if (var3 != null && var3.u()) {
         var2.cancel();
      } else if (jo.b()) {
         var2.cancel();
      } else {
         jr var4 = jr.C();
         if (var4 != null && var4.E()) {
            var1.pose().pushMatrix();
            var4.a(var1.pose());
            this.pulseBossBarMatrixPushed = true;
         }
      }
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("RETURN")}
   )
   private void afterRender(GuiGraphicsExtractor var1, CallbackInfo var2) {
      if (this.pulseBossBarMatrixPushed) {
         var1.pose().popMatrix();
         this.pulseBossBarMatrixPushed = false;
      }
   }
}
