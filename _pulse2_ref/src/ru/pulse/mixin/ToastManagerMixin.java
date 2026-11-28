package ru.pulse.mixin;

import java.util.Deque;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.toasts.Toast;
import net.minecraft.client.gui.components.toasts.ToastManager;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kC;

@Mixin({ToastManager.class})
public class ToastManagerMixin {
   @Shadow
   @Final
   private List<?> visibleToasts;
   @Shadow
   @Final
   private Deque<Toast> queued;

   @Inject(
      method = {"extractRenderState"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$skipEmptyDraw(GuiGraphicsExtractor var1, CallbackInfo var2) {
      if (this.visibleToasts.isEmpty() && this.queued.isEmpty() && kC.aC.s()) {
         var2.cancel();
      }
   }
}
