package ru.pulse.mixin;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemCooldowns;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.rH;

@Mixin({ItemCooldowns.class})
public abstract class ItemCooldownManagerMixin {
   @Inject(
      method = {"addCooldown(Lnet/minecraft/resources/Identifier;I)V"},
      at = {@At("HEAD")}
   )
   private void pulse$captureDuration(Identifier var1, int var2, CallbackInfo var3) {
      rH.a(var1, var2);
   }
}
