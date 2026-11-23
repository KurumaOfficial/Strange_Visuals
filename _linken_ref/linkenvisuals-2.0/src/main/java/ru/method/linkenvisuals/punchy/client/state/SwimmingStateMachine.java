package ru.method.linkenvisuals.punchy.client.state;

import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.Arm;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.World;
import ru.method.linkenvisuals.punchy.client.PunchyClient;
import ru.method.linkenvisuals.punchy.client.animation.ItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.PoseHandler;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.bedrockitems.BedrockItemAnimationManager;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public class SwimmingStateMachine {
  private static final int MIN_FALL_HEIGHT_BLOCKS = 5;
  private static final int MAX_WATER_SCAN_BLOCKS = 64;
  private static final float FALLING_IN_WATER_BLEND_IN_SECONDS = 0.64F;
  private static final float SWIM_NO_SHIFT_SPEED_MULTIPLIER = 0.6F;
  private boolean wasSwimming;
  private boolean wasFallingInWater;
  private boolean suppressSwimThisTick;
  private Arm lastSwimArm;
  private Arm suppressedMainArm;

  public SwimmingStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      if (!PunchyConfig.enableSwimAnimation()) {
        this.stopAllSwimOverlays();
      } else if (client.player.getVehicle() instanceof AbstractBoatEntity) {
        this.stopAllSwimOverlays();
      } else {
        this.suppressSwimArmForMainAnimation();
        this.suppressSwimThisTick = false;
        boolean submerged = client.player.isSubmergedInWater();
        boolean aboveWater = !submerged && this.isAboveWaterSwimming(client);
        WalkOnWaterStateMachine walkOnWater = PunchyClient.getWalkOnWaterStateMachine();
        if (aboveWater && walkOnWater != null && walkOnWater.isCurrentPoseOwnedByWalkOnWater()) {
          aboveWater = false;
        }

        boolean inWater = client.player.isTouchingWater();
        boolean onGround = client.player.isOnGround();
        boolean solidSupportAtFeet = this.hasSolidSupportAtFeet(client);
        boolean forward = client.options != null && client.options.forwardKey.isPressed();
        boolean left = client.options != null && client.options.leftKey.isPressed();
        boolean right = client.options != null && client.options.rightKey.isPressed();
        float strafe = client.player.sidewaysSpeed;
        if (Math.abs(strafe) > 0.001F) {
          left = strafe > 0.0F;
          right = strafe < 0.0F;
        }

        boolean moving = forward || left || right;
        this.handleFallingInWater(client, inWater, onGround);
        if (!submerged && !aboveWater) {
          if (this.wasSwimming) {
            this.stopSwim();
            this.wasSwimming = false;
            this.lastSwimArm = null;
          }
        } else {
          boolean activeSwimPose = client.player.isSwimming();
          if ((activeSwimPose || !solidSupportAtFeet) && moving && !this.suppressSwimThisTick) {
            AnimationClip swimClip = aboveWater ? this.resolveAboveWaterClip() : PunchyAnimationManager.SWIMING_CLIP;
            if (this.playOverlay(swimClip, forward, left, right, false)) {
              this.wasSwimming = true;
            }
          } else {
            if (this.wasSwimming) {
              this.stopSwim();
              this.wasSwimming = false;
              this.lastSwimArm = null;
            }
          }
        }
      }
    }
  }

  private boolean playOverlay(AnimationClip clip, boolean forward, boolean left, boolean right, boolean freezeAtStart) {
    if (clip == null) {
      return false;
    } else {
      PunchyAnimationManager.SWIM_HANDLER.setLoopSpeedParams(1.0F, 0.0F);
      Arm mainArm = this.resolveMainArm();
      boolean leftSuppressed = this.isArmBlockedBySwimFlag(MinecraftClient.getInstance(), Arm.LEFT)
        || BedrockItemAnimationManager.isSwimSuppressed(Arm.LEFT)
        || ItemAnimationManager.isSwimSuppressed(Arm.LEFT);
      boolean rightSuppressed = this.isArmBlockedBySwimFlag(MinecraftClient.getInstance(), Arm.RIGHT)
        || BedrockItemAnimationManager.isSwimSuppressed(Arm.RIGHT)
        || ItemAnimationManager.isSwimSuppressed(Arm.RIGHT);
      if (leftSuppressed && rightSuppressed) {
        return false;
      } else {
        boolean allowDual = forward || left && right;
        if (leftSuppressed || rightSuppressed) {
          allowDual = false;
        }

        PunchyAnimationManager.SWIM_HANDLER.setIgnoreDualHanded(!allowDual || mainArm != null);
        if (mainArm == null && this.isMainDualHanded() && !this.isDualHandedEquipPoseActive()) {
          if (this.wasSwimming) {
            this.stopSwimWithoutClear();
            this.wasSwimming = false;
            this.lastSwimArm = null;
          }

          return false;
        } else {
          float effectTime = 0.0F;
          if (PunchyAnimationManager.SWIM_HANDLER.isPlaying() && PunchyAnimationManager.SWIM_HANDLER.getCurrentClip() == clip) {
            effectTime = PunchyAnimationManager.SWIM_HANDLER.getCurrentTime();
          }

          boolean dualHanded = allowDual && PunchyAnimationManager.isDualHandedActive(MinecraftClient.getInstance(), clip, effectTime);
          Arm arm;
          if (mainArm != null) {
            dualHanded = false;
            arm = this.opposite(mainArm);
            if (arm == Arm.LEFT && leftSuppressed && !rightSuppressed) {
              arm = Arm.RIGHT;
            } else if (arm == Arm.RIGHT && rightSuppressed && !leftSuppressed) {
              arm = Arm.LEFT;
            } else if (arm == Arm.LEFT && leftSuppressed || arm == Arm.RIGHT && rightSuppressed) {
              return false;
            }
          } else {
            arm = dualHanded ? null : this.resolveSwimArm(forward, left, right, mainArm);
            if (arm == null && leftSuppressed ^ rightSuppressed) {
              arm = leftSuppressed ? Arm.RIGHT : Arm.LEFT;
            }

            if (!dualHanded) {
              if (this.lastSwimArm == null && arm != null) {
                Arm clearArm = this.opposite(arm);
                if (clearArm == mainArm) {
                  PunchyAnimationManager.SWIM_HANDLER.requestSkipArm(clearArm);
                } else {
                  PunchyAnimationManager.SWIM_HANDLER.requestClearArm(clearArm);
                }
              } else if (this.lastSwimArm != null && arm != null && this.lastSwimArm != arm) {
                if (this.lastSwimArm == mainArm) {
                  PunchyAnimationManager.SWIM_HANDLER.requestSkipArm(this.lastSwimArm);
                } else {
                  PunchyAnimationManager.SWIM_HANDLER.requestClearArm(this.lastSwimArm);
                }
              }
            }
          }

          if (arm == null) {
            if (leftSuppressed) {
              PunchyAnimationManager.SWIM_HANDLER.requestSkipArm(Arm.LEFT);
            }

            if (rightSuppressed) {
              PunchyAnimationManager.SWIM_HANDLER.requestSkipArm(Arm.RIGHT);
            }
          } else if (arm == Arm.LEFT && leftSuppressed) {
            arm = rightSuppressed ? null : Arm.RIGHT;
          } else if (arm == Arm.RIGHT && rightSuppressed) {
            arm = leftSuppressed ? null : Arm.LEFT;
          }

          if (arm == null && leftSuppressed && rightSuppressed) {
            return false;
          } else {
            this.lastSwimArm = arm;
            PunchyAnimationManager.SWIM_HANDLER.setActiveArm(arm);
            PunchyAnimationManager.SWIM_HANDLER.setLooping(true);
            PunchyAnimationManager.SWIM_HANDLER.setFrozen(freezeAtStart);
            PunchyAnimationManager.SWIM_HANDLER.setPaused(false);
            float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
            float timelineSpeedScale = 1.0F;
            if ((clip == PunchyAnimationManager.SWIMING_CLIP || clip == PunchyAnimationManager.SWIMING_ABOVE_CLIP)
              && (MinecraftClient.getInstance().player == null || !MinecraftClient.getInstance().player.isSprinting())) {
              timelineSpeedScale = 0.6F;
            }

            PunchyAnimationManager.SWIM_HANDLER.setSpeedMultiplier(speedMultiplier);
            PunchyAnimationManager.SWIM_HANDLER.setTimelineSpeedScale(timelineSpeedScale);
            if (!PunchyAnimationManager.SWIM_HANDLER.isPlaying()) {
              if (clip == this.resolveAboveWaterClip() && this.canRebaseFromWalkOnWater()) {
                PunchyAnimationManager.SWIM_HANDLER
                  .playAtTimeRebasedFromHandlerReturnToOrigin(PunchyAnimationManager.POSE_HANDLER, clip, speedMultiplier, false, 0.0F);
              } else {
                PunchyAnimationManager.SWIM_HANDLER.play(clip, speedMultiplier, false, false);
              }
            } else if (PunchyAnimationManager.SWIM_HANDLER.getCurrentClip() != clip) {
              AnimationClip previousClip = PunchyAnimationManager.SWIM_HANDLER.getCurrentClip();
              float startAt = this.remapSwimTransitionStartTime(previousClip, clip, PunchyAnimationManager.SWIM_HANDLER.getCurrentTime());
              if (previousClip == this.resolveAboveWaterClip() && clip == PunchyAnimationManager.SWIMING_CLIP) {
                PunchyAnimationManager.SWIM_HANDLER.playWithBlendFromCurrentDynamic(clip, speedMultiplier, false);
              } else {
                PunchyAnimationManager.SWIM_HANDLER.playAtTimeRebasedFromCurrentReturnToOrigin(clip, speedMultiplier, false, startAt);
              }
            }

            return true;
          }
        }
      }
    }
  }

  private void handleFallingInWater(MinecraftClient client, boolean inWater, boolean onGround) {
    AnimationClip clip = PunchyAnimationManager.FALLING_IN_WATER_CLIP;
    if (clip == null) {
      this.wasFallingInWater = false;
    } else if (this.isMainAnimationActive()) {
      if (this.wasFallingInWater) {
        this.stopFallingInWaterWithoutClear();
        this.wasFallingInWater = false;
        this.lastSwimArm = null;
      }
    } else if (this.wasFallingInWater) {
      if (inWater || onGround || !this.isActuallyFallingTowardWater(client)) {
        this.stopFallingInWater();
        this.suppressSwimThisTick = true;
        this.wasFallingInWater = false;
        this.lastSwimArm = null;
      }
    } else if (!inWater && this.shouldStartFallingInWater(client)) {
      boolean leftBlockedByFlag = this.isArmBlockedBySwimFlag(client, Arm.LEFT);
      boolean rightBlockedByFlag = this.isArmBlockedBySwimFlag(client, Arm.RIGHT);
      if (!leftBlockedByFlag || !rightBlockedByFlag) {
        if (!PunchyAnimationManager.SWIM_HANDLER.isPlaying() || PunchyAnimationManager.SWIM_HANDLER.getCurrentClip() == clip) {
          Arm forcedArm = null;
          if (leftBlockedByFlag && !rightBlockedByFlag) {
            forcedArm = Arm.RIGHT;
          } else if (rightBlockedByFlag && !leftBlockedByFlag) {
            forcedArm = Arm.LEFT;
          }

          PunchyAnimationManager.SWIM_HANDLER.setIgnoreDualHanded(forcedArm != null);
          PunchyAnimationManager.SWIM_HANDLER.setActiveArm(forcedArm);
          if (leftBlockedByFlag) {
            PunchyAnimationManager.SWIM_HANDLER.requestSkipArm(Arm.LEFT);
          }

          if (rightBlockedByFlag) {
            PunchyAnimationManager.SWIM_HANDLER.requestSkipArm(Arm.RIGHT);
          }

          PunchyAnimationManager.SWIM_HANDLER.setLooping(true);
          PunchyAnimationManager.SWIM_HANDLER.setTimelineSpeedScale(1.0F);
          float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
          if (!PunchyAnimationManager.SWIM_HANDLER.isPlaying() || PunchyAnimationManager.SWIM_HANDLER.getCurrentClip() != clip) {
            PunchyAnimationManager.SWIM_HANDLER.setBlendInDurationNext(0.64F);
            PunchyAnimationManager.SWIM_HANDLER.play(clip, speedMultiplier, false, false);
          }

          this.wasFallingInWater = true;
        }
      }
    }
  }

  private void stopFallingInWater() {
    PunchyAnimationManager.SWIM_HANDLER.setLooping(false);
    PunchyAnimationManager.SWIM_HANDLER.setTimelineSpeedScale(1.0F);
    PunchyAnimationManager.SWIM_HANDLER.stopImmediateWithBlendOut();
  }

  private void stopFallingInWaterWithoutClear() {
    PunchyAnimationManager.SWIM_HANDLER.setLooping(false);
    PunchyAnimationManager.SWIM_HANDLER.setTimelineSpeedScale(1.0F);
    PunchyAnimationManager.SWIM_HANDLER.stopWithoutClear();
  }

  private boolean shouldStartFallingInWater(MinecraftClient client) {
    if (client.player == null) {
      return false;
    } else if (!this.isActuallyFallingTowardWater(client)) {
      return false;
    } else {
      int distanceToWater = this.findWaterDistanceBelow(client.player.getWorld(), client.player.getBlockPos());
      return distanceToWater >= 5;
    }
  }

  private boolean isActuallyFallingTowardWater(MinecraftClient client) {
    if (client == null || client.player == null) {
      return false;
    } else if (client.player.isOnGround() || client.player.isTouchingWater() || client.player.isGliding()) {
      return false;
    } else if (client.player.getAbilities().flying) {
      return false;
    } else {
      return client.player.getVelocity().y >= -0.08 ? false : client.player.fallDistance > 1.5;
    }
  }

  private int findWaterDistanceBelow(World level, BlockPos start) {
    if (level != null && start != null) {
      int startY = start.getY();
      Mutable pos = new Mutable(start.getX(), startY, start.getZ());

      for (int i = 0; i <= 64; i++) {
        int y = startY - i;
        pos.setY(y);
        if (level.getFluidState(pos).isIn(FluidTags.WATER)) {
          int waterSurfaceY = y + 1;
          return Math.max(0, startY - waterSurfaceY);
        }

        if (level.getBlockState(pos).blocksMovement()) {
          return -1;
        }
      }

      return -1;
    } else {
      return -1;
    }
  }

  private void stopSwim() {
    PunchyAnimationManager.SWIM_HANDLER.setLooping(false);
    PunchyAnimationManager.SWIM_HANDLER.setTimelineSpeedScale(1.0F);
    PunchyAnimationManager.SWIM_HANDLER.stopImmediateWithBlendOut();
  }

  private void stopSwimWithoutClear() {
    PunchyAnimationManager.SWIM_HANDLER.setLooping(false);
    PunchyAnimationManager.SWIM_HANDLER.setTimelineSpeedScale(1.0F);
    PunchyAnimationManager.SWIM_HANDLER.stopWithoutClear();
  }

  private void stopAllSwimOverlays() {
    if (PunchyAnimationManager.SWIM_HANDLER.isPlaying()) {
      AnimationClip clip = PunchyAnimationManager.SWIM_HANDLER.getCurrentClip();
      if (clip == PunchyAnimationManager.SWIMING_CLIP
        || clip == PunchyAnimationManager.SWIMING_ABOVE_CLIP
        || clip == PunchyAnimationManager.FALLING_IN_WATER_CLIP) {
        PunchyAnimationManager.SWIM_HANDLER.setLooping(false);
        PunchyAnimationManager.SWIM_HANDLER.setTimelineSpeedScale(1.0F);
        PunchyAnimationManager.SWIM_HANDLER.stopWithoutClear();
      }
    }

    this.wasSwimming = false;
    this.wasFallingInWater = false;
    this.lastSwimArm = null;
  }

  private Arm resolveSwimArm(boolean forward, boolean left, boolean right, Arm mainArm) {
    if (mainArm != null) {
      return this.opposite(mainArm);
    } else if (!forward && (!left || !right)) {
      if (left) {
        return Arm.RIGHT;
      } else {
        return right ? Arm.LEFT : null;
      }
    } else {
      return null;
    }
  }

  private boolean isMainAnimationActive() {
    return PunchyAnimationManager.POSE_HANDLER.isPlaying() && PunchyAnimationManager.POSE_HANDLER.getCurrentClip() != null;
  }

  private boolean isMainDualHanded() {
    if (!this.isMainAnimationActive()) {
      return false;
    } else if (PunchyAnimationManager.isDualHandedActive()) {
      return true;
    } else if (PunchyAnimationManager.POSE_HANDLER.getActiveArm() != null) {
      return false;
    } else {
      return PunchyAnimationManager.getSourceArm() != null ? false : PunchyAnimationManager.POSE_HANDLER.getActiveArm() == null;
    }
  }

  private boolean isDualHandedEquipPoseActive() {
    AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    if (clip != null && PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
      String name = clip.getName();
      if (name != null && !name.isBlank()) {
        String key = name.toLowerCase(Locale.ROOT);
        if (!key.equals("hand_in") && !key.equals("hand_out") && !key.startsWith("hand_in_") && !key.startsWith("hand_out_")) {
          return false;
        } else {
          return PunchyAnimationManager.POSE_HANDLER.getActiveArm() != null
            ? false
            : PunchyAnimationManager.isDualHandedActive(clip, PunchyAnimationManager.POSE_HANDLER.getCurrentTime());
        }
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private Arm resolveMainArm() {
    if (!this.isMainAnimationActive()) {
      return null;
    } else if (this.isMainDualHanded()) {
      return null;
    } else {
      Arm active = PunchyAnimationManager.POSE_HANDLER.getActiveArm();
      return active != null ? active : PunchyAnimationManager.getSourceArm();
    }
  }

  private void suppressSwimArmForMainAnimation() {
    if (!PunchyAnimationManager.SWIM_HANDLER.isPlaying()) {
      this.suppressedMainArm = null;
    } else {
      AnimationClip clip = PunchyAnimationManager.SWIM_HANDLER.getCurrentClip();
      if (clip != PunchyAnimationManager.SWIMING_CLIP && clip != PunchyAnimationManager.SWIMING_ABOVE_CLIP) {
        this.suppressedMainArm = null;
      } else {
        Arm mainArm = this.resolveMainArm();
        if (mainArm != null) {
          PunchyAnimationManager.SWIM_HANDLER.requestSkipArm(mainArm);
          this.suppressedMainArm = mainArm;
        } else {
          if (this.suppressedMainArm != null) {
            PunchyAnimationManager.SWIM_HANDLER.requestBlendInArm(this.suppressedMainArm);
            this.suppressedMainArm = null;
          }
        }
      }
    }
  }

  private Arm opposite(Arm arm) {
    return arm == Arm.LEFT ? Arm.RIGHT : Arm.LEFT;
  }

  private boolean isArmBlockedBySwimFlag(MinecraftClient client, Arm arm) {
    if (client != null && client.player != null && arm != null) {
      boolean mainRight = client.player.getMainArm() == Arm.RIGHT;
      Arm mainArm = mainRight ? Arm.RIGHT : Arm.LEFT;
      return arm == mainArm
        ? PunchyTuningConfig.isSwimingDisabledForStack(client.player.getMainHandStack())
        : PunchyTuningConfig.isSwimingDisabledForStack(client.player.getOffHandStack());
    } else {
      return false;
    }
  }

  private boolean isDeepWaterForSwim(MinecraftClient client) {
    if (client != null && client.player != null) {
      World level = client.player.getWorld();
      BlockPos feet = client.player.getBlockPos();
      if (!level.getFluidState(feet).isIn(FluidTags.WATER)) {
        return false;
      } else {
        Mutable pos = new Mutable(feet.getX(), feet.getY(), feet.getZ());
        int waterAbove = 0;

        for (int i = 0; i < 4; i++) {
          pos.setY(feet.getY() + i);
          if (!level.getFluidState(pos).isIn(FluidTags.WATER)) {
            break;
          }

          waterAbove++;
        }

        return waterAbove >= 2;
      }
    } else {
      return false;
    }
  }

  private boolean isAboveWaterSwimming(MinecraftClient client) {
    if (client == null || client.player == null) {
      return false;
    } else if (client.player.isSubmergedInWater() || client.player.isSubmergedIn(FluidTags.WATER)) {
      return false;
    } else {
      return this.hasSolidSupportAtFeet(client) ? false : this.hasWaterContactAnyDepth(client);
    }
  }

  private AnimationClip resolveAboveWaterClip() {
    AnimationClip clip = PunchyAnimationManager.SWIMING_ABOVE_CLIP;
    return clip != null ? clip : PunchyAnimationManager.resolveCustomClip("swiming_above");
  }

  private boolean canRebaseFromWalkOnWater() {
    PoseHandler source = PunchyAnimationManager.POSE_HANDLER;
    if (source != null && source.getCurrentClip() != null && (source.isPlaying() || source.isBlendOutActive())) {
      WalkOnWaterStateMachine walkOnWater = PunchyClient.getWalkOnWaterStateMachine();
      return walkOnWater != null && walkOnWater.isCurrentPoseOwnedByWalkOnWater();
    } else {
      return false;
    }
  }

  private float remapSwimTransitionStartTime(AnimationClip fromClip, AnimationClip toClip, float fromTime) {
    if (fromClip != null && toClip != null) {
      float fromLength = fromClip.getLength();
      float toLength = toClip.getLength();
      if (!(fromLength <= 0.0F) && !(toLength <= 0.0F)) {
        float normalized = fromTime % fromLength;
        if (normalized < 0.0F) {
          normalized += fromLength;
        }

        return normalized / fromLength * toLength;
      } else {
        return 0.0F;
      }
    } else {
      return 0.0F;
    }
  }

  private boolean isShallowWater(MinecraftClient client) {
    if (client != null && client.player != null) {
      World level = client.player.getWorld();
      Box bounds = client.player.getBoundingBox();
      double sampleY = bounds.minY + 0.05;
      double insetX = Math.min(0.2, bounds.getLengthX() * 0.25);
      double insetZ = Math.min(0.2, bounds.getLengthZ() * 0.25);
      double[] sampleXs = new double[]{bounds.minX + insetX, bounds.maxX - insetX, (bounds.minX + bounds.maxX) * 0.5};
      double[] sampleZs = new double[]{bounds.minZ + insetZ, bounds.maxZ - insetZ, (bounds.minZ + bounds.maxZ) * 0.5};

      for (double sampleX : sampleXs) {
        for (double sampleZ : sampleZs) {
          BlockPos waterPos = BlockPos.ofFloored(sampleX, sampleY, sampleZ);
          if (level.getFluidState(waterPos).isIn(FluidTags.WATER)) {
            BlockPos below = waterPos.down();
            if (!level.getFluidState(below).isIn(FluidTags.WATER) && level.getBlockState(below).blocksMovement()) {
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

  private boolean hasSolidSupportAtFeet(MinecraftClient client) {
    if (client != null && client.player != null) {
      World level = client.player.getWorld();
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

  private boolean hasWaterContactAnyDepth(MinecraftClient client) {
    if (client != null && client.player != null) {
      World level = client.player.getWorld();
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
}
