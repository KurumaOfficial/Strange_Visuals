package ru.method.linkenvisuals.punchy.client.state;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.BowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import ru.method.linkenvisuals.punchy.client.animation.ItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public class BowStateMachine {
  private boolean wasUsing;
  private AnimationClip activeClip;
  private Hand lastUsedHand;

  public BowStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      ItemStack usingStack = client.player.getActiveItem();
      boolean isBow = usingStack.getItem() instanceof BowItem;
      boolean useDown = client.options != null && client.options.useKey.isPressed();
      boolean usingBow = client.player.isUsingItem() && isBow && useDown;
      Hand usedHand = client.player.getActiveHand();
      if (usingBow && PunchyAnimationManager.isHandBlacklisted(client, usedHand)) {
        if (this.wasUsing) {
          PunchyAnimationManager.POSE_HANDLER.setLooping(false);
          PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
          this.activeClip = null;
          PunchyAnimationManager.clearSourceHand();
        }

        this.wasUsing = false;
      } else if (!usingBow || !HandEquipStateMachine.isEquipInProgress() || HandEquipStateMachine.abortEquipForAction(client, usedHand)) {
        if (usingBow) {
          ItemAnimationManager.setPersistentType(usedHand, "useItem", true, true);
          if (this.wasUsing && this.lastUsedHand != null && this.lastUsedHand != usedHand) {
            PunchyAnimationManager.POSE_HANDLER.setLooping(false);
            PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
            this.activeClip = null;
            PunchyAnimationManager.clearSourceHand();
            HandEquipStateMachine.requestRenderedSync();
          }

          if (!this.wasUsing || this.lastUsedHand != usedHand || !PunchyAnimationManager.POSE_HANDLER.isPlaying() || this.activeClip == null) {
            this.playBow(client, usedHand, usingStack);
          }
        } else if (this.wasUsing) {
          ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "useItem");
          ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "useItem");
          PunchyAnimationManager.POSE_HANDLER.setLooping(false);
          PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
          this.activeClip = null;
          PunchyAnimationManager.clearSourceHand();
          this.lastUsedHand = null;
        } else {
          ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "useItem");
          ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "useItem");
        }

        this.wasUsing = usingBow;
        this.lastUsedHand = usingBow ? usedHand : null;
      }
    }
  }

  private void playBow(MinecraftClient client, Hand hand, ItemStack usingStack) {
    AnimationClip clip = this.resolveBowClip(client, hand, usingStack);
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
      boolean skipBlendIn = CustomAnimationResolver.shouldSkipBlendInOnIdlePose();
      PunchyAnimationManager.POSE_HANDLER.play(clip, speedMultiplier, skipBlendIn, hold);
      this.activeClip = clip;
    }
  }

  private AnimationClip resolveBowClip(MinecraftClient client, Hand hand, ItemStack usingStack) {
    PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(usingStack, "use_bow");
    CustomAnimationResolver.ClipLookup lookup = CustomAnimationResolver.resolveNamedOrTypeFallback(usingStack, "use_bow", entry, client, hand);
    if (lookup.clip() != null) {
      return lookup.clip();
    } else {
      String preferredOption = PunchyTuningConfig.getMixPreferredOptionForStack(usingStack);
      return PunchyAnimationManager.resolveHandedClip("use_bow", client, hand, preferredOption);
    }
  }
}
