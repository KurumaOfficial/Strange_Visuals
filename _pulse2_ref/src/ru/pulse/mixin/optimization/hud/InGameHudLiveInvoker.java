package ru.pulse.mixin.optimization.hud;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({Hud.class})
public interface InGameHudLiveInvoker {
   @Invoker("extractCameraOverlays")
   void pulse$renderMiscOverlays(GuiGraphicsExtractor var1, DeltaTracker var2);

   @Invoker("extractCrosshair")
   void pulse$renderCrosshair(GuiGraphicsExtractor var1, DeltaTracker var2);
}
