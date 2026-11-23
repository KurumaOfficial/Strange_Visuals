package ru.method.linkenvisuals.punchy.client.state;

import java.util.Locale;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.FishingRodItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.MaceItem;
import net.minecraft.item.TridentItem;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import ru.method.linkenvisuals.punchy.client.animation.ItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.render.ToolKindResolver;
import ru.method.linkenvisuals.punchy.client.renderer.layer.VanillaFirstPersonItemLayer;
import ru.method.linkenvisuals.punchy.compat.BetterCombatCompat;
import ru.method.linkenvisuals.punchy.compat.SwordBlockingMechanicsCompat;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;
import ru.method.linkenvisuals.punchy.mixin.client.accessor.PlayerFishingAccessor;

public class UseItemStateMachine {
  private static final long FAST_TRIGGER_WINDOW_TICKS = 4L;
  private static final float STOP_IMMEDIATE_BLEND_OUT_SECONDS = 0.3F;
  private static ItemStack pendingThrowableMain = ItemStack.EMPTY;
  private static ItemStack pendingThrowableOff = ItemStack.EMPTY;
  private static ItemStack pendingDropMain = ItemStack.EMPTY;
  private static ItemStack pendingDropOff = ItemStack.EMPTY;
  private static ItemStack pendingBoneMealUseOnMain = ItemStack.EMPTY;
  private static ItemStack pendingBoneMealUseOnOff = ItemStack.EMPTY;
  private static Hand pendingSwordBlockingCompatHand;
  private static long visualUseItemEpoch;
  private boolean wasUseDown;
  private boolean wasUsing;
  private long lastTriggerTick = -1L;
  private boolean holdOnLastFrame;
  private AnimationClip activeClip;
  private boolean stopImmediate;
  private boolean skipBlendOut;
  private boolean swordBlockingSuppressed;
  private Hand lastSwordBlockingHand;

  public UseItemStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null && client.interactionManager != null) {
      if (ConsumeStateMachine.isUseSuppressedAfterConsume()) {
        clearPendingThrowableSnapshot(null);
        UseActionTracker.clear();
        ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "useItem");
        ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "useItem");
        this.holdOnLastFrame = false;
        this.activeClip = null;
        this.stopImmediate = false;
        this.skipBlendOut = false;
        this.wasUsing = false;
        this.swordBlockingSuppressed = false;
        this.lastSwordBlockingHand = null;
        this.wasUseDown = client.options != null && client.options.useKey.isPressed();
      } else if (ConsumeStateMachine.isEquipBlockedByConsumeAnimation()) {
        clearPendingThrowableSnapshot(null);
        UseActionTracker.clear();
        ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "useItem");
        ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "useItem");
        this.holdOnLastFrame = false;
        this.activeClip = null;
        this.stopImmediate = false;
        this.skipBlendOut = false;
        this.wasUsing = false;
        this.swordBlockingSuppressed = false;
        this.lastSwordBlockingHand = null;
        this.wasUseDown = client.options != null && client.options.useKey.isPressed();
      } else {
        if (client.player.isUsingItem()) {
          Hand usedHand = client.player.getActiveHand();
          if (PunchyAnimationManager.isHandBlacklisted(client, usedHand)) {
            this.resetState();
            return;
          }
        }

        ItemStack usingStack = client.player.getActiveItem();
        if (ConsumeStateMachine.isConsumeStack(usingStack)) {
          this.resetState();
        } else if (this.isBowUseActive(client) || this.isCrossbowUseActive(client) || this.isSpearUseActive(client)) {
          this.resetPoseStateOnly();
        } else if (this.shouldStopSwordBlockingCompat(client)) {
          this.stopSwordBlockingCompat(client);
        } else {
          boolean usingItem = client.player.isUsingItem();
          boolean useDown = client.options != null && client.options.useKey.isPressed();
          if (useDown && !this.wasUseDown) {
            boolean var20 = true;
          } else {
            boolean var10000 = false;
          }

          if (!useDown) {
            this.swordBlockingSuppressed = false;
          }

          boolean forceSwordBlockHold = useDown && this.activeClip != null && PunchyAnimationManager.isClipNamed(this.activeClip, "sword_blocking_compat");
          Hand swordBlockingCompatHand = consumePendingSwordBlockingCompatHand();
          if (this.swordBlockingSuppressed
            || swordBlockingCompatHand == null
            || !SwordBlockingMechanicsCompat.shouldUseBlockingAnimation(swordBlockingCompatHand)) {
            UseActionTracker.Trigger trigger = UseActionTracker.consumeLatestTrigger();
            if (trigger != null && trigger.fallback() && !this.shouldUseFallbackTrigger(client, trigger)) {
              trigger = UseActionTracker.consumeTrigger();
            }

            Hand triggerHand = trigger == null ? null : trigger.hand();
            UseActionTracker.TriggerType triggerType = trigger == null ? null : trigger.type();
            BlockHitResult triggerBlockHit = trigger == null ? null : trigger.blockHit();
            BlockState triggerBlockState = this.resolveBlockState(client, triggerBlockHit);
            if (this.swordBlockingSuppressed && useDown) {
              this.clearUseItemState(false);
            } else if (triggerHand != null && PunchyAnimationManager.isHandBlacklisted(client, triggerHand)) {
              this.resetState();
              this.wasUseDown = useDown;
            } else {
              if (triggerHand != null) {
                ItemStack triggerStack = client.player.getStackInHand(triggerHand);
                if (ConsumeStateMachine.isConsumeStack(triggerStack) && !this.isInteractionAwareTrigger(triggerType)) {
                  this.wasUsing = false;
                  return;
                }
              }

              boolean using = triggerHand != null || usingItem && useDown || forceSwordBlockHold;
              if (this.holdOnLastFrame && this.activeClip != null && useDown) {
                using = true;
              }

              Hand activeHand = triggerHand != null ? triggerHand : (usingItem ? client.player.getActiveHand() : Hand.MAIN_HAND);
              if (using
                && HandEquipStateMachine.isEquipInProgress()
                && this.shouldAbortEquipForHand(client, activeHand)
                && !HandEquipStateMachine.abortEquipForAction(client, activeHand)) {
                if (trigger != null) {
                  UseActionTracker.pushBack(trigger);
                }
              } else {
                if (using) {
                  Hand usedHandNow = usingItem ? client.player.getActiveHand() : null;
                  if (this.activeClip != null
                    && PunchyAnimationManager.isClipNamed(this.activeClip, "sword_blocking_compat")
                    && usedHandNow != null
                    && this.lastSwordBlockingHand != null
                    && this.lastSwordBlockingHand != usedHandNow) {
                    PunchyAnimationManager.POSE_HANDLER.setLooping(false);
                    PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
                    PunchyAnimationManager.clearSourceHand();
                    HandEquipStateMachine.requestRenderedSync();
                    this.activeClip = null;
                    this.holdOnLastFrame = false;
                    this.stopImmediate = false;
                  }

                  if (PunchyAnimationManager.isHandBlacklisted(client, activeHand)) {
                    this.resetState();
                    this.wasUseDown = useDown;
                    return;
                  }

                  if (forceSwordBlockHold) {
                    ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "useItem");
                    ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "useItem");
                  } else {
                    boolean sustainedUseFlow = usingItem && useDown;
                    Boolean useItemLoopOverride = sustainedUseFlow ? !this.holdOnLastFrame : Boolean.FALSE;
                    ItemAnimationManager.setPersistentType(activeHand, "useItem", useItemLoopOverride, true);
                  }

                  if (triggerHand != null && !this.shouldIgnoreTrigger(client, triggerHand, triggerType, triggerBlockState)) {
                    UseActionTracker.discardOppositeOlderThan(triggerHand, trigger.recordNano());
                    this.playInteract(client, triggerHand, triggerType, triggerBlockState, trigger.fallback());
                  } else if (this.shouldForceSwordBlockingPlay(client)) {
                    this.playInteract(client, activeHand, null, null, false);
                  } else if (!PunchyAnimationManager.POSE_HANDLER.isPlaying()
                    || this.shouldPlayUseDuringOffhandEquip(client, activeHand, usingItem, usedHandNow)) {
                    this.playInteract(client, usingItem ? client.player.getActiveHand() : Hand.MAIN_HAND, null, null, false);
                  }
                } else if (this.wasUsing) {
                  ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "useItem");
                  ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "useItem");
                  PunchyAnimationManager.POSE_HANDLER.setLooping(false);
                  if (this.skipBlendOut) {
                    PunchyAnimationManager.POSE_HANDLER.setBlendOutDurationNext(0.0F);
                  }

                  if (this.holdOnLastFrame) {
                    if (!useDown) {
                      PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
                    }
                  } else if (this.stopImmediate) {
                    PunchyAnimationManager.POSE_HANDLER.setBlendOutDurationNext(0.3F);
                    PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
                  } else {
                    PunchyAnimationManager.POSE_HANDLER.requestStopAfterCurrent();
                  }

                  this.clearUseItemState(false);
                } else {
                  ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "useItem");
                  ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "useItem");
                }

                this.wasUseDown = useDown;
                this.wasUsing = using;
                if (using && this.activeClip != null && PunchyAnimationManager.isClipNamed(this.activeClip, "sword_blocking_compat")) {
                  this.lastSwordBlockingHand = usingItem ? client.player.getActiveHand() : this.lastSwordBlockingHand;
                } else {
                  this.lastSwordBlockingHand = null;
                }
              }
            }
          } else if (PunchyAnimationManager.isHandBlacklisted(client, swordBlockingCompatHand)) {
            this.resetState();
            this.wasUseDown = useDown;
          } else if (HandEquipStateMachine.isEquipInProgress() && !HandEquipStateMachine.abortEquipForAction(client, swordBlockingCompatHand)) {
            pendingSwordBlockingCompatHand = swordBlockingCompatHand;
            this.wasUseDown = useDown;
          } else {
            if (this.playPendingSwordBlockingCompat(client, swordBlockingCompatHand)) {
              this.wasUsing = true;
            }

            this.wasUseDown = useDown;
          }
        }
      }
    }
  }

  private void resetState() {
    if (this.wasUsing) {
      PunchyAnimationManager.POSE_HANDLER.setLooping(false);
      if (this.stopImmediate) {
        PunchyAnimationManager.POSE_HANDLER.setBlendOutDurationNext(0.3F);
        PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
      } else {
        PunchyAnimationManager.POSE_HANDLER.requestStopAfterCurrent();
      }
    }

    this.clearUseItemState(true);
  }

  private void resetPoseStateOnly() {
    if (this.wasUsing) {
      PunchyAnimationManager.POSE_HANDLER.setLooping(false);
      if (this.stopImmediate) {
        PunchyAnimationManager.POSE_HANDLER.setBlendOutDurationNext(0.3F);
        PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
      } else {
        PunchyAnimationManager.POSE_HANDLER.requestStopAfterCurrent();
      }
    }

    this.holdOnLastFrame = false;
    this.activeClip = null;
    this.stopImmediate = false;
    this.skipBlendOut = false;
    this.wasUsing = false;
    this.swordBlockingSuppressed = false;
    this.lastSwordBlockingHand = null;
  }

  private boolean shouldStopSwordBlockingCompat(MinecraftClient client) {
    if (client == null || client.player == null || this.activeClip == null) {
      return false;
    } else if (!PunchyAnimationManager.isClipNamed(this.activeClip, "sword_blocking_compat")) {
      return false;
    } else if (client.options == null) {
      return true;
    } else if (!client.options.useKey.isPressed()) {
      return true;
    } else {
      Hand blockingHand = this.lastSwordBlockingHand != null
        ? this.lastSwordBlockingHand
        : (client.player.isUsingItem() ? client.player.getActiveHand() : Hand.MAIN_HAND);
      return !SwordBlockingMechanicsCompat.shouldUseBlockingAnimation(blockingHand);
    }
  }

  private void stopSwordBlockingCompat(MinecraftClient client) {
    PunchyAnimationManager.POSE_HANDLER.setLooping(false);
    PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
    this.clearUseItemState(false);
    if (client != null && client.options != null && client.options.useKey.isPressed()) {
      this.swordBlockingSuppressed = true;
    }
  }

  private void playInteract(MinecraftClient client, Hand hand, UseActionTracker.TriggerType triggerType, BlockState blockState, boolean fallbackOnly) {
    UseItemStateMachine.UseSelection selection = this.resolveUseSelection(client, hand, triggerType, blockState, fallbackOnly);
    if (triggerType == UseActionTracker.TriggerType.DROP_ITEM) {
      clearPendingDropSnapshot(hand);
    } else if (triggerType == UseActionTracker.TriggerType.USE_ITEM_ON) {
      clearPendingBoneMealUseOnSnapshot(hand);
    }

    AnimationClip clip = selection.clip;
    if (triggerType == UseActionTracker.TriggerType.USE_ITEM_ON && CustomAnimationResolver.isInteractionEntry(selection.entry)) {
      Float delay = selection.entry.interfaceDelay;
      if (delay != null && delay > 0.0F) {
        InterfaceDelayState.schedule(delay);
      }
    }

    if (clip != null) {
      visualUseItemEpoch++;
      CustomAnimationResolver.applyLoopSpeed(selection.entry);
      PunchyAnimationManager.setSourceHand(client, hand);
      Arm arm = PunchyAnimationManager.getUseArm(client, hand);
      boolean dualHanded = PunchyAnimationManager.isDualHandedActive(client, clip, 0.0F);
      if (dualHanded && hand == Hand.MAIN_HAND && HandEquipStateMachine.isOffhandEquipTransitionActive()) {
        HandEquipStateMachine.cancelOffhandTransitionForPoseOverride(client.player);
      }

      boolean preserveOppositeUseFlow = hand == Hand.MAIN_HAND && HandEquipStateMachine.isOffhandEquipTransitionActive() && arm != null;
      if (!preserveOppositeUseFlow) {
        preserveOppositeUseFlow = dualHanded
          && arm != null
          && PunchyAnimationManager.POSE_HANDLER.isPlaying()
          && PunchyAnimationManager.POSE_HANDLER.getActiveArm() != null
          && PunchyAnimationManager.POSE_HANDLER.getActiveArm() != arm;
      }

      Arm opposite = arm == Arm.LEFT ? Arm.RIGHT : Arm.LEFT;
      PunchyAnimationManager.POSE_HANDLER.setForcedSkipArmForNextPlay(preserveOppositeUseFlow ? opposite : null);
      if (dualHanded && !preserveOppositeUseFlow) {
        PunchyAnimationManager.POSE_HANDLER.setActiveArm(null);
      } else {
        this.primeOppositeArmOverlapDuringEquip(client, hand, arm);
        PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
      }

      boolean hold = clip.isHoldOnLastFrame() || PunchyAnimationManager.isClipNamed(clip, "sword_blocking_compat");
      PunchyAnimationManager.POSE_HANDLER.setLooping(!hold);
      float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
      boolean skipBlendIn = CustomAnimationResolver.shouldSkipBlendInOnIdlePose()
        || this.shouldSkipBlendIn(client)
        || PunchyAnimationManager.isClipNamed(clip, "use_bow");
      if (CustomAnimationResolver.shouldSkipBlendIn(selection.entry)) {
        skipBlendIn = true;
      }

      if (CustomAnimationResolver.shouldBlendFromCurrentOrigin(selection.entry, clip)) {
        CustomAnimationResolver.playConfiguredClip(clip, selection.entry, speedMultiplier, skipBlendIn, hold);
      } else if (this.shouldBlendFromAttackToBlocking(clip)) {
        if (skipBlendIn) {
          PunchyAnimationManager.POSE_HANDLER.setBlendInDurationNext(0.0F);
        }

        PunchyAnimationManager.POSE_HANDLER.playWithBlendFromCurrentDynamic(clip, speedMultiplier, hold);
      } else {
        PunchyAnimationManager.POSE_HANDLER.play(clip, speedMultiplier, skipBlendIn, hold);
      }

      this.lastTriggerTick = this.currentTick(client);
      this.holdOnLastFrame = hold;
      this.activeClip = clip;
      this.stopImmediate = CustomAnimationResolver.shouldStopImmediately(selection.entry);
      this.skipBlendOut = CustomAnimationResolver.shouldSkipBlendOut(selection.entry);
    }
  }

  private boolean playPendingSwordBlockingCompat(MinecraftClient client, Hand hand) {
    if (PunchyAnimationManager.resolveNamedClip("sword_blocking_compat", client, hand) == null) {
      return false;
    } else {
      UseActionTracker.clear();
      ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "useItem");
      ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "useItem");
      this.playInteract(client, hand, null, null, false);
      return this.activeClip != null && PunchyAnimationManager.isClipNamed(this.activeClip, "sword_blocking_compat");
    }
  }

  public static long getVisualUseItemEpoch() {
    return visualUseItemEpoch;
  }

  private boolean shouldSkipBlendIn(MinecraftClient client) {
    long now = this.currentTick(client);
    return this.lastTriggerTick > 0L && now - this.lastTriggerTick <= 4L;
  }

  private long currentTick(MinecraftClient client) {
    return client.world == null ? 0L : client.world.getTime();
  }

  private boolean shouldAbortEquipForHand(MinecraftClient client, Hand hand) {
    if (client == null || hand == null) {
      return true;
    } else if (HandEquipStateMachine.isOppositeShieldEquipInProgress(hand)) {
      return false;
    } else {
      Arm equipArm = PunchyAnimationManager.POSE_HANDLER.getActiveArm();
      if (equipArm == null) {
        return false;
      } else {
        Arm actionArm = PunchyAnimationManager.getUseArm(client, hand);
        return actionArm == null || actionArm == equipArm;
      }
    }
  }

  private boolean shouldPlayUseDuringOffhandEquip(MinecraftClient client, Hand activeHand, boolean usingItem, Hand usedHandNow) {
    if (client == null || activeHand != Hand.MAIN_HAND) {
      return false;
    } else {
      return !HandEquipStateMachine.isOffhandEquipTransitionActive() ? false : !usingItem || usedHandNow == Hand.MAIN_HAND;
    }
  }

  private void primeOppositeArmOverlapDuringEquip(MinecraftClient client, Hand hand, Arm actionArm) {
    if (client != null && hand != null && actionArm != null) {
      if (HandEquipStateMachine.isEquipInProgress()) {
        if (hand == Hand.MAIN_HAND) {
          HandEquipStateMachine.prepareOffhandForMainhandAction(client);
        }

        if (PunchyAnimationManager.POSE_HANDLER.getActiveArm() == null) {
          Arm opposite = actionArm == Arm.LEFT ? Arm.RIGHT : Arm.LEFT;
          PunchyAnimationManager.POSE_HANDLER.setActiveArm(opposite);
        }
      }
    }
  }

  private AnimationClip resolveUseClip(MinecraftClient client, Hand hand, UseActionTracker.TriggerType triggerType, BlockState blockState) {
    if (client != null && client.player != null) {
      ItemStack stack = this.resolveUseContextStack(client.player.getStackInHand(hand), hand, triggerType);
      if (this.isChargeItem(stack) && this.shouldBlockChargeForTrigger(triggerType)) {
        return null;
      } else {
        if (this.shouldResolveThrowableUse(triggerType)) {
          AnimationClip throwable = this.resolveThrowableUseClip(client, hand, stack, triggerType);
          if (throwable != null) {
            return throwable;
          }
        }

        if (this.isInteractionAwareTrigger(triggerType)) {
          PunchyTuningConfig.CustomAnimationEntry interactionEntry = CustomAnimationResolver.findInteractionEntry(stack, blockState);
          String interactionName = CustomAnimationResolver.resolveInteractionName(interactionEntry);
          if (interactionName != null && !interactionName.isBlank()) {
            AnimationClip override = PunchyAnimationManager.resolveNamedClip(interactionName, client, hand);
            if (override != null) {
              return override;
            }
          }
        }

        if (this.isBoneMealStack(stack) && triggerType == UseActionTracker.TriggerType.USE_ITEM_ON) {
          return PunchyAnimationManager.resolveTypeFallbackClip("useItem", client, hand, PunchyTuningConfig.getMixPreferredOptionForStack(stack));
        } else {
          PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "useItem");
          if (entry != null) {
            CustomAnimationResolver.ClipLookup lookup = CustomAnimationResolver.resolveNamedOrTypeFallback(stack, "useItem", entry, client, hand);
            if (lookup.clip() != null) {
              return lookup.clip();
            }
          }

          AnimationClip fishingRodClip = this.resolveFishingRodUseClip(client, hand, stack);
          if (fishingRodClip != null) {
            return fishingRodClip;
          } else {
            VanillaFirstPersonItemLayer.ToolKind kind = ToolKindResolver.resolveItemKind(stack, VanillaFirstPersonItemLayer.ToolKind.INGREDIENT);
            String preferredOption = PunchyTuningConfig.getMixPreferredOptionForStack(stack);
            if (kind == VanillaFirstPersonItemLayer.ToolKind.HOE || kind == VanillaFirstPersonItemLayer.ToolKind.AXE) {
              return PunchyAnimationManager.resolveHandedClip("mining_use_foward", client, hand, preferredOption);
            } else {
              return kind == VanillaFirstPersonItemLayer.ToolKind.SHOVEL
                ? PunchyAnimationManager.resolveHandedClip("mining_use_digging", client, hand, preferredOption)
                : PunchyAnimationManager.resolveHandedClip("interact", client, hand, preferredOption);
            }
          }
        }
      }
    } else {
      return PunchyAnimationManager.INTERACT_CLIP;
    }
  }

  private boolean shouldIgnoreTrigger(MinecraftClient client, Hand hand, UseActionTracker.TriggerType triggerType, BlockState blockState) {
    if (triggerType != null) {
      return false;
    } else if (this.holdOnLastFrame && PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
      AnimationClip clip = this.resolveUseSelection(client, hand, triggerType, blockState, false).clip;
      return clip != null && clip == this.activeClip;
    } else {
      return false;
    }
  }

  private boolean shouldUseFallbackTrigger(MinecraftClient client, UseActionTracker.Trigger trigger) {
    if (client != null && client.player != null && trigger != null) {
      if (trigger.fallback() && trigger.type() == UseActionTracker.TriggerType.USE_ITEM_ON && trigger.blockHit() != null) {
        Hand hand = trigger.hand();
        if (hand != null && !PunchyAnimationManager.isHandBlacklisted(client, hand)) {
          ItemStack stack = client.player.getStackInHand(hand);
          if (stack == null || ConsumeStateMachine.isConsumeStack(stack) || this.isChargeItem(stack)) {
            return false;
          } else if (!stack.isEmpty()) {
            return true;
          } else {
            BlockState blockState = this.resolveBlockState(client, trigger.blockHit());
            if (this.isFallbackAttackCandidate(client, hand, stack)) {
              return true;
            } else {
              PunchyTuningConfig.CustomAnimationEntry interactionEntry = CustomAnimationResolver.findInteractionEntry(stack, blockState);
              if (interactionEntry == null && CustomAnimationResolver.findEntry(stack, "useItem") == null) {
                VanillaFirstPersonItemLayer.ToolKind kind = ToolKindResolver.resolveItemKind(stack, VanillaFirstPersonItemLayer.ToolKind.INGREDIENT);
                return kind == VanillaFirstPersonItemLayer.ToolKind.HOE
                  || kind == VanillaFirstPersonItemLayer.ToolKind.AXE
                  || kind == VanillaFirstPersonItemLayer.ToolKind.SHOVEL;
              } else {
                return true;
              }
            }
          }
        } else {
          return false;
        }
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private UseItemStateMachine.UseSelection resolveUseSelection(
    MinecraftClient client, Hand hand, UseActionTracker.TriggerType triggerType, BlockState blockState
  ) {
    return this.resolveUseSelection(client, hand, triggerType, blockState, false);
  }

  private UseItemStateMachine.UseSelection resolveUseSelection(
    MinecraftClient client, Hand hand, UseActionTracker.TriggerType triggerType, BlockState blockState, boolean fallbackOnly
  ) {
    if (client != null && client.player != null) {
      ItemStack stack = this.resolveUseContextStack(client.player.getStackInHand(hand), hand, triggerType);
      if (this.isChargeItem(stack) && this.shouldBlockChargeForTrigger(triggerType)) {
        return new UseItemStateMachine.UseSelection(null, null);
      } else {
        if (this.shouldResolveThrowableUse(triggerType)) {
          AnimationClip throwable = this.resolveThrowableUseClip(client, hand, stack, triggerType);
          if (throwable != null) {
            ItemStack resolvedStack = this.resolveThrowableContextStack(stack, hand, triggerType);
            PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(resolvedStack, "useItem");
            return new UseItemStateMachine.UseSelection(throwable, entry);
          }
        }

        if (!this.swordBlockingSuppressed && SwordBlockingMechanicsCompat.shouldUseBlockingAnimation(hand)) {
          AnimationClip compatClip = PunchyAnimationManager.resolveNamedClip("sword_blocking_compat", client, hand);
          if (compatClip != null) {
            return new UseItemStateMachine.UseSelection(compatClip, null);
          }
        }

        if (fallbackOnly && triggerType == UseActionTracker.TriggerType.USE_ITEM_ON && this.isFallbackAttackCandidate(client, hand, stack)) {
          return new UseItemStateMachine.UseSelection(this.resolveFallbackAttackClip(client, hand, stack), null);
        } else {
          if (this.isInteractionAwareTrigger(triggerType)) {
            PunchyTuningConfig.CustomAnimationEntry interactionEntry = CustomAnimationResolver.findInteractionEntry(stack, blockState);
            String interactionName = CustomAnimationResolver.resolveInteractionName(interactionEntry);
            if (interactionName != null && !interactionName.isBlank()) {
              AnimationClip override = PunchyAnimationManager.resolveNamedClip(interactionName, client, hand);
              if (override != null) {
                return new UseItemStateMachine.UseSelection(override, interactionEntry);
              }
            }
          }

          if (this.isBoneMealStack(stack) && triggerType == UseActionTracker.TriggerType.USE_ITEM_ON) {
            return new UseItemStateMachine.UseSelection(
              PunchyAnimationManager.resolveTypeFallbackClip("useItem", client, hand, PunchyTuningConfig.getMixPreferredOptionForStack(stack)), null
            );
          } else {
            PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "useItem");
            if (entry != null) {
              CustomAnimationResolver.ClipLookup lookup = CustomAnimationResolver.resolveNamedOrTypeFallback(stack, "useItem", entry, client, hand);
              if (lookup.clip() != null) {
                return new UseItemStateMachine.UseSelection(lookup.clip(), entry);
              }
            }

            AnimationClip fishingRodClip = this.resolveFishingRodUseClip(client, hand, stack);
            if (fishingRodClip != null) {
              return new UseItemStateMachine.UseSelection(fishingRodClip, CustomAnimationResolver.findEntry(stack, "fishingrod"));
            } else {
              VanillaFirstPersonItemLayer.ToolKind kind = ToolKindResolver.resolveItemKind(stack, VanillaFirstPersonItemLayer.ToolKind.INGREDIENT);
              String preferredOption = PunchyTuningConfig.getMixPreferredOptionForStack(stack);
              if (kind == VanillaFirstPersonItemLayer.ToolKind.HOE || kind == VanillaFirstPersonItemLayer.ToolKind.AXE) {
                return new UseItemStateMachine.UseSelection(PunchyAnimationManager.resolveHandedClip("mining_use_foward", client, hand, preferredOption), null);
              } else {
                return kind == VanillaFirstPersonItemLayer.ToolKind.SHOVEL
                  ? new UseItemStateMachine.UseSelection(PunchyAnimationManager.resolveHandedClip("mining_use_digging", client, hand, preferredOption), null)
                  : new UseItemStateMachine.UseSelection(PunchyAnimationManager.resolveHandedClip("interact", client, hand, preferredOption), null);
              }
            }
          }
        }
      }
    } else {
      return new UseItemStateMachine.UseSelection(PunchyAnimationManager.INTERACT_CLIP, null);
    }
  }

  private boolean isFallbackAttackCandidate(MinecraftClient client, Hand hand, ItemStack stack) {
    if (client == null || hand == null) {
      return false;
    } else if (stack != null && !stack.isEmpty()) {
      VanillaFirstPersonItemLayer.ToolKind kind = ToolKindResolver.resolveItemKind(stack, VanillaFirstPersonItemLayer.ToolKind.INGREDIENT);
      return kind != VanillaFirstPersonItemLayer.ToolKind.SWORD
          && kind != VanillaFirstPersonItemLayer.ToolKind.MACE
          && kind != VanillaFirstPersonItemLayer.ToolKind.SPEAR
          && kind != VanillaFirstPersonItemLayer.ToolKind.TRIDENT
        ? BetterCombatCompat.isWeaponStack(stack)
        : true;
    } else {
      return hand == Hand.MAIN_HAND;
    }
  }

  private AnimationClip resolveFallbackAttackClip(MinecraftClient client, Hand hand, ItemStack stack) {
    if (client == null) {
      return PunchyAnimationManager.ATTACK_CLIP;
    } else if (stack != null && !stack.isEmpty()) {
      if (stack.getItem() instanceof MaceItem) {
        AnimationClip mace = PunchyAnimationManager.resolveHandedClip("attack_mace", client, hand);
        if (mace != null) {
          return mace;
        }
      }

      if (stack.getItem() instanceof TridentItem) {
        AnimationClip trident = PunchyAnimationManager.resolveHandedClip("attack_trident", client, hand);
        if (trident != null) {
          return trident;
        }
      }

      VanillaFirstPersonItemLayer.ToolKind kind = ToolKindResolver.resolveItemKind(stack, VanillaFirstPersonItemLayer.ToolKind.INGREDIENT);
      if (kind == VanillaFirstPersonItemLayer.ToolKind.SPEAR) {
        AnimationClip spear = PunchyAnimationManager.resolveHandedClip("attack_spear", client, hand);
        if (spear != null) {
          return spear;
        }
      }

      return PunchyAnimationManager.resolveHandedClip("attack", client, hand);
    } else {
      AnimationClip punch = PunchyAnimationManager.resolveHandedClip("punch", client, hand);
      return punch != null ? punch : PunchyAnimationManager.PUNCH_CLIP;
    }
  }

  private AnimationClip resolveThrowableUseClip(MinecraftClient client, Hand hand, ItemStack liveStack, UseActionTracker.TriggerType triggerType) {
    ItemStack stack = this.resolveThrowableContextStack(liveStack, hand, triggerType);
    if (client != null && hand != null && this.isThrowableUseStack(stack)) {
      PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "useItem");
      if (entry != null) {
        String explicitName = null;
        if (entry.throw_animation != null && !entry.throw_animation.isBlank()) {
          explicitName = entry.throw_animation.trim();
        } else {
          explicitName = CustomAnimationResolver.resolveSingleName(entry);
        }

        AnimationClip explicit = PunchyAnimationManager.resolveNamedClip(explicitName, client, hand);
        if (explicit != null) {
          return explicit;
        }
      }

      return PunchyAnimationManager.resolveHandedClip("throw_item", client, hand, PunchyTuningConfig.getMixPreferredOptionForStack(stack));
    } else {
      return null;
    }
  }

  private boolean isThrowableUseStack(ItemStack stack) {
    return stack != null && !stack.isEmpty()
      ? stack.isOf(Items.SPLASH_POTION)
        || stack.isOf(Items.LINGERING_POTION)
        || stack.isOf(Items.EXPERIENCE_BOTTLE)
        || stack.isOf(Items.SNOWBALL)
        || stack.isOf(Items.EGG)
        || stack.isOf(Items.ENDER_PEARL)
        || stack.isOf(Items.ENDER_EYE)
      : false;
  }

  private ItemStack resolveThrowableContextStack(ItemStack liveStack, Hand hand, UseActionTracker.TriggerType triggerType) {
    if (liveStack != null && !liveStack.isEmpty()) {
      return liveStack;
    } else if (triggerType == UseActionTracker.TriggerType.USE_ITEM && hand != null) {
      ItemStack pending = consumePendingThrowableSnapshot(hand);
      return this.isThrowableUseStack(pending) ? pending : ItemStack.EMPTY;
    } else {
      return liveStack == null ? ItemStack.EMPTY : liveStack;
    }
  }

  public static void capturePendingThrowableSnapshot(Hand hand, ItemStack stack) {
    if (hand != null && isThrowableStatic(stack)) {
      ItemStack copy = stack.copy();
      if (hand == Hand.OFF_HAND) {
        pendingThrowableOff = copy;
      } else {
        pendingThrowableMain = copy;
      }
    } else {
      clearPendingThrowableSnapshot(hand);
    }
  }

  public static void capturePendingDropSnapshot(Hand hand, ItemStack stack) {
    if (hand != null && stack != null && !stack.isEmpty()) {
      ItemStack copy = stack.copy();
      if (hand == Hand.OFF_HAND) {
        pendingDropOff = copy;
      } else {
        pendingDropMain = copy;
      }
    } else {
      clearPendingDropSnapshot(hand);
    }
  }

  public static void capturePendingBoneMealUseOnSnapshot(Hand hand, ItemStack stack) {
    if (hand != null && isBoneMealStatic(stack)) {
      ItemStack copy = stack.copy();
      if (hand == Hand.OFF_HAND) {
        pendingBoneMealUseOnOff = copy;
      } else {
        pendingBoneMealUseOnMain = copy;
      }
    } else {
      clearPendingBoneMealUseOnSnapshot(hand);
    }
  }

  public static boolean hasPendingBoneMealUseOnSnapshot(Hand hand) {
    return isBoneMealStatic(peekPendingBoneMealUseOnSnapshot(hand));
  }

  public static void requestSwordBlockingCompat(Hand hand) {
    pendingSwordBlockingCompatHand = hand == null ? Hand.MAIN_HAND : hand;
  }

  private static Hand consumePendingSwordBlockingCompatHand() {
    Hand hand = pendingSwordBlockingCompatHand;
    pendingSwordBlockingCompatHand = null;
    return hand;
  }

  public static void clearPendingThrowableSnapshot(Hand hand) {
    if (hand == null || hand == Hand.MAIN_HAND) {
      pendingThrowableMain = ItemStack.EMPTY;
    }

    if (hand == null || hand == Hand.OFF_HAND) {
      pendingThrowableOff = ItemStack.EMPTY;
    }
  }

  private static ItemStack consumePendingThrowableSnapshot(Hand hand) {
    if (hand == Hand.OFF_HAND) {
      ItemStack snapshot = pendingThrowableOff;
      pendingThrowableOff = ItemStack.EMPTY;
      return snapshot == null ? ItemStack.EMPTY : snapshot;
    } else {
      ItemStack snapshot = pendingThrowableMain;
      pendingThrowableMain = ItemStack.EMPTY;
      return snapshot == null ? ItemStack.EMPTY : snapshot;
    }
  }

  private static void clearPendingDropSnapshot(Hand hand) {
    if (hand == null || hand == Hand.MAIN_HAND) {
      pendingDropMain = ItemStack.EMPTY;
    }

    if (hand == null || hand == Hand.OFF_HAND) {
      pendingDropOff = ItemStack.EMPTY;
    }
  }

  private static ItemStack peekPendingDropSnapshot(Hand hand) {
    if (hand == Hand.OFF_HAND) {
      return pendingDropOff == null ? ItemStack.EMPTY : pendingDropOff;
    } else {
      return pendingDropMain == null ? ItemStack.EMPTY : pendingDropMain;
    }
  }

  private ItemStack resolveUseContextStack(ItemStack liveStack, Hand hand, UseActionTracker.TriggerType triggerType) {
    ItemStack stack = this.resolveDropContextStack(liveStack, hand, triggerType);
    if (triggerType == UseActionTracker.TriggerType.USE_ITEM_ON && hand != null && !this.isBoneMealStack(stack)) {
      ItemStack pending = peekPendingBoneMealUseOnSnapshot(hand);
      return this.isBoneMealStack(pending) ? pending : stack;
    } else {
      return stack;
    }
  }

  private ItemStack resolveDropContextStack(ItemStack liveStack, Hand hand, UseActionTracker.TriggerType triggerType) {
    if (triggerType == UseActionTracker.TriggerType.DROP_ITEM && hand != null) {
      ItemStack pending = peekPendingDropSnapshot(hand);
      return pending != null && !pending.isEmpty() ? pending : (liveStack == null ? ItemStack.EMPTY : liveStack);
    } else {
      return liveStack == null ? ItemStack.EMPTY : liveStack;
    }
  }

  private static void clearPendingBoneMealUseOnSnapshot(Hand hand) {
    if (hand == null || hand == Hand.MAIN_HAND) {
      pendingBoneMealUseOnMain = ItemStack.EMPTY;
    }

    if (hand == null || hand == Hand.OFF_HAND) {
      pendingBoneMealUseOnOff = ItemStack.EMPTY;
    }
  }

  private static ItemStack peekPendingBoneMealUseOnSnapshot(Hand hand) {
    if (hand == Hand.OFF_HAND) {
      return pendingBoneMealUseOnOff == null ? ItemStack.EMPTY : pendingBoneMealUseOnOff;
    } else {
      return pendingBoneMealUseOnMain == null ? ItemStack.EMPTY : pendingBoneMealUseOnMain;
    }
  }

  private boolean shouldResolveThrowableUse(UseActionTracker.TriggerType triggerType) {
    return !this.isInteractionAwareTrigger(triggerType) && triggerType != UseActionTracker.TriggerType.DROP_ITEM;
  }

  private boolean isBoneMealStack(ItemStack stack) {
    return isBoneMealStatic(stack);
  }

  private static boolean isBoneMealStatic(ItemStack stack) {
    return stack != null && stack.isOf(Items.BONE_MEAL);
  }

  private static boolean isThrowableStatic(ItemStack stack) {
    return stack != null && !stack.isEmpty()
      ? stack.isOf(Items.SPLASH_POTION)
        || stack.isOf(Items.LINGERING_POTION)
        || stack.isOf(Items.EXPERIENCE_BOTTLE)
        || stack.isOf(Items.SNOWBALL)
        || stack.isOf(Items.EGG)
        || stack.isOf(Items.ENDER_PEARL)
        || stack.isOf(Items.ENDER_EYE)
      : false;
  }

  private boolean shouldForceSwordBlockingPlay(MinecraftClient client) {
    if (client == null || client.player == null) {
      return false;
    } else if (!SwordBlockingMechanicsCompat.shouldUseBlockingAnimation(client.player.getActiveHand())) {
      return false;
    } else {
      AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      return current == null ? false : this.isAttackClip(current);
    }
  }

  private boolean shouldBlendFromAttackToBlocking(AnimationClip nextClip) {
    if (nextClip == null) {
      return false;
    } else if (!PunchyAnimationManager.isClipNamed(nextClip, "sword_blocking_compat")) {
      return false;
    } else if (!PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
      return false;
    } else {
      AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      return current == null ? false : this.isAttackClip(current);
    }
  }

  private void clearUseItemState(boolean clearSuppression) {
    ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "useItem");
    ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "useItem");
    AnimationClip currentClip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    boolean keepDualHandedSource = PunchyAnimationManager.POSE_HANDLER.isPlaying()
      && currentClip != null
      && PunchyAnimationManager.hasAnyDualHandedEffect(currentClip);
    this.holdOnLastFrame = false;
    this.activeClip = null;
    this.stopImmediate = false;
    this.skipBlendOut = false;
    this.wasUsing = false;
    if (clearSuppression) {
      this.swordBlockingSuppressed = false;
    }

    if (!keepDualHandedSource) {
      PunchyAnimationManager.clearSourceHand();
    }
  }

  private boolean isChargeItem(ItemStack stack) {
    return stack == null
      ? false
      : stack.getItem() instanceof BowItem || stack.getItem() instanceof CrossbowItem || stack.getItem() instanceof TridentItem;
  }

  private boolean shouldBlockChargeForTrigger(UseActionTracker.TriggerType triggerType) {
    return triggerType == null || triggerType == UseActionTracker.TriggerType.USE_ITEM;
  }

  private boolean isInteractionAwareTrigger(UseActionTracker.TriggerType triggerType) {
    return triggerType == UseActionTracker.TriggerType.USE_ITEM_ON
      || triggerType == UseActionTracker.TriggerType.INTERACT
      || triggerType == UseActionTracker.TriggerType.INTERACT_AT;
  }

  private BlockState resolveBlockState(MinecraftClient client, BlockHitResult hit) {
    return client != null && client.world != null && hit != null ? client.world.getBlockState(hit.getBlockPos()) : null;
  }

  private boolean isAttackClip(AnimationClip clip) {
    if (clip == null) {
      return false;
    } else if (PunchyAnimationManager.isClipNamed(clip, "attack")) {
      return true;
    } else {
      String name = clip.getName();
      return name != null && name.toLowerCase(Locale.ROOT).contains("attack");
    }
  }

  private AnimationClip resolveFishingRodUseClip(MinecraftClient client, Hand hand, ItemStack stack) {
    if (client == null || client.player == null || stack == null || stack.isEmpty()) {
      return null;
    } else if (!(stack.getItem() instanceof FishingRodItem)) {
      return null;
    } else {
      PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "fishingrod");
      if (entry == null) {
        return null;
      } else {
        boolean castActive = this.isFishingRodCastActive(client);
        String explicitName = castActive ? entry.pull_animation : entry.throw_animation;
        if (explicitName == null || explicitName.isBlank()) {
          explicitName = CustomAnimationResolver.resolveSingleName(entry);
        }

        return explicitName != null && !explicitName.isBlank() ? PunchyAnimationManager.resolveNamedClip(explicitName.trim(), client, hand) : null;
      }
    }
  }

  private boolean isFishingRodCastActive(MinecraftClient client) {
    return client != null && client.player != null ? ((PlayerFishingAccessor)client.player).punchy$getFishing() != null : false;
  }

  private boolean isBowUseActive(MinecraftClient client) {
    if (client != null && client.player != null) {
      ItemStack usingStack = client.player.getActiveItem();
      return client.player.isUsingItem()
        && usingStack.getItem() instanceof BowItem
        && client.options != null
        && client.options.useKey.isPressed();
    } else {
      return false;
    }
  }

  private boolean isSpearUseActive(MinecraftClient client) {
    if (client != null && client.player != null) {
      ItemStack usingStack = client.player.getActiveItem();
      return client.player.isUsingItem()
        && SpearStateMachine.isSpearStack(usingStack)
        && client.options != null
        && client.options.useKey.isPressed();
    } else {
      return false;
    }
  }

  private boolean isCrossbowUseActive(MinecraftClient client) {
    if (client != null && client.player != null) {
      ItemStack usingStack = client.player.getActiveItem();
      return client.player.isUsingItem()
        && usingStack.getItem() instanceof CrossbowItem
        && client.options != null
        && client.options.useKey.isPressed();
    } else {
      return false;
    }
  }

  private record UseSelection(AnimationClip clip, PunchyTuningConfig.CustomAnimationEntry entry) {
  }
}
