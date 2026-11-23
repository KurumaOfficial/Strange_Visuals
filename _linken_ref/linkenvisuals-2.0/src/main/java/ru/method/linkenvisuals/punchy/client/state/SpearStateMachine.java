package ru.method.linkenvisuals.punchy.client.state;

import java.util.List;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import net.minecraft.item.consume.UseAction;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.HitResult.Type;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.render.ToolTuning;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public class SpearStateMachine {
  private static final long COMBO_RESET_TICKS = 30L;
  private static final TagKey<Item> SPEAR_TAG = TagKey.of(RegistryKeys.ITEM, Identifier.of("minecraft", "spears"));
  private boolean wasUsing;
  private Hand usingHand;
  private int activeStage;
  private AnimationClip activeUseClip;
  private boolean chargeMaxed;
  private boolean wasHitting;
  private long lastComboTick = -1L;
  private int comboIndex;
  private int lastComboSize;

  public SpearStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      if (HandEquipStateMachine.isEquipInProgress()) {
        if (!this.shouldAbortEquipForAction(client)) {
          return;
        }

        if (!HandEquipStateMachine.abortEquipForAction(client)) {
          return;
        }
      }

      this.tickUse(client);
      this.checkImpact(client);
      Hand swingHand = AttackActionTracker.peekHand();
      if (swingHand != null) {
        if (!PunchyAnimationManager.isHandBlacklisted(client, swingHand)) {
          Hand spearHand = this.resolveSpearHand(client);
          if (spearHand != null && spearHand == swingHand) {
            AttackActionTracker.consumeHand();
            AnimationClip clip = this.resolveSpearAttackClip(client, spearHand);
            if (clip != null) {
              this.playSpearAttack(client, spearHand, clip);
            }
          }
        }
      }
    }
  }

  private boolean shouldAbortEquipForAction(MinecraftClient client) {
    if (client != null && client.player != null) {
      boolean useDown = client.options != null && client.options.useKey.isPressed();
      boolean usingItem = client.player.isUsingItem();
      ItemStack usingStack = client.player.getActiveItem();
      boolean usingSpear = usingItem && useDown && isSpearStack(usingStack);
      Hand swingHand = AttackActionTracker.peekHand();
      Hand spearHand = this.resolveSpearHand(client);
      boolean attacking = swingHand != null && spearHand != null && spearHand == swingHand;
      return usingSpear || attacking;
    } else {
      return false;
    }
  }

  private void tickUse(MinecraftClient client) {
    if (client != null && client.player != null) {
      boolean useDown = client.options != null && client.options.useKey.isPressed();
      boolean usingItem = client.player.isUsingItem();
      ItemStack usingStack = client.player.getActiveItem();
      if (!useDown) {
        this.chargeMaxed = false;
      }

      boolean usingSpear = usingItem && useDown && isSpearStack(usingStack);
      if (usingSpear) {
        Hand hand = client.player.getActiveHand();
        if (PunchyAnimationManager.isHandBlacklisted(client, hand)) {
          if (this.wasUsing) {
            UseActionTracker.clear();
            this.stopUse();
            this.wasUsing = false;
          }

          return;
        }
      }

      if (this.chargeMaxed && useDown) {
        if (this.wasUsing) {
          UseActionTracker.clear();
          this.stopUse();
          this.wasUsing = false;
        }
      } else {
        if (usingSpear) {
          UseActionTracker.clear();
          Hand hand = client.player.getActiveHand();
          SpearStateMachine.ChargeInfo info = this.resolveChargeInfo(client, usingStack);
          if (info.hasLimit && info.elapsedTicks > info.stage3Limit) {
            this.chargeMaxed = true;
            this.stopUse();
            this.wasUsing = false;
            return;
          }

          int stage = info.stage;
          if (stage == 0) {
            this.stopUse();
          } else {
            this.playUseStage(client, usingStack, hand, stage);
          }
        } else if (this.wasUsing) {
          UseActionTracker.clear();
          this.stopUse();
        }

        this.wasUsing = usingSpear;
      }
    }
  }

  private void checkImpact(MinecraftClient client) {
    if (this.wasUsing && client.crosshairTarget != null) {
      boolean isHitting = false;
      if (client.crosshairTarget.getType() == Type.ENTITY) {
        isHitting = true;
      } else if (client.crosshairTarget.getType() == Type.BLOCK) {
        double dist = client.crosshairTarget.getPos().distanceTo(client.player.getEyePos());
        if (dist < 3.0) {
          isHitting = true;
        }
      }

      if (isHitting && !this.wasHitting) {
        Hand hand = client.player.getActiveHand();
        Arm arm = hand == Hand.OFF_HAND
          ? (client.player.getMainArm() == Arm.LEFT ? Arm.RIGHT : Arm.LEFT)
          : client.player.getMainArm();
        MovementStateMachine.get().triggerSpearImpact(arm);
      }

      this.wasHitting = isHitting;
    } else {
      this.wasHitting = false;
    }
  }

  private void playUseStage(MinecraftClient client, ItemStack stack, Hand hand, int stage) {
    AnimationClip clip = this.resolveUseClip(client, stack, hand, stage);
    if (clip != null) {
      if (this.activeUseClip != clip || this.activeStage != stage || this.usingHand != hand) {
        PunchyAnimationManager.setSourceHand(client, hand);
        boolean dualHanded = PunchyAnimationManager.isDualHandedActive(client, clip, 0.0F);
        if (dualHanded) {
          PunchyAnimationManager.POSE_HANDLER.setActiveArm(null);
        } else {
          Arm arm = PunchyAnimationManager.getUseArm(client, hand);
          PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
        }

        PunchyAnimationManager.POSE_HANDLER.setLooping(false);
        float speedMultiplier = 1.0F / Math.max(0.01F, PunchyAnimationManager.ANIMATION_SPEED);
        boolean skipBlendIn = CustomAnimationResolver.shouldSkipBlendInOnIdlePose();
        PunchyAnimationManager.POSE_HANDLER.play(clip, speedMultiplier, skipBlendIn, clip.isHoldOnLastFrame());
        this.activeUseClip = clip;
        this.activeStage = stage;
        this.usingHand = hand;
      }
    }
  }

  private void stopUse() {
    PunchyAnimationManager.POSE_HANDLER.setLooping(false);
    PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
    PunchyAnimationManager.clearSourceHand();
    this.activeUseClip = null;
    this.activeStage = 0;
    this.usingHand = null;
  }

  private AnimationClip resolveUseClip(MinecraftClient client, ItemStack stack, Hand hand, int stage) {
    AnimationClip custom = this.resolveCustomSpearChargeClip(client, stack, hand, stage);
    if (custom != null) {
      return custom;
    } else if (stage == 1) {
      return PunchyAnimationManager.USE_SPEAR_POSE_1;
    } else if (stage == 2) {
      return PunchyAnimationManager.USE_SPEAR_POSE_2;
    } else {
      return stage == 3 ? PunchyAnimationManager.resolveHandedClip("use_spear_pose_3", client, hand) : null;
    }
  }

  private AnimationClip resolveCustomSpearChargeClip(MinecraftClient client, ItemStack stack, Hand hand, int stage) {
    if (stack != null && !stack.isEmpty()) {
      List<PunchyTuningConfig.CustomAnimationEntry> entries = ToolTuning.getCustomAnimation(stack);
      if (entries != null && !entries.isEmpty()) {
        for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
          if (isSpearChargeType(entry)) {
            String clipName = switch (stage) {
              case 1 -> entry.stage_1;
              case 2 -> entry.stage_2;
              case 3 -> entry.stage_3;
              default -> null;
            };
            if (clipName != null && !clipName.isBlank()) {
              AnimationClip exact = PunchyAnimationManager.resolveCustomClip(clipName);
              if (exact != null) {
                return exact;
              }

              return PunchyAnimationManager.resolveNamedClip(clipName, client, hand);
            }

            return null;
          }
        }

        return null;
      } else {
        return null;
      }
    } else {
      return null;
    }
  }

  private SpearStateMachine.ChargeInfo resolveChargeInfo(MinecraftClient client, ItemStack stack) {
    if (client != null && client.player != null) {
      int useDuration = stack.getMaxUseTime(client.player) - (client.player.getItemUseTimeLeft() + 1);
      int elapsed = Math.max(0, useDuration);
      int stage1Limit = 10;
      int stage2Limit = 20;
      int stage3Limit = 30;
      if (elapsed < stage1Limit) {
        return new SpearStateMachine.ChargeInfo(1, elapsed, stage3Limit, false);
      } else {
        return elapsed < stage2Limit
          ? new SpearStateMachine.ChargeInfo(2, elapsed, stage3Limit, false)
          : new SpearStateMachine.ChargeInfo(3, elapsed, stage3Limit, false);
      }
    } else {
      return new SpearStateMachine.ChargeInfo(1, 0, 2147483647, false);
    }
  }

  private AnimationClip resolveSpearAttackClip(MinecraftClient client, Hand hand) {
    if (client != null && client.player != null) {
      ItemStack stack = client.player.getStackInHand(hand);
      PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "attack");
      AnimationClip custom = this.resolveCustomSpearAttackClip(stack, hand, client, entry);
      if (custom != null) {
        return custom;
      } else {
        AnimationClip clip = PunchyAnimationManager.ATTACK_SPEAR_CLIP;
        return clip != null ? clip : PunchyAnimationManager.resolveHandedClip("attack_spear", client, hand);
      }
    } else {
      return null;
    }
  }

  private AnimationClip resolveCustomSpearAttackClip(ItemStack stack, Hand hand, MinecraftClient client, PunchyTuningConfig.CustomAnimationEntry entry) {
    if (stack != null && !stack.isEmpty()) {
      List<String> variants = CustomAnimationResolver.resolveComboNames(entry);
      if (variants.isEmpty()) {
        return null;
      } else {
        int index = this.nextComboIndex(this.currentTick(client), variants.size());
        String clipName = variants.get(index);
        return PunchyAnimationManager.resolveNamedClip(clipName, client, hand);
      }
    } else {
      return null;
    }
  }

  private int nextComboIndex(long now, int total) {
    if (total <= 1) {
      return 0;
    } else {
      if (this.lastComboTick < 0L || now - this.lastComboTick > 30L || total != this.lastComboSize) {
        this.comboIndex = 0;
      }

      if (this.comboIndex < 0 || this.comboIndex >= total) {
        this.comboIndex = 0;
      }

      int current = this.comboIndex;
      this.comboIndex = (this.comboIndex + 1) % total;
      this.lastComboTick = now;
      this.lastComboSize = total;
      return current;
    }
  }

  private void playSpearAttack(MinecraftClient client, Hand hand, AnimationClip clip) {
    Arm arm = PunchyAnimationManager.getUseArm(client, hand);
    PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
    PunchyAnimationManager.POSE_HANDLER.setLooping(false);
    float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
    boolean skipBlendIn = CustomAnimationResolver.shouldSkipBlendInOnIdlePose();
    PunchyAnimationManager.POSE_HANDLER.play(clip, speedMultiplier, skipBlendIn);
  }

  private Hand resolveSpearHand(MinecraftClient client) {
    ItemStack main = client.player.getMainHandStack();
    if (this.isSpear(main)) {
      return Hand.MAIN_HAND;
    } else {
      ItemStack offhand = client.player.getOffHandStack();
      return this.isSpear(offhand) ? Hand.OFF_HAND : null;
    }
  }

  public static boolean isSpearStack(ItemStack stack) {
    if (stack == null || stack.isEmpty()) {
      return false;
    } else if (stack.getItem() instanceof TridentItem) {
      return false;
    } else if (hasCustomSpearChargeAnimation(stack)) {
      return true;
    } else if (ToolTuning.getSpecificCustomAnimation(stack) != null) {
      return false;
    } else {
      return stack.getUseAction() == UseAction.SPEAR ? true : stack.isIn(SPEAR_TAG);
    }
  }

  private static boolean hasCustomSpearChargeAnimation(ItemStack stack) {
    List<PunchyTuningConfig.CustomAnimationEntry> entries = ToolTuning.getCustomAnimation(stack);
    if (entries != null && !entries.isEmpty()) {
      for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
        if (isSpearChargeType(entry)) {
          return true;
        }
      }

      return false;
    } else {
      return false;
    }
  }

  private static boolean isSpearChargeType(PunchyTuningConfig.CustomAnimationEntry entry) {
    if (entry != null && entry.type != null && !entry.type.isBlank()) {
      String normalized = entry.type.trim().toLowerCase(Locale.ROOT).replace("_", "").replace("-", "").replace(" ", "");
      return "spearcharge".equals(normalized);
    } else {
      return false;
    }
  }

  private long currentTick(MinecraftClient client) {
    return client.world == null ? 0L : client.world.getTime();
  }

  private boolean isSpear(ItemStack stack) {
    return isSpearStack(stack);
  }

  private static class ChargeInfo {
    final int stage;
    final int elapsedTicks;
    final int stage3Limit;
    final boolean hasLimit;

    private ChargeInfo(int stage, int elapsedTicks, int stage3Limit, boolean hasLimit) {
      this.stage = stage;
      this.elapsedTicks = elapsedTicks;
      this.stage3Limit = stage3Limit;
      this.hasLimit = hasLimit;
    }
  }
}
