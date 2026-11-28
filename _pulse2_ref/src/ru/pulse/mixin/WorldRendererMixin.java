package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.framegraph.FrameGraphBuilder;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.PostChain.TargetBundle;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kC;
import pulse.pN;
import pulse.sd;

@Environment(EnvType.CLIENT)
@Mixin({LevelRenderer.class})
public abstract class WorldRendererMixin {
   @Inject(
      method = {"render(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;Lorg/joml/Vector4f;ZZ)V"},
      at = {@At("HEAD")}
   )
   private void pulse$fogColor(
      GraphicsResourceAllocator var1, boolean var2, CameraRenderState var3, GpuBufferSlice var4, Vector4f var5, boolean var6, boolean var7, CallbackInfo var8
   ) {
      kC.x.a(var5.x, var5.y, var5.z);
      sd.a();
   }

   @WrapOperation(
      method = {"render(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;Lorg/joml/Vector4f;ZZ)V"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/renderer/PostChain;addToFrame(Lcom/mojang/blaze3d/framegraph/FrameGraphBuilder;IILnet/minecraft/client/renderer/PostChain$TargetBundle;)V"
      )}
   )
   private void pulse$skipVanillaOutlinePostEffect(PostChain var1, FrameGraphBuilder var2, int var3, int var4, TargetBundle var5, Operation<Void> var6) {
      if (!pN.c()) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      }
   }

   @Inject(
      method = {"blitEntityOutline()V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$skipVanillaOutlineBlit(CallbackInfo var1) {
      if (pN.d()) {
         var1.cancel();
      }
   }
}
