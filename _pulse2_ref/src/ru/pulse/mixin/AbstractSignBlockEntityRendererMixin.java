package ru.pulse.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.AbstractSignRenderer;
import net.minecraft.client.renderer.blockentity.state.SignRenderState;
import net.minecraft.world.level.block.entity.SignText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kC;

@Mixin({AbstractSignRenderer.class})
public abstract class AbstractSignBlockEntityRendererMixin {
   @Inject(
      method = {"submitSignText(Lnet/minecraft/client/renderer/blockentity/state/SignRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/world/level/block/entity/SignText;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$skipFarSignText(SignRenderState var1, PoseStack var2, SubmitNodeCollector var3, SignText var4, CallbackInfo var5) {
      if (kC.aC.a(var1.blockPos)) {
         var5.cancel();
      }
   }
}
