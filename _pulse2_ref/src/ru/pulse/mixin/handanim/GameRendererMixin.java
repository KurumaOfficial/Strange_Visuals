package ru.pulse.mixin.handanim;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.level.CameraEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.hh;
import pulse.nT;

@Mixin({GameRenderer.class})
public class GameRendererMixin {
   @Inject(
      method = {"bobView(Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void handanim$disableViewBobDuringSprint(CameraRenderState var1, PoseStack var2, CallbackInfo var3) {
      CameraEntityRenderState var4 = var1.entityRenderState;
      if (var4 != null && var4.isPlayer) {
         hh.a(var4.backwardsInterpolatedWalkDistance, var4.bob);
      }
   }

   @Inject(
      method = {"renderItemInHand(Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lnet/minecraft/client/renderer/state/level/PlayerRenderState;Lcom/mojang/renderpearl/api/textures/GpuTextureView;)V"},
      at = {@At("HEAD")}
   )
   private void pulse$captureHandDepth(CameraRenderState var1, PlayerRenderState var2, GpuTextureView var3, CallbackInfo var4) {
      nT.a(var3);
   }
}
