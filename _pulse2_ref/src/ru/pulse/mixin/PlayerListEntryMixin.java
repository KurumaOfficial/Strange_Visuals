package ru.pulse.mixin;

import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.entity.player.PlayerSkin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.bd;

@Mixin({PlayerInfo.class})
public abstract class PlayerListEntryMixin {
   @Inject(
      method = {"getSkin"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void pulse$usePulseSkin(CallbackInfoReturnable<PlayerSkin> var1) {
      PlayerSkin var2 = (PlayerSkin)var1.getReturnValue();
      PlayerSkin var3 = bd.a(((PlayerInfo)this).getProfile(), var2);
      if (var3 != var2) {
         var1.setReturnValue(var3);
      }
   }
}
