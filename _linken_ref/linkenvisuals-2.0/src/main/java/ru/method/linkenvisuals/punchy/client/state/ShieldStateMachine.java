package ru.method.linkenvisuals.punchy.client.state;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShieldItem;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public class ShieldStateMachine {
  private boolean wasUsing;
  private AnimationClip activeClip;
  private Hand lastShieldHand;

  public ShieldStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      ItemStack usingStack = client.player.getActiveItem();
      boolean isShield = usingStack.getItem() instanceof ShieldItem;
      Hand usedHand = client.player.isUsingItem() ? client.player.getActiveHand() : this.lastShieldHand;
      boolean visualHold = false;
      boolean usingShield = client.player.isUsingItem() && isShield;
      if (usingShield) {
        this.lastShieldHand = usedHand;
      } else if (this.wasUsing && this.shouldKeepShieldVisualHold(client)) {
        usedHand = this.lastShieldHand;
        usingShield = true;
        visualHold = true;
      }

      if (usingShield && PunchyAnimationManager.isHandBlacklisted(client, usedHand)) {
        if (this.wasUsing) {
          PunchyAnimationManager.POSE_HANDLER.setLooping(false);
          PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
          PunchyAnimationManager.clearSourceHand();
          this.activeClip = null;
        }

        this.wasUsing = false;
        this.lastShieldHand = null;
      } else if (!usingShield
        || visualHold
        || !HandEquipStateMachine.isEquipInProgress()
        || HandEquipStateMachine.isOppositeShieldEquipInProgress(usedHand)
        || HandEquipStateMachine.abortEquipForAction(client, usedHand)) {
        if (usingShield) {
          if (!this.wasUsing || !PunchyAnimationManager.POSE_HANDLER.isPlaying() || this.activeClip == null) {
            this.playShield(client, usedHand);
          }
        } else if (this.wasUsing) {
          PunchyAnimationManager.POSE_HANDLER.setLooping(false);
          PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
          PunchyAnimationManager.clearSourceHand();
          this.activeClip = null;
          this.lastShieldHand = null;
        }

        this.wasUsing = usingShield;
      }
    }
  }

  private boolean shouldKeepShieldVisualHold(MinecraftClient client) {
    if (client == null || client.player == null || client.options == null || this.lastShieldHand == null) {
      return false;
    } else if (!client.options.useKey.isPressed()) {
      return false;
    } else {
      ItemStack stack = client.player.getStackInHand(this.lastShieldHand);
      return stack != null && stack.getItem() instanceof ShieldItem;
    }
  }

  private void playShield(MinecraftClient client, Hand hand) {
    AnimationClip clip = this.resolveShieldClip(client, hand);
    if (clip != null) {
      PunchyAnimationManager.setSourceHand(client, hand);
      boolean dualHanded = PunchyAnimationManager.isDualHandedActive(client, clip, 0.0F);
      if (dualHanded) {
        PunchyAnimationManager.POSE_HANDLER.setActiveArm(null);
      } else {
        Arm arm = PunchyAnimationManager.getUseArm(client, hand);
        PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
      }

      boolean hold = clip.isHoldOnLastFrame();
      PunchyAnimationManager.POSE_HANDLER.setLooping(!hold);
      float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
      PunchyAnimationManager.POSE_HANDLER.play(clip, speedMultiplier, true, hold);
      this.activeClip = clip;
    }
  }

  private AnimationClip resolveShieldClip(MinecraftClient client, Hand hand) {
    if (client != null && client.player != null) {
      ItemStack stack = client.player.getStackInHand(hand);
      PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "use_shield");
      CustomAnimationResolver.ClipLookup lookup = CustomAnimationResolver.resolveNamedOrTypeFallback(stack, "use_shield", entry, client, hand);
      if (lookup.clip() != null) {
        return lookup.clip();
      }
    }

    return PunchyAnimationManager.resolveHandedClip("use_shield", client, hand);
  }
}
