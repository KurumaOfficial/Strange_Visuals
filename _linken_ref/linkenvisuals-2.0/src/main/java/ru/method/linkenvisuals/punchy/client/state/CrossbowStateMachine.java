package ru.method.linkenvisuals.punchy.client.state;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import ru.method.linkenvisuals.punchy.client.animation.ItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public class CrossbowStateMachine {
  private boolean wasUsing;
  private AnimationClip activeClip;
  private boolean lastChargedMain;
  private boolean lastChargedOff;
  private boolean lastUseDown;
  private boolean suppressChargeLoop;

  public CrossbowStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      if (!HandEquipStateMachine.isEquipInProgress()) {
        ItemStack usingStack = client.player.getActiveItem();
        boolean isCrossbow = usingStack.getItem() instanceof CrossbowItem;
        boolean charged = isCrossbow && CrossbowItem.isCharged(usingStack);
        boolean autoCharged = false;
        if (isCrossbow && client.player.isUsingItem()) {
          int chargeDuration = CrossbowItem.getPullTime(usingStack, client.player);
          if (chargeDuration > 0) {
            int elapsed = usingStack.getMaxUseTime(client.player) - client.player.getItemUseTimeLeft();
            if (elapsed >= chargeDuration) {
              charged = true;
              autoCharged = true;
              this.suppressChargeLoop = true;
            }
          }
        }

        boolean useDown = client.options != null && client.options.useKey.isPressed();
        boolean usingCrossbow = client.player.isUsingItem() && isCrossbow && useDown && !charged;
        Hand usedHand = client.player.getActiveHand();
        if (usingCrossbow && PunchyAnimationManager.isHandBlacklisted(client, usedHand)) {
          if (this.wasUsing && !autoCharged) {
            PunchyAnimationManager.POSE_HANDLER.setLooping(false);
            PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
            this.activeClip = null;
            PunchyAnimationManager.clearSourceHand();
          }

          this.suppressChargeLoop = false;
          this.wasUsing = false;
          this.lastUseDown = useDown;
        } else if (!usingCrossbow || !HandEquipStateMachine.isEquipInProgress() || HandEquipStateMachine.abortEquipForAction(client, usedHand)) {
          if (!useDown || !isCrossbow) {
            this.suppressChargeLoop = false;
          }

          boolean click = useDown && !this.lastUseDown;
          if (this.suppressChargeLoop) {
            usingCrossbow = false;
          }

          if (usingCrossbow) {
            ItemAnimationManager.setPersistentType(client.player.getActiveHand(), "useItem", true, true);
            if (!this.wasUsing || !PunchyAnimationManager.POSE_HANDLER.isPlaying() || this.activeClip == null) {
              this.playCrossbow(client, client.player.getActiveHand());
            }
          } else if (this.wasUsing && !autoCharged) {
            ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "useItem");
            ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "useItem");
            PunchyAnimationManager.POSE_HANDLER.setLooping(false);
            PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
            this.activeClip = null;
            PunchyAnimationManager.clearSourceHand();
          } else {
            ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "useItem");
            ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "useItem");
          }

          if (click) {
            this.handleImmediateShot(client);
          }

          this.handleShot(client, useDown || this.lastUseDown);
          this.wasUsing = usingCrossbow && !autoCharged;
          this.lastUseDown = useDown;
        }
      }
    }
  }

  private void playCrossbow(MinecraftClient client, Hand hand) {
    AnimationClip clip = this.resolveCrossbowClip(client, hand);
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
      boolean loop = !hold;
      if (client.player != null) {
        ItemStack stack = client.player.getActiveItem();
        if (stack.getItem() instanceof CrossbowItem) {
          int chargeTicks = CrossbowItem.getPullTime(stack, client.player);
          if (chargeTicks > 0) {
            float chargeSeconds = chargeTicks / 20.0F;
            loop = clip.getLength() < chargeSeconds;
          }
        }
      }

      PunchyAnimationManager.POSE_HANDLER.setLooping(loop);
      float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
      boolean skipBlendIn = CustomAnimationResolver.shouldSkipBlendInOnIdlePose();
      PunchyAnimationManager.POSE_HANDLER.play(clip, speedMultiplier, skipBlendIn, hold);
      this.activeClip = clip;
    }
  }

  private AnimationClip resolveCrossbowClip(MinecraftClient client, Hand hand) {
    if (client != null && client.player != null) {
      ItemStack stack = client.player.getStackInHand(hand);
      PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "use_crossbow");
      CustomAnimationResolver.ClipLookup lookup = CustomAnimationResolver.resolveNamedOrTypeFallback(stack, "use_crossbow", entry, client, hand);
      if (lookup.clip() != null) {
        return lookup.clip();
      }
    }

    return PunchyAnimationManager.resolveHandedClip("use_crossbow", client, hand);
  }

  private void handleShot(MinecraftClient client, boolean shouldFire) {
    if (client != null && client.player != null) {
      ItemStack mainStack = client.player.getMainHandStack();
      ItemStack offStack = client.player.getOffHandStack();
      boolean mainCharged = mainStack.getItem() instanceof CrossbowItem && CrossbowItem.isCharged(mainStack);
      boolean offCharged = offStack.getItem() instanceof CrossbowItem && CrossbowItem.isCharged(offStack);
      if (shouldFire && this.lastChargedMain && !mainCharged) {
        this.playShot(client, Hand.MAIN_HAND);
      }

      if (shouldFire && this.lastChargedOff && !offCharged) {
        this.playShot(client, Hand.OFF_HAND);
      }

      this.lastChargedMain = mainCharged;
      this.lastChargedOff = offCharged;
    }
  }

  private void handleImmediateShot(MinecraftClient client) {
    if (client != null && client.player != null) {
      ItemStack mainStack = client.player.getMainHandStack();
      ItemStack offStack = client.player.getOffHandStack();
      boolean mainCharged = mainStack.getItem() instanceof CrossbowItem && CrossbowItem.isCharged(mainStack);
      boolean offCharged = offStack.getItem() instanceof CrossbowItem && CrossbowItem.isCharged(offStack);
      if (mainCharged) {
        this.playShot(client, Hand.MAIN_HAND);
        this.lastChargedMain = false;
      } else {
        if (offCharged) {
          this.playShot(client, Hand.OFF_HAND);
          this.lastChargedOff = false;
        }
      }
    }
  }

  private void playShot(MinecraftClient client, Hand hand) {
    AnimationClip clip = null;
    if (client != null && client.player != null) {
      ItemStack stack = client.player.getStackInHand(hand);
      PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "use_crossbow_shot");
      CustomAnimationResolver.ClipLookup lookup = CustomAnimationResolver.resolveNamedOrTypeFallback(stack, "use_crossbow_shot", entry, client, hand);
      clip = lookup.clip();
    }

    if (clip == null) {
      clip = PunchyAnimationManager.resolveHandedClip("use_crossbow_shot", client, hand);
    }

    if (clip != null) {
      if (PunchyAnimationManager.POSE_HANDLER.getCurrentClip() != clip || !PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
        PunchyAnimationManager.setSourceHand(client, hand);
        boolean dualHanded = PunchyAnimationManager.isDualHandedActive(client, clip, 0.0F);
        if (dualHanded) {
          PunchyAnimationManager.POSE_HANDLER.setActiveArm(null);
        } else {
          Arm arm = PunchyAnimationManager.getUseArm(client, hand);
          PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
        }

        PunchyAnimationManager.POSE_HANDLER.setLooping(false);
        float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
        PunchyAnimationManager.POSE_HANDLER.play(clip, speedMultiplier, true, false);
      }
    }
  }
}
