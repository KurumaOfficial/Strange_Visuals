package ru.pulse.mixin;

import net.minecraft.client.multiplayer.chat.GuiMessage.Line;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kC;
import pulse.nb;
import pulse.nd;

@Mixin(
   targets = {"net/minecraft/client/gui/components/ChatComponent$1"}
)
public class ChatHudLineConsumerMixin {
   @Inject(
      method = {"accept(Lnet/minecraft/client/multiplayer/chat/GuiMessage$Line;IF)V"},
      at = {@At("HEAD")}
   )
   private void onAcceptHead(Line var1, int var2, float var3, CallbackInfo var4) {
      if (kC.z != null && kC.z.l() && kC.z.g.d()) {
         nd var5 = nb.a(var1);
         nb.a = var5 != null ? var5.b() : 0.0F;
      } else {
         nb.a = 0.0F;
      }
   }
}
