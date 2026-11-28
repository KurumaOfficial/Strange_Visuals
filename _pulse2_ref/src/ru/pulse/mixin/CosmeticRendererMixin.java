package ru.pulse.mixin;

import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.bI;
import pulse.br;

@Mixin({AvatarRenderer.class})
public abstract class CosmeticRendererMixin extends LivingEntityRenderer<AbstractClientPlayer, AvatarRenderState, PlayerModel> {
   public CosmeticRendererMixin(Context var1, PlayerModel var2, float var3) {
      super(var1, var2, var3);
   }

   @Inject(
      method = {"<init>(Lnet/minecraft/client/renderer/entity/EntityRendererProvider$Context;Z)V"},
      at = {@At("RETURN")}
   )
   private void pulse$addCosmeticFeature(Context var1, boolean var2, CallbackInfo var3) {
      this.addLayer(new bI(this));
      this.addLayer(new br(this));
   }
}
