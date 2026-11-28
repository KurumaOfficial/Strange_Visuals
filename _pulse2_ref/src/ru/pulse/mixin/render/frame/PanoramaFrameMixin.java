package ru.pulse.mixin.render.frame;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.Panorama;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.client.renderer.state.gui.PanoramaRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.oA;
import pulse.oz;

@Mixin({Panorama.class})
public abstract class PanoramaFrameMixin {
   @WrapOperation(
      method = {"extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;II)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/state/gui/GuiRenderState;panoramaRenderState:Lnet/minecraft/client/renderer/state/gui/PanoramaRenderState;",
         opcode = 181
      )}
   )
   private void pulse$drawPanoramaNow(GuiRenderState var1, PanoramaRenderState var2, Operation<Void> var3) {
      if (oA.a() && var2 != null) {
         oz.a(var2.spin());
      } else {
         var3.call(new Object[]{var1, var2});
      }
   }
}
