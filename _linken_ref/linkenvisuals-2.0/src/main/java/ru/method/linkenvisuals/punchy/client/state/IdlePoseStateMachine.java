package ru.method.linkenvisuals.punchy.client.state;

import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import ru.method.linkenvisuals.punchy.client.animation.ItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.PoseHandler;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public final class IdlePoseStateMachine {
  private static final float IDLE_RETURN_BLEND_SECONDS = 0.27F;
  private String activeIdleClipName = null;
  private Arm activeIdleArm = null;

  public IdlePoseStateMachine() {
  }

  public void tick(MinecraftClient client) {
    PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
    if (client != null && client.player != null) {
      String blockReason = this.resolveBlockReason(handler);
      if (blockReason != null) {
        this.clearActiveIdle(handler);
      } else {
        IdlePoseStateMachine.IdleSelection desired = this.resolveDesiredIdle(client, handler);
        if (desired != null && desired.clip() != null && desired.arm() != null) {
          if (this.isForeignSecondaryActive(handler, desired.arm())) {
            if (!this.shouldIgnoreForeignSecondary(handler)) {
              this.activeIdleClipName = null;
              this.activeIdleArm = null;
              return;
            }

            handler.clearSecondaryClip();
          }

          String desiredClipName = this.clipName(desired.clip());
          if (!this.isDesiredIdleAlreadyApplied(handler, desired, desiredClipName)) {
            float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(desired.clip());
            handler.setSecondaryClipAtTimeWithBlendFromCurrentAndFlags(desired.clip(), desired.arm(), speedMultiplier, 0.0F, true, 0.27F, desired.flags());
            handler.setSecondaryCompatIdle(true);
            this.activeIdleClipName = desiredClipName;
            this.activeIdleArm = desired.arm();
          }
        } else {
          this.clearActiveIdle(handler);
        }
      }
    } else {
      this.clearActiveIdle(handler);
    }
  }

  private IdlePoseStateMachine.IdleSelection resolveDesiredIdle(MinecraftClient client, PoseHandler handler) {
    Arm mainArm = client.player.getMainArm();
    return this.resolveIdleForArm(client, mainArm);
  }

  private IdlePoseStateMachine.IdleSelection resolveIdleForArm(MinecraftClient client, Arm arm) {
    if (client != null && client.player != null && arm != null) {
      Hand hand = PunchyAnimationManager.getHandForArm(client, arm);
      if (hand != null && !PunchyConfig.isHandBlacklisted(client.player, hand)) {
        ItemStack stack = this.resolveStack(client, arm);
        if (stack != null && !stack.isEmpty()) {
          PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "idle", false);
          if (entry == null) {
            entry = CustomAnimationResolver.findEntry(stack, "idle");
          }

          CustomAnimationResolver.ClipLookup lookup = CustomAnimationResolver.resolveNamedOrTypeFallback(stack, "idle", entry, client, hand);
          return lookup != null && lookup.clip() != null
            ? new IdlePoseStateMachine.IdleSelection(lookup.clip(), arm, entry != null ? entry.customFlags : null)
            : null;
        } else {
          return null;
        }
      } else {
        return null;
      }
    } else {
      return null;
    }
  }

  private void clearActiveIdle(PoseHandler handler) {
    if (handler == null) {
      this.activeIdleClipName = null;
      this.activeIdleArm = null;
    } else {
      if (handler.isSecondaryCompatIdle()) {
        handler.clearSecondaryClipWithBlendOut();
        handler.setSecondaryCompatIdle(false);
      }

      this.activeIdleClipName = null;
      this.activeIdleArm = null;
    }
  }

  private boolean isForeignSecondaryActive(PoseHandler handler, Arm desiredArm) {
    if (handler == null || desiredArm == null) {
      return false;
    } else {
      return handler.isSecondaryCompatIdle()
        ? false
        : handler.getSecondaryClip() != null && handler.getSecondaryArm() != null && handler.getSecondaryArm() != desiredArm;
    }
  }

  private boolean shouldIgnoreForeignSecondary(PoseHandler handler) {
    if (handler == null) {
      return false;
    } else {
      AnimationClip secondary = handler.getSecondaryClip();
      if (secondary == null) {
        return false;
      } else {
        return this.isEquipClip(secondary) ? false : handler.getCurrentClip() == null && !handler.isPlaying() && !handler.isBlendOutActive();
      }
    }
  }

  private boolean isDesiredIdleAlreadyApplied(PoseHandler handler, IdlePoseStateMachine.IdleSelection desired, String desiredClipName) {
    if (handler != null && desired != null && desiredClipName != null) {
      if (!desiredClipName.equals(this.activeIdleClipName) || desired.arm() != this.activeIdleArm) {
        return false;
      } else if (!handler.isSecondaryCompatIdle()) {
        return false;
      } else {
        AnimationClip secondary = handler.getSecondaryClip();
        return secondary != null && desiredClipName.equals(this.clipName(secondary)) && handler.getSecondaryArm() == desired.arm();
      }
    } else {
      return false;
    }
  }

  private ItemStack resolveStack(MinecraftClient client, Arm arm) {
    boolean mainRight = client.player.getMainArm() == Arm.RIGHT;
    return arm == Arm.RIGHT
      ? (mainRight ? client.player.getMainHandStack() : client.player.getOffHandStack())
      : (mainRight ? client.player.getOffHandStack() : client.player.getMainHandStack());
  }

  private String resolveBlockReason(PoseHandler handler) {
    if (handler == null) {
      return "no_handler";
    } else {
      AnimationClip primary = handler.getCurrentClip();
      if (primary != null && !this.isEquipClip(primary) && handler.isPlaying()) {
        return "pose_playing";
      } else {
        boolean walkOnWaterActive = ItemAnimationManager.isTypeActive("walk_on_water_v2");
        boolean compatIdleActive = handler.isSecondaryCompatIdle();
        if (PunchyAnimationManager.SWIM_HANDLER.isPlaying()) {
          return walkOnWaterActive && compatIdleActive ? null : "swim_playing";
        } else if (PunchyAnimationManager.SWIM_HANDLER.isBlendOutActive()) {
          return walkOnWaterActive && compatIdleActive ? null : "swim_blend_out";
        } else if (PunchyAnimationManager.SWIM_HANDLER.getCurrentClip() != null) {
          return walkOnWaterActive && compatIdleActive ? null : "swim_clip_lingering";
        } else if (walkOnWaterActive) {
          return "item_walk_on_water";
        } else if (ItemAnimationManager.isTypeActive("mining")) {
          return "item_mining";
        } else {
          return ItemAnimationManager.isTypeActive("useItem") ? "item_use" : null;
        }
      }
    }
  }

  private boolean isEquipClip(AnimationClip clip) {
    if (clip == null) {
      return false;
    } else {
      String name = clip.getName();
      if (name == null) {
        return false;
      } else {
        String normalized = name.trim().toLowerCase(Locale.ROOT);
        return normalized.equals("hand_in") || normalized.equals("hand_out") || normalized.startsWith("hand_in_") || normalized.startsWith("hand_out_");
      }
    }
  }

  private String clipName(AnimationClip clip) {
    return clip == null ? "null" : clip.getName();
  }

  private record IdleSelection(AnimationClip clip, Arm arm, PunchyTuningConfig.CustomFlags flags) {
  }
}
