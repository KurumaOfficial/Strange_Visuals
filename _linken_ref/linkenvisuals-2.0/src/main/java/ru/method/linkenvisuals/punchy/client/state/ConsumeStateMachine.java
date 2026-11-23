package ru.method.linkenvisuals.punchy.client.state;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.consume.UseAction;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public class ConsumeStateMachine {
  private static volatile boolean equipBlockedByConsumeAnimation;
  private static volatile boolean suppressUseAfterConsume;
  private static volatile Arm forcedRenderArm;
  private static volatile ItemStack forcedRenderStack = ItemStack.EMPTY;
  private boolean wasConsuming;
  private boolean finishingConsume;
  private boolean swapOnLastFramePending;
  private boolean swappedOnLastFrame;
  private AnimationClip activeClip;
  private Hand activeHand;
  private boolean skipBlendOut;
  private ConsumeStateMachine.ConsumeV2Phase consumeV2Phase = ConsumeStateMachine.ConsumeV2Phase.NONE;
  private AnimationClip consumeV2StartClip;
  private AnimationClip consumeV2LoopClip;
  private AnimationClip consumeV2EndClip;
  private PunchyTuningConfig.CustomAnimationEntry consumeV2Entry;
  private ItemStack lastConsumeV2Stack = ItemStack.EMPTY;

  public ConsumeStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      boolean useDown = client.options != null && client.options.useKey.isPressed();
      if (!useDown) {
        suppressUseAfterConsume = false;
      }

      boolean usingItem = client.player.isUsingItem();
      ItemStack usingStack = client.player.getActiveItem();
      boolean consuming = usingItem && useDown && isConsumeStack(usingStack);
      if (this.finishingConsume) {
        if (consuming) {
          PunchyAnimationManager.POSE_HANDLER.setLooping(false);
          PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
          this.finishingConsume = false;
          this.swapOnLastFramePending = false;
          this.swappedOnLastFrame = false;
          this.activeClip = null;
          this.skipBlendOut = false;
          this.resetConsumeV2();
          PunchyAnimationManager.clearSourceHand();
        }

        if (this.shouldReleaseFinishingForEquip(client)) {
          PunchyAnimationManager.POSE_HANDLER.setLooping(false);
          PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
          this.finishingConsume = false;
          this.swapOnLastFramePending = false;
          this.swappedOnLastFrame = false;
          this.activeClip = null;
          this.skipBlendOut = false;
          this.resetConsumeV2();
          PunchyAnimationManager.clearSourceHand();
          clearForcedRenderStack();
          equipBlockedByConsumeAnimation = false;
        }

        UseActionTracker.clear();
        AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
        boolean stillFinishing = current != null
          && this.activeClip != null
          && current == this.activeClip
          && (PunchyAnimationManager.POSE_HANDLER.isPlaying() || PunchyAnimationManager.POSE_HANDLER.isBlendOutActive());
        if (stillFinishing) {
          if (this.swapOnLastFramePending && !this.swappedOnLastFrame) {
            float time = PunchyAnimationManager.POSE_HANDLER.getCurrentTime();
            float length = this.activeClip.getLength();
            if (length <= 0.0F || time >= length - 1.0E-4F) {
              clearForcedRenderStack();
              HandEquipStateMachine.requestRenderedSync();
              this.swappedOnLastFrame = true;
            }
          }

          equipBlockedByConsumeAnimation = true;
          return;
        }

        this.finishingConsume = false;
        this.swapOnLastFramePending = false;
        this.swappedOnLastFrame = false;
        this.activeClip = null;
        this.activeHand = null;
        this.skipBlendOut = false;
        this.resetConsumeV2();
        PunchyAnimationManager.clearSourceHand();
        clearForcedRenderStack();
        suppressUseAfterConsume = true;
      }

      Hand consumeHand = client.player.getActiveHand();
      if (consumeHand == null) {
        consumeHand = Hand.MAIN_HAND;
      }

      if (consuming && this.wasConsuming && this.activeHand != null && consumeHand != this.activeHand) {
        this.interruptConsumeForHandSwap(client, consumeHand);
      } else if (!consuming || !HandEquipStateMachine.isEquipInProgress() || HandEquipStateMachine.abortEquipForAction(client, consumeHand)) {
        if (consuming) {
          UseActionTracker.clear();
          suppressUseAfterConsume = true;
          equipBlockedByConsumeAnimation = true;
          if (PunchyAnimationManager.isHandBlacklisted(client, consumeHand)) {
            if (this.wasConsuming) {
              PunchyAnimationManager.POSE_HANDLER.setLooping(false);
              PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
              PunchyAnimationManager.clearSourceHand();
            }

            this.wasConsuming = false;
            this.finishingConsume = false;
            this.activeClip = null;
            this.activeHand = null;
            equipBlockedByConsumeAnimation = false;
            this.resetConsumeV2();
            clearForcedRenderStack();
          } else {
            ConsumeStateMachine.ConsumeSelection selection = this.resolveConsumeClip(usingStack);
            if (selection.isV2()) {
              this.tickConsumeV2(client, consumeHand, usingStack, selection);
            } else {
              AnimationClip clip = selection.clip;
              if (clip != null && (!this.wasConsuming || this.activeClip != clip || !PunchyAnimationManager.POSE_HANDLER.isPlaying())) {
                this.playConsume(client, consumeHand, usingStack, clip, selection.entry);
              }

              if (this.consumeV2Phase != ConsumeStateMachine.ConsumeV2Phase.NONE) {
                this.resetConsumeV2();
              }
            }

            this.wasConsuming = true;
            this.finishingConsume = false;
            this.swapOnLastFramePending = false;
            this.swappedOnLastFrame = false;
            this.activeHand = consumeHand;
          }
        } else {
          if (this.wasConsuming) {
            boolean functionalSwapDuringConsume = this.isFunctionalSwapDuringConsume(client);
            boolean consumeCompleted = !usingItem && useDown && !functionalSwapDuringConsume;
            if (this.consumeV2Phase != ConsumeStateMachine.ConsumeV2Phase.NONE && this.consumeV2EndClip != null) {
              this.transitionToConsumeV2End(this.activeHand);
              this.finishingConsume = true;
              this.swapOnLastFramePending = consumeCompleted;
              this.swappedOnLastFrame = false;
              equipBlockedByConsumeAnimation = true;
              suppressUseAfterConsume = true;
            } else if (consumeCompleted) {
              PunchyAnimationManager.POSE_HANDLER.setLooping(false);
              if (this.skipBlendOut) {
                PunchyAnimationManager.POSE_HANDLER.setBlendOutDurationNext(0.0F);
              }

              PunchyAnimationManager.POSE_HANDLER.releaseHold();
              PunchyAnimationManager.POSE_HANDLER.requestStopAfterCurrent();
              this.finishingConsume = true;
              this.swapOnLastFramePending = true;
              this.swappedOnLastFrame = false;
              equipBlockedByConsumeAnimation = true;
              suppressUseAfterConsume = true;
            } else {
              PunchyAnimationManager.POSE_HANDLER.setLooping(false);
              if (this.skipBlendOut) {
                PunchyAnimationManager.POSE_HANDLER.setBlendOutDurationNext(0.0F);
              }

              PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
              this.finishingConsume = false;
              this.swapOnLastFramePending = false;
              this.swappedOnLastFrame = false;
              equipBlockedByConsumeAnimation = false;
              this.resetConsumeV2();
              clearForcedRenderStack();
              if (functionalSwapDuringConsume) {
                HandEquipStateMachine.cancelOffhandTransitionForPoseOverride(client.player);
                HandEquipStateMachine.requestRenderedSync();
              }
            }
          }

          this.wasConsuming = false;
          if (!this.finishingConsume) {
            this.swapOnLastFramePending = false;
            this.swappedOnLastFrame = false;
            equipBlockedByConsumeAnimation = false;
            this.resetConsumeV2();
            clearForcedRenderStack();
          }
        }
      }
    } else {
      equipBlockedByConsumeAnimation = false;
      clearForcedRenderStack();
    }
  }

  public static boolean isEquipBlockedByConsumeAnimation() {
    return equipBlockedByConsumeAnimation;
  }

  public static boolean isUseSuppressedAfterConsume() {
    return suppressUseAfterConsume;
  }

  public static ItemStack getForcedRenderStack(Arm arm) {
    if (arm == null) {
      return ItemStack.EMPTY;
    } else {
      return forcedRenderArm == arm && forcedRenderStack != null && !forcedRenderStack.isEmpty() ? forcedRenderStack : ItemStack.EMPTY;
    }
  }

  public static String getForcedConsumeTypeForArm(Arm arm) {
    if (arm == null) {
      return null;
    } else if (forcedRenderArm == arm && forcedRenderStack != null && !forcedRenderStack.isEmpty()) {
      UseAction useAnim = forcedRenderStack.getUseAction();
      if (useAnim == UseAction.DRINK) {
        return "useDrink";
      } else {
        return useAnim == UseAction.EAT ? "useEat" : null;
      }
    } else {
      return null;
    }
  }

  private void updateForcedRenderStack(Hand hand, ItemStack sourceStack) {
    MinecraftClient client = MinecraftClient.getInstance();
    if (client != null && client.player != null && hand != null) {
      Arm arm = PunchyAnimationManager.getUseArm(client, hand);
      if (sourceStack != null && !sourceStack.isEmpty()) {
        forcedRenderArm = arm;
        forcedRenderStack = sourceStack.copy();
      }
    }
  }

  private static void clearForcedRenderStack() {
    forcedRenderArm = null;
    forcedRenderStack = ItemStack.EMPTY;
  }

  private void playConsume(MinecraftClient client, Hand hand, ItemStack sourceStack, AnimationClip clip, PunchyTuningConfig.CustomAnimationEntry entry) {
    PunchyAnimationManager.setSourceHand(client, hand);
    this.updateForcedRenderStack(hand, sourceStack);
    Arm arm = PunchyAnimationManager.getUseArm(client, hand);
    PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
    PunchyAnimationManager.POSE_HANDLER.setLooping(false);
    float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
    boolean skipBlendIn = CustomAnimationResolver.shouldSkipBlendInOnIdlePose() || entry == null || CustomAnimationResolver.shouldSkipBlendIn(entry);
    PunchyAnimationManager.POSE_HANDLER.play(clip, speedMultiplier, skipBlendIn, clip.isHoldOnLastFrame());
    this.activeClip = clip;
    this.skipBlendOut = CustomAnimationResolver.shouldSkipBlendOut(entry);
  }

  private void tickConsumeV2(MinecraftClient client, Hand hand, ItemStack stack, ConsumeStateMachine.ConsumeSelection selection) {
    if (!selection.isV2Valid()) {
      this.resetConsumeV2();
    } else {
      boolean needsRestart = this.consumeV2Phase == ConsumeStateMachine.ConsumeV2Phase.NONE
        || this.consumeV2Entry != selection.entry
        || this.hasConsumeStackChanged(this.lastConsumeV2Stack, stack);
      if (needsRestart) {
        this.consumeV2Entry = selection.entry;
        this.consumeV2StartClip = selection.start;
        this.consumeV2LoopClip = selection.loop;
        this.consumeV2EndClip = selection.end;
        this.skipBlendOut = CustomAnimationResolver.shouldSkipBlendOut(selection.entry);
        this.startConsumeV2(client, hand, stack, this.consumeV2StartClip, selection.entry);
        this.lastConsumeV2Stack = this.copyStack(stack);
      } else {
        this.skipBlendOut = CustomAnimationResolver.shouldSkipBlendOut(selection.entry);
        ConsumeStateMachine.PoseHandlerWrapper handler = new ConsumeStateMachine.PoseHandlerWrapper();
        switch (this.consumeV2Phase) {
          case START:
            if (!handler.isPlaying(this.consumeV2StartClip)) {
              this.transitionToConsumeV2Loop(client, hand, this.consumeV2LoopClip, selection.entry);
            }
            break;
          case LOOP:
            if (!handler.isPlaying(this.consumeV2LoopClip)) {
              this.transitionToConsumeV2Loop(client, hand, this.consumeV2LoopClip, selection.entry);
            } else {
              PunchyAnimationManager.POSE_HANDLER.setLooping(true);
            }
            break;
          case END:
            if (!handler.isPlaying(this.consumeV2EndClip) && !handler.isCurrentOrBlending(this.consumeV2EndClip)) {
              this.resetConsumeV2();
            }
        }

        this.lastConsumeV2Stack = this.copyStack(stack);
      }
    }
  }

  private void startConsumeV2(MinecraftClient client, Hand hand, ItemStack sourceStack, AnimationClip startClip, PunchyTuningConfig.CustomAnimationEntry entry) {
    if (client != null && startClip != null) {
      PunchyAnimationManager.setSourceHand(client, hand);
      this.updateForcedRenderStack(hand, sourceStack);
      Arm arm = PunchyAnimationManager.getUseArm(client, hand);
      PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
      PunchyAnimationManager.POSE_HANDLER.setLooping(false);
      float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(startClip);
      boolean skipBlendIn = CustomAnimationResolver.shouldSkipBlendInOnIdlePose() || entry == null || CustomAnimationResolver.shouldSkipBlendIn(entry);
      PunchyAnimationManager.POSE_HANDLER.play(startClip, speedMultiplier, skipBlendIn, false);
      this.activeClip = startClip;
      this.consumeV2Phase = ConsumeStateMachine.ConsumeV2Phase.START;
    }
  }

  private void transitionToConsumeV2Loop(MinecraftClient client, Hand hand, AnimationClip loopClip, PunchyTuningConfig.CustomAnimationEntry entry) {
    if (client != null && loopClip != null) {
      Arm arm = PunchyAnimationManager.getUseArm(client, hand);
      PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
      PunchyAnimationManager.POSE_HANDLER.setLooping(true);
      float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(loopClip);
      boolean skipBlendIn = CustomAnimationResolver.shouldSkipBlendInOnIdlePose() || entry == null || CustomAnimationResolver.shouldSkipBlendIn(entry);
      PunchyAnimationManager.POSE_HANDLER.setBlendInDurationNext(0.06F);
      PunchyAnimationManager.POSE_HANDLER.play(loopClip, speedMultiplier, skipBlendIn, false);
      this.activeClip = loopClip;
      this.consumeV2Phase = ConsumeStateMachine.ConsumeV2Phase.LOOP;
    }
  }

  private void transitionToConsumeV2End(Hand hand) {
    if (this.consumeV2EndClip != null) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client != null) {
        PunchyAnimationManager.setSourceHand(client, hand == null ? Hand.MAIN_HAND : hand);
        Arm arm = PunchyAnimationManager.getUseArm(client, hand == null ? Hand.MAIN_HAND : hand);
        PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
      }

      PunchyAnimationManager.POSE_HANDLER.setLooping(false);
      float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(this.consumeV2EndClip);
      PunchyAnimationManager.POSE_HANDLER.setBlendInDurationNext(0.0F);
      PunchyAnimationManager.POSE_HANDLER.play(this.consumeV2EndClip, speedMultiplier, true, false);
      this.activeClip = this.consumeV2EndClip;
      this.consumeV2Phase = ConsumeStateMachine.ConsumeV2Phase.END;
    }
  }

  private boolean hasConsumeStackChanged(ItemStack previous, ItemStack current) {
    ItemStack prev = previous == null ? ItemStack.EMPTY : previous;
    ItemStack now = current == null ? ItemStack.EMPTY : current;
    return !ItemStack.areItemsAndComponentsEqual(prev, now);
  }

  private ItemStack copyStack(ItemStack stack) {
    return stack != null && !stack.isEmpty() ? stack.copy() : ItemStack.EMPTY;
  }

  private void resetConsumeV2() {
    this.consumeV2Phase = ConsumeStateMachine.ConsumeV2Phase.NONE;
    this.consumeV2StartClip = null;
    this.consumeV2LoopClip = null;
    this.consumeV2EndClip = null;
    this.consumeV2Entry = null;
    this.lastConsumeV2Stack = ItemStack.EMPTY;
  }

  public static boolean isConsumeStack(ItemStack stack) {
    if (stack == null || stack.isEmpty()) {
      return false;
    } else if (isThrowableDrinkLikeStack(stack)) {
      return false;
    } else {
      UseAction useAnim = stack.getUseAction();
      return useAnim == UseAction.EAT || useAnim == UseAction.DRINK;
    }
  }

  private static boolean isThrowableDrinkLikeStack(ItemStack stack) {
    return stack.isOf(Items.SPLASH_POTION)
      || stack.isOf(Items.LINGERING_POTION)
      || stack.isOf(Items.EXPERIENCE_BOTTLE)
      || stack.isOf(Items.SNOWBALL)
      || stack.isOf(Items.EGG)
      || stack.isOf(Items.ENDER_PEARL)
      || stack.isOf(Items.ENDER_EYE);
  }

  private ConsumeStateMachine.ConsumeSelection resolveConsumeClip(ItemStack stack) {
    if (stack != null && !stack.isEmpty()) {
      UseAction useAnim = stack.getUseAction();
      MinecraftClient client = MinecraftClient.getInstance();
      Hand hand = client != null && client.player != null ? client.player.getActiveHand() : Hand.MAIN_HAND;
      if (hand == null) {
        hand = Hand.MAIN_HAND;
      }

      PunchyTuningConfig.CustomAnimationEntry v2EntryExplicit = this.findConsumeV2Entry(stack, useAnim, false);
      if (v2EntryExplicit != null) {
        ConsumeStateMachine.ConsumeSelection v2Selection = this.resolveConsumeV2Selection(client, hand, stack, v2EntryExplicit);
        if (v2Selection.isV2Valid()) {
          return v2Selection;
        }
      }

      PunchyTuningConfig.CustomAnimationEntry entryExplicit = this.findConsumeLegacyEntry(stack, useAnim, false);
      if (entryExplicit != null) {
        String targetType = useAnim == UseAction.EAT ? "useEat" : "useDrink";
        CustomAnimationResolver.ClipLookup lookup = CustomAnimationResolver.resolveNamedOrTypeFallback(stack, targetType, entryExplicit, client, hand);
        if (lookup.clip() != null) {
          return ConsumeStateMachine.ConsumeSelection.single(lookup.clip(), entryExplicit);
        }
      }

      PunchyTuningConfig.CustomAnimationEntry entryMerged = this.findConsumeLegacyEntry(stack, useAnim, true);
      if (entryMerged != null) {
        String targetType = useAnim == UseAction.EAT ? "useEat" : "useDrink";
        CustomAnimationResolver.ClipLookup lookup = CustomAnimationResolver.resolveNamedOrTypeFallback(stack, targetType, entryMerged, client, hand);
        if (lookup.clip() != null) {
          return ConsumeStateMachine.ConsumeSelection.single(lookup.clip(), entryMerged);
        }
      }

      PunchyTuningConfig.CustomAnimationEntry v2EntryMerged = this.findConsumeV2Entry(stack, useAnim, true);
      if (v2EntryMerged != null) {
        ConsumeStateMachine.ConsumeSelection v2Selection = this.resolveConsumeV2Selection(client, hand, stack, v2EntryMerged);
        if (v2Selection.isV2Valid()) {
          return v2Selection;
        }
      }

      if (useAnim == UseAction.EAT) {
        return ConsumeStateMachine.ConsumeSelection.single(PunchyAnimationManager.resolveHandedClip("use_eat", client, hand), null);
      } else {
        return useAnim == UseAction.DRINK
          ? ConsumeStateMachine.ConsumeSelection.single(PunchyAnimationManager.resolveHandedClip("use_drink", client, hand), null)
          : ConsumeStateMachine.ConsumeSelection.single(null, null);
      }
    } else {
      return ConsumeStateMachine.ConsumeSelection.single(null, null);
    }
  }

  private PunchyTuningConfig.CustomAnimationEntry findConsumeV2Entry(ItemStack stack, UseAction useAnim, boolean includeDefaults) {
    if (useAnim == UseAction.EAT) {
      PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "eating", includeDefaults);
      if (entry == null) {
        entry = CustomAnimationResolver.findEntry(stack, "eating_v2", includeDefaults);
      }

      if (entry == null) {
        entry = CustomAnimationResolver.findEntry(stack, "useitem_v2", includeDefaults);
      }

      if (entry == null) {
        entry = CustomAnimationResolver.findEntry(stack, "useeat_v2", includeDefaults);
      }

      if (entry == null) {
        entry = CustomAnimationResolver.findEntry(stack, "use_eat_v2", includeDefaults);
      }

      return entry;
    } else if (useAnim == UseAction.DRINK) {
      PunchyTuningConfig.CustomAnimationEntry entryx = CustomAnimationResolver.findEntry(stack, "drinking", includeDefaults);
      if (entryx == null) {
        entryx = CustomAnimationResolver.findEntry(stack, "drinking_v2", includeDefaults);
      }

      if (entryx == null) {
        entryx = CustomAnimationResolver.findEntry(stack, "useitem_v2", includeDefaults);
      }

      if (entryx == null) {
        entryx = CustomAnimationResolver.findEntry(stack, "usedrink_v2", includeDefaults);
      }

      if (entryx == null) {
        entryx = CustomAnimationResolver.findEntry(stack, "use_drink_v2", includeDefaults);
      }

      return entryx;
    } else {
      return null;
    }
  }

  private PunchyTuningConfig.CustomAnimationEntry findConsumeLegacyEntry(ItemStack stack, UseAction useAnim, boolean includeDefaults) {
    if (useAnim == UseAction.EAT) {
      PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "useEat", includeDefaults);
      if (entry == null) {
        entry = CustomAnimationResolver.findEntry(stack, "use_eat", includeDefaults);
      }

      return entry;
    } else if (useAnim == UseAction.DRINK) {
      PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "useDrink", includeDefaults);
      if (entry == null) {
        entry = CustomAnimationResolver.findEntry(stack, "use_drink", includeDefaults);
      }

      return entry;
    } else {
      return null;
    }
  }

  public boolean isActive() {
    return this.wasConsuming && this.activeClip != null;
  }

  private boolean shouldReleaseFinishingForEquip(MinecraftClient client) {
    if (this.finishingConsume && client != null && client.player != null && this.activeHand != null) {
      ItemStack reference = forcedRenderStack == null ? ItemStack.EMPTY : forcedRenderStack;
      if (reference.isEmpty()) {
        return false;
      } else {
        ItemStack current = client.player.getStackInHand(this.activeHand);
        ItemStack now = current == null ? ItemStack.EMPTY : current;
        return !ItemStack.areItemsAndComponentsEqual(reference, now);
      }
    } else {
      return false;
    }
  }

  private void interruptConsumeForHandSwap(MinecraftClient client, Hand newHand) {
    PunchyAnimationManager.POSE_HANDLER.setLooping(false);
    PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
    PunchyAnimationManager.clearSourceHand();
    this.wasConsuming = false;
    this.finishingConsume = false;
    this.swapOnLastFramePending = false;
    this.swappedOnLastFrame = false;
    this.activeClip = null;
    this.activeHand = null;
    this.skipBlendOut = false;
    suppressUseAfterConsume = false;
    equipBlockedByConsumeAnimation = false;
    this.resetConsumeV2();
    clearForcedRenderStack();
    HandEquipStateMachine.cancelOffhandTransitionForPoseOverride(client.player);
    HandEquipStateMachine.requestRenderedSync();
    if (newHand == Hand.OFF_HAND) {
      HandEquipStateMachine.triggerPickupEquipCycle(client, Hand.OFF_HAND);
    }
  }

  private boolean isFunctionalSwapDuringConsume(MinecraftClient client) {
    if (client != null && client.player != null && this.activeHand != null) {
      ItemStack reference = forcedRenderStack == null ? ItemStack.EMPTY : forcedRenderStack;
      if (reference.isEmpty()) {
        return false;
      } else {
        ItemStack activeNow = client.player.getStackInHand(this.activeHand);
        Hand oppositeHand = this.activeHand == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND;
        ItemStack oppositeNow = client.player.getStackInHand(oppositeHand);
        return !ItemStack.areItemsAndComponentsEqual(reference, activeNow) && ItemStack.areItemsAndComponentsEqual(reference, oppositeNow);
      }
    } else {
      return false;
    }
  }

  private ConsumeStateMachine.ConsumeSelection resolveConsumeV2Selection(
    MinecraftClient client, Hand hand, ItemStack stack, PunchyTuningConfig.CustomAnimationEntry entry
  ) {
    if (client != null && entry != null) {
      String preferredOption = PunchyTuningConfig.getMixPreferredOptionForEntry(stack, entry);
      AnimationClip start = this.resolveNamedClip(CustomAnimationResolver.resolveStartName(entry), client, hand, preferredOption);
      AnimationClip loop = this.resolveNamedClip(CustomAnimationResolver.resolveLoopingName(entry), client, hand, preferredOption);
      AnimationClip end = this.resolveNamedClip(CustomAnimationResolver.resolveEndName(entry), client, hand, preferredOption);
      return ConsumeStateMachine.ConsumeSelection.v2(start, loop, end, entry);
    } else {
      return ConsumeStateMachine.ConsumeSelection.single(null, null);
    }
  }

  private AnimationClip resolveNamedClip(String name, MinecraftClient client, Hand hand, String preferredOption) {
    return name != null && !name.isBlank() ? PunchyAnimationManager.resolveNamedClip(name, client, hand, preferredOption) : null;
  }

  private record ConsumeSelection(AnimationClip clip, PunchyTuningConfig.CustomAnimationEntry entry, AnimationClip start, AnimationClip loop, AnimationClip end) {
    private static ConsumeStateMachine.ConsumeSelection single(AnimationClip clip, PunchyTuningConfig.CustomAnimationEntry entry) {
      return new ConsumeStateMachine.ConsumeSelection(clip, entry, null, null, null);
    }

    private static ConsumeStateMachine.ConsumeSelection v2(
      AnimationClip start, AnimationClip loop, AnimationClip end, PunchyTuningConfig.CustomAnimationEntry entry
    ) {
      return new ConsumeStateMachine.ConsumeSelection(start, entry, start, loop, end);
    }

    private boolean isV2() {
      return this.start != null || this.loop != null || this.end != null;
    }

    private boolean isV2Valid() {
      return this.start != null && this.loop != null && this.end != null;
    }
  }

  private static enum ConsumeV2Phase {
    NONE,
    START,
    LOOP,
    END;

    private ConsumeV2Phase() {
    }
  }

  private static final class PoseHandlerWrapper {
    private PoseHandlerWrapper() {
    }

    private boolean isPlaying(AnimationClip clip) {
      return clip != null && PunchyAnimationManager.POSE_HANDLER.isPlaying() && PunchyAnimationManager.POSE_HANDLER.getCurrentClip() == clip;
    }

    private boolean isCurrentOrBlending(AnimationClip clip) {
      return clip != null && PunchyAnimationManager.POSE_HANDLER.getCurrentClip() == clip;
    }
  }
}
