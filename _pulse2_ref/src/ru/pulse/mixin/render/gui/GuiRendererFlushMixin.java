package ru.pulse.mixin.render.gui;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.StagedVertexBuffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.dg;

@Mixin({GuiRenderer.class})
public abstract class GuiRendererFlushMixin {
   @Unique
   private boolean pulse$cleanupDeferred;

   @WrapOperation(
      method = {"render()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/StagedVertexBuffer;endFrame()V"
      )}
   )
   private void pulse$poolsEndFrame(StagedVertexBuffer var1, Operation<Void> var2) {
      this.pulse$cleanupDeferred = dg.e();
      if (!this.pulse$cleanupDeferred) {
         var2.call(new Object[]{var1});
      }
   }

   @Inject(
      method = {"clearUnusedOversizedItemRenderers()V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$oversizedCleanup(CallbackInfo var1) {
      if (this.pulse$cleanupDeferred) {
         this.pulse$cleanupDeferred = false;
         var1.cancel();
      }
   }
}
