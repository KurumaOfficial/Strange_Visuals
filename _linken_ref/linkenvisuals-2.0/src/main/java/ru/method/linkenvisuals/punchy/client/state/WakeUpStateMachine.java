package ru.method.linkenvisuals.punchy.client.state;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Hand;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;

public class WakeUpStateMachine {
  private boolean wasSleeping;

  public WakeUpStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      boolean sleeping = client.player.isSleeping();
      if (sleeping) {
        this.wasSleeping = true;
      } else {
        if (this.wasSleeping) {
          this.wasSleeping = false;
          this.triggerWakeUp();
        }
      }
    } else {
      this.wasSleeping = false;
    }
  }

  private void triggerWakeUp() {
    AnimationClip clip = PunchyAnimationManager.WAKE_UP_CLIP;
    if (clip != null) {
      AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      if (!PunchyAnimationManager.POSE_HANDLER.isPlaying() || current == null || PunchyAnimationManager.isClipNamed(current, "wake_up")) {
        MinecraftClient client = MinecraftClient.getInstance();
        PunchyAnimationManager.setSourceHand(client, Hand.MAIN_HAND);
        PunchyAnimationManager.POSE_HANDLER.setActiveArm(PunchyAnimationManager.getUseArm(client, Hand.MAIN_HAND));
        PunchyAnimationManager.POSE_HANDLER.setLooping(false);
        float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
        boolean skipBlendIn = CustomAnimationResolver.shouldSkipBlendInOnIdlePose();
        PunchyAnimationManager.POSE_HANDLER.play(clip, speedMultiplier, skipBlendIn, false);
      }
    }
  }
}
