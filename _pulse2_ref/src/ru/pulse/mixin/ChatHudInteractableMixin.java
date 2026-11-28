package ru.pulse.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import pulse.nb;

@Mixin(
   targets = {"net/minecraft/client/gui/components/ChatComponent$DrawingFocusedGraphicsAccess"}
)
public class ChatHudInteractableMixin {
   @ModifyArg(
      method = {"handleMessage(IFLnet/minecraft/util/FormattedCharSequence;)Z"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/ActiveTextCollector;accept(Lnet/minecraft/client/gui/TextAlignment;IILnet/minecraft/client/gui/ActiveTextCollector$Parameters;Lnet/minecraft/util/FormattedCharSequence;)V"
      )},
      index = 1
   )
   private int injectChatXOffset(int var1) {
      return var1 + (int)nb.a;
   }
}
