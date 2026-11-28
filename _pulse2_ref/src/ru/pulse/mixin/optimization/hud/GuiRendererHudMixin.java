package ru.pulse.mixin.optimization.hud;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.nx;

@Mixin({GuiRenderer.class})
public class GuiRendererHudMixin {
   @WrapOperation(
      method = {"draw"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;mainRenderTarget()Lcom/mojang/blaze3d/pipeline/RenderTarget;"
      )}
   )
   private RenderTarget pulse$hudTarget(GameRenderer var1, Operation<RenderTarget> var2) {
      RenderTarget var3 = (RenderTarget)var2.call(new Object[]{var1});
      RenderTarget var4 = nx.a(var3);
      return var4 != null ? var4 : var3;
   }
}
