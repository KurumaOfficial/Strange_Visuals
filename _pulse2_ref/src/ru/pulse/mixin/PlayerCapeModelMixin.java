package ru.pulse.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.player.PlayerCapeModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.bK;
import pulse.bz;

@Mixin({PlayerCapeModel.class})
public abstract class PlayerCapeModelMixin {
   @Inject(
      method = {"setupAnim(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V"},
      at = {@At("TAIL")}
   )
   private void pulse$followBobjBody(AvatarRenderState var1, CallbackInfo var2) {
      if (bz.a().h()) {
         Minecraft var3 = Minecraft.getInstance();
         if (var3.level != null) {
            if (var3.level.getEntity(var1.id) instanceof AbstractClientPlayer var4) {
               bz.a var6 = bz.a().c(var4);
               if (var6 != null) {
                  bK.a(((HumanoidModel)this).body, var6);
               }
            }
         }
      }
   }
}
