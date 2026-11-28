package ru.pulse.mixin;

import java.util.List;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.components.ChatComponent.DisplayMode;
import net.minecraft.client.multiplayer.chat.GuiMessageSource;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.client.multiplayer.chat.GuiMessage.Line;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MessageSignature;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kC;
import pulse.nb;
import pulse.nd;

@Mixin({ChatComponent.class})
public abstract class ChatHudMixin {
   @Shadow
   @Final
   private List<Line> trimmedMessages;

   @Shadow
   protected abstract int getWidth();

   @Unique
   private boolean isChatAnimationEnabled() {
      return kC.z != null && kC.z.l() && kC.z.g.d();
   }

   @Inject(
      method = {"extractRenderState(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;)V"},
      at = {@At("HEAD")}
   )
   private void onPrivateRenderHead(@Coerce Object var1, int var2, int var3, DisplayMode var4, CallbackInfo var5) {
      nb.a = 0.0F;
      if (this.isChatAnimationEnabled()) {
         nb.a();
      }
   }

   @Inject(
      method = {"addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/multiplayer/chat/GuiMessageSource;Lnet/minecraft/client/multiplayer/chat/GuiMessageTag;)V"},
      at = {@At("TAIL")}
   )
   private void onAddMessage(CallbackInfo var1) {
      if (this.isChatAnimationEnabled()) {
         if (!this.trimmedMessages.isEmpty()) {
            int var2 = this.getWidth();
            long var3 = (long)kC.z.h.c().floatValue();
            Line var5 = this.trimmedMessages.get(0);
            if (!nb.b(var5)) {
               nb.a(var5, new nd(-var2, 0.0F, var3));
            }
         }
      }
   }

   @Inject(
      method = {"clearMessages"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onClear(boolean var1, CallbackInfo var2) {
      nb.b();
      if (kC.ax != null && kC.ax.p()) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/multiplayer/chat/GuiMessageSource;Lnet/minecraft/client/multiplayer/chat/GuiMessageTag;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$chatHelperAntiSpam(
      Component var1, @Nullable MessageSignature var2, GuiMessageSource var3, @Nullable GuiMessageTag var4, CallbackInfo var5
   ) {
      if (kC.ax != null) {
         ChatComponent var6 = (ChatComponent)this;
         if (kC.ax.a(var6, var1)) {
            var5.cancel();
         }
      }
   }
}
