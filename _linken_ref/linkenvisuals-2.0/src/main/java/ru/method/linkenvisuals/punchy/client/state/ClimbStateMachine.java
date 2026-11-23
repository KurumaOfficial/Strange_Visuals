package ru.method.linkenvisuals.punchy.client.state;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import ru.method.linkenvisuals.punchy.client.animation.PoseHandler;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;

public class ClimbStateMachine {
  private static final String CLIMB_CLIP_NAME = "climb";
  private static final float RESUME_BLEND_IN_SECONDS = 0.25F;
  private static final int EQUIP_RELEASE_TICKS = 6;
  private static final int SWAP_HOLD_TICKS = 12;
  private boolean wasClimbing;
  private boolean suspendedByMain;
  private Arm suppressedMainArm;
  private boolean equipSequenceActive;
  private int equipReleaseTicks;
  private boolean equipTransitionActiveThisTick;
  private boolean swapHoldActiveThisTick;
  private int swapHoldTicks;
  private boolean swapKeyDown;
  private ItemStack lastMain = ItemStack.EMPTY;
  private ItemStack lastOff = ItemStack.EMPTY;
  private boolean swapSuspendActive;
  private static boolean suppressSwimForSwap;

  public ClimbStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client == null || client.player == null) {
      this.stopClimbIfNeeded();
    } else if (!PunchyConfig.enableClimbAnimation()) {
      this.stopClimbIfNeeded();
    } else if (!client.options.getPerspective().isFirstPerson()) {
      this.stopClimbIfNeeded();
    } else {
      ClientPlayerEntity player = client.player;
      if (!this.isClimbingUp(client, player)) {
        this.stopClimbIfNeeded();
      } else {
        boolean mainActive = this.isMainAnimationActive();
        if (mainActive && this.isMainDualHanded()) {
          this.suspendForMainAnimation();
        } else {
          AnimationClip clip = PunchyAnimationManager.resolveCustomClip("climb");
          if (clip == null) {
            this.stopClimbIfNeeded();
          } else {
            if (!this.wasClimbing) {
              this.lastMain = this.copyStack(player.getMainHandStack());
              this.lastOff = this.copyStack(player.getOffHandStack());
              this.swapHoldTicks = 0;
              this.swapSuspendActive = false;
            }

            PoseHandler handler = PunchyAnimationManager.SWIM_HANDLER;
            float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
            this.swapHoldActiveThisTick = this.updateSwapHold(client, player);
            suppressSwimForSwap = false;
            boolean equipTransition = this.updateEquipSequenceState();
            this.equipTransitionActiveThisTick = equipTransition;
            if (equipTransition) {
              Arm equipArm = this.resolveMainArm();
              if (equipArm != null) {
                this.suppressedMainArm = equipArm;
                handler.requestSkipArm(equipArm);
              } else if (this.suppressedMainArm != null) {
                handler.requestSkipArm(this.suppressedMainArm);
              }
            }

            if (mainActive) {
              this.suppressClimbArmForMainAnimation();
            } else if (!equipTransition && this.suppressedMainArm != null) {
              handler.requestBlendInArm(this.suppressedMainArm);
              this.suppressedMainArm = null;
            }

            if (!equipTransition && this.suppressedMainArm != null) {
              handler.setBlendInDurationNext(0.25F);
            }

            if (!mainActive && this.suspendedByMain) {
              handler.setBlendInDurationNext(0.25F);
              this.suspendedByMain = false;
            }

            handler.setLoopSpeedParams(1.0F, 0.0F);
            handler.setIgnoreDualHanded(false);
            handler.setActiveArm(null);
            handler.setLooping(true);
            handler.setFrozen(false);
            handler.setPaused(!this.isMoving(client));
            if (!handler.isPlaying() || handler.getCurrentClip() != clip) {
              handler.play(clip, speedMultiplier, false, false);
            }

            this.lastMain = this.copyStack(player.getMainHandStack());
            this.lastOff = this.copyStack(player.getOffHandStack());
            this.wasClimbing = true;
          }
        }
      }
    }
  }

  private boolean isClimbingUp(MinecraftClient client, ClientPlayerEntity player) {
    if (client == null || player == null) {
      return false;
    } else if (!player.isClimbing()) {
      return false;
    } else {
      double dy = player.getVelocity().y;
      if (dy > 0.02) {
        return true;
      } else {
        return client.options == null ? false : client.options.forwardKey.isPressed() || client.options.jumpKey.isPressed();
      }
    }
  }

  private void suspendForMainAnimation() {
    PoseHandler handler = PunchyAnimationManager.SWIM_HANDLER;
    AnimationClip clip = handler.getCurrentClip();
    if (clip != null && PunchyAnimationManager.isClipNamed(clip, "climb")) {
      handler.setLooping(false);
      handler.setPaused(false);
      handler.setFrozen(false);
      handler.stopImmediateWithBlendOut();
      this.suspendedByMain = true;
      this.suppressedMainArm = null;
    }
  }

  private void stopClimbIfNeeded() {
    if (this.wasClimbing) {
      PoseHandler handler = PunchyAnimationManager.SWIM_HANDLER;
      AnimationClip clip = handler.getCurrentClip();
      if (clip != null && PunchyAnimationManager.isClipNamed(clip, "climb")) {
        handler.setLooping(false);
        handler.setPaused(false);
        handler.setFrozen(false);
        handler.stopImmediateWithBlendOut();
      }

      this.wasClimbing = false;
      this.suspendedByMain = false;
      this.suppressedMainArm = null;
      this.equipSequenceActive = false;
      this.equipReleaseTicks = 0;
      this.equipTransitionActiveThisTick = false;
      this.swapHoldActiveThisTick = false;
      this.swapHoldTicks = 0;
      this.swapKeyDown = false;
      this.lastMain = ItemStack.EMPTY;
      this.lastOff = ItemStack.EMPTY;
      this.swapSuspendActive = false;
      suppressSwimForSwap = false;
    }
  }

  private boolean isMoving(MinecraftClient client) {
    if (client != null && client.options != null && client.player != null) {
      boolean forward = client.options.forwardKey.isPressed();
      boolean back = client.options.backKey.isPressed();
      boolean left = client.options.leftKey.isPressed();
      boolean right = client.options.rightKey.isPressed();
      boolean jump = client.options.jumpKey.isPressed();
      boolean sneak = client.options.sneakKey.isPressed();
      if (forward || back || left || right || jump || sneak) {
        return true;
      } else {
        return client.player.isClimbing()
          ? Math.abs(client.player.getVelocity().y) > 0.001
          : Math.abs(client.player.sidewaysSpeed) > 0.001F || Math.abs(client.player.forwardSpeed) > 0.001F;
      }
    } else {
      return false;
    }
  }

  private boolean isMainAnimationActive() {
    return PunchyAnimationManager.POSE_HANDLER.isPlaying() && PunchyAnimationManager.POSE_HANDLER.getCurrentClip() != null;
  }

  private boolean isEquipClipActive() {
    if (!this.isMainAnimationActive()) {
      return false;
    } else {
      AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      if (clip == null) {
        return false;
      } else {
        String name = clip.getName();
        return "hand_in".equals(name) || "hand_out".equals(name);
      }
    }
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

  private void suppressClimbArmForMainAnimation() {
    PoseHandler handler = PunchyAnimationManager.SWIM_HANDLER;
    if (!handler.isPlaying()) {
      this.suppressedMainArm = null;
    } else {
      AnimationClip clip = handler.getCurrentClip();
      if (!PunchyAnimationManager.isClipNamed(clip, "climb")) {
        this.suppressedMainArm = null;
      } else {
        Arm mainArm = this.resolveMainArm();
        boolean equipTransition = this.equipTransitionActiveThisTick;
        if (this.isEquipClipActive() && equipTransition) {
          Arm equipArm = this.resolveMainArm();
          if (equipArm != null) {
            mainArm = equipArm;
          }
        }

        if (mainArm != null) {
          handler.requestSkipArm(mainArm);
          this.suppressedMainArm = mainArm;
        } else {
          if (this.suppressedMainArm != null && !equipTransition) {
            handler.requestBlendInArm(this.suppressedMainArm);
            this.suppressedMainArm = null;
          }
        }
      }
    }
  }

  private boolean isEquipTransitionActive() {
    return HandEquipStateMachine.isEquipInProgress() ? true : HandEquipStateMachine.getActiveType() != null;
  }

  private boolean isEquipActiveRaw() {
    if (HandEquipStateMachine.isEquipInProgress()) {
      return true;
    } else {
      return HandEquipStateMachine.getActiveType() != null ? true : this.isEquipClipActive();
    }
  }

  private boolean updateEquipSequenceState() {
    boolean activeNow = this.isEquipTransitionActive() || this.isEquipClipActive();
    if (activeNow) {
      this.equipSequenceActive = true;
      this.equipReleaseTicks = 6;
      return true;
    } else if (!this.equipSequenceActive) {
      return false;
    } else if (this.equipReleaseTicks > 0) {
      this.equipReleaseTicks--;
      return true;
    } else {
      this.equipSequenceActive = false;
      return false;
    }
  }

  private boolean updateSwapHold(MinecraftClient client, ClientPlayerEntity player) {
    if (player != null && client != null && client.options != null) {
      boolean down = client.options.swapHandsKey.isPressed();
      boolean pressed = down && !this.swapKeyDown;
      this.swapKeyDown = down;
      if (pressed) {
        this.swapHoldTicks = 12;
        return true;
      } else {
        ItemStack currentMain = player.getMainHandStack();
        ItemStack currentOff = player.getOffHandStack();
        boolean mainChanged = !this.isSameStack(this.lastMain, currentMain);
        boolean offChanged = !this.isSameStack(this.lastOff, currentOff);
        boolean swapDetected = false;
        if (mainChanged || offChanged) {
          boolean lastMainEmpty = this.isEmpty(this.lastMain);
          boolean lastOffEmpty = this.isEmpty(this.lastOff);
          boolean currentMainEmpty = this.isEmpty(currentMain);
          boolean currentOffEmpty = this.isEmpty(currentOff);
          if (!lastMainEmpty && !lastOffEmpty && this.isSameStack(currentMain, this.lastOff) && this.isSameStack(currentOff, this.lastMain)) {
            swapDetected = true;
          } else if (!lastMainEmpty && lastOffEmpty && currentMainEmpty && this.isSameStack(currentOff, this.lastMain)) {
            swapDetected = true;
          } else if (lastMainEmpty && !lastOffEmpty && currentOffEmpty && this.isSameStack(currentMain, this.lastOff)) {
            swapDetected = true;
          }
        }

        if (swapDetected) {
          this.swapHoldTicks = 6;
        }

        boolean active = this.swapHoldTicks > 0;
        if (this.swapHoldTicks > 0 && !swapDetected) {
          this.swapHoldTicks--;
        }

        return active;
      }
    } else {
      this.swapHoldTicks = 0;
      return false;
    }
  }

  private boolean isSameStack(ItemStack a, ItemStack b) {
    if (this.isEmpty(a) && this.isEmpty(b)) {
      return true;
    } else {
      return !this.isEmpty(a) && !this.isEmpty(b) ? ItemStack.areItemsAndComponentsEqual(a, b) : false;
    }
  }

  private boolean isEmpty(ItemStack stack) {
    return stack == null || stack.isEmpty();
  }

  private ItemStack copyStack(ItemStack stack) {
    return stack != null && !stack.isEmpty() ? stack.copy() : ItemStack.EMPTY;
  }

  public static boolean shouldSuppressSwimForSwap() {
    return suppressSwimForSwap;
  }
}
