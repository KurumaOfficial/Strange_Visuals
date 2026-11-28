package ru.pulse.mixin.optimization.hud;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.dg;
import pulse.nx;

@Mixin({Gui.class})
public class GameRendererHudMixin {
   @WrapOperation(
      method = {"extractRenderState(Lnet/minecraft/client/DeltaTracker;ZZ)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Hud;extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V"
      )}
   )
   private void pulse$hud(Hud var1, GuiGraphicsExtractor var2, DeltaTracker var3, Operation<Void> var4) {
      if (!nx.b()) {
         var4.call(new Object[]{var1, var2, var3});
      } else {
         if (!nx.c()) {
            nx.a((Runnable)(() -> {
               var4.call(new Object[]{var1, var2, var3});
               dg.c();
            }));
         }

         InGameHudLiveInvoker var5 = (InGameHudLiveInvoker)var1;
         var5.pulse$renderMiscOverlays(var2, var3);
         var5.pulse$renderCrosshair(var2, var3);
      }
   }
}
