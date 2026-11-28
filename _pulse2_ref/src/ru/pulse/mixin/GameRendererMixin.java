package ru.pulse.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kC;
import pulse.mR;
import pulse.mu;
import pulse.nZ;
import pulse.pk;

@Environment(EnvType.CLIENT)
@Mixin({GameRenderer.class})
public abstract class GameRendererMixin {
   @Shadow
   @Final
   private FogRenderer fogRenderer;

   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   private void pulse$installPostEffects(CallbackInfo var1) {
      nZ.a();
   }

   @Inject(
      method = {"bobHurt(Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onTiltViewWhenHurt(CameraRenderState var1, PoseStack var2, CallbackInfo var3) {
      pk.a(var2);
      mR var4 = kC.h;
      if (var4 != null && var4.q()) {
         var3.cancel();
      }
   }

   @ModifyArg(
      method = {"render3dHud(Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lnet/minecraft/client/renderer/state/level/PlayerRenderState;Lnet/minecraft/client/renderer/state/OptionsRenderState;Z)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/Projection;setupPerspective(FFFFF)V"
      )},
      index = 3
   )
   private float pulse$aspectHandProjection(float var1, float var2, float var3, float var4, float var5) {
      mu var6 = kC.g;
      return var6 != null && var6.l() ? var6.p() * var5 : var4;
   }
}
