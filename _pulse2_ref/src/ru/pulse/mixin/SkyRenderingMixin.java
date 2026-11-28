package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.WrapWithCondition;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import net.minecraft.world.level.dimension.DimensionType.Skybox;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.bO;
import pulse.co;
import pulse.kC;
import pulse.mZ;
import pulse.pL;

@Environment(EnvType.CLIENT)
@Mixin({SkyRenderer.class})
public abstract class SkyRenderingMixin {
   @Inject(
      method = {"render(Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;Lnet/minecraft/client/renderer/state/level/SkyRenderState;)V"},
      at = {@At("HEAD")}
   )
   private void pulse$drawSkybox(GpuBufferSlice var1, SkyRenderState var2, CallbackInfo var3) {
      if (var2.skybox != Skybox.END) {
         mZ var4 = kC.k;
         if (var4 != null && var4.l()) {
            bO.a.post(new co());
         }
      }
   }

   @WrapWithCondition(
      method = {"render(Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;Lnet/minecraft/client/renderer/state/level/SkyRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SkyRenderer;renderSkyDisc(Lcom/mojang/renderpearl/api/commands/RenderPass;Lorg/joml/Vector3fc;)V"
      )}
   )
   private boolean pulse$skyDisc(SkyRenderer var1, RenderPass var2, Vector3fc var3) {
      return !pL.a();
   }
}
