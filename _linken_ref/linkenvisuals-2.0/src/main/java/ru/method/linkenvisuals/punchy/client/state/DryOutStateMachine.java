package ru.method.linkenvisuals.punchy.client.state;

import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import ru.method.linkenvisuals.punchy.client.PunchyClient;
import ru.method.linkenvisuals.punchy.client.animation.PoseHandler;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public final class DryOutStateMachine {
  private static final int MIN_WET_TICKS = 40;
  private static final float DRY_OUT_REBASE_SPEED = 3.4F;
  private static final String START_WITH_OFFHAND_EFFECT = "start_here_if_off_hand_item";
  private static final String START_WITH_OFFHAND_EFFECT_ALIAS = "start_if_offhand_item";
  private static final String STOP_WITH_OFFHAND_EFFECT = "stop_if_offhand_item";
  private int wetTicks;
  private boolean wasTouchingWater;
  private boolean pendingDryOut;
  private AnimationClip activeClip;

  public DryOutStateMachine() {
  }

  public void tick(MinecraftClient client) {
    PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
    if (client == null || client.player == null || client.world == null || handler == null) {
      this.resetTracking();
    } else if (!client.options.getPerspective().isFirstPerson()) {
      this.resetTracking();
    } else if (client.player.isSpectator() || !client.player.isAlive()) {
      this.stopIfOwned(handler);
      this.resetTracking();
    } else if (this.resolveDryOutActiveArm(client) == null) {
      this.logDryOutState("suppressed", client, null);
      this.stopIfOwned(handler);
      this.resetTracking();
    } else {
      AnimationClip clip = PunchyAnimationManager.resolveNamedClip("dry_out", client, Hand.MAIN_HAND);
      if (clip == null) {
        this.stopIfOwned(handler);
        this.resetTracking();
      } else if (this.shouldStopForOffhand(handler)) {
        this.stopIfOwned(handler);
        this.pendingDryOut = false;
        this.wetTicks = 0;
      } else {
        boolean touchingWater = this.hasWaterContactAnyDepth(client);
        boolean leftWaterThisTick = this.wasTouchingWater && !touchingWater;
        this.wasTouchingWater = touchingWater;
        if (touchingWater) {
          this.wetTicks++;
          this.pendingDryOut = false;
          this.stopIfOwned(handler);
        } else {
          if (leftWaterThisTick) {
            this.pendingDryOut = this.wetTicks >= 40;
            this.wetTicks = 0;
          } else if (!this.pendingDryOut) {
            this.wetTicks = 0;
          }

          if (!this.pendingDryOut) {
            this.clearFinishedClip(handler);
          } else if (!this.isReadyToDryOut(client)) {
            this.clearFinishedClip(handler);
          } else {
            WalkOnWaterStateMachine walkOnWater = PunchyClient.getWalkOnWaterStateMachine();
            if (walkOnWater != null && walkOnWater.isActiveOrHandingOff()) {
              this.clearFinishedClip(handler);
            } else {
              this.playDryOut(client, handler, clip);
              this.pendingDryOut = false;
              this.wetTicks = 0;
            }
          }
        }
      }
    }
  }

  private void playDryOut(MinecraftClient client, PoseHandler handler, AnimationClip clip) {
    if (handler.getCurrentClip() != clip || !handler.isPlaying() && !handler.isBlendOutActive()) {
      float startTime = this.resolveStartTime(client, clip);
      HandEquipStateMachine.cancelOffhandTransitionForPoseOverride(client.player);
      PunchyAnimationManager.setSourceHand(client, Hand.MAIN_HAND);
      handler.setIgnoreDualHanded(this.isAnyDryOutArmBlocked(client));
      handler.setLooping(false);
      handler.setFrozen(false);
      handler.setPaused(false);
      Arm activeArm = this.resolveActiveArm(client, clip, startTime);
      handler.setActiveArm(activeArm);
      handler.setBlendInDurationNext(0.0F);
      handler.setRebaseReturnSpeedNext(3.4F);
      handler.playAtTimeRebasedFromCurrentReturnToOrigin(clip, PunchyAnimationManager.clipSpeedMultiplier(clip), false, startTime);
      this.activeClip = clip;
      this.logDryOutState("play", client, activeArm);
    } else {
      this.activeClip = clip;
    }
  }

  private Arm resolveActiveArm(MinecraftClient client, AnimationClip clip, float time) {
    Arm filteredArm = this.resolveDryOutActiveArm(client);
    if (filteredArm == null) {
      return null;
    } else if (this.isAnyDryOutArmBlocked(client)) {
      return filteredArm;
    } else {
      return PunchyAnimationManager.isDualHandedActive(client, clip, time) ? null : filteredArm;
    }
  }

  private boolean isAnyDryOutArmBlocked(MinecraftClient client) {
    return client != null && client.player != null
      ? PunchyTuningConfig.isDryOutDisabledForStack(client.player.getMainHandStack())
        || PunchyTuningConfig.isDryOutDisabledForStack(client.player.getOffHandStack())
      : false;
  }

  private Arm resolveDryOutActiveArm(MinecraftClient client) {
    if (client != null && client.player != null) {
      boolean mainBlocked = PunchyTuningConfig.isDryOutDisabledForStack(client.player.getMainHandStack());
      boolean offBlocked = PunchyTuningConfig.isDryOutDisabledForStack(client.player.getOffHandStack());
      Arm mainArm = this.resolveArm(client.player, Hand.MAIN_HAND);
      Arm offArm = this.resolveArm(client.player, Hand.OFF_HAND);
      if (mainBlocked && offBlocked) {
        this.logDryOutState("resolveArm", client, null);
        return null;
      } else if (mainBlocked) {
        return offArm;
      } else if (offBlocked) {
        return mainArm;
      } else {
        Arm resolved = PunchyAnimationManager.getUseArm(client, Hand.MAIN_HAND);
        this.logDryOutState("resolveArm", client, resolved);
        return resolved;
      }
    } else {
      return null;
    }
  }

  private void logDryOutState(String event, MinecraftClient client, Arm resolvedArm) {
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

  private float resolveStartTime(MinecraftClient client, AnimationClip clip) {
    if (client == null || client.player == null || clip == null) {
      return 0.0F;
    } else if (client.player.getOffHandStack() != null && !client.player.getOffHandStack().isEmpty()) {
      Float startTime = this.findTimelineEffectTime(clip, "start_here_if_off_hand_item");
      if (startTime != null) {
        return startTime;
      } else {
        Float alias = this.findTimelineEffectTime(clip, "start_if_offhand_item");
        return alias == null ? 0.0F : alias;
      }
    } else {
      return 0.0F;
    }
  }

  private boolean shouldStopForOffhand(PoseHandler handler) {
    if (handler != null && this.activeClip != null) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client != null && client.player != null) {
        if (!handler.isPlaying() || handler.getCurrentClip() != this.activeClip) {
          return false;
        } else if (client.player.getOffHandStack() != null && !client.player.getOffHandStack().isEmpty()) {
          Float stopTime = this.findTimelineEffectTime(this.activeClip, "stop_if_offhand_item");
          return stopTime != null && handler.getCurrentTime() >= stopTime;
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

  private boolean isReadyToDryOut(MinecraftClient client) {
    if (client == null || client.player == null) {
      return false;
    } else {
      return !client.player.getAbilities().flying && !client.player.isGliding() && client.player.getVehicle() == null
        ? this.hasDryGroundSupport(client)
        : false;
    }
  }

  private boolean hasDryGroundSupport(MinecraftClient client) {
    if (client != null && client.player != null && client.world != null) {
      World level = client.world;
      Box bounds = client.player.getBoundingBox();
      double sampleY = bounds.minY - 0.05;
      double insetX = Math.min(0.2, bounds.getLengthX() * 0.25);
      double insetZ = Math.min(0.2, bounds.getLengthZ() * 0.25);
      double[] sampleXs = new double[]{bounds.minX + insetX, bounds.maxX - insetX, (bounds.minX + bounds.maxX) * 0.5};
      double[] sampleZs = new double[]{bounds.minZ + insetZ, bounds.maxZ - insetZ, (bounds.minZ + bounds.maxZ) * 0.5};
      boolean solidSupport = false;

      for (double sampleX : sampleXs) {
        for (double sampleZ : sampleZs) {
          BlockPos supportPos = BlockPos.ofFloored(sampleX, sampleY, sampleZ);
          if (level.getFluidState(supportPos).isIn(FluidTags.WATER)) {
            return false;
          }

          if (level.getBlockState(supportPos).blocksMovement()) {
            solidSupport = true;
          }
        }
      }

      return solidSupport;
    } else {
      return false;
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
            FluidState fluidState = level.getFluidState(BlockPos.ofFloored(sampleX, sampleY, sampleZ));
            if (fluidState.isIn(FluidTags.WATER)) {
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

  private void stopIfOwned(PoseHandler handler) {
    if (handler != null && this.activeClip != null) {
      if (handler.getCurrentClip() == this.activeClip && (handler.isPlaying() || handler.isBlendOutActive())) {
        handler.stopImmediateWithBlendOut();
      }

      this.activeClip = null;
    }
  }

  private void clearFinishedClip(PoseHandler handler) {
    if (handler != null && this.activeClip != null) {
      if (handler.getCurrentClip() != this.activeClip || !handler.isPlaying() && !handler.isBlendOutActive()) {
        this.activeClip = null;
      }
    }
  }

  private void resetTracking() {
    this.wetTicks = 0;
    this.wasTouchingWater = false;
    this.pendingDryOut = false;
    this.activeClip = null;
  }
}
