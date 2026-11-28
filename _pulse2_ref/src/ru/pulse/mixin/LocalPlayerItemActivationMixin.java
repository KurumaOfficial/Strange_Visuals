package ru.pulse.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kC;
import pulse.mR;

@Environment(EnvType.CLIENT)
@Mixin({LocalPlayer.class})
public abstract class LocalPlayerItemActivationMixin {
   @Inject(
      method = {"displayItemActivation(Lnet/minecraft/world/item/ItemStack;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onShowFloatingItem(ItemStack var1, CallbackInfo var2) {
      mR var3 = kC.h;
      if (var3 != null && var3.s()) {
         var2.cancel();
      }
   }
}
