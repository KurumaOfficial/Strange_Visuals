package ru.pulse.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.bO;
import pulse.bT;
import pulse.cr;

@Environment(EnvType.CLIENT)
@Mixin({LocalPlayer.class})
public class ClientPlayerEntityMixin {
   @Inject(
      method = {"tick"},
      at = {@At("HEAD")}
   )
   private void onTick(CallbackInfo var1) {
      bO.a.post(new cr());
   }

   @Inject(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/AbstractClientPlayer;tick()V",
         shift = Shift.BEFORE
      )}
   )
   private void onPlayerTickPre(CallbackInfo var1) {
      bO.a.post(new bT(bT.a.a));
   }

   @Inject(
      method = {"tick"},
      at = {@At("TAIL")}
   )
   private void onPlayerTickPost(CallbackInfo var1) {
      bO.a.post(new bT(bT.a.b));
   }
}
