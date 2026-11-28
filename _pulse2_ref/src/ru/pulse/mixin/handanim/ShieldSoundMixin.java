package ru.pulse.mixin.handanim;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.SoundEngine.PlayResult;
import net.minecraft.world.entity.HumanoidArm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.gq;
import pulse.hW;
import pulse.hq;

@Mixin({SoundManager.class})
public class ShieldSoundMixin {
   @Inject(
      method = {"play(Lnet/minecraft/client/resources/sounds/SoundInstance;)Lnet/minecraft/client/sounds/SoundEngine$PlayResult;"},
      at = {@At("HEAD")}
   )
   private void handanim$onPlaySound(SoundInstance var1, CallbackInfoReturnable<PlayResult> var2) {
      if (gq.l() && !gq.n() && !gq.o() && var1 != null && var1.getIdentifier().getPath().equals("item.shield.block")) {
         Minecraft var3 = Minecraft.getInstance();
         if (var3.player != null) {
            double var4 = var3.player.distanceToSqr(var1.getX(), var1.getY(), var1.getZ());
            if (var4 < 4.0) {
               HumanoidArm var6 = hq.b(var3.player);
               if (var6 != null) {
                  hq.a().a(var6);
                  hW.a().b(var6);
               }
            }
         }
      }
   }
}
