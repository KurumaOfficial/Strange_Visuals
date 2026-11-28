package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.LoadingOverlay;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import pulse.iK;
import pulse.ka;

@Mixin({LoadingOverlay.class})
public abstract class SplashOverlayMixin implements ka {
   @Shadow
   private long fadeInStart;
   @Shadow
   private long fadeOutStart;

   @Shadow
   private void extractProgressBar(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, float var6) {
      throw new AssertionError();
   }

   @WrapWithCondition(
      method = {"extractRenderState"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V"
      )}
   )
   private boolean pulse$noVanillaBackground(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6) {
      return !iK.a;
   }

   @WrapWithCondition(
      method = {"extractRenderState"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blit(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIFFIIIIIII)V"
      )}
   )
   private boolean pulse$noVanillaLogo(
      GuiGraphicsExtractor var1,
      RenderPipeline var2,
      Identifier var3,
      int var4,
      int var5,
      float var6,
      float var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14
   ) {
      return !iK.a;
   }

   @WrapWithCondition(
      method = {"extractRenderState"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/LoadingOverlay;extractProgressBar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIF)V"
      )}
   )
   private boolean pulse$noVanillaProgressBar(LoadingOverlay var1, GuiGraphicsExtractor var2, int var3, int var4, int var5, int var6, float var7) {
      return !iK.a;
   }

   @Override
   public long pulse$reloadStartTime() {
      return this.fadeInStart;
   }

   @Override
   public long pulse$reloadCompleteTime() {
      return this.fadeOutStart;
   }
}
