package ru.pulse.mixin;

import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kC;
import pulse.lL;
import pulse.rI;

@Environment(EnvType.CLIENT)
@Mixin({DebugScreenOverlay.class})
public class DebugHudMixin {
   @Inject(
      method = {"logFrameDuration"},
      at = {@At("HEAD")}
   )
   private void pulse$benchFrame(long var1, CallbackInfo var3) {
      rI.a(var1);
   }

   @Inject(
      method = {"extractLines"},
      at = {@At("HEAD")}
   )
   private void pulse$filterStreamerCoords(GuiGraphicsExtractor var1, List<String> var2, boolean var3, int var4, CallbackInfo var5) {
      lL var6 = kC.ad;
      if (var6 != null && var6.l() && var6.g.d()) {
         if (var3) {
            var2.removeIf(var0 -> var0.contains("XYZ:") || var0.contains("Block:") || var0.contains("Chunk:") || var0.contains("Facing:"));
         } else {
            var2.removeIf(var0 -> var0.contains("Targeted Block:") || var0.contains("Targeted Fluid:") || var0.contains("Targeted Entity"));
         }
      }
   }
}
