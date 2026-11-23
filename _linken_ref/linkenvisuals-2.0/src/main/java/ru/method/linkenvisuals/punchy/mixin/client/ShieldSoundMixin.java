package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.punchy.client.render.ShieldImpactPhysics;
import ru.method.linkenvisuals.punchy.client.state.MovementStateMachine;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;

@Mixin(SoundManager.class)
public class ShieldSoundMixin {
  public ShieldSoundMixin() {
  }

  @Inject(method = "play(Lnet/minecraft/client/sound/SoundInstance;)V", at = @At("HEAD"))
  private void punchy$onPlaySound(SoundInstance sound, CallbackInfo ci) {
    if (sound != null) {
      if (!PunchyConfig.disableArmPhysics() && !PunchyConfig.disableNativeItemPhysics()) {
        Identifier id = sound.getId();
        if (id != null && id.getPath().equals("item.shield.block")) {
          MinecraftClient mc = MinecraftClient.getInstance();
          if (mc.player != null) {
            double distSq = mc.player.squaredDistanceTo(sound.getX(), sound.getY(), sound.getZ());
            if (distSq < 4.0) {
              Arm arm = ShieldImpactPhysics.resolveImpactArm(mc.player);
              if (arm != null) {
                ShieldImpactPhysics.get().trigger(arm);
                MovementStateMachine.get().triggerShieldBlockImpact(arm);
              }
            }
          }
        }
      }
    }
  }
}
