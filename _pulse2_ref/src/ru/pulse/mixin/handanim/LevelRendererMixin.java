package ru.pulse.mixin.handanim;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.gD;
import pulse.gq;

@Mixin({LevelRenderer.class})
public class LevelRendererMixin {
   @Inject(
      method = {"submitEntities(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/state/level/LevelRenderState;Lnet/minecraft/client/renderer/SubmitNodeCollector;)V"},
      at = {@At("TAIL")}
   )
   private void handanim$renderReleasedItemParticles(PoseStack var1, LevelRenderState var2, SubmitNodeCollector var3, CallbackInfo var4) {
      if (gq.l()) {
         gD.a(Minecraft.getInstance(), var3, var1);
      }
   }
}
