package ru.method.linkenvisuals.punchy.client.state;

import java.util.Locale;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import ru.method.linkenvisuals.punchy.client.animation.ItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.PoseHandler;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public class WalkOnWaterStateMachine {
  private static final boolean LOG_WALK_ON_WATER_DEBUG = true;
  private static final int IN_WATER_TRIGGER_GAP_TICKS = 20;
  private static final float REBASE_RETURN_SPEED_DEFAULT = 1.7F;
  private static final float REBASE_RETURN_SPEED_END = 4.5F;
  private static final float REBASE_RETURN_SPEED_RESUME = 1.15F;
  private static final String START_WITH_OFFHAND_EFFECT = "start_here_if_off_hand_item";
  private static final String START_WITH_OFFHAND_EFFECT_ALIAS = "start_if_offhand_item";
  private static final String END_STOP_WITH_OFFHAND_EFFECT = "stop_if_offhand_item";
  private WalkOnWaterStateMachine.Phase phase = WalkOnWaterStateMachine.Phase.NONE;
  private PunchyTuningConfig.CustomAnimationEntry activeEntry;
  private AnimationClip startClip;
  private AnimationClip loopClip;
  private AnimationClip endClip;
  private AnimationClip activeClip;
  private ItemStack lastStack = ItemStack.EMPTY;
  private Boolean lastTriggerActive;
  private String lastTriggerReason;
  private String lastResolvedSummary;
  private WalkOnWaterStateMachine.Phase lastLoggedPhase = WalkOnWaterStateMachine.Phase.NONE;
  private boolean suspendedByForeignClip;
  private WalkOnWaterStateMachine.Phase suspendedPhase = WalkOnWaterStateMachine.Phase.NONE;
  private float suspendedTime;
  private boolean pauseLoopAfterResumeBlend;
  private int inWaterTriggerGapTicks;
  private int unsupportedWaterGraceTicks;
  private AnimationClip handoffClip;

  public WalkOnWaterStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client == null || client.player == null || client.world == null) {
      this.stopAndReset(false);
    } else if (!client.options.getPerspective().isFirstPerson()) {
      this.stopAndReset(false);
    } else {
      ItemStack stack = client.player.getMainHandStack();
      if (this.isWalkOnWaterSuppressedByFishingRod(client)) {
        this.forceDisableReset();
      } else {
        PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "walk_on_water_v2");
        WalkOnWaterStateMachine.WalkOnWaterSelection selection = entry != null
          ? this.resolveSelection(client, stack, entry)
          : WalkOnWaterStateMachine.WalkOnWaterSelection.INVALID;
        WalkOnWaterStateMachine.TriggerState triggerState = this.applyUnsupportedWaterGrace(
          client, this.applyInWaterTriggerGap(client, this.evaluateTrigger(client))
        );
        boolean triggerActive = triggerState.active();
        if (triggerActive) {
          ItemAnimationManager.setPersistentType(Hand.MAIN_HAND, "walk_on_water_v2", true, true);
        } else {
          ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "walk_on_water_v2");
        }

        this.logTriggerState(client, entry, selection, triggerState);
        this.captureOwnedPhaseTime();
        if (this.shouldYieldToForeignClip()) {
          this.suspendForForeignClip();
        } else if (this.suspendedByForeignClip) {
          if (HandEquipStateMachine.isEquipInProgress()) {
            this.keepOppositeArmWalkingOnWater();
          } else if (!selection.isValid()) {
            this.stopAndReset(false);
          } else {
            if (this.activeEntry != entry || !this.matchesActiveSelection(selection)) {
              this.activeEntry = entry;
              this.startClip = selection.start();
              this.loopClip = selection.loop();
              this.endClip = selection.end();
              this.logResolvedSelection(entry, selection);
            }

            this.resumeFromSuspendedState(triggerActive);
          }
        } else if (!selection.isValid()) {
          if (this.phase != WalkOnWaterStateMachine.Phase.NONE) {
            this.stopAndReset(true);
          }
        } else {
          boolean needsRestart = this.phase == WalkOnWaterStateMachine.Phase.NONE || this.activeEntry != entry || !this.matchesActiveSelection(selection);
          if (needsRestart) {
            this.activeEntry = entry;
            this.startClip = selection.start();
            this.loopClip = selection.loop();
            this.endClip = selection.end();
            this.lastStack = this.copyStack(stack);
            this.logResolvedSelection(entry, selection);
            if (triggerActive) {
              this.startStartPhase();
            } else {
              this.phase = WalkOnWaterStateMachine.Phase.NONE;
              this.activeClip = null;
            }
          } else {
            this.lastStack = this.copyStack(stack);
            boolean pauseForGapWithoutSupport = this.shouldPauseForInWaterGapWithoutSupport(client, triggerState);
            switch (this.phase) {
              case NONE:
                if (triggerActive) {
                  this.startStartPhase();
                }
                break;
              case START:
                if (triggerActive) {
                  if (pauseForGapWithoutSupport) {
                    PunchyAnimationManager.POSE_HANDLER.setPaused(true);
                  } else if (!this.isPlaying(this.startClip)) {
                    this.startLoopPhase();
                  } else {
                    PunchyAnimationManager.POSE_HANDLER.setPaused(false);
                  }
                } else if (this.shouldHandOffToSwimAbove(client)) {
                  this.stopAndReset(false);
                } else {
                  this.startEndPhase();
                }
                break;
              case LOOP:
                if (!triggerActive) {
                  if (this.shouldHandOffToSwimAbove(client)) {
                    this.stopAndReset(false);
                  } else {
                    this.startEndPhase();
                  }
                } else if (!this.isPlaying(this.loopClip)) {
                  this.startLoopPhase();
                } else {
                  PunchyAnimationManager.POSE_HANDLER.setLooping(true);
                  boolean movementActive = this.isMovementKeyActive(client);
                  PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
                  if (pauseForGapWithoutSupport) {
                    handler.setPaused(true);
                    handler.setSecondaryPaused(true);
                  } else {
                    Arm offArm = this.resolveArm(client.player, Hand.OFF_HAND);
                    if (handler.getSecondaryClip() == this.loopClip && offArm != null && handler.getSecondaryArm() == offArm) {
                      handler.setSecondaryPaused(!movementActive);
                    }

                    if (this.pauseLoopAfterResumeBlend) {
                      if (movementActive) {
                        this.pauseLoopAfterResumeBlend = false;
                        handler.setPaused(false);
                      } else if (!PunchyAnimationManager.POSE_HANDLER.isRebaseReturnToOriginActive()) {
                        this.pauseLoopAfterResumeBlend = false;
                        handler.setPaused(true);
                      } else {
                        handler.setPaused(false);
                      }
                    } else {
                      handler.setPaused(!movementActive);
                    }
                  }
                }
                break;
              case END:
                if (triggerActive) {
                  this.startStartPhase();
                } else if (this.shouldStopEndClipEarly(client)) {
                  this.stopAndReset(false);
                } else if (!this.isCurrentOrBlending(this.endClip)) {
                  this.resetState();
                }
            }
          }
        }
      }
    }
  }

  private void startStartPhase() {
    if (this.startClip != null) {
      MinecraftClient client = MinecraftClient.getInstance();
      HandEquipStateMachine.cancelOffhandTransitionForPoseOverride(client != null ? client.player : null);
      PunchyAnimationManager.setSourceHand(client, Hand.MAIN_HAND);
      PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
      handler.setLoopSpeedParams(1.0F, 0.0F);
      handler.setIgnoreDualHanded(this.isAnyWalkOnWaterArmBlocked(client));
      handler.setActiveArm(this.resolveActiveArmForClip(this.startClip));
      handler.setLooping(false);
      handler.setFrozen(false);
      handler.setPaused(false);
      handler.setBlendInDurationNext(0.0F);
      float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(this.startClip);
      Float startTime = this.resolveStartClipTime(client);
      float resolvedStartTime = startTime != null ? startTime : 0.0F;
      if (this.hasPoseToRebase(handler)) {
        handler.setRebaseReturnSpeedNext(1.7F);
        handler.setBlendInDurationNext(0.0F);
        handler.playAtTimeRebasedFromCurrentReturnToOrigin(this.startClip, speedMultiplier, false, resolvedStartTime);
      } else if (resolvedStartTime > 0.0F) {
        handler.playAtTime(this.startClip, speedMultiplier, true, false, resolvedStartTime);
      } else {
        handler.play(this.startClip, speedMultiplier, true, false);
      }

      this.phase = WalkOnWaterStateMachine.Phase.START;
      this.activeClip = this.startClip;
      this.logPhaseTransition("start", this.startClip, startTime);
    }
  }

  private void startLoopPhase() {
    if (this.loopClip != null) {
      MinecraftClient client = MinecraftClient.getInstance();
      HandEquipStateMachine.cancelOffhandTransitionForPoseOverride(client != null ? client.player : null);
      PunchyAnimationManager.setSourceHand(client, Hand.MAIN_HAND);
      PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
      handler.setLoopSpeedParams(1.0F, 0.0F);
      handler.setIgnoreDualHanded(this.isAnyWalkOnWaterArmBlocked(client));
      handler.setActiveArm(this.resolveActiveArmForClip(this.loopClip));
      handler.setLooping(true);
      handler.setFrozen(false);
      handler.setPaused(!this.isMovementKeyActive(client));
      float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(this.loopClip);
      if (this.hasPoseToRebase(handler)) {
        handler.setRebaseReturnSpeedNext(1.7F);
        handler.setBlendInDurationNext(0.0F);
        handler.playAtTimeRebasedFromCurrentReturnToOrigin(this.loopClip, speedMultiplier, false, 0.0F);
      } else {
        handler.play(this.loopClip, speedMultiplier, true, false);
      }

      this.phase = WalkOnWaterStateMachine.Phase.LOOP;
      this.activeClip = this.loopClip;
      this.logPhaseTransition("loop", this.loopClip);
    }
  }

  private void startEndPhase() {
    if (this.endClip == null) {
      this.resetState();
    } else {
      PunchyAnimationManager.setSourceHand(MinecraftClient.getInstance(), Hand.MAIN_HAND);
      PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
      AnimationClip secondaryBeforeEnd = handler.getSecondaryClip();
      Arm secondaryArmBeforeEnd = handler.getSecondaryArm();
      handler.setLoopSpeedParams(1.0F, 0.0F);
      handler.setIgnoreDualHanded(this.isAnyWalkOnWaterArmBlocked(MinecraftClient.getInstance()));
      handler.setActiveArm(this.resolveActiveArmForClip(this.endClip));
      handler.setLooping(false);
      handler.setFrozen(false);
      handler.setPaused(false);
      float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(this.endClip);
      if (this.hasPoseToRebase(handler)) {
        handler.setRebaseReturnSpeedNext(4.5F);
        handler.setBlendInDurationNext(0.0F);
        handler.playAtTimeRebasedFromCurrentReturnToOrigin(this.endClip, speedMultiplier, false, 0.0F);
      } else {
        handler.play(this.endClip, speedMultiplier, true, false);
      }

      if (this.isWalkOnWaterPhaseClip(secondaryBeforeEnd) && secondaryArmBeforeEnd != null) {
        if (!this.isArmBlockedByWalkOnWaterFlag(MinecraftClient.getInstance(), secondaryArmBeforeEnd)) {
          handler.setSecondaryClipAtTime(this.endClip, secondaryArmBeforeEnd, speedMultiplier, 0.0F);
          handler.setSecondaryPaused(false);
        } else {
          handler.clearSecondaryClip();
        }
      }

      this.phase = WalkOnWaterStateMachine.Phase.END;
      this.activeClip = this.endClip;
      this.logPhaseTransition("end", this.endClip);
    }
  }

  private void stopAndReset(boolean immediate) {
    if (this.phase == WalkOnWaterStateMachine.Phase.NONE) {
      this.resetState();
    } else {
      this.handoffClip = this.activeClip;
      if (this.ownsCurrentClip()) {
        PunchyAnimationManager.POSE_HANDLER.clearSecondaryClip();
        PunchyAnimationManager.POSE_HANDLER.setLooping(false);
        if (immediate) {
          PunchyAnimationManager.POSE_HANDLER.stopWithoutClear();
        } else {
          PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
        }
      }

      ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "walk_on_water_v2");
      PunchyAnimationManager.clearSourceHand();
      this.resetState();
    }
  }

  private void resetState() {
    PunchyAnimationManager.POSE_HANDLER.clearSecondaryClip();
    this.phase = WalkOnWaterStateMachine.Phase.NONE;
    this.activeEntry = null;
    this.startClip = null;
    this.loopClip = null;
    this.endClip = null;
    this.activeClip = null;
    this.lastStack = ItemStack.EMPTY;
    this.lastLoggedPhase = WalkOnWaterStateMachine.Phase.NONE;
    this.suspendedByForeignClip = false;
    this.suspendedPhase = WalkOnWaterStateMachine.Phase.NONE;
    this.suspendedTime = 0.0F;
    this.pauseLoopAfterResumeBlend = false;
    this.inWaterTriggerGapTicks = 0;
    this.unsupportedWaterGraceTicks = 0;
    this.handoffClip = null;
  }

  private void forceDisableReset() {
    PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
    if (handler != null) {
      handler.clearSecondaryClip();
      handler.setLooping(false);
      if (this.ownsCurrentClip()) {
        handler.stopWithoutClear();
      }
    }

    ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "walk_on_water_v2");
    PunchyAnimationManager.clearSourceHand();
    this.handoffClip = null;
    this.resetState();
  }

  private boolean isWalkOnWaterSuppressedByFishingRod(MinecraftClient client) {
    Arm arm = this.resolveWalkOnWaterActiveArm(client);
    boolean suppressed = arm == null;
    if (client != null && client.player != null) {
      this.debugWalkOnWater(
        "suppressCheck",
        "suppressed="
          + suppressed
          + " main="
          + this.stackId(client.player.getMainHandStack())
          + " off="
          + this.stackId(client.player.getOffHandStack())
          + " mainDisabled="
          + this.hasFishingRodWalkDisable(client.player.getMainHandStack())
          + " offDisabled="
          + this.hasFishingRodWalkDisable(client.player.getOffHandStack())
          + " resolvedArm="
          + arm
      );
    }

    return suppressed;
  }

  private boolean hasFishingRodWalkDisable(ItemStack stack) {
    return PunchyTuningConfig.isWalkOnWaterDisabledForStack(stack);
  }

  private WalkOnWaterStateMachine.WalkOnWaterSelection resolveSelection(MinecraftClient client, ItemStack stack, PunchyTuningConfig.CustomAnimationEntry entry) {
    if (client != null && entry != null) {
      String preferredOption = PunchyTuningConfig.getMixPreferredOptionForEntry(stack, entry);
      AnimationClip start = this.resolveNamedClip(CustomAnimationResolver.resolveStartName(entry), client, preferredOption);
      AnimationClip loop = this.resolveNamedClip(CustomAnimationResolver.resolveLoopingName(entry), client, preferredOption);
      AnimationClip end = this.resolveNamedClip(CustomAnimationResolver.resolveEndName(entry), client, preferredOption);
      return start != null && loop != null && end != null
        ? new WalkOnWaterStateMachine.WalkOnWaterSelection(start, loop, end)
        : WalkOnWaterStateMachine.WalkOnWaterSelection.INVALID;
    } else {
      return WalkOnWaterStateMachine.WalkOnWaterSelection.INVALID;
    }
  }

  private AnimationClip resolveNamedClip(String name, MinecraftClient client, String preferredOption) {
    return name != null && !name.isBlank() ? PunchyAnimationManager.resolveNamedClip(name, client, Hand.MAIN_HAND, preferredOption) : null;
  }

  private WalkOnWaterStateMachine.TriggerState evaluateTrigger(MinecraftClient client) {
    if (client == null || client.player == null || client.world == null) {
      return new WalkOnWaterStateMachine.TriggerState(false, "client_or_player_missing");
    } else if (client.player.isSpectator() || !client.player.isAlive()) {
      return new WalkOnWaterStateMachine.TriggerState(false, "spectator_or_dead");
    } else if (client.player.isSwimming()) {
      return new WalkOnWaterStateMachine.TriggerState(false, "swimming_or_submerged");
    } else if (client.player.getAbilities().flying || client.player.isGliding() || client.player.getVehicle() != null) {
      return new WalkOnWaterStateMachine.TriggerState(false, "flying_or_vehicle");
    } else if (this.shouldTriggerOnSolidUnderwaterFloor(client)) {
      return new WalkOnWaterStateMachine.TriggerState(true, "supported_underwater_floor");
    } else if (!client.player.isSubmergedInWater() && !client.player.isSubmergedIn(FluidTags.WATER)) {
      World level = client.world;
      Box bounds = client.player.getBoundingBox();
      double[] sampleYs = new double[]{bounds.minY + 0.01, bounds.minY + 0.08, bounds.minY + 0.16};
      double insetX = Math.min(0.2, bounds.getLengthX() * 0.25);
      double insetZ = Math.min(0.2, bounds.getLengthZ() * 0.25);
      double[] sampleXs = new double[]{bounds.minX + insetX, bounds.maxX - insetX, (bounds.minX + bounds.maxX) * 0.5};
      double[] sampleZs = new double[]{bounds.minZ + insetZ, bounds.maxZ - insetZ, (bounds.minZ + bounds.maxZ) * 0.5};

      for (double sampleY : sampleYs) {
        for (double sampleX : sampleXs) {
          for (double sampleZ : sampleZs) {
            BlockPos waterPos = BlockPos.ofFloored(sampleX, sampleY, sampleZ);
            FluidState fluidState = level.getFluidState(waterPos);
            if (fluidState.isIn(FluidTags.WATER)
              && !level.getFluidState(waterPos.up()).isIn(FluidTags.WATER)
              && !level.getFluidState(waterPos.down()).isIn(FluidTags.WATER)
              && level.getBlockState(waterPos.down()).blocksMovement()) {
              String reason = "water@"
                + waterPos.getX()
                + ","
                + waterPos.getY()
                + ","
                + waterPos.getZ()
                + " below="
                + waterPos.down().getX()
                + ","
                + waterPos.down().getY()
                + ","
                + waterPos.down().getZ();
              return new WalkOnWaterStateMachine.TriggerState(true, reason);
            }
          }
        }
      }

      return new WalkOnWaterStateMachine.TriggerState(false, "no_shallow_water_sample");
    } else {
      return new WalkOnWaterStateMachine.TriggerState(false, "swimming_or_submerged");
    }
  }

  private boolean shouldTriggerOnSolidUnderwaterFloor(MinecraftClient client) {
    if (client == null || client.player == null || client.world == null) {
      return false;
    } else if (!client.player.isSubmergedInWater() && !client.player.isSubmergedIn(FluidTags.WATER)) {
      return false;
    } else {
      return !this.hasSolidSupportAtFeet(client) ? false : this.hasWaterContactAnyDepth(client);
    }
  }

  private WalkOnWaterStateMachine.TriggerState applyInWaterTriggerGap(MinecraftClient client, WalkOnWaterStateMachine.TriggerState triggerState) {
    if (triggerState == null) {
      this.inWaterTriggerGapTicks = 0;
      return new WalkOnWaterStateMachine.TriggerState(false, "null_trigger_state");
    } else if (triggerState.active()) {
      this.inWaterTriggerGapTicks = 0;
      return triggerState;
    } else if (!"no_shallow_water_sample".equals(triggerState.reason())) {
      if (this.shouldHoldTriggerAfterLosingSupport(client, triggerState) && this.inWaterTriggerGapTicks < 20) {
        this.inWaterTriggerGapTicks++;
        return new WalkOnWaterStateMachine.TriggerState(true, "gap_in_water_" + this.inWaterTriggerGapTicks);
      } else {
        this.inWaterTriggerGapTicks = 0;
        return triggerState;
      }
    } else if (this.phase == WalkOnWaterStateMachine.Phase.NONE && !this.suspendedByForeignClip) {
      this.inWaterTriggerGapTicks = 0;
      return triggerState;
    } else if (!this.hasWaterContact(client)) {
      this.inWaterTriggerGapTicks = 0;
      return triggerState;
    } else if (this.inWaterTriggerGapTicks < 20) {
      this.inWaterTriggerGapTicks++;
      return new WalkOnWaterStateMachine.TriggerState(true, "gap_in_water_" + this.inWaterTriggerGapTicks);
    } else {
      return triggerState;
    }
  }

  private WalkOnWaterStateMachine.TriggerState applyUnsupportedWaterGrace(MinecraftClient client, WalkOnWaterStateMachine.TriggerState triggerState) {
    if (client == null || client.player == null || client.world == null) {
      this.unsupportedWaterGraceTicks = 0;
      return triggerState == null ? new WalkOnWaterStateMachine.TriggerState(false, "null_trigger_state") : triggerState;
    } else if (triggerState != null && triggerState.active()) {
      this.unsupportedWaterGraceTicks = 0;
      return triggerState;
    } else if (this.phase == WalkOnWaterStateMachine.Phase.NONE && !this.suspendedByForeignClip) {
      this.unsupportedWaterGraceTicks = 0;
      return triggerState;
    } else if (client.player.isSwimming() || client.player.isSubmergedInWater() || client.player.isSubmergedIn(FluidTags.WATER)) {
      this.unsupportedWaterGraceTicks = 0;
      return triggerState;
    } else if (this.hasSolidSupportAtFeet(client) || !this.hasWaterContactAnyDepth(client)) {
      this.unsupportedWaterGraceTicks = 0;
      return triggerState;
    } else if (this.unsupportedWaterGraceTicks < 20) {
      this.unsupportedWaterGraceTicks++;
      return new WalkOnWaterStateMachine.TriggerState(true, "unsupported_water_grace_" + this.unsupportedWaterGraceTicks);
    } else {
      return triggerState;
    }
  }

  private boolean shouldHoldTriggerAfterLosingSupport(MinecraftClient client, WalkOnWaterStateMachine.TriggerState triggerState) {
    if (client == null || client.player == null || client.world == null) {
      return false;
    } else if (this.phase == WalkOnWaterStateMachine.Phase.NONE && !this.suspendedByForeignClip) {
      return false;
    } else if (triggerState == null || triggerState.active()) {
      return false;
    } else if (client.player.isSwimming() || client.player.isSubmergedInWater() || client.player.isSubmergedIn(FluidTags.WATER)) {
      return false;
    } else {
      return this.hasSolidSupportAtFeet(client) ? false : this.hasWaterContactAnyDepth(client);
    }
  }

  private boolean shouldPauseForInWaterGapWithoutSupport(MinecraftClient client, WalkOnWaterStateMachine.TriggerState triggerState) {
    return triggerState != null
      && triggerState.active()
      && triggerState.reason() != null
      && triggerState.reason().startsWith("gap_in_water_")
      && !this.hasSolidSupportAtFeet(client);
  }

  private boolean hasWaterContact(MinecraftClient client) {
    if (client == null || client.player == null || client.world == null) {
      return false;
    } else {
      return !client.player.isSwimming() && !client.player.isSubmergedInWater() && !client.player.isSubmergedIn(FluidTags.WATER)
        ? this.hasWaterContactAnyDepth(client)
        : false;
    }
  }

  private boolean hasWaterContactAnyDepth(MinecraftClient client) {
    if (client != null && client.player != null && client.world != null) {
      World level = client.world;
      Box bounds = client.player.getBoundingBox();
      double[] sampleYs = new double[]{
        bounds.minY + 0.01, bounds.minY + 0.08, bounds.minY + 0.16, Math.min(bounds.maxY - 0.05, bounds.minY + 0.45)
      };
      double insetX = Math.min(0.2, bounds.getLengthX() * 0.25);
      double insetZ = Math.min(0.2, bounds.getLengthZ() * 0.25);
      double[] sampleXs = new double[]{bounds.minX + insetX, bounds.maxX - insetX, (bounds.minX + bounds.maxX) * 0.5};
      double[] sampleZs = new double[]{bounds.minZ + insetZ, bounds.maxZ - insetZ, (bounds.minZ + bounds.maxZ) * 0.5};

      for (double sampleY : sampleYs) {
        for (double sampleX : sampleXs) {
          for (double sampleZ : sampleZs) {
            if (level.getFluidState(BlockPos.ofFloored(sampleX, sampleY, sampleZ)).isIn(FluidTags.WATER)) {
              return true;
            }
          }
        }
      }

      return false;
    } else {
      return false;
    }
  }

  private boolean shouldHandOffToSwimAbove(MinecraftClient client) {
    if (client == null || client.player == null || client.world == null) {
      return false;
    } else if (this.phase == WalkOnWaterStateMachine.Phase.NONE) {
      return false;
    } else if (client.player.isSwimming() || client.player.isSubmergedInWater() || client.player.isSubmergedIn(FluidTags.WATER)) {
      return false;
    } else {
      return this.hasSolidSupportAtFeet(client) ? false : this.hasWaterContactAnyDepth(client);
    }
  }

  private boolean hasSolidSupportAtFeet(MinecraftClient client) {
    if (client != null && client.player != null && client.world != null) {
      World level = client.world;
      Box bounds = client.player.getBoundingBox();
      double sampleY = bounds.minY - 0.05;
      double insetX = Math.min(0.2, bounds.getLengthX() * 0.25);
      double insetZ = Math.min(0.2, bounds.getLengthZ() * 0.25);
      double[] sampleXs = new double[]{bounds.minX + insetX, bounds.maxX - insetX, (bounds.minX + bounds.maxX) * 0.5};
      double[] sampleZs = new double[]{bounds.minZ + insetZ, bounds.maxZ - insetZ, (bounds.minZ + bounds.maxZ) * 0.5};

      for (double sampleX : sampleXs) {
        for (double sampleZ : sampleZs) {
          BlockPos supportPos = BlockPos.ofFloored(sampleX, sampleY, sampleZ);
          if (level.getBlockState(supportPos).blocksMovement()) {
            return true;
          }
        }
      }

      return false;
    } else {
      return false;
    }
  }

  private boolean ownsCurrentClip() {
    AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    return current != null && (current == this.activeClip || current == this.startClip || current == this.loopClip || current == this.endClip);
  }

  private boolean isPlaying(AnimationClip clip) {
    return clip != null && PunchyAnimationManager.POSE_HANDLER.isPlaying() && PunchyAnimationManager.POSE_HANDLER.getCurrentClip() == clip;
  }

  private boolean isCurrentOrBlending(AnimationClip clip) {
    return clip != null && PunchyAnimationManager.POSE_HANDLER.getCurrentClip() == clip;
  }

  private boolean hasPoseToRebase(PoseHandler handler) {
    return handler != null && handler.getCurrentClip() != null && (handler.isPlaying() || handler.isBlendOutActive());
  }

  private void captureOwnedPhaseTime() {
    PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
    if (handler != null && this.activeClip != null) {
      if (handler.getCurrentClip() == this.activeClip) {
        if (handler.isPlaying() || handler.isBlendOutActive()) {
          this.suspendedPhase = this.phase;
          this.suspendedTime = handler.getCurrentTime();
        }
      }
    }
  }

  private boolean shouldYieldToForeignClip() {
    if (this.phase == WalkOnWaterStateMachine.Phase.NONE) {
      return false;
    } else {
      PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
      if (handler == null) {
        return false;
      } else {
        AnimationClip current = handler.getCurrentClip();
        if (current == null) {
          return false;
        } else {
          return current != this.startClip && current != this.loopClip && current != this.endClip ? handler.isPlaying() : false;
        }
      }
    }
  }

  private void suspendForForeignClip() {
    if (!this.suspendedByForeignClip) {
      this.suspendedByForeignClip = true;
      this.suspendedPhase = this.phase;
    }

    PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
    if (handler != null && handler.getSecondaryClip() == this.activeClip) {
      AnimationClip foreign = handler.getCurrentClip();
      if (PunchyAnimationManager.hasAnyDualHandedEffect(foreign)) {
        handler.clearSecondaryClip();
        this.debugWalkOnWater("clearSecondaryForDualForeign", "foreign=" + clipName(foreign) + " active=" + clipName(this.activeClip));
        return;
      }
    }

    if (!HandEquipStateMachine.isOffhandEquipTransitionActive()) {
      this.keepOppositeArmWalkingOnWater();
    }
  }

  private void resumeFromSuspendedState(boolean triggerActive) {
    if (!this.shouldYieldToForeignClip()) {
      this.syncSuspendedTimeFromBackgroundClip();
      WalkOnWaterStateMachine.Phase resumePhase = this.resolveResumePhaseFromBackgroundClip();
      this.debugWalkOnWater(
        "resume",
        "trigger="
          + triggerActive
          + " suspendedPhase="
          + this.suspendedPhase
          + " resumePhase="
          + resumePhase
          + " suspendedTime="
          + this.suspendedTime
          + " active="
          + clipName(this.activeClip)
          + " secondary="
          + clipName(PunchyAnimationManager.POSE_HANDLER.getSecondaryClip())
      );
      boolean resumeAllowed = triggerActive && (resumePhase == WalkOnWaterStateMachine.Phase.START || resumePhase == WalkOnWaterStateMachine.Phase.LOOP);
      if (resumeAllowed) {
        this.resumePhaseClip(resumePhase, this.suspendedTime);
      } else if (!triggerActive && this.phase != WalkOnWaterStateMachine.Phase.END) {
        this.startEndPhase();
      }

      this.suspendedByForeignClip = false;
      this.suspendedPhase = WalkOnWaterStateMachine.Phase.NONE;
      this.suspendedTime = 0.0F;
      if (!resumeAllowed) {
        this.pauseLoopAfterResumeBlend = false;
      }
    }
  }

  public void reattachMainhandAfterEquip(ClientPlayerEntity player) {
    if (player != null && this.suspendedByForeignClip) {
      PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
      if (handler != null) {
        boolean hasOffhandBackground = false;
        Arm offArm = this.resolveArm(player, Hand.OFF_HAND);
        if (offArm != null && handler.getSecondaryArm() == offArm && handler.getSecondaryClip() != null) {
          hasOffhandBackground = true;
          this.syncSuspendedTimeFromBackgroundClip();
        }

        WalkOnWaterStateMachine.Phase resumePhase = hasOffhandBackground ? this.resolveResumePhaseFromBackgroundClip() : this.suspendedPhase;
        if (this.triggerActiveNow() && (resumePhase == WalkOnWaterStateMachine.Phase.START || resumePhase == WalkOnWaterStateMachine.Phase.LOOP)) {
          if (!hasOffhandBackground && offArm != null) {
            this.resumePhaseClipWithExplicitOffhand(resumePhase, this.suspendedTime, offArm);
          } else {
            this.resumePhaseClip(resumePhase, this.suspendedTime);
          }

          this.suspendedByForeignClip = false;
          this.suspendedPhase = WalkOnWaterStateMachine.Phase.NONE;
          this.suspendedTime = 0.0F;
        }
      }
    }
  }

  private void syncSuspendedTimeFromBackgroundClip() {
    PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
    if (handler != null && this.activeClip != null) {
      if (handler.getSecondaryClip() == this.activeClip) {
        this.suspendedTime = Math.max(0.0F, handler.getSecondaryTime());
      }
    }
  }

  private WalkOnWaterStateMachine.Phase resolveResumePhaseFromBackgroundClip() {
    PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
    if (handler == null) {
      return this.suspendedPhase;
    } else {
      AnimationClip secondary = handler.getSecondaryClip();
      if (secondary == null) {
        return this.suspendedPhase;
      } else if (secondary == this.loopClip) {
        return WalkOnWaterStateMachine.Phase.LOOP;
      } else {
        return secondary == this.startClip ? WalkOnWaterStateMachine.Phase.START : this.suspendedPhase;
      }
    }
  }

  private void resumePhaseClip(WalkOnWaterStateMachine.Phase phaseToResume, float time) {
    AnimationClip clip = switch (phaseToResume) {
      case START -> this.startClip;
      case LOOP -> this.loopClip;
      default -> null;
    };
    if (clip == null) {
      if (this.triggerActiveNow()) {
        this.startStartPhase();
      } else {
        this.resetState();
      }
    } else {
      MinecraftClient client = MinecraftClient.getInstance();
      HandEquipStateMachine.cancelOffhandTransitionForPoseOverride(client != null ? client.player : null);
      PunchyAnimationManager.setSourceHand(client, Hand.MAIN_HAND);
      PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
      boolean splitResumeFromOffhandBackground = this.shouldSplitResumeFromOffhandBackground(handler, clip, client);
      float preservedSecondaryTime = splitResumeFromOffhandBackground ? handler.getSecondaryTime() : 0.0F;
      Arm preservedSecondaryArm = splitResumeFromOffhandBackground ? handler.getSecondaryArm() : null;
      handler.setLoopSpeedParams(1.0F, 0.0F);
      handler.setIgnoreDualHanded(splitResumeFromOffhandBackground || this.isAnyWalkOnWaterArmBlocked(client));
      handler.setActiveArm(splitResumeFromOffhandBackground ? this.resolveActiveArm() : this.resolveActiveArmForClip(clip));
      handler.setLooping(phaseToResume == WalkOnWaterStateMachine.Phase.LOOP);
      handler.setFrozen(false);
      boolean pausedLoop = phaseToResume == WalkOnWaterStateMachine.Phase.LOOP && !this.isMovementKeyActive(client);
      handler.setPaused(false);
      handler.setBlendInDurationNext(0.0F);
      float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
      float startAt = Math.max(0.0F, time);
      handler.setRebaseReturnSpeedNext(1.15F);
      handler.playAtTimeRebasedFromCurrentReturnToOrigin(clip, speedMultiplier, false, startAt);
      if (splitResumeFromOffhandBackground && preservedSecondaryArm != null) {
        if (handler.getSecondaryClip() != clip || handler.getSecondaryArm() != preservedSecondaryArm) {
          handler.setSecondaryClipAtTime(clip, preservedSecondaryArm, speedMultiplier, preservedSecondaryTime);
        }

        handler.setSecondaryPaused(phaseToResume == WalkOnWaterStateMachine.Phase.LOOP && !this.isMovementKeyActive(client));
      }

      this.pauseLoopAfterResumeBlend = pausedLoop;
      this.phase = phaseToResume;
      this.activeClip = clip;
      this.logPhaseTransition(phaseToResume == WalkOnWaterStateMachine.Phase.START ? "resume_start" : "resume_loop", clip, startAt);
    }
  }

  private void resumePhaseClipWithExplicitOffhand(WalkOnWaterStateMachine.Phase phaseToResume, float time, Arm offArm) {
    AnimationClip clip = switch (phaseToResume) {
      case START -> this.startClip;
      case LOOP -> this.loopClip;
      default -> null;
    };
    if (clip == null) {
      if (this.triggerActiveNow()) {
        this.startStartPhase();
      } else {
        this.resetState();
      }
    } else {
      MinecraftClient client = MinecraftClient.getInstance();
      PunchyAnimationManager.setSourceHand(client, Hand.MAIN_HAND);
      PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
      handler.clearRequestedArmFilters();
      handler.setLoopSpeedParams(1.0F, 0.0F);
      boolean dualHanded = !this.isAnyWalkOnWaterArmBlocked(client) && PunchyAnimationManager.isDualHandedActive(client, clip, 0.0F);
      this.debugWalkOnWater(
        "resumeExplicitOffhand.begin",
        "phaseToResume="
          + phaseToResume
          + " time="
          + time
          + " offArm="
          + offArm
          + " dualHanded="
          + dualHanded
          + " current="
          + clipName(handler.getCurrentClip())
          + " secondary="
          + clipName(handler.getSecondaryClip())
          + " activeArm="
          + handler.getActiveArm()
          + " secondaryArm="
          + handler.getSecondaryArm()
      );
      handler.setIgnoreDualHanded(false);
      handler.setActiveArm(dualHanded ? null : this.resolveActiveArm());
      handler.setLooping(phaseToResume == WalkOnWaterStateMachine.Phase.LOOP);
      handler.setFrozen(false);
      handler.setPaused(false);
      handler.setBlendInDurationNext(0.0F);
      float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
      float startAt = Math.max(0.0F, time);
      handler.setRebaseReturnSpeedNext(1.15F);
      handler.setRebaseUseBothArmsForNextPlay(dualHanded);
      handler.playAtTimeRebasedFromCurrentReturnToOrigin(clip, speedMultiplier, false, startAt);
      this.debugWalkOnWater(
        "resumeExplicitOffhand.afterPlay",
        "current="
          + clipName(handler.getCurrentClip())
          + " currentTime="
          + handler.getCurrentTime()
          + " activeArm="
          + handler.getActiveArm()
          + " secondary="
          + clipName(handler.getSecondaryClip())
          + " secondaryArm="
          + handler.getSecondaryArm()
      );
      boolean pausedLoop = phaseToResume == WalkOnWaterStateMachine.Phase.LOOP && !this.isMovementKeyActive(client);
      if (!dualHanded) {
        float syncedTime = Math.max(0.0F, handler.getCurrentTime());
        if (!this.isArmBlockedByWalkOnWaterFlag(client, offArm)) {
          handler.setSecondaryClipAtTimeWithBlendFromCurrent(clip, offArm, speedMultiplier, syncedTime);
          handler.requestBlendInArm(offArm);
          handler.setSecondaryPaused(pausedLoop);
        } else {
          handler.clearSecondaryClip();
        }

        this.debugWalkOnWater(
          "resumeExplicitOffhand.secondary",
          "syncedTime="
            + syncedTime
            + " secondary="
            + clipName(handler.getSecondaryClip())
            + " secondaryArm="
            + handler.getSecondaryArm()
            + " secondaryTime="
            + handler.getSecondaryTime()
            + " paused="
            + pausedLoop
        );
      } else {
        handler.clearSecondaryClip();
      }

      HandEquipStateMachine.cancelOffhandTransitionForPoseOverride(client != null ? client.player : null);
      this.debugWalkOnWater(
        "resumeExplicitOffhand.end",
        "current="
          + clipName(handler.getCurrentClip())
          + " currentTime="
          + handler.getCurrentTime()
          + " activeArm="
          + handler.getActiveArm()
          + " secondary="
          + clipName(handler.getSecondaryClip())
          + " secondaryArm="
          + handler.getSecondaryArm()
          + " secondaryTime="
          + handler.getSecondaryTime()
      );
      this.pauseLoopAfterResumeBlend = pausedLoop;
      this.phase = phaseToResume;
      this.activeClip = clip;
      this.logPhaseTransition(
        phaseToResume == WalkOnWaterStateMachine.Phase.START ? "resume_start_offhand" : "resume_loop_offhand", clip, Math.max(0.0F, handler.getCurrentTime())
      );
    }
  }

  private boolean shouldSplitResumeFromOffhandBackground(PoseHandler handler, AnimationClip clip, MinecraftClient client) {
    if (handler != null && clip != null && client != null && client.player != null) {
      AnimationClip secondary = handler.getSecondaryClip();
      if (secondary != clip) {
        return false;
      } else {
        Arm offArm = this.resolveArm(client.player, Hand.OFF_HAND);
        return offArm != null && handler.getSecondaryArm() == offArm;
      }
    } else {
      return false;
    }
  }

  private boolean triggerActiveNow() {
    MinecraftClient client = MinecraftClient.getInstance();
    return this.evaluateTrigger(client).active();
  }

  public boolean isTriggerActiveOrInGap(MinecraftClient client) {
    return client == null ? false : this.applyInWaterTriggerGap(client, this.evaluateTrigger(client)).active();
  }

  private void keepOppositeArmWalkingOnWater() {
    PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
    if (handler != null && this.activeClip != null && this.suspendedPhase != WalkOnWaterStateMachine.Phase.END) {
      if (!this.isOffhandEquipCurrentlyVisible(handler)) {
        boolean movementActive = this.isMovementKeyActive(MinecraftClient.getInstance());
        Arm foreignArm = handler.getActiveArm();
        if (foreignArm != null) {
          Arm overlapArm = foreignArm == Arm.LEFT ? Arm.RIGHT : Arm.LEFT;
          Arm walkArm = this.resolveActiveArmForClip(this.activeClip);
          if (walkArm == null || overlapArm == walkArm) {
            if (!this.isArmBlockedByWalkOnWaterFlag(MinecraftClient.getInstance(), overlapArm)) {
              AnimationClip secondary = handler.getSecondaryClip();
              if (secondary == this.activeClip && handler.getSecondaryArm() == overlapArm) {
                handler.setSecondaryPaused(!movementActive && this.activeClip == this.loopClip);
              } else {
                float clipLength = this.activeClip.getLength();
                float startAt = Math.max(0.0F, this.suspendedTime);
                if (clipLength > 0.0F) {
                  startAt = this.activeClip.isLoop() ? startAt % clipLength : Math.min(startAt, clipLength);
                }

                handler.setSecondaryClipAtTime(this.activeClip, overlapArm, PunchyAnimationManager.clipSpeedMultiplier(this.activeClip), startAt);
                handler.setSecondaryPaused(!movementActive && this.activeClip == this.loopClip);
                this.debugWalkOnWater(
                  "keepOpposite", "active=" + clipName(this.activeClip) + " overlapArm=" + overlapArm + " startAt=" + startAt + " movement=" + movementActive
                );
              }
            }
          }
        }
      }
    }
  }

  private boolean isOffhandEquipCurrentlyVisible(PoseHandler handler) {
    MinecraftClient client = MinecraftClient.getInstance();
    if (handler != null && client != null && client.player != null) {
      Arm offArm = this.resolveArm(client.player, Hand.OFF_HAND);
      if (offArm == null) {
        return false;
      } else {
        AnimationClip current = handler.getCurrentClip();
        if (current == null || !this.isEquipClip(current) || handler.getActiveArm() != null && handler.getActiveArm() != offArm) {
          AnimationClip secondary = handler.getSecondaryClip();
          return secondary != null && this.isEquipClip(secondary) && handler.getSecondaryArm() == offArm;
        } else {
          return true;
        }
      }
    } else {
      return false;
    }
  }

  private boolean isEquipClip(AnimationClip clip) {
    if (clip == null) {
      return false;
    } else {
      String name = clip.getName();
      if (name != null) {
        String normalized = name.trim().toLowerCase(Locale.ROOT);
        if (normalized.equals("hand_in") || normalized.equals("hand_out") || normalized.startsWith("hand_in_") || normalized.startsWith("hand_out_")) {
          return true;
        }
      }

      return PunchyAnimationManager.isClipNamed(clip, "hand_in") || PunchyAnimationManager.isClipNamed(clip, "hand_out");
    }
  }

  private void debugWalkOnWater(String event, String details) {
  }

  private String stackId(ItemStack stack) {
    if (stack != null && !stack.isEmpty()) {
      Identifier id = Registries.ITEM.getId(stack.getItem());
      return id == null ? "unknown" : id.toString();
    } else {
      return "empty";
    }
  }

  private boolean shouldStopEndClipEarly(MinecraftClient client) {
    if (client != null && client.player != null && this.endClip != null) {
      if (!PunchyAnimationManager.POSE_HANDLER.isPlaying() || PunchyAnimationManager.POSE_HANDLER.getCurrentClip() != this.endClip) {
        return false;
      } else if (client.player.getOffHandStack() != null && !client.player.getOffHandStack().isEmpty()) {
        Float stopTime = this.findTimelineEffectTime(this.endClip, "stop_if_offhand_item");
        return stopTime == null ? false : PunchyAnimationManager.POSE_HANDLER.getCurrentTime() >= stopTime;
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private Float resolveStartClipTime(MinecraftClient client) {
    if (client == null || client.player == null || this.startClip == null) {
      return null;
    } else if (client.player.getOffHandStack() != null && !client.player.getOffHandStack().isEmpty()) {
      Float startTime = this.findTimelineEffectTime(this.startClip, "start_here_if_off_hand_item");
      return startTime != null ? startTime : this.findTimelineEffectTime(this.startClip, "start_if_offhand_item");
    } else {
      return null;
    }
  }

  private Float findTimelineEffectTime(AnimationClip clip, String effectName) {
    if (clip != null && effectName != null && !effectName.isBlank()) {
      for (Entry<Float, Set<String>> entry : clip.getTimelineEffects().entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          for (String effect : entry.getValue()) {
            if (effect != null && effectName.equalsIgnoreCase(effect.trim())) {
              return entry.getKey();
            }
          }
        }
      }

      return null;
    } else {
      return null;
    }
  }

  private boolean isMovementKeyActive(MinecraftClient client) {
    return client != null && client.options != null
      ? client.options.forwardKey.isPressed()
        || client.options.backKey.isPressed()
        || client.options.leftKey.isPressed()
        || client.options.rightKey.isPressed()
      : false;
  }

  private Arm resolveActiveArm() {
    return this.resolveWalkOnWaterActiveArm(MinecraftClient.getInstance());
  }

  private Arm resolveWalkOnWaterActiveArm(MinecraftClient client) {
    if (client != null && client.player != null) {
      Arm mainArm = this.resolveArm(client.player, Hand.MAIN_HAND);
      Arm offArm = this.resolveArm(client.player, Hand.OFF_HAND);
      boolean mainBlocked = this.hasFishingRodWalkDisable(client.player.getMainHandStack());
      boolean offBlocked = this.hasFishingRodWalkDisable(client.player.getOffHandStack());
      if (mainBlocked && offBlocked) {
        this.debugWalkOnWater("resolveArm", "both_arms_blocked=true");
        return null;
      } else if (mainBlocked) {
        return offArm;
      } else if (offBlocked) {
        return mainArm;
      } else {
        Arm resolved = PunchyAnimationManager.getUseArm(client, Hand.MAIN_HAND);
        this.debugWalkOnWater("resolveArm", "mainBlocked=" + mainBlocked + " offBlocked=" + offBlocked + " resolved=" + resolved);
        return resolved;
      }
    } else {
      return null;
    }
  }

  private boolean isArmBlockedByWalkOnWaterFlag(MinecraftClient client, Arm arm) {
    if (client != null && client.player != null && arm != null) {
      Arm mainArm = this.resolveArm(client.player, Hand.MAIN_HAND);
      Arm offArm = this.resolveArm(client.player, Hand.OFF_HAND);
      if (arm == mainArm) {
        return this.hasFishingRodWalkDisable(client.player.getMainHandStack());
      } else {
        return arm == offArm ? this.hasFishingRodWalkDisable(client.player.getOffHandStack()) : false;
      }
    } else {
      return false;
    }
  }

  private Arm resolveArm(ClientPlayerEntity player, Hand hand) {
    if (player != null && hand != null) {
      boolean mainRight = player.getMainArm() == Arm.RIGHT;
      if (hand == Hand.MAIN_HAND) {
        return mainRight ? Arm.RIGHT : Arm.LEFT;
      } else {
        return mainRight ? Arm.LEFT : Arm.RIGHT;
      }
    } else {
      return null;
    }
  }

  private Arm resolveActiveArmForClip(AnimationClip clip) {
    if (this.isAnyWalkOnWaterArmBlocked(MinecraftClient.getInstance())) {
      return this.resolveActiveArm();
    } else {
      return PunchyAnimationManager.isDualHandedActive(MinecraftClient.getInstance(), clip, 0.0F) ? null : this.resolveActiveArm();
    }
  }

  private boolean isAnyWalkOnWaterArmBlocked(MinecraftClient client) {
    return client != null && client.player != null
      ? this.hasFishingRodWalkDisable(client.player.getMainHandStack()) || this.hasFishingRodWalkDisable(client.player.getOffHandStack())
      : false;
  }

  private boolean hasStackChanged(ItemStack previous, ItemStack current) {
    ItemStack prev = previous == null ? ItemStack.EMPTY : previous;
    ItemStack now = current == null ? ItemStack.EMPTY : current;
    return !ItemStack.areItemsAndComponentsEqual(prev, now);
  }

  private ItemStack copyStack(ItemStack stack) {
    return stack != null && !stack.isEmpty() ? stack.copy() : ItemStack.EMPTY;
  }

  private boolean matchesActiveSelection(WalkOnWaterStateMachine.WalkOnWaterSelection selection) {
    return selection != null && selection.isValid()
      ? selection.start() == this.startClip && selection.loop() == this.loopClip && selection.end() == this.endClip
      : false;
  }

  private boolean isWalkOnWaterPhaseClip(AnimationClip clip) {
    return clip != null && (clip == this.startClip || clip == this.loopClip || clip == this.endClip);
  }

  public boolean isCurrentPoseOwnedByWalkOnWater() {
    if (this.phase != WalkOnWaterStateMachine.Phase.NONE && this.ownsCurrentClip()) {
      return true;
    } else if (this.handoffClip == null) {
      return false;
    } else {
      AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      if (current != this.handoffClip || !PunchyAnimationManager.POSE_HANDLER.isPlaying() && !PunchyAnimationManager.POSE_HANDLER.isBlendOutActive()) {
        this.handoffClip = null;
        return false;
      } else {
        return true;
      }
    }
  }

  public boolean isActiveOrHandingOff() {
    if (this.phase != WalkOnWaterStateMachine.Phase.NONE || this.suspendedByForeignClip) {
      return true;
    } else if (this.handoffClip == null) {
      return false;
    } else {
      AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      if (current != this.handoffClip || !PunchyAnimationManager.POSE_HANDLER.isPlaying() && !PunchyAnimationManager.POSE_HANDLER.isBlendOutActive()) {
        this.handoffClip = null;
        return false;
      } else {
        return true;
      }
    }
  }

  private void logTriggerState(
    MinecraftClient client,
    PunchyTuningConfig.CustomAnimationEntry entry,
    WalkOnWaterStateMachine.WalkOnWaterSelection selection,
    WalkOnWaterStateMachine.TriggerState triggerState
  ) {
    this.lastTriggerActive = triggerState.active();
    this.lastTriggerReason = triggerState.reason();
  }

  private void logResolvedSelection(PunchyTuningConfig.CustomAnimationEntry entry, WalkOnWaterStateMachine.WalkOnWaterSelection selection) {
    String summary = "entry="
      + (entry == null ? "null" : entry.type)
      + " start="
      + clipName(selection.start())
      + " loop="
      + clipName(selection.loop())
      + " end="
      + clipName(selection.end())
      + " valid="
      + selection.isValid();
    if (!safeEquals(this.lastResolvedSummary, summary)) {
      this.lastResolvedSummary = summary;
    }
  }

  private void logPhaseTransition(String targetPhase, AnimationClip clip) {
    this.logPhaseTransition(targetPhase, clip, null);
  }

  private void logPhaseTransition(String targetPhase, AnimationClip clip, Float startTime) {
    if (this.phase != this.lastLoggedPhase || this.activeClip != clip) {
      this.lastLoggedPhase = this.phase;
    }
  }

  private static String clipName(AnimationClip clip) {
    return clip == null ? "null" : clip.getName();
  }

  private static boolean safeEquals(String a, String b) {
    return a == null ? b == null : a.equals(b);
  }

  private static enum Phase {
    NONE,
    START,
    LOOP,
    END;

    private Phase() {
    }
  }

  private record TriggerState(boolean active, String reason) {
  }

  private record WalkOnWaterSelection(AnimationClip start, AnimationClip loop, AnimationClip end) {
    private static final WalkOnWaterStateMachine.WalkOnWaterSelection INVALID = new WalkOnWaterStateMachine.WalkOnWaterSelection(null, null, null);

    private boolean isValid() {
      return this.start != null && this.loop != null && this.end != null;
    }
  }
}
