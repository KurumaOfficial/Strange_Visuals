package ru.pulse.mixin;

import net.minecraft.client.GameNarrator;
import net.minecraft.client.NarratorStatus;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({GameNarrator.class})
public class NarratorManagerMixin {
   @Inject(
      method = {"sayChatQueued"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$disableNarrateChatMessage(Component var1, CallbackInfo var2) {
      var2.cancel();
   }

   @Inject(
      method = {"saySystemChatQueued"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$disableNarrate(Component var1, CallbackInfo var2) {
      var2.cancel();
   }

   @Inject(
      method = {"saySystemQueued"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$disableNarrateSystemMessage(Component var1, CallbackInfo var2) {
      var2.cancel();
   }

   @Inject(
      method = {"saySystemNow(Lnet/minecraft/network/chat/Component;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$disableNarrateSystemImmediately(Component var1, CallbackInfo var2) {
      var2.cancel();
   }

   @Inject(
      method = {"saySystemNow(Ljava/lang/String;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$disableNarrateSystemImmediately(String var1, CallbackInfo var2) {
      var2.cancel();
   }

   @Inject(
      method = {"updateNarratorStatus"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$disableModeChangeToast(NarratorStatus var1, CallbackInfo var2) {
      var2.cancel();
   }

   @Inject(
      method = {"isActive"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$forceInactive(CallbackInfoReturnable<Boolean> var1) {
      var1.setReturnValue(false);
   }

   @Inject(
      method = {"clear"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$disableClear(CallbackInfo var1) {
      var1.cancel();
   }

   @Inject(
      method = {"checkStatus"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$disableLibraryCheck(boolean var1, CallbackInfo var2) {
      var2.cancel();
   }
}
