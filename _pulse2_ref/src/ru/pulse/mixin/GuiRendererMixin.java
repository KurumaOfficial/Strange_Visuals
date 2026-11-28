package ru.pulse.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import net.minecraft.client.gui.render.GuiItemAtlas;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.lV;

@Mixin({GuiItemAtlas.class})
public abstract class GuiRendererMixin {
   @Shadow
   @Final
   private SubmitNodeStorage submitNodeStorage;
   @Shadow
   @Final
   private FeatureRenderDispatcher featureRenderDispatcher;
   @Shadow
   @Final
   private GpuTextureView textureView;
   @Shadow
   @Final
   private GpuTextureView depthTextureView;
   @Shadow
   @Final
   private PoseStack poseStack;

   @Inject(
      method = {"drawToSlot(IIZLnet/minecraft/client/renderer/item/ItemStackRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher;prepareFrame(Lnet/minecraft/client/renderer/SubmitNodeStorage;)Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;"
      )}
   )
   private void pulse$renderSpawnerMob(int var1, int var2, boolean var3, ItemStackRenderState var4, CallbackInfo var5) {
      lV.a(var4, this.poseStack, this.submitNodeStorage, this.featureRenderDispatcher, this.textureView, this.depthTextureView);
   }

   @Inject(
      method = {"drawToSlot(IIZLnet/minecraft/client/renderer/item/ItemStackRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;disableScissorForRenderTypeDraws()V"
      )}
   )
   private void pulse$restoreItemLighting(int var1, int var2, boolean var3, ItemStackRenderState var4, CallbackInfo var5) {
      lV.a(var4);
   }
}
