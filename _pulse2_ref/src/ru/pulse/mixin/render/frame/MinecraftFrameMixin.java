package ru.pulse.mixin.render.frame;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.oC;
import pulse.oz;

@Mixin({Minecraft.class})
public abstract class MinecraftFrameMixin {
   @Inject(
      method = {"renderFrame(Z)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/api/device/GpuSurface;blitFromTexture(Lcom/mojang/renderpearl/api/commands/CommandEncoder;Lcom/mojang/renderpearl/api/textures/GpuTextureView;)V"
      )}
   )
   private void pulse$beforePresent(boolean var1, CallbackInfo var2) {
      oz.a(oC.n);
   }
}
