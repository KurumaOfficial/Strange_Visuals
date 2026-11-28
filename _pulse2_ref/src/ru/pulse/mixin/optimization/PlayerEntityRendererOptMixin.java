package ru.pulse.mixin.optimization;

import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.nw;

@Mixin({AvatarRenderer.class})
public class PlayerEntityRendererOptMixin {
   @Inject(
      method = {"extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V"},
      at = {@At("TAIL")}
   )
   private void pulse$farSkinLayer(Avatar var1, AvatarRenderState var2, float var3, CallbackInfo var4) {
      if (nw.b(var2.distanceToCameraSq)) {
         var2.showHat = false;
         var2.showJacket = false;
         var2.showLeftPants = false;
         var2.showRightPants = false;
         var2.showLeftSleeve = false;
         var2.showRightSleeve = false;
         var2.showCape = false;
      }
   }
}
