package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.gui.Hud;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import pulse.jY;
import pulse.kC;
import pulse.lL;

@Mixin({Hud.class})
public class ScoreboardMixin implements jY {
   @Unique
   private static final Component PULSE_TEXT = Component.literal("127.0.0.1");

   @ModifyExpressionValue(
      method = {"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/scores/Objective;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/scores/Objective;getDisplayName()Lnet/minecraft/network/chat/Component;"
      )}
   )
   private Component hideScoreboardTitle(Component var1) {
      lL var2 = kC.ad;
      if (var2.l() && var2.d.c()) {
         if (a_ == null || a_.getCurrentServer() == null) {
            return Component.literal("127.0.0.1");
         }

         String var3 = a_.getCurrentServer().ip.toLowerCase();
         if (!var3.contains("holyworld")) {
            return PULSE_TEXT;
         }
      }

      return var1;
   }
}
