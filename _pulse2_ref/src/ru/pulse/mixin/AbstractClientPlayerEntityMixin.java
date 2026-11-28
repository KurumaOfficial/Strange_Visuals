package ru.pulse.mixin;

import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.ClientAsset.ResourceTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerSkin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.bd;
import pulse.qV;

@Mixin({AbstractClientPlayer.class})
public abstract class AbstractClientPlayerEntityMixin {
   @Inject(
      method = {"getSkin"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void pulse$useCustomCapeTexture(CallbackInfoReturnable<PlayerSkin> var1) {
      AbstractClientPlayer var2 = (AbstractClientPlayer)this;
      PlayerSkin var3 = (PlayerSkin)var1.getReturnValue();
      PlayerSkin var4 = bd.a(var2.getGameProfile(), var3);
      Identifier var5 = qV.b(var2);
      if (var5 != null) {
         ResourceTexture var6 = new ResourceTexture(var5, var5);
         var4 = new PlayerSkin(var4.body(), var6, var4.elytra(), var4.model(), var4.secure());
      }

      if (var4 != var3) {
         var1.setReturnValue(var4);
      }
   }
}
