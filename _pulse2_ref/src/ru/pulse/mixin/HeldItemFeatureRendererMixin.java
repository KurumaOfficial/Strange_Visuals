package ru.pulse.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.bz;

@Mixin({ItemInHandLayer.class})
public abstract class HeldItemFeatureRendererMixin {
   @Inject(
      method = {"submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/ArmedEntityRenderState;FF)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$hideHeldItemDuringEmote(
      PoseStack var1, SubmitNodeCollector var2, int var3, ArmedEntityRenderState var4, float var5, float var6, CallbackInfo var7
   ) {
      if (var4 instanceof AvatarRenderState var8) {
         if (bz.a().g()) {
            Minecraft var9 = Minecraft.getInstance();
            if (var9.level != null) {
               if (var9.level.getEntity(var8.id) instanceof AbstractClientPlayer var10 && bz.a().b(var10)) {
                  var7.cancel();
               }
            }
         }
      }
   }
}
