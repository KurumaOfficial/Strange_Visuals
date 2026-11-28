package ru.pulse.mixin;

import java.io.File;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.GraphicsPreset;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.server.level.ParticleStatus;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.rM;

@Mixin({Options.class})
public class GameOptionsDefaultsMixin {
   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void pulse$firstRunDefaults(Minecraft var1, File var2, CallbackInfo var3) {
      if (!new File(var2, "options.txt").exists()) {
         Options var4 = (Options)this;
         var4.renderDistance().set(6);
         var4.framerateLimit().set(260);
         var4.enableVsync().set(false);
         var4.graphicsPreset().set(GraphicsPreset.FAST);
         var4.ambientOcclusion().set(false);
         var4.cloudStatus().set(CloudStatus.OFF);
         var4.particles().set(ParticleStatus.MINIMAL);
         var4.entityShadows().set(false);
         var4.bobView().set(false);
         var4.biomeBlendRadius().set(0);
         var4.mipmapLevels().set(0);
         var4.entityDistanceScaling().set(0.5);
         var4.autoJump().set(false);
         var4.fovEffectScale().set(0.0);
         var4.screenEffectScale().set(0.0);
         rM.a();
      }
   }
}
