package ru.method.linkenvisuals.punchy.client.state;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.Hand;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;

public class FireStateMachine {
  private static final float FIRE_ANIM_SECONDS = 1.7713F;
  private static final int FIRE_ANIM_TICKS = Math.round(35.426F);
  private boolean wasOnFire;
  private boolean playedThisFire;

  public FireStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      if (!HandEquipStateMachine.isEquipInProgress()) {
        ClientPlayerEntity player = client.player;
        boolean onFire = player.isOnFire();
        if (onFire) {
          if (!this.wasOnFire) {
            this.playedThisFire = false;
          }
        } else if (this.wasOnFire && !this.playedThisFire) {
          this.triggerPutOut();
          this.playedThisFire = true;
        }

        this.wasOnFire = onFire;
      }
    }
  }

  private void triggerPutOut() {
    AnimationClip clip = PunchyAnimationManager.PUT_OUT_FIRE_CLIP;
    if (clip != null) {
      if (PunchyAnimationManager.POSE_HANDLER.getCurrentClip() != clip || !PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
        float speedMultiplier = 1.0F / Math.max(0.01F, PunchyAnimationManager.ANIMATION_SPEED);
        MinecraftClient client = MinecraftClient.getInstance();
        PunchyAnimationManager.setSourceHand(client, Hand.MAIN_HAND);
        PunchyAnimationManager.POSE_HANDLER.setActiveArm(PunchyAnimationManager.getUseArm(client, Hand.MAIN_HAND));
        PunchyAnimationManager.POSE_HANDLER.setLooping(false);
        boolean skipBlendIn = CustomAnimationResolver.shouldSkipBlendInOnIdlePose();
        PunchyAnimationManager.POSE_HANDLER.play(clip, speedMultiplier, skipBlendIn, false);
      }
    }
  }
}
