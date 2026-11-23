package ru.method.linkenvisuals.punchy.client.state;

import java.util.LinkedHashSet;
import java.util.Locale;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.Arm;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import org.joml.Matrix4f;
import ru.method.linkenvisuals.punchy.client.PunchyClient;
import ru.method.linkenvisuals.punchy.client.animation.Easing;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.render.ToolKindResolver;
import ru.method.linkenvisuals.punchy.client.render.ToolTuning;
import ru.method.linkenvisuals.punchy.client.renderer.layer.VanillaFirstPersonItemLayer;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public class MovementStateMachine {
  private static final MovementStateMachine INSTANCE = new MovementStateMachine();
  public static boolean APPLY_TO_ARMS = true;
  public static float WALK_SCALE = 1.0F;
  private static final boolean LOG_UNDERWATER_SINK_POSE = true;
  private static final float FORWARD_OFFSET = 1.6F;
  private static final float STRAFE_OFFSET = 1.5F;
  private static final float SMOOTH = 0.3F;
  public static float JUMP_IMPULSE = -2.8F;
  public static float LAND_IMPULSE = 2.4F;
  public static float JUMP_STIFFNESS = 75.0F;
  public static float JUMP_DAMPING = 16.0F;
  public static float JUMP_OFFSET_SCALE = 0.85F;
  public static float JUMP_ROT_SCALE = 1.65F;
  public static float CAMERA_TILT_SMOOTH = 0.45F;
  public static float CAMERA_YAW_TILT_Y_SCALE = 0.018F;
  public static float CAMERA_YAW_TILT_Z_SCALE = 0.005F;
  public static float CAMERA_YAW_ARM_TILT_Y_SCALE = 0.03264F;
  public static float CAMERA_YAW_ARM_TILT_MAX = (float)Math.toRadians(48.0);
  public static float CAMERA_YAW_ARM_TILT_STIFFNESS = 64.0F;
  public static float CAMERA_YAW_ARM_TILT_DAMPING = 15.0F;
  private static final float CAMERA_LOOK_REFERENCE_DT = 0.016666668F;
  private static final float CAMERA_LOOK_SPRING_STEP_DT = 0.008333334F;
  private static final float CAMERA_LOOK_MIN_DT = 1.0E-4F;
  public static float CAMERA_PITCH_OFFSET_SCALE = 0.01105F;
  public static float CAMERA_PITCH_TILT_X_SCALE = 0.027625F;
  public static float SPEAR_CHARGE_IMPACT_SCALE = 0.5F;
  public static float IMPACT_STIFFNESS = 60.0F;
  public static float IMPACT_DAMPING = 15.5F;
  public static float SHIELD_BLOCK_IMPACT_SCALE = 0.5F;
  public static float SHIELD_IMPACT_STIFFNESS = 60.0F;
  public static float SHIELD_IMPACT_DAMPING = 15.5F;
  public static float ACTION_ANIM_IMPULSE_SCALE = 0.5F;
  public static float ACTION_ANIM_STIFFNESS = 60.0F;
  public static float ACTION_ANIM_DAMPING = 15.5F;
  public static float IDLE_INTENSITY = 2.6F;
  public static float IDLE_SPEED = 2.0F;
  private static final float IDLE_BALANCE_INTENSITY_SCALE = 3.3F;
  private static final float IDLE_BALANCE_SPEED_BONUS = 0.0F;
  private static final float IDLE_BALANCE_DECAY = 1.0F;
  private static final float IDLE_BALANCE_RAMP = 0.55F;
  private static final float IDLE_BALANCE_JITTER_SCALE = 0.0078F;
  private static final float IDLE_BALANCE_JITTER_RAMP = 0.35F;
  private static final float IDLE_BALANCE_JITTER_MIN = 0.35F;
  private static final float IDLE_BALANCE_JITTER_MAX = 0.8F;
  private static final float SPRINT_BLEND_IN_TIME = 0.07F;
  private static final float SPRINT_BLEND_OUT_TIME = 0.35F;
  private static final float SPRINT_SPEED_SCALE = 1.6F;
  private static final float SPRINT_PHASE_SPEED = 6.63F;
  private static final float SPRINT_PHASE_SPEED_MAX = 9.69F;
  private static final float SPRINT_PITCH_AMP = 0.135F;
  private static final float SPRINT_PITCH_AMP_2 = 0.06F;
  private static final float SPRINT_YAW_AMP = 0.0375F;
  private static final float SPRINT_YAW_AMP_2 = 0.015F;
  private static final float SPRINT_ROLL_AMP = 0.0525F;
  private static final float SPRINT_ROLL_AMP_2 = 0.0225F;
  private static final float SPRINT_FWD_AMP = 3.6F;
  private static final float SPRINT_FWD_AMP_2 = 1.56F;
  private static final float SPRINT_FWD_PITCH_UP = 0.28F;
  private static final float SPRINT_INWARD_YAW = 0.045F;
  private static final float SPRINT_INWARD_ROLL = 0.03F;
  private static final float SPRINT_INWARD_YAW_STATIC = (float)Math.toRadians(25.0);
  private static final float SPRINT_UP_AMP = 0.12F;
  private static final float SPRINT_TILT_BOOST = 1.28F;
  private static final float WALK_BLEND_IN_TIME = 0.35F;
  private static final float WALK_BLEND_OUT_TIME = 0.6F;
  private static final float WALK_PHASE_SPEED = 5.31F;
  private static final float WALK_PHASE_SPEED_MAX = 8.13F;
  private static final float WALK_PITCH_AMP = 0.085F;
  private static final float WALK_PITCH_AMP_2 = 0.035F;
  private static final float WALK_YAW_AMP = 0.03F;
  private static final float WALK_YAW_AMP_2 = 0.012F;
  private static final float WALK_ROLL_AMP = 0.038F;
  private static final float WALK_ROLL_AMP_2 = 0.016F;
  private static final float WALK_SIDE_AMP = 1.85F;
  private static final float WALK_SIDE_UP_AMP = 0.11F;
  private static final float WALK_UP_AMP = 0.06F;
  private static final float WALK_INWARD_YAW = 0.022F;
  private static final float WALK_INWARD_ROLL = 0.018F;
  private static final float WALK_TILT_BOOST = 1.22F;
  private static final float FALL_ORBIT_BLEND_IN_TIME = 0.16F;
  private static final float FALL_ORBIT_BLEND_OUT_TIME = 0.2F;
  private static final float FALL_ORBIT_PHASE_SPEED = -5.4F;
  private static final float FALL_ORBIT_PHASE_SPEED_MAX = -8.8F;
  private static final float FALL_ORBIT_FWD_AMP = 1.17F;
  private static final float FALL_ORBIT_UP_AMP = 0.68F;
  private static final float FALL_ORBIT_PITCH_AMP = 0.14F;
  private static final float FALL_ORBIT_ROLL_AMP = 0.1F;
  private static final float FLIGHT_POSE_BLEND_IN_TIME = 0.52F;
  private static final float FLIGHT_POSE_BLEND_OUT_TIME = 0.24F;
  private static final float ELYTRA_POSE_SPEED_MIN = 0.55F;
  private static final float ELYTRA_POSE_SPEED_MAX = 1.75F;
  private static final float CREATIVE_POSE_SPEED_MIN = 0.16F;
  private static final float CREATIVE_POSE_SPEED_MAX = 0.85F;
  private static final float FLIGHT_POSE_BACK_HIGH_SCALE = 1.12F;
  private static final float FLIGHT_POSE_INWARD_DEGREES = 35.0F;
  private static final float FLIGHT_POSE_SIDE = 0.0F;
  private static final float FLIGHT_POSE_FORWARD = 5.8F;
  private static final float FLIGHT_POSE_UP = -0.55F;
  private static final float FLIGHT_POSE_LIFT = 0.0F;
  private static final float FLIGHT_POSE_SWAY_SPEED = 1.15F;
  private static final float FLIGHT_POSE_SWAY_SIDE_AMP = 0.12F;
  private static final float FLIGHT_POSE_SWAY_UP_AMP = 0.012F;
  private static final float UNDERWATER_SINK_POSE_BLEND_OUT_TIME = 0.26F;
  private static final float UNDERWATER_SINK_POSE_BLEND_IN_TIME = 2.25F;
  private static final float UNDERWATER_SINK_POSE_DESCEND_MIN = 0.0F;
  private static final float UNDERWATER_SINK_POSE_DESCEND_MAX = 0.08F;
  private static final float UNDERWATER_SINK_POSE_FORWARD = 4.6400003F;
  private static final float UNDERWATER_SINK_POSE_UP = 3.168F;
  private static final float UNDERWATER_SINK_POSE_SIDE = 0.6F;
  private static final float UNDERWATER_SINK_POSE_INWARD_YAW = (float)Math.toRadians(20.0);
  private static final float UNDERWATER_SINK_POSE_PITCH = -0.09F;
  private static final float UNDERWATER_SINK_POSE_ROLL = 0.03F;
  private static final String SYNC_WALK_ARMS_EFFECT = "sync_walk_arms";
  private static final float SYNC_WALK_MOTION_SCALE = 0.7F;
  private static final float SYNC_ROOT_MOTION_SCALE = 0.75F;
  private static final float SYNC_WALK_ROTATION_SCALE = 0.38F;
  private static final float SYNC_WALK_SIDE_SCALE = 1.35F;
  private static final float SYNC_WALK_UP_SCALE = 1.12F;
  private float offsetX;
  private float offsetZ;
  private float jumpValue;
  private float jumpVelocity;
  private float impactValue;
  private float impactVelocity;
  private Arm impactArm;
  private float shieldImpactValue;
  private float shieldImpactVelocity;
  private Arm shieldImpactArm;
  private final float[] actionAnimValue = new float[2];
  private final float[] actionAnimVelocity = new float[2];
  private final float[] actionAnimKick = new float[2];
  private boolean prevOnGround = true;
  private int airborneTicks;
  private float airborneMaxFallDistance;
  private double airborneMinVy = 0.0;
  private boolean airborneJumped;
  private boolean animGrounded;
  private long lastUpdateTime = System.nanoTime();
  private float lastCameraYaw = 0.0F / 0.0F;
  private float lastCameraPitch = 0.0F / 0.0F;
  private float cameraTiltY;
  private float cameraTiltZ;
  private float cameraArmTiltY;
  private float cameraArmTiltYVelocity;
  private float cameraPitchOffset;
  private float cameraPitchTiltX;
  private float cameraForwardX;
  private float cameraForwardY;
  private float cameraForwardZ;
  private float cameraRightX;
  private float cameraRightY;
  private float cameraRightZ;
  private float cameraUpX;
  private float cameraUpY;
  private float cameraUpZ;
  private float idleTime;
  private float idleWeight;
  private float idleBoostLeft;
  private float idleBoostRight;
  private float idleBoostLeftTarget;
  private float idleBoostRightTarget;
  private float idleJitterLeft;
  private float idleJitterRight;
  private float idleJitterLeftTarget;
  private float idleJitterRightTarget;
  private float idleJitterLeftTimer;
  private float idleJitterRightTimer;
  private final Random idleJitterRandom = Random.create();
  private final MovementStateMachine.SneakSpringState sneakSpring = new MovementStateMachine.SneakSpringState();
  private boolean suppressWalkSway;
  private float sprintBlend;
  private float sprintPhase;
  private float sprintPhaseVelocity;
  private float sprintTarget;
  private final float[] sprintRotX = new float[2];
  private final float[] sprintRotY = new float[2];
  private final float[] sprintRotZ = new float[2];
  private final float[] sprintOffFwd = new float[2];
  private final float[] sprintOffUp = new float[2];
  private final float[] sprintLateralGate = new float[]{1.0F, 1.0F};
  private float sprintSpeedFactor;
  private float sprintDt;
  private float walkBlend;
  private float walkPhase;
  private float walkPhaseVelocity;
  private final float[] walkRotX = new float[2];
  private final float[] walkRotY = new float[2];
  private final float[] walkRotZ = new float[2];
  private final float[] walkOffSide = new float[2];
  private final float[] walkOffUp = new float[2];
  private float walkSpeedFactor;
  private boolean isGrounded;
  private float fallOrbitBlend;
  private float fallOrbitPhase;
  private float fallOrbitPhaseVelocity;
  private float fallOrbitSpeedFactor;
  private float flightPoseBlend;
  private float underwaterSinkPoseBlend;
  private float lastLoggedUnderwaterSinkTarget = 0.0F / 0.0F;
  private float lastLoggedUnderwaterSinkBlend = 0.0F / 0.0F;
  private String lastLoggedUnderwaterSinkReason;
  private static final double MICRO_AIR_VEL_EPS = 0.1;
  private static final double VEL_IMPULSE_THRESHOLD = 0.1;
  private static final int MICRO_AIR_TICKS_MAX = 1;
  private static final float LAND_FALLDIST_THRESHOLD = 0.05F;
  private static final float AIR_FREEZE_FALLDIST_THRESHOLD = 3.0F;
  private static final float JUMP_LAND_TRANSITION_COOLDOWN_S = 0.08F;
  private float jumpLandTransitionCooldown;

  public MovementStateMachine() {
  }

  public static MovementStateMachine get() {
    return INSTANCE;
  }

  public void triggerSpearImpact(Arm arm) {
    this.impactArm = arm;
    this.impactVelocity = this.impactVelocity + SPEAR_CHARGE_IMPACT_SCALE * 40.0F;
  }

  public void triggerShieldBlockImpact(Arm arm) {
    this.shieldImpactArm = arm;
    this.shieldImpactVelocity = this.shieldImpactVelocity + SHIELD_BLOCK_IMPACT_SCALE * 20.0F;
  }

  public void triggerActionAnimation(Arm arm) {
    if (arm != null) {
      int idx = arm == Arm.LEFT ? 0 : 1;
      this.actionAnimVelocity[idx] = this.actionAnimVelocity[idx] + ACTION_ANIM_IMPULSE_SCALE * 20.0F;
      this.actionAnimKick[idx]++;
    }
  }

  public void tick(MinecraftClient client) {
  }

  public void updateFrame(ClientPlayerEntity player, float partialTicks) {
    long now = System.nanoTime();
    float dt = (float)(now - this.lastUpdateTime) / 1.0E9F;
    this.lastUpdateTime = now;
    if (!(dt <= 0.0F)) {
      if (dt > 0.033333335F) {
        dt = 0.033333335F;
      }

      float lerpFactor = 1.0F - (float)Math.pow(0.699999988079071, dt * 20.0F);
      float camLerp = 1.0F - (float)Math.pow(1.0F - CAMERA_TILT_SMOOTH, dt * 20.0F);
      this.sprintDt = dt;
      float targetX = 0.0F;
      float targetZ = 0.0F;
      if (player != null) {
        float forwardBack = MathHelper.clamp(player.forwardSpeed, -1.0F, 1.0F);
        float strafe = MathHelper.clamp(player.sidewaysSpeed, -1.0F, 1.0F);
        targetX = strafe * 1.5F;
        targetZ = -forwardBack * 1.6F;
        this.suppressWalkSway = player.getVehicle() instanceof AbstractBoatEntity;
      } else {
        this.suppressWalkSway = false;
      }

      targetX *= WALK_SCALE;
      targetZ *= WALK_SCALE;
      this.offsetX = MathHelper.lerp(lerpFactor, this.offsetX, targetX);
      this.offsetZ = MathHelper.lerp(lerpFactor, this.offsetZ, targetZ);
      if (player != null) {
        if (this.jumpLandTransitionCooldown > 0.0F) {
          this.jumpLandTransitionCooldown = Math.max(0.0F, this.jumpLandTransitionCooldown - dt);
        }

        float clampedPitch = MathHelper.clamp(player.getPitch(), -89.5F, 89.5F);
        Vec3d forward = Vec3d.fromPolar(clampedPitch, player.getYaw());
        this.cameraForwardX = (float)forward.x;
        this.cameraForwardY = (float)forward.y;
        this.cameraForwardZ = (float)forward.z;
        Vec3d worldUp = new Vec3d(0.0, 1.0, 0.0);
        Vec3d right = forward.crossProduct(worldUp);
        if (right.lengthSquared() < 1.0E-6) {
          right = new Vec3d(1.0, 0.0, 0.0);
        } else {
          right = right.normalize();
        }

        Vec3d up = right.crossProduct(forward);
        if (up.lengthSquared() < 1.0E-6) {
          up = worldUp;
        } else {
          up = up.normalize();
        }

        this.cameraRightX = (float)right.x;
        this.cameraRightY = (float)right.y;
        this.cameraRightZ = (float)right.z;
        this.cameraUpX = (float)up.x;
        this.cameraUpY = (float)up.y;
        this.cameraUpZ = (float)up.z;
        boolean slimeBelow = isStandingOnSlime(player);
        boolean onGround = player.isOnGround();
        if (!onGround && slimeBelow) {
          double vy = player.getVelocity().y;
          if (Math.abs(vy) <= 0.1 && player.fallDistance <= 0.0) {
            onGround = true;
          }
        }

        this.isGrounded = onGround;
        if (this.prevOnGround && !onGround) {
          this.airborneTicks = 0;
          this.airborneMaxFallDistance = 0.0F;
          this.airborneMinVy = player.getVelocity().y;
          boolean jumped = MinecraftClient.getInstance().options.jumpKey.isPressed();
          this.airborneJumped = jumped || player.getVelocity().y > 0.1;
          float impulse = jumped ? JUMP_IMPULSE : JUMP_IMPULSE * 0.5F;
          if ((!slimeBelow || jumped) && this.jumpLandTransitionCooldown <= 0.0F && (jumped || player.getVelocity().y > 0.1)) {
            this.jumpVelocity += impulse;
            this.jumpLandTransitionCooldown = 0.08F;
          }
        } else if (!this.prevOnGround && onGround) {
          boolean realAir = this.airborneTicks > 1 || this.airborneMaxFallDistance > 0.05F || this.airborneMinVy < -0.1;
          if (realAir && this.jumpLandTransitionCooldown <= 0.0F) {
            float landImpulse = LAND_IMPULSE;
            if (slimeBelow) {
              float f = MathHelper.clamp(this.airborneMaxFallDistance / 1.0F, 0.0F, 1.0F);
              landImpulse *= 0.35F + 0.65F * f;
            }

            this.jumpVelocity += landImpulse;
            this.jumpLandTransitionCooldown = 0.08F;
          }

          this.airborneTicks = 0;
          this.airborneMaxFallDistance = 0.0F;
          this.airborneMinVy = 0.0;
          this.airborneJumped = false;
        }

        this.prevOnGround = onGround;
        if (!onGround) {
          this.airborneTicks++;
          this.airborneMaxFallDistance = Math.max(this.airborneMaxFallDistance, (float)player.fallDistance);
          this.airborneMinVy = Math.min(this.airborneMinVy, player.getVelocity().y);
        }

        boolean allowAirAdvance = !this.isGrounded && !this.airborneJumped && this.airborneMaxFallDistance < 3.0F;
        this.animGrounded = this.isGrounded || allowAirAdvance;
        boolean submergedAirborne = this.isSubmergedWithoutGround(player);
        float fallOrbitTargetBlend = 0.0F;
        if (PunchyConfig.enableFallArmAnimation() && !onGround && !submergedAirborne && !player.isGliding() && !this.suppressWalkSway) {
          float downwardSpeed = (float)Math.max(0.0, -player.getVelocity().y);
          fallOrbitTargetBlend = MathHelper.clamp((downwardSpeed - 0.04F) / 0.85F, 0.0F, 1.0F);
          if (player.fallDistance > 0.15000000596046448) {
            fallOrbitTargetBlend = Math.max(fallOrbitTargetBlend, (float)MathHelper.clamp(player.fallDistance / 3.0, 0.0, 1.0));
          }
        }

        float fallBlendTime = fallOrbitTargetBlend > this.fallOrbitBlend ? 0.16F : 0.2F;
        float fallBlendStep = fallBlendTime <= 0.0F ? 1.0F : dt / fallBlendTime;
        this.fallOrbitBlend = MathHelper.clamp(this.fallOrbitBlend + (fallOrbitTargetBlend - this.fallOrbitBlend) * fallBlendStep, 0.0F, 1.0F);
        this.fallOrbitSpeedFactor = MathHelper.lerp(fallBlendStep, this.fallOrbitSpeedFactor, fallOrbitTargetBlend);
        if (this.fallOrbitBlend > 0.001F) {
          float targetFallPhase = MathHelper.lerp(this.fallOrbitSpeedFactor, -5.4F, -8.8F);
          float fallPhaseLerp = 1.0F - (float)Math.pow(0.7400000095367432, dt * 20.0F);
          this.fallOrbitPhaseVelocity = MathHelper.lerp(fallPhaseLerp, this.fallOrbitPhaseVelocity, targetFallPhase);
          this.fallOrbitPhase = this.fallOrbitPhase + this.fallOrbitPhaseVelocity * dt;
        } else {
          this.fallOrbitPhaseVelocity = 0.0F;
        }

        float flightPoseTargetBlend = this.resolveFlightPoseTargetBlend(player);
        float flightBlendTime = flightPoseTargetBlend > this.flightPoseBlend ? 0.52F : 0.24F;
        float flightBlendStep = flightBlendTime <= 0.0F ? 1.0F : dt / flightBlendTime;
        this.flightPoseBlend = MathHelper.clamp(this.flightPoseBlend + (flightPoseTargetBlend - this.flightPoseBlend) * flightBlendStep, 0.0F, 1.0F);
        float underwaterSinkTargetBlend = this.resolveUnderwaterSinkPoseTargetBlend(player);
        float underwaterSinkBlendTime = underwaterSinkTargetBlend > this.underwaterSinkPoseBlend ? 2.25F : 0.26F;
        float underwaterSinkBlendStep = underwaterSinkBlendTime <= 0.0F ? 1.0F : dt / underwaterSinkBlendTime;
        this.underwaterSinkPoseBlend = approach(this.underwaterSinkPoseBlend, underwaterSinkTargetBlend, underwaterSinkBlendStep);
        this.debugUnderwaterSinkPoseBlend(player, underwaterSinkTargetBlend);
        float yaw = player.getYaw();
        if (Float.isNaN(this.lastCameraYaw)) {
          this.lastCameraYaw = yaw;
        }

        float yawDelta = normalizeLookDelta(MathHelper.wrapDegrees(yaw - this.lastCameraYaw), dt);
        this.lastCameraYaw = yaw;
        float targetTiltY = -yawDelta * CAMERA_YAW_TILT_Y_SCALE;
        this.cameraTiltY = MathHelper.lerp(camLerp, this.cameraTiltY, targetTiltY);
        float targetTiltZ = yawDelta * CAMERA_YAW_TILT_Z_SCALE;
        this.cameraTiltZ = MathHelper.lerp(camLerp, this.cameraTiltZ, targetTiltZ);
        float targetArmTiltY = MathHelper.clamp(-yawDelta * CAMERA_YAW_ARM_TILT_Y_SCALE, -CAMERA_YAW_ARM_TILT_MAX, CAMERA_YAW_ARM_TILT_MAX);
        this.stepCameraArmTiltSpring(targetArmTiltY, dt);
        float pitch = player.getPitch();
        if (Float.isNaN(this.lastCameraPitch)) {
          this.lastCameraPitch = pitch;
        }

        float pitchDelta = normalizeLookDelta(pitch - this.lastCameraPitch, dt);
        this.lastCameraPitch = pitch;
        float targetPitchTiltX = -pitchDelta * CAMERA_PITCH_TILT_X_SCALE;
        this.cameraPitchTiltX = MathHelper.lerp(camLerp, this.cameraPitchTiltX, targetPitchTiltX);
        float targetPitchOffset = pitch * CAMERA_PITCH_OFFSET_SCALE;
        this.cameraPitchOffset = MathHelper.lerp(camLerp, this.cameraPitchOffset, targetPitchOffset);
        float moveMag = MathHelper.sqrt(targetZ * targetZ + targetX * targetX);
        float idleTarget = 1.0F - MathHelper.clamp(moveMag / 0.2F, 0.0F, 1.0F);
        this.idleWeight = MathHelper.lerp(camLerp, this.idleWeight, idleTarget);
        boolean sneaking = player.isInSneakingPose() || player.isSneaking();
        this.sneakSpring.setSneaking(sneaking);
        if (this.animGrounded && !submergedAirborne) {
          boolean sprintAllowed = this.shouldApplySprintSwing(player);
          float walkSpeed = player.limbAnimator.getSpeed();
          float targetSprint = sprintAllowed ? 1.0F : 0.0F;
          this.sprintTarget = targetSprint;
          float blendTime = targetSprint > this.sprintBlend ? 0.07F : 0.35F;
          float blendStep = blendTime <= 0.0F ? 1.0F : dt / blendTime;
          if (targetSprint < this.sprintBlend) {
            blendStep *= blendStep;
          }

          this.sprintBlend = MathHelper.clamp(this.sprintBlend + (targetSprint - this.sprintBlend) * blendStep, 0.0F, 1.0F);
          float targetSprintSpeed = sprintAllowed ? MathHelper.clamp(walkSpeed * 1.6F, 0.0F, 1.0F) : 0.0F;
          float sprintSpeedLerp = blendTime <= 0.0F ? 1.0F : dt / blendTime;
          this.sprintSpeedFactor = MathHelper.lerp(sprintSpeedLerp, this.sprintSpeedFactor, targetSprintSpeed);
          float targetPhaseSpeed = MathHelper.lerp(this.sprintSpeedFactor, 6.63F, 9.69F);
          float sprintSpeedAdjust = PunchyConfig.getSprintArmSwingSpeed();
          float speedScale = 1.0F + sprintSpeedAdjust;
          if (speedScale < 0.0F) {
            speedScale = 0.0F;
          }

          targetPhaseSpeed *= speedScale;
          float phaseLerp = 1.0F - (float)Math.pow(0.75, dt * 20.0F);
          this.sprintPhaseVelocity = MathHelper.lerp(phaseLerp, this.sprintPhaseVelocity, targetPhaseSpeed);
          this.sprintPhase = this.sprintPhase + this.sprintPhaseVelocity * dt;
          float inputMag = MathHelper.sqrt(player.forwardSpeed * player.forwardSpeed + player.sidewaysSpeed * player.sidewaysSpeed);
          float walkAnim = player.limbAnimator.getSpeed();
          float moveFactor = MathHelper.clamp(Math.max(inputMag, walkAnim), 0.0F, 1.0F);
          boolean walkAllowed = this.shouldApplyWalkSwing(player, moveFactor);
          float targetWalk = walkAllowed ? 1.0F : 0.0F;
          float walkBlendTime = targetWalk > this.walkBlend ? 0.35F : 0.6F;
          float walkBlendStep = walkBlendTime <= 0.0F ? 1.0F : dt / walkBlendTime;
          if (targetWalk < this.walkBlend) {
            walkBlendStep *= walkBlendStep;
          }

          this.walkBlend = MathHelper.clamp(this.walkBlend + (targetWalk - this.walkBlend) * walkBlendStep, 0.0F, 1.0F);
          float walkSpeedLerp = walkBlendTime <= 0.0F ? 1.0F : dt / walkBlendTime;
          float targetWalkSpeedFactor = walkAllowed ? moveFactor : 0.0F;
          this.walkSpeedFactor = MathHelper.lerp(walkSpeedLerp, this.walkSpeedFactor, targetWalkSpeedFactor);
          float walkTargetPhase = MathHelper.lerp(this.walkSpeedFactor, 5.31F, 8.13F);
          float walkPhaseLerp = 1.0F - (float)Math.pow(0.75, dt * 20.0F);
          this.walkPhaseVelocity = MathHelper.lerp(walkPhaseLerp, this.walkPhaseVelocity, walkTargetPhase);
          this.walkPhase = this.walkPhase + this.walkPhaseVelocity * dt;
          if (this.walkBlend <= 0.001F && !walkAllowed) {
            this.walkBlend = 0.0F;
            this.walkPhaseVelocity = 0.0F;
            this.walkRotX[0] = 0.0F;
            this.walkRotX[1] = 0.0F;
            this.walkRotY[0] = 0.0F;
            this.walkRotY[1] = 0.0F;
            this.walkRotZ[0] = 0.0F;
            this.walkRotZ[1] = 0.0F;
            this.walkOffSide[0] = 0.0F;
            this.walkOffSide[1] = 0.0F;
            this.walkOffUp[0] = 0.0F;
            this.walkOffUp[1] = 0.0F;
          }
        } else if (submergedAirborne) {
          float fadeStep = MathHelper.clamp(dt / 0.22F, 0.0F, 1.0F);
          this.sprintTarget = 0.0F;
          this.sprintBlend = MathHelper.lerp(fadeStep, this.sprintBlend, 0.0F);
          this.sprintSpeedFactor = MathHelper.lerp(fadeStep, this.sprintSpeedFactor, 0.0F);
          this.walkBlend = MathHelper.lerp(fadeStep, this.walkBlend, 0.0F);
          this.walkSpeedFactor = MathHelper.lerp(fadeStep, this.walkSpeedFactor, 0.0F);
          if (this.sprintBlend <= 0.001F) {
            this.sprintBlend = 0.0F;
            this.sprintPhaseVelocity = 0.0F;
          }

          if (this.walkBlend <= 0.001F) {
            this.walkBlend = 0.0F;
            this.walkPhaseVelocity = 0.0F;
          }
        }
      } else {
        this.underwaterSinkPoseBlend = 0.0F;
      }

      this.idleTime += dt;
      if (this.idleBoostLeftTarget > 0.0F) {
        this.idleBoostLeftTarget = Math.max(0.0F, this.idleBoostLeftTarget - dt * 1.0F);
      }

      if (this.idleBoostRightTarget > 0.0F) {
        this.idleBoostRightTarget = Math.max(0.0F, this.idleBoostRightTarget - dt * 1.0F);
      }

      float boostLerp = 1.0F - (float)Math.pow(0.44999998807907104, dt * 20.0F);
      this.idleBoostLeft = MathHelper.lerp(boostLerp, this.idleBoostLeft, this.idleBoostLeftTarget);
      this.idleBoostRight = MathHelper.lerp(boostLerp, this.idleBoostRight, this.idleBoostRightTarget);
      this.updateIdleJitter(dt);
      float accel = -JUMP_STIFFNESS * this.jumpValue - JUMP_DAMPING * this.jumpVelocity;
      this.jumpVelocity += accel * dt;
      this.jumpValue = this.jumpValue + this.jumpVelocity * dt;
      if (Math.abs(this.jumpValue) < 1.0E-4F && Math.abs(this.jumpVelocity) < 1.0E-4F) {
        this.jumpValue = 0.0F;
        this.jumpVelocity = 0.0F;
      }

      float impactAccel = -IMPACT_STIFFNESS * this.impactValue - IMPACT_DAMPING * this.impactVelocity;
      this.impactVelocity += impactAccel * dt;
      this.impactValue = this.impactValue + this.impactVelocity * dt;
      if (Math.abs(this.impactValue) < 1.0E-4F && Math.abs(this.impactVelocity) < 1.0E-4F) {
        this.impactValue = 0.0F;
        this.impactVelocity = 0.0F;
        this.impactArm = null;
      }

      float shieldImpactAccel = -SHIELD_IMPACT_STIFFNESS * this.shieldImpactValue - SHIELD_IMPACT_DAMPING * this.shieldImpactVelocity;
      this.shieldImpactVelocity += shieldImpactAccel * dt;
      this.shieldImpactValue = this.shieldImpactValue + this.shieldImpactVelocity * dt;
      if (Math.abs(this.shieldImpactValue) < 1.0E-4F && Math.abs(this.shieldImpactVelocity) < 1.0E-4F) {
        this.shieldImpactValue = 0.0F;
        this.shieldImpactVelocity = 0.0F;
        this.shieldImpactArm = null;
      }

      for (int i = 0; i < 2; i++) {
        float actionAccel = -ACTION_ANIM_STIFFNESS * this.actionAnimValue[i] - ACTION_ANIM_DAMPING * this.actionAnimVelocity[i];
        this.actionAnimVelocity[i] = this.actionAnimVelocity[i] + actionAccel * dt;
        this.actionAnimValue[i] = this.actionAnimValue[i] + this.actionAnimVelocity[i] * dt;
        if (Math.abs(this.actionAnimValue[i]) < 1.0E-4F && Math.abs(this.actionAnimVelocity[i]) < 1.0E-4F) {
          this.actionAnimValue[i] = 0.0F;
          this.actionAnimVelocity[i] = 0.0F;
        }
      }

      this.sneakSpring.tick(dt);
    }
  }

  public boolean isSprintSwingActive() {
    return this.sprintTarget > 0.0F || this.sprintBlend > 0.001F;
  }

  public boolean isWalkSwingActive() {
    return this.walkBlend > 0.001F;
  }

  public float getSprintBlendAlpha() {
    return smoothStep(this.sprintBlend) * smoothStep(this.sprintSpeedFactor);
  }

  public void applyToMatrix(Matrix4f matrix, float partialTicks, Arm currentArm) {
    if (matrix != null) {
      if (!this.suppressWalkSway) {
        boolean syncWalkArms = this.isWalkArmSyncActive();
        float walkSprintScale = this.getWalkAndSprintForceScale();
        float othersScale = this.getRemainingProceduralForceScale();
        float rootScale = (syncWalkArms ? 0.75F : 1.0F) * walkSprintScale;
        boolean skipWalkSway = false;
        if (!skipWalkSway && (this.offsetX != 0.0F || this.offsetZ != 0.0F)) {
          if (syncWalkArms) {
            matrix.translateLocal(
              this.cameraRightX * (this.offsetX * rootScale) + this.cameraForwardX * (this.offsetZ * rootScale),
              this.cameraRightY * (this.offsetX * rootScale) + this.cameraForwardY * (this.offsetZ * rootScale),
              this.cameraRightZ * (this.offsetX * rootScale) + this.cameraForwardZ * (this.offsetZ * rootScale)
            );
          } else {
            matrix.translate(this.offsetX * rootScale, this.offsetZ * rootScale, 0.0F);
          }
        }

        MovementStateMachine.SwingTransform walk = this.computeWalkSwing(currentArm);
        MovementStateMachine.SwingTransform sprint = this.computeSprintSwing(currentArm);
        float sprintAlpha = this.resolveSprintAlpha(currentArm, partialTicks);
        MovementStateMachine.SwingTransform blended = MovementStateMachine.SwingTransform.blend(walk, sprint, sprintAlpha);
        if (blended != null && currentArm != null) {
          int armIndex = currentArm == Arm.LEFT ? 0 : 1;
          float dt = this.sprintDt > 0.0F ? this.sprintDt : 0.05F;
          float smooth = 1.0F - (float)Math.pow(0.7200000286102295, dt * 20.0F);
          float targetGate = isSprintLateralTiltEnabled(currentArm) ? 1.0F : 0.0F;
          this.sprintLateralGate[armIndex] = MathHelper.lerp(smooth, this.sprintLateralGate[armIndex], targetGate);
          float lateralScale = MathHelper.lerp(sprintAlpha, 1.0F, this.sprintLateralGate[armIndex]);
          blended = new MovementStateMachine.SwingTransform(
            blended.rotX, blended.rotY * lateralScale, blended.rotZ * lateralScale, blended.offX * lateralScale, blended.offY, blended.offZ
          );
        }

        if (blended != null) {
          float swingScale = (syncWalkArms ? 0.7F : 1.0F) * walkSprintScale;
          blended = blended.scaled(swingScale);
        }

        if (blended != null && blended.hasMotion()) {
          if (syncWalkArms) {
            this.applySwingRootSpace(matrix, blended);
          } else {
            matrix.rotateX(blended.rotX);
            matrix.rotateY(blended.rotY);
            matrix.rotateZ(blended.rotZ);
            matrix.translate(blended.offX, blended.offY, blended.offZ);
          }
        }

        this.applyFallOrbitMotion(matrix, currentArm, syncWalkArms, othersScale);
        this.applyFlightPoseMotion(matrix, currentArm);
        this.applyUnderwaterSinkPoseMotion(matrix, currentArm);
      }
    }
  }

  private void applyFallOrbitMotion(Matrix4f matrix, Arm currentArm, boolean syncWalkArms, float othersScale) {
    if (matrix != null && currentArm != null && !(this.fallOrbitBlend <= 0.001F)) {
      int armIndex = currentArm == Arm.LEFT ? 0 : 1;
      float armSign = syncWalkArms ? 1.0F : (armIndex == 0 ? 1.0F : -1.0F);
      float phase = this.fallOrbitPhase + (syncWalkArms ? 0.0F : (armSign < 0.0F ? 3.1415927F : 0.0F));
      float w = smoothStep(this.fallOrbitBlend) * othersScale;
      float forward = MathHelper.sin(phase) * 1.17F * w;
      float up = MathHelper.cos(phase) * 0.68F * w;
      float pitch = MathHelper.sin(phase + 0.35F) * 0.14F * w;
      float roll = MathHelper.cos(phase + 0.12F) * 0.1F * w * armSign;
      if (syncWalkArms) {
        pitch *= 0.65F;
        roll *= 0.65F;
        forward *= 0.75F;
        up *= 0.75F;
        matrix.rotate(pitch, this.cameraRightX, this.cameraRightY, this.cameraRightZ);
        matrix.rotate(roll, this.cameraForwardX, this.cameraForwardY, this.cameraForwardZ);
        matrix.translateLocal(
          this.cameraForwardX * forward + this.cameraUpX * up,
          this.cameraForwardY * forward + this.cameraUpY * up,
          this.cameraForwardZ * forward + this.cameraUpZ * up
        );
      } else {
        matrix.rotateX(pitch);
        matrix.rotateZ(roll);
        matrix.translate(0.0F, forward, up);
      }
    }
  }

  private void applyFlightPoseMotion(Matrix4f matrix, Arm currentArm) {
    if (matrix != null && currentArm != null && !(this.flightPoseBlend <= 0.001F)) {
      float easedProgress = MathHelper.clamp(this.flightPoseBlend * 1.12F, 0.0F, 1.0F);
      float w = MathHelper.clamp(Easing.easeOutBack(easedProgress), 0.0F, 1.0F);
      ClientPlayerEntity player = MinecraftClient.getInstance().player;
      Vec3d velocity = player == null ? null : player.getVelocity();
      float speed = velocity == null ? 0.0F : (float)velocity.length();
      float speedBlend = player != null && player.isGliding()
        ? MathHelper.clamp((speed - 0.55F) / 1.2F, 0.0F, 1.0F)
        : MathHelper.clamp((speed - 0.16F) / 0.69000006F, 0.0F, 1.0F);
      float smoothSpeedBlend = smoothStep(speedBlend);
      float swayWeight = w * smoothSpeedBlend * smoothSpeedBlend * smoothSpeedBlend;
      float swayTime = player == null ? 0.0F : player.age * 1.15F;
      float armSign = currentArm == Arm.LEFT ? -1.0F : 1.0F;
      float inwardRot = (float)Math.toRadians(35.0) * w;
      if (currentArm == Arm.LEFT) {
        matrix.rotateY(inwardRot);
      } else {
        matrix.rotateY(-inwardRot);
      }

      float side = (0.0F + MathHelper.sin(swayTime) * 0.12F * armSign) * swayWeight;
      float forward = 5.8F * w;
      float up = -0.55F * w + MathHelper.sin(swayTime * 0.25F + 0.6F) * 0.012F * swayWeight;
      float lift = 0.0F * w;
      matrix.translate(side, forward + lift, up);
    }
  }

  private void applyUnderwaterSinkPoseMotion(Matrix4f matrix, Arm currentArm) {
    if (matrix != null && currentArm != null && !(this.underwaterSinkPoseBlend <= 0.001F)) {
      float w = this.underwaterSinkPoseBlend;
      float armSign = currentArm == Arm.LEFT ? -1.0F : 1.0F;
      float inwardYaw = UNDERWATER_SINK_POSE_INWARD_YAW * w;
      if (currentArm == Arm.LEFT) {
        matrix.rotateY(inwardYaw);
      } else {
        matrix.rotateY(-inwardYaw);
      }

      matrix.rotateX(-0.09F * w);
      matrix.rotateZ(0.03F * w * armSign);
      matrix.translate(-0.6F * w * armSign, 4.6400003F * w, -3.168F * w);
      this.debugUnderwaterSinkPoseApply(currentArm, w);
    }
  }

  private float resolveFlightPoseTargetBlend(ClientPlayerEntity player) {
    if (player == null || this.suppressWalkSway) {
      return 0.0F;
    } else if (!player.isOnGround() && !player.isSwimming() && !player.isTouchingWater()) {
      if (PunchyAnimationManager.SWIM_HANDLER.isPlaying() && PunchyAnimationManager.SWIM_HANDLER.getCurrentClip() == PunchyAnimationManager.SWIMING_CLIP) {
        return 0.0F;
      } else if (!PunchyConfig.enableElytraFlightAnimation()) {
        return 0.0F;
      } else {
        Vec3d velocity = player.getVelocity();
        float speed = velocity == null ? 0.0F : (float)velocity.length();
        return player.isGliding() ? MathHelper.clamp((speed - 0.55F) / 1.2F, 0.0F, 1.0F) : 0.0F;
      }
    } else {
      return 0.0F;
    }
  }

  private float resolveUnderwaterSinkPoseTargetBlend(ClientPlayerEntity player) {
    MinecraftClient client = MinecraftClient.getInstance();
    if (player != null && client != null && client.options != null && !this.suppressWalkSway) {
      boolean submerged = player.isSubmergedInWater() || player.isSubmergedIn(FluidTags.WATER);
      if (!submerged) {
        this.debugUnderwaterSinkPoseState("not_submerged", player, 0.0F, false, false, 0.0F);
        return 0.0F;
      } else if (player.isSwimming() || player.getAbilities().flying || player.isGliding()) {
        this.debugUnderwaterSinkPoseState("swimming_or_flying", player, 0.0F, submerged, false, 0.0F);
        return 0.0F;
      } else if (client.options.jumpKey.isPressed()) {
        this.debugUnderwaterSinkPoseState("jump_pressed", player, 0.0F, submerged, false, 0.0F);
        return 0.0F;
      } else if (this.hasSolidSupportAtFeet(player)) {
        this.debugUnderwaterSinkPoseState("solid_support", player, 0.0F, submerged, false, 0.0F);
        return 0.0F;
      } else {
        boolean inputActive = Math.abs(player.forwardSpeed) > 0.05F
          || Math.abs(player.sidewaysSpeed) > 0.05F
          || client.options.forwardKey.isPressed()
          || client.options.backKey.isPressed()
          || client.options.leftKey.isPressed()
          || client.options.rightKey.isPressed();
        if (inputActive) {
          this.debugUnderwaterSinkPoseState("wasd_active", player, 0.0F, submerged, false, 0.0F);
          return 0.0F;
        } else {
          Vec3d velocity = player.getVelocity();
          float downwardSpeed = velocity == null ? 0.0F : (float)Math.max(0.0, -velocity.y);
          float target = MathHelper.clamp((downwardSpeed - 0.0F) / 0.08F, 0.0F, 1.0F);
          float resolved = Math.max(1.0F, target);
          this.debugUnderwaterSinkPoseState("active_idle_sink", player, resolved, submerged, false, downwardSpeed);
          return resolved;
        }
      }
    } else {
      this.debugUnderwaterSinkPoseState("invalid_context", player, 0.0F, false, false, 0.0F);
      return 0.0F;
    }
  }

  private boolean hasSolidSupportAtFeet(ClientPlayerEntity player) {
    if (player != null && player.getWorld() != null) {
      Box bounds = player.getBoundingBox();
      double sampleY = bounds.minY - 0.05;
      double insetX = Math.min(0.2, bounds.getLengthX() * 0.25);
      double insetZ = Math.min(0.2, bounds.getLengthZ() * 0.25);
      double[] sampleXs = new double[]{bounds.minX + insetX, bounds.maxX - insetX, (bounds.minX + bounds.maxX) * 0.5};
      double[] sampleZs = new double[]{bounds.minZ + insetZ, bounds.maxZ - insetZ, (bounds.minZ + bounds.maxZ) * 0.5};

      for (double sampleX : sampleXs) {
        for (double sampleZ : sampleZs) {
          BlockPos supportPos = BlockPos.ofFloored(sampleX, sampleY, sampleZ);
          if (player.getWorld().getBlockState(supportPos).blocksMovement()) {
            return true;
          }
        }
      }

      return false;
    } else {
      return false;
    }
  }

  public boolean isFlightPoseActive() {
    return this.flightPoseBlend > 0.001F;
  }

  public float getFlightPoseBlend() {
    return this.flightPoseBlend;
  }

  public boolean isUnderwaterSinkPoseActive() {
    return this.underwaterSinkPoseBlend > 0.001F;
  }

  public float getUnderwaterSinkPoseBlend() {
    return this.underwaterSinkPoseBlend;
  }

  private void debugUnderwaterSinkPoseState(String reason, ClientPlayerEntity player, float target, boolean submerged, boolean moving, float downwardSpeed) {
    if (!safeEquals(this.lastLoggedUnderwaterSinkReason, reason) || !(Math.abs(this.lastLoggedUnderwaterSinkTarget - target) < 0.01F)) {
      this.lastLoggedUnderwaterSinkReason = reason;
      this.lastLoggedUnderwaterSinkTarget = target;
    }
  }

  private void debugUnderwaterSinkPoseBlend(ClientPlayerEntity player, float target) {
    if (!(Math.abs(this.lastLoggedUnderwaterSinkBlend - this.underwaterSinkPoseBlend) < 0.02F)
      || !(Math.abs(this.lastLoggedUnderwaterSinkTarget - target) < 0.01F)) {
      this.lastLoggedUnderwaterSinkBlend = this.underwaterSinkPoseBlend;
    }
  }

  private void debugUnderwaterSinkPoseApply(Arm arm, float easedBlend) {
  }

  private static boolean safeEquals(String a, String b) {
    return a == null ? b == null : a.equals(b);
  }

  private static float approach(float current, float target, float step) {
    float delta = target - current;
    return Math.abs(delta) <= step ? target : current + Math.copySign(step, delta);
  }

  private static String clipName(AnimationClip clip) {
    return clip == null ? "null" : clip.getName();
  }

  private void applySwingRootSpace(Matrix4f matrix, MovementStateMachine.SwingTransform swing) {
    if (matrix != null && swing != null) {
      if (swing.rotX != 0.0F) {
        matrix.rotate(swing.rotX, this.cameraRightX, this.cameraRightY, this.cameraRightZ);
      }

      if (swing.rotY != 0.0F) {
        matrix.rotate(swing.rotY, this.cameraUpX, this.cameraUpY, this.cameraUpZ);
      }

      if (swing.rotZ != 0.0F) {
        matrix.rotate(swing.rotZ, this.cameraForwardX, this.cameraForwardY, this.cameraForwardZ);
      }

      if (swing.offX != 0.0F || swing.offY != 0.0F || swing.offZ != 0.0F) {
        matrix.translateLocal(
          this.cameraRightX * swing.offX + this.cameraForwardX * swing.offY + this.cameraUpX * swing.offZ,
          this.cameraRightY * swing.offX + this.cameraForwardY * swing.offY + this.cameraUpY * swing.offZ,
          this.cameraRightZ * swing.offX + this.cameraForwardZ * swing.offY + this.cameraUpZ * swing.offZ
        );
      }
    }
  }

  public void applyRootSpaceMotion(Matrix4f matrix, float partialTicks, Arm currentArm) {
    if (matrix != null) {
      if (!this.suppressWalkSway) {
        boolean syncWalkArms = this.isWalkArmSyncActive();
        float othersScale = this.getRemainingProceduralForceScale();
        float rootScale = (syncWalkArms ? 0.75F : 1.0F) * othersScale;
        if (this.jumpValue != 0.0F) {
          float offset = this.jumpValue * JUMP_OFFSET_SCALE * rootScale;
          matrix.translateLocal(this.cameraUpX * offset, this.cameraUpY * offset, this.cameraUpZ * offset);
          matrix.rotateX(this.jumpValue * JUMP_ROT_SCALE * rootScale);
        }

        float sneakOffset = this.sneakSpring.offset();
        if (sneakOffset != 0.0F) {
          float offset = sneakOffset * JUMP_OFFSET_SCALE * rootScale;
          matrix.translateLocal(this.cameraUpX * offset, this.cameraUpY * offset, this.cameraUpZ * offset);
          matrix.rotateX(sneakOffset * JUMP_ROT_SCALE * rootScale);
        }

        if (this.impactValue != 0.0F && (syncWalkArms || currentArm == this.impactArm)) {
          float recuo = -this.impactValue * 2.5F * rootScale;
          float up = this.impactValue * 0.5F * rootScale;
          matrix.translateLocal(
            this.cameraForwardX * recuo + this.cameraUpX * up,
            this.cameraForwardY * recuo + this.cameraUpY * up,
            this.cameraForwardZ * recuo + this.cameraUpZ * up
          );
          matrix.rotateX(-this.impactValue * 0.6F * rootScale);
        }

        if (!this.suppressWalkSway && this.idleWeight > 0.0F && IDLE_INTENSITY != 0.0F) {
          float boost = syncWalkArms ? (this.idleBoostLeft + this.idleBoostRight) * 0.5F : this.getIdleBoost(currentArm);
          float speed = IDLE_SPEED * (1.0F + boost * 0.0F);
          float phase = this.idleTime * Math.max(0.01F, speed);
          float intensity = IDLE_INTENSITY * this.idleWeight * (1.0F + boost * 3.3F) * rootScale;
          float bob = MathHelper.sin(phase * 1.35F) * 0.015F * intensity;
          float sway = MathHelper.sin(phase * 0.9F + 1.2F) * 0.02F * intensity;
          float tilt = MathHelper.sin(phase * 0.75F + 0.5F) * 0.012F * intensity;
          matrix.translateLocal(
            this.cameraForwardX * sway + this.cameraUpX * bob,
            this.cameraForwardY * sway + this.cameraUpY * bob,
            this.cameraForwardZ * sway + this.cameraUpZ * bob
          );
          matrix.rotateX(tilt);
          float jitter = syncWalkArms ? (this.idleJitterLeft + this.idleJitterRight) * 0.5F : this.getIdleJitter(currentArm);
          if (jitter != 0.0F && boost > 0.0F) {
            float lateral = jitter * 0.0078F * boost * othersScale;
            matrix.translateLocal(this.cameraRightX * lateral, this.cameraRightY * lateral, this.cameraRightZ * lateral);
          }
        }
      }
    }
  }

  public void applyCameraLookToRoot(Matrix4f matrix) {
    if (matrix != null) {
      if (!this.suppressWalkSway) {
        float othersScale = this.getRemainingProceduralForceScale();
        if (this.cameraTiltY != 0.0F) {
          matrix.rotate(this.cameraTiltY * othersScale, this.cameraUpX, this.cameraUpY, this.cameraUpZ);
        }

        if (this.cameraTiltZ != 0.0F) {
          matrix.rotate(this.cameraTiltZ * othersScale, this.cameraForwardX, this.cameraForwardY, this.cameraForwardZ);
        }

        if (this.cameraPitchTiltX != 0.0F) {
          matrix.rotate(this.cameraPitchTiltX * othersScale, this.cameraRightX, this.cameraRightY, this.cameraRightZ);
        }

        if (this.cameraPitchOffset != 0.0F) {
          matrix.translate(
            this.cameraUpX * this.cameraPitchOffset * othersScale,
            this.cameraUpY * this.cameraPitchOffset * othersScale,
            this.cameraUpZ * this.cameraPitchOffset * othersScale
          );
        }
      }
    }
  }

  public void applyCameraYawLagToArm(Matrix4f matrix) {
    if (matrix != null && !PunchyConfig.disableArmPhysics()) {
      if (this.cameraArmTiltY != 0.0F) {
        float othersScale = this.getRemainingProceduralForceScale();
        matrix.rotateY(this.cameraArmTiltY * othersScale);
      }
    }
  }

  private static float normalizeLookDelta(float delta, float dt) {
    return delta * (0.016666668F / Math.max(dt, 1.0E-4F));
  }

  private void stepCameraArmTiltSpring(float targetArmTiltY, float dt) {
    float remainingDt = Math.max(dt, 0.0F);

    while (remainingDt > 0.0F) {
      float stepDt = Math.min(remainingDt, 0.008333334F);
      float armYawAccel = CAMERA_YAW_ARM_TILT_STIFFNESS * (targetArmTiltY - this.cameraArmTiltY) - CAMERA_YAW_ARM_TILT_DAMPING * this.cameraArmTiltYVelocity;
      this.cameraArmTiltYVelocity += armYawAccel * stepDt;
      this.cameraArmTiltY = this.cameraArmTiltY + this.cameraArmTiltYVelocity * stepDt;
      if (this.cameraArmTiltY > CAMERA_YAW_ARM_TILT_MAX) {
        this.cameraArmTiltY = CAMERA_YAW_ARM_TILT_MAX;
        if (this.cameraArmTiltYVelocity > 0.0F) {
          this.cameraArmTiltYVelocity = 0.0F;
        }
      } else if (this.cameraArmTiltY < -CAMERA_YAW_ARM_TILT_MAX) {
        this.cameraArmTiltY = -CAMERA_YAW_ARM_TILT_MAX;
        if (this.cameraArmTiltYVelocity < 0.0F) {
          this.cameraArmTiltYVelocity = 0.0F;
        }
      }

      remainingDt -= stepDt;
    }
  }

  public float getCameraRightX() {
    return this.cameraRightX;
  }

  public float getCameraRightY() {
    return this.cameraRightY;
  }

  public float getCameraRightZ() {
    return this.cameraRightZ;
  }

  public void applyShieldImpactToRoot(Matrix4f matrix, float partialTicks, Arm currentArm) {
    if (matrix != null) {
      boolean syncWalkArms = this.isWalkArmSyncActive();
      float othersScale = this.getRemainingProceduralForceScale();
      if (this.shieldImpactValue != 0.0F && this.shieldImpactArm != null && currentArm != null) {
        float multiplier = (syncWalkArms ? 0.85F : (currentArm == this.shieldImpactArm ? 1.0F : 0.6F)) * othersScale;
        float recuo = this.shieldImpactValue * 5.0F * multiplier;
        matrix.translateLocal(this.cameraForwardX * recuo, this.cameraForwardY * recuo, this.cameraForwardZ * recuo);
        matrix.rotateX(-this.shieldImpactValue * 0.5F * multiplier);
      }
    }
  }

  public float getOffsetX() {
    return this.offsetX;
  }

  public float getOffsetZ() {
    return this.offsetZ;
  }

  public float getJumpValue() {
    return this.jumpValue;
  }

  public float getImpactValue() {
    return this.impactValue;
  }

  public float getShieldImpactValue() {
    return this.shieldImpactValue;
  }

  public float getActionAnimValue(Arm arm) {
    return arm == null ? 0.0F : this.actionAnimValue[arm == Arm.LEFT ? 0 : 1];
  }

  public float consumeActionAnimKick(Arm arm) {
    if (arm == null) {
      return 0.0F;
    } else {
      int idx = arm == Arm.LEFT ? 0 : 1;
      float value = this.actionAnimKick[idx];
      this.actionAnimKick[idx] = 0.0F;
      return value;
    }
  }

  public float getIdleTime() {
    return this.idleTime;
  }

  public float getIdleWeight() {
    return this.idleWeight;
  }

  public void triggerIdleBalance(Arm arm) {
    if (arm != null) {
      if (arm == Arm.LEFT) {
        this.idleBoostLeftTarget = 1.0F;
        this.idleJitterLeftTimer = 0.0F;
      } else {
        this.idleBoostRightTarget = 1.0F;
        this.idleJitterRightTimer = 0.0F;
      }
    }
  }

  private float getIdleBoost(Arm arm) {
    if (arm == null) {
      return 0.0F;
    } else {
      return arm == Arm.LEFT ? this.idleBoostLeft : this.idleBoostRight;
    }
  }

  private float getIdleJitter(Arm arm) {
    if (arm == null) {
      return 0.0F;
    } else {
      return arm == Arm.LEFT ? this.idleJitterLeft : this.idleJitterRight;
    }
  }

  private void updateIdleJitter(float dt) {
    this.idleJitterLeftTimer -= dt;
    if (this.idleJitterLeftTimer <= 0.0F) {
      this.idleJitterLeftTarget = this.idleJitterRandom.nextFloat() * 2.0F - 1.0F;
      this.idleJitterLeftTimer = MathHelper.lerp(this.idleJitterRandom.nextFloat(), 0.35F, 0.8F);
    }

    this.idleJitterRightTimer -= dt;
    if (this.idleJitterRightTimer <= 0.0F) {
      this.idleJitterRightTarget = this.idleJitterRandom.nextFloat() * 2.0F - 1.0F;
      this.idleJitterRightTimer = MathHelper.lerp(this.idleJitterRandom.nextFloat(), 0.35F, 0.8F);
    }

    float jitterLerp = 1.0F - (float)Math.pow(0.6499999761581421, dt * 20.0F);
    this.idleJitterLeft = MathHelper.lerp(jitterLerp, this.idleJitterLeft, this.idleJitterLeftTarget);
    this.idleJitterRight = MathHelper.lerp(jitterLerp, this.idleJitterRight, this.idleJitterRightTarget);
  }

  private static boolean isStandingOnSlime(ClientPlayerEntity player) {
    return player != null && player.getWorld() != null
      ? player.getWorld().getBlockState(player.getBlockPos().down()).isOf(Blocks.SLIME_BLOCK)
      : false;
  }

  private boolean shouldApplySprintSwing(ClientPlayerEntity player) {
    if (player == null) {
      return false;
    } else if (!PunchyConfig.enableSprintArmSwing() || PunchyConfig.getSprintArmSwingIntensity() <= 0.0F) {
      return false;
    } else if (this.suppressWalkSway) {
      return false;
    } else if (this.isSubmergedWithoutGround(player)) {
      return false;
    } else if (!player.isSprinting()) {
      return false;
    } else if (player.isInSneakingPose() || player.isSwimming() || player.isGliding()) {
      return false;
    } else if (player.isUsingItem() && !this.isSprintCompatibleUseItem(player)) {
      return false;
    } else {
      return PunchyAnimationManager.SWIM_HANDLER.isPlaying() ? false : player.forwardSpeed > 0.1F || player.limbAnimator.getSpeed() > 0.05F;
    }
  }

  private float resolveSprintAlpha(Arm currentArm, float partialTicks) {
    float sprintAlpha = smoothStep(this.sprintBlend) * smoothStep(this.sprintSpeedFactor);
    if (sprintAlpha <= 1.0E-4F || currentArm == null) {
      return sprintAlpha;
    } else if (PunchyAnimationManager.POSE_HANDLER.isCurrentDualHandedActive()) {
      return sprintAlpha;
    } else {
      AnimationClip currentClip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      if (this.isSprintBlendAllowedDuringPrimaryPose(currentClip)) {
        return sprintAlpha;
      } else {
        Arm activeArm = PunchyAnimationManager.POSE_HANDLER.getActiveArm();
        if (!PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
          return activeArm != null && activeArm == currentArm && PunchyAnimationManager.POSE_HANDLER.isBlendOutActive()
            ? sprintAlpha * PunchyAnimationManager.POSE_HANDLER.getBlendOutProgress(partialTicks)
            : sprintAlpha;
        } else if (activeArm == null || activeArm != currentArm) {
          return sprintAlpha;
        } else {
          return PunchyAnimationManager.POSE_HANDLER.isRebaseReturnToOriginActive()
            ? sprintAlpha * PunchyAnimationManager.POSE_HANDLER.getRebaseReturnToOriginProgress(partialTicks)
            : 0.0F;
        }
      }
    }
  }

  private boolean isSprintBlendAllowedDuringPrimaryPose(AnimationClip clip) {
    return this.isSprintBlendAllowedDuringEquip(clip)
      || this.isSprintBlendAllowedDuringAttack(clip)
      || this.isSprintBlendAllowedDuringMining(clip)
      || this.isSprintBlendAllowedDuringUseItem(clip);
  }

  private boolean isSprintBlendAllowedDuringEquip(AnimationClip clip) {
    if (clip == null) {
      return false;
    } else {
      String name = clip.getName();
      return name != null && !name.isBlank()
        ? "hand_in".equals(name) || "hand_out".equals(name) || name.startsWith("hand_in_") || name.startsWith("hand_out_")
        : false;
    }
  }

  private boolean isSprintBlendAllowedDuringAttack(AnimationClip clip) {
    if (clip == null) {
      return false;
    } else if (!PunchyAnimationManager.isClipNamed(clip, "attack")
      && !PunchyAnimationManager.isClipNamed(clip, "attack_mace")
      && !PunchyAnimationManager.isClipNamed(clip, "attack_trident")
      && !PunchyAnimationManager.isClipNamed(clip, "attack_spear")
      && !PunchyAnimationManager.isClipNamed(clip, "punch")) {
      String name = clip.getName();
      if (name != null && !name.isBlank()) {
        String normalized = name.trim().toLowerCase(Locale.ROOT);
        return normalized.contains("attack") || normalized.startsWith("punch");
      } else {
        return false;
      }
    } else {
      return true;
    }
  }

  private boolean isSprintBlendAllowedDuringMining(AnimationClip clip) {
    if (clip == null) {
      return false;
    } else if (!PunchyAnimationManager.isClipNamed(clip, "mining")
      && !PunchyAnimationManager.isClipNamed(clip, "mining_foward")
      && !PunchyAnimationManager.isClipNamed(clip, "mining_forward")
      && !PunchyAnimationManager.isClipNamed(clip, "mining_sideways")
      && !PunchyAnimationManager.isClipNamed(clip, "mining_digging")) {
      String name = clip.getName();
      if (name != null && !name.isBlank()) {
        String normalized = name.trim().toLowerCase(Locale.ROOT);
        return normalized.equals("mining") || normalized.startsWith("mining_") || normalized.contains("mining_v2");
      } else {
        return false;
      }
    } else {
      return true;
    }
  }

  private boolean isSprintBlendAllowedDuringUseItem(AnimationClip clip) {
    if (clip == null) {
      return false;
    } else if (!PunchyAnimationManager.isClipNamed(clip, "interact")
      && !PunchyAnimationManager.isClipNamed(clip, "use_eat")
      && !PunchyAnimationManager.isClipNamed(clip, "use_drink")
      && !PunchyAnimationManager.isClipNamed(clip, "use_item")
      && !PunchyAnimationManager.isClipNamed(clip, "useitem")
      && !PunchyAnimationManager.isClipNamed(clip, "mining_use_foward")
      && !PunchyAnimationManager.isClipNamed(clip, "mining_use_forward")
      && !PunchyAnimationManager.isClipNamed(clip, "mining_use_digging")) {
      String name = clip.getName();
      if (name != null && !name.isBlank()) {
        String normalized = name.trim().toLowerCase(Locale.ROOT);
        if (!normalized.equals("interact")
          && !normalized.equals("interaction")
          && !normalized.equals("use_item")
          && !normalized.equals("useitem")
          && !normalized.equals("use_eat")
          && !normalized.equals("use_drink")
          && !normalized.startsWith("mining_use_")) {
          MinecraftClient client = MinecraftClient.getInstance();
          return client != null && client.player != null && this.isSprintCompatibleUseItem(client.player);
        } else {
          return true;
        }
      } else {
        return false;
      }
    } else {
      return true;
    }
  }

  private boolean shouldApplyWalkSwing(ClientPlayerEntity player, float moveFactor) {
    if (player == null) {
      return false;
    } else if (!PunchyConfig.enableCustomWalk()) {
      return false;
    } else if (this.suppressWalkSway) {
      return false;
    } else if (this.isSubmergedWithoutGround(player)) {
      return false;
    } else if (player.isInSneakingPose() || player.isSwimming() || player.isGliding()) {
      return false;
    } else if (player.isUsingItem() && !this.isSprintCompatibleUseItem(player)) {
      return false;
    } else {
      if (player.isTouchingWater() || player.isSubmergedInWater() || player.isSubmergedIn(FluidTags.WATER)) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!PunchyClient.getWalkOnWaterStateMachine().isTriggerActiveOrInGap(client)) {
          return false;
        }
      }

      return moveFactor > 0.02F;
    }
  }

  private boolean isSubmergedWithoutGround(ClientPlayerEntity player) {
    return player == null ? false : player.isSubmergedInWater() && !this.isGrounded;
  }

  private MovementStateMachine.SwingTransform computeWalkSwing(Arm currentArm) {
    if (currentArm == null) {
      return MovementStateMachine.SwingTransform.empty();
    } else {
      boolean syncWalkArms = this.isWalkArmSyncActive();
      float walkEased = smoothStep(this.walkBlend);
      float effectiveSpeed = this.animGrounded ? this.walkSpeedFactor : 1.0F;
      float weight = walkEased * effectiveSpeed;
      int armIndex = currentArm == Arm.LEFT ? 0 : 1;
      int sourceIndex = syncWalkArms ? 0 : armIndex;
      float armSign = syncWalkArms ? 1.0F : (armIndex == 0 ? 1.0F : -1.0F);
      float phase = this.walkPhase + (syncWalkArms ? 0.0F : (armSign < 0.0F ? 3.1415927F : 0.0F));
      float targetPitch = 0.0F;
      float targetYaw = 0.0F;
      float targetRoll = 0.0F;
      float targetSide = 0.0F;
      float targetUp = 0.0F;
      if (weight > 1.0E-4F) {
        float stride = MathHelper.sin(phase);
        float stride2 = MathHelper.sin(phase * 2.0F + 0.35F);
        float side = MathHelper.sin(phase + 0.4F);
        float contact = Math.abs(stride);
        targetPitch = (stride * 0.085F + stride2 * 0.035F * 0.55F) * weight;
        targetYaw = (MathHelper.sin(phase + 1.1F) * 0.03F * 0.75F + MathHelper.sin(phase * 2.0F + 0.2F) * 0.012F * 0.5F) * weight * armSign
          + 0.022F * weight * armSign;
        targetRoll = (MathHelper.cos(phase + 0.35F) * 0.038F * 0.8F + MathHelper.sin(phase * 1.4F + 0.3F) * 0.016F * 0.45F)
            * weight
            * armSign
          + 0.018F * weight * armSign;
        targetSide = side * 1.85F * 0.7F * weight * armSign;
        float uBias = stride * stride * 0.11F * 0.35F * weight;
        targetUp = (-contact * 0.06F * 0.55F + MathHelper.cos(phase * 2.0F + 0.2F) * 0.06F * 0.25F) * weight + uBias;
        targetPitch *= 1.22F;
        targetYaw *= 1.22F;
        targetRoll *= 1.22F;
        if (syncWalkArms) {
          targetPitch *= 0.38F;
          targetYaw *= 0.38F;
          targetRoll *= 0.38F;
          targetSide *= 1.35F;
          targetUp *= 1.12F;
        }
      }

      if (this.animGrounded) {
        float dt = this.sprintDt > 0.0F ? this.sprintDt : 0.05F;
        float smooth = 1.0F - (float)Math.pow(0.6000000238418579, dt * 20.0F);
        this.walkRotX[sourceIndex] = MathHelper.lerp(smooth, this.walkRotX[sourceIndex], targetPitch);
        this.walkRotY[sourceIndex] = MathHelper.lerp(smooth, this.walkRotY[sourceIndex], targetYaw);
        this.walkRotZ[sourceIndex] = MathHelper.lerp(smooth, this.walkRotZ[sourceIndex], targetRoll);
        this.walkOffSide[sourceIndex] = MathHelper.lerp(smooth, this.walkOffSide[sourceIndex], targetSide);
        this.walkOffUp[sourceIndex] = MathHelper.lerp(smooth, this.walkOffUp[sourceIndex], targetUp);
        if (syncWalkArms) {
          this.walkRotX[1] = this.walkRotX[0];
          this.walkRotY[1] = this.walkRotY[0];
          this.walkRotZ[1] = this.walkRotZ[0];
          this.walkOffSide[1] = this.walkOffSide[0];
          this.walkOffUp[1] = this.walkOffUp[0];
        }
      }

      return new MovementStateMachine.SwingTransform(
        this.walkRotX[sourceIndex], this.walkRotY[sourceIndex], this.walkRotZ[sourceIndex], this.walkOffSide[sourceIndex], 0.0F, this.walkOffUp[sourceIndex]
      );
    }
  }

  private boolean isWalkArmSyncActive() {
    AnimationClip poseClip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    if (poseClip != null && PunchyAnimationManager.POSE_HANDLER.isPlaying() && poseClip.hasEffectAny("sync_walk_arms")) {
      return true;
    } else {
      PunchyTuningConfig.CustomFlags flags = PunchyAnimationManager.POSE_HANDLER.getOverlapCustomFlags();
      if (flags != null && Boolean.TRUE.equals(flags.syncProceduralArmAnimations)) {
        return true;
      } else if (this.isDualHandedSpearChargeActive(poseClip)) {
        return true;
      } else {
        AnimationClip swimClip = PunchyAnimationManager.SWIM_HANDLER.getCurrentClip();
        return swimClip != null && PunchyAnimationManager.SWIM_HANDLER.isPlaying() && swimClip.hasEffectAny("sync_walk_arms");
      }
    }
  }

  public float getWalkAndSprintForceScale() {
    PunchyTuningConfig.CustomFlags flags = PunchyAnimationManager.POSE_HANDLER.getOverlapCustomFlags();
    return flags != null && flags.walkAndSprintForce != null ? flags.walkAndSprintForce.intValue() / 100.0F : 1.0F;
  }

  public float getRemainingProceduralForceScale() {
    PunchyTuningConfig.CustomFlags flags = PunchyAnimationManager.POSE_HANDLER.getOverlapCustomFlags();
    return flags != null && flags.remainingProceduralAnimationsForce != null ? flags.remainingProceduralAnimationsForce.intValue() / 100.0F : 1.0F;
  }

  private boolean isSpearChargeUseActive(ClientPlayerEntity player) {
    return player != null && player.isUsingItem() ? SpearStateMachine.isSpearStack(player.getActiveItem()) : false;
  }

  private boolean isSprintCompatibleUseItem(ClientPlayerEntity player) {
    if (player == null || !player.isUsingItem()) {
      return false;
    } else if (this.isSpearChargeUseActive(player)) {
      return true;
    } else {
      ItemStack useStack = player.getActiveItem();
      return useStack != null && !useStack.isEmpty()
        ? !(useStack.getItem() instanceof BowItem) && !(useStack.getItem() instanceof CrossbowItem) && !(useStack.getItem() instanceof TridentItem)
        : false;
    }
  }

  private boolean isDualHandedSpearChargeActive(AnimationClip clip) {
    if (clip == null || !PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
      return false;
    } else if (!PunchyAnimationManager.POSE_HANDLER.isCurrentDualHandedActive()) {
      return false;
    } else {
      String name = clip.getName();
      if (name != null && !name.isBlank()) {
        String normalized = name.trim().toLowerCase(Locale.ROOT);
        return normalized.startsWith("use_spear_pose_");
      } else {
        return false;
      }
    }
  }

  private MovementStateMachine.SwingTransform computeSprintSwing(Arm currentArm) {
    if (currentArm == null) {
      return MovementStateMachine.SwingTransform.empty();
    } else {
      boolean allowLateralTilt = isSprintLateralTiltEnabled(currentArm);
      boolean syncWalkArms = this.isWalkArmSyncActive();
      float eased = smoothStep(this.sprintBlend);
      float intensity = PunchyConfig.getSprintArmSwingIntensity() * 0.75F;
      float effectiveSpeed = this.animGrounded ? this.sprintSpeedFactor : 1.0F;
      float weight = eased * effectiveSpeed * intensity * (syncWalkArms ? 0.7F : 1.0F);
      int armIndex = currentArm == Arm.LEFT ? 0 : 1;
      int sourceIndex = syncWalkArms ? 0 : armIndex;
      float armSign = syncWalkArms ? 1.0F : (armIndex == 0 ? 1.0F : -1.0F);
      float phase = this.sprintPhase + (syncWalkArms ? 0.0F : (armSign < 0.0F ? 3.1415927F : 0.0F));
      float targetPitch = 0.0F;
      float targetYaw = 0.0F;
      float targetRoll = 0.0F;
      float targetForward = 0.0F;
      float targetUp = 0.0F;
      if (weight > 1.0E-4F) {
        float stride = MathHelper.sin(phase);
        float stride2 = MathHelper.sin(phase * 2.0F + 0.2F);
        float contact = Math.abs(stride);
        targetPitch = (stride * 0.135F * 1.2F + stride2 * 0.06F * 0.9F - contact * 0.035F) * weight;
        targetYaw = (MathHelper.sin(phase + 1.1F) * 0.0375F * 0.65F + MathHelper.sin(phase * 2.2F + 0.22F) * 0.015F * 0.45F)
            * weight
            * armSign
          + 0.045F * weight * armSign;
        targetYaw += armSign * SPRINT_INWARD_YAW_STATIC * eased * intensity;
        if (allowLateralTilt) {
          targetRoll = (MathHelper.cos(phase + 0.35F) * 0.0525F * 0.85F + MathHelper.sin(phase * 1.6F + 0.35F) * 0.0225F * 0.55F)
              * weight
              * armSign
            + 0.03F * weight * armSign;
        }

        targetForward = (Math.max(0.0F, stride) * 3.6F * 0.9F + stride2 * 1.56F * 0.45F) * weight;
        float forwardUpBias = MathHelper.clamp(targetForward, 0.0F, 1.0F) * 0.28F * weight;
        targetPitch -= forwardUpBias;
        targetUp = (-contact * 0.12F * 0.7F + MathHelper.cos(phase * 2.0F + 0.3F) * 0.12F * 0.25F) * weight;
        targetPitch *= 1.28F;
        targetYaw *= 1.28F;
        targetRoll *= 1.28F;
      }

      if (this.animGrounded) {
        float dt = this.sprintDt > 0.0F ? this.sprintDt : 0.05F;
        float smooth = 1.0F - (float)Math.pow(0.5199999809265137, dt * 20.0F);
        this.sprintRotX[sourceIndex] = MathHelper.lerp(smooth, this.sprintRotX[sourceIndex], targetPitch);
        this.sprintRotY[sourceIndex] = MathHelper.lerp(smooth, this.sprintRotY[sourceIndex], targetYaw);
        this.sprintRotZ[sourceIndex] = MathHelper.lerp(smooth, this.sprintRotZ[sourceIndex], targetRoll);
        this.sprintOffFwd[sourceIndex] = MathHelper.lerp(smooth, this.sprintOffFwd[sourceIndex], targetForward);
        this.sprintOffUp[sourceIndex] = MathHelper.lerp(smooth, this.sprintOffUp[sourceIndex], targetUp);
        if (syncWalkArms) {
          this.sprintRotX[1] = this.sprintRotX[0];
          this.sprintRotY[1] = this.sprintRotY[0];
          this.sprintRotZ[1] = this.sprintRotZ[0];
          this.sprintOffFwd[1] = this.sprintOffFwd[0];
          this.sprintOffUp[1] = this.sprintOffUp[0];
        }
      }

      return new MovementStateMachine.SwingTransform(
        this.sprintRotX[sourceIndex],
        this.sprintRotY[sourceIndex],
        this.sprintRotZ[sourceIndex],
        0.0F,
        this.sprintOffFwd[sourceIndex],
        this.sprintOffUp[sourceIndex]
      );
    }
  }

  private static boolean isSprintLateralTiltEnabled(Arm currentArm) {
    MinecraftClient client = MinecraftClient.getInstance();
    if (client != null && client.player != null && currentArm != null) {
      ClientPlayerEntity player = client.player;
      ItemStack baseStack = getStackForArm(player, currentArm);
      boolean left = currentArm == Arm.LEFT;
      ItemStack renderStack = PunchyAnimationManager.resolveRenderStack(player, currentArm, baseStack);
      return isSprintLateralTiltDisabledForStack(renderStack, left) ? false : !isSprintLateralTiltDisabledForStack(baseStack, left);
    } else {
      return true;
    }
  }

  private static boolean isSprintLateralTiltDisabledForStack(ItemStack stack, boolean left) {
    if (stack != null && !stack.isEmpty()) {
      LinkedHashSet<VanillaFirstPersonItemLayer.ToolKind> candidates = new LinkedHashSet<>();
      VanillaFirstPersonItemLayer.ToolKind resolved = ToolKindResolver.resolveItemKind(stack, VanillaFirstPersonItemLayer.ToolKind.INGREDIENT);
      if (resolved != null) {
        candidates.add(resolved);
      }

      if (stack.getItem() instanceof BlockItem) {
        candidates.add(VanillaFirstPersonItemLayer.ToolKind.FULL_BLOCK);
        candidates.add(VanillaFirstPersonItemLayer.ToolKind.BLOCK);
        candidates.add(VanillaFirstPersonItemLayer.ToolKind.BUILDING_BLOCKS);
        candidates.add(VanillaFirstPersonItemLayer.ToolKind.COLORED_BLOCKS);
        candidates.add(VanillaFirstPersonItemLayer.ToolKind.NATURAL_BLOCKS);
        candidates.add(VanillaFirstPersonItemLayer.ToolKind.FUNCTIONAL_BLOCKS);
      }

      candidates.add(VanillaFirstPersonItemLayer.ToolKind.INGREDIENT);

      for (VanillaFirstPersonItemLayer.ToolKind kind : candidates) {
        ToolTuning.Profile profile = ToolTuning.resolveProfile(stack, kind, left);
        if (profile != null && Boolean.TRUE.equals(profile.disableSprintLateralTilt)) {
          return true;
        }
      }

      return false;
    } else {
      return false;
    }
  }

  private static ItemStack getStackForArm(ClientPlayerEntity player, Arm arm) {
    if (player != null && arm != null) {
      boolean mainRight = player.getMainArm() == Arm.RIGHT;
      boolean armIsMain = arm == Arm.RIGHT == mainRight;
      return armIsMain ? player.getMainHandStack() : player.getOffHandStack();
    } else {
      return ItemStack.EMPTY;
    }
  }

  private static float smoothStep(float value) {
    float t = MathHelper.clamp(value, 0.0F, 1.0F);
    return t * t * (3.0F - 2.0F * t);
  }

  private static float wrapRadians(float value) {
    return (float)Math.atan2(Math.sin(value), Math.cos(value));
  }

  private static final class SneakSpringState {
    private static final float TARGET_DEPTH = -0.12F;
    private static final float DOWN_STIFFNESS = 22.0F;
    private static final float UP_STIFFNESS = 22.0F;
    private static final float DAMPING = 14.0F;
    private static final float DOWN_IMPULSE = -0.4F;
    private static final float UP_IMPULSE = 1.0F;
    private float value;
    private float velocity;
    private boolean sneaking;

    private SneakSpringState() {
    }

    void setSneaking(boolean sneaking) {
      if (this.sneaking != sneaking) {
        this.sneaking = sneaking;
        this.velocity += sneaking ? -0.4F : 1.0F;
      }
    }

    void tick(float dt) {
      float target = this.sneaking ? -0.12F : 0.0F;
      float stiffness = this.sneaking ? 22.0F : 22.0F;
      float accel = stiffness * (target - this.value) - 14.0F * this.velocity;
      this.velocity += accel * dt;
      this.value = this.value + this.velocity * dt;
      if (!this.sneaking && Math.abs(this.value) < 1.0E-4F && Math.abs(this.velocity) < 1.0E-4F) {
        this.value = 0.0F;
        this.velocity = 0.0F;
      }
    }

    float offset() {
      return this.value;
    }
  }

  private static final class SwingTransform {
    final float rotX;
    final float rotY;
    final float rotZ;
    final float offX;
    final float offY;
    final float offZ;

    private SwingTransform(float rotX, float rotY, float rotZ, float offX, float offY, float offZ) {
      this.rotX = rotX;
      this.rotY = rotY;
      this.rotZ = rotZ;
      this.offX = offX;
      this.offY = offY;
      this.offZ = offZ;
    }

    static MovementStateMachine.SwingTransform empty() {
      return new MovementStateMachine.SwingTransform(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
    }

    boolean hasMotion() {
      return Math.abs(this.rotX) > 1.0E-5F
        || Math.abs(this.rotY) > 1.0E-5F
        || Math.abs(this.rotZ) > 1.0E-5F
        || Math.abs(this.offX) > 1.0E-5F
        || Math.abs(this.offY) > 1.0E-5F
        || Math.abs(this.offZ) > 1.0E-5F;
    }

    MovementStateMachine.SwingTransform scaled(float scale) {
      float s = MathHelper.clamp(scale, 0.0F, 2.0F);
      return new MovementStateMachine.SwingTransform(this.rotX * s, this.rotY * s, this.rotZ * s, this.offX * s, this.offY * s, this.offZ * s);
    }

    static MovementStateMachine.SwingTransform blend(MovementStateMachine.SwingTransform a, MovementStateMachine.SwingTransform b, float alpha) {
      if (a == null && b == null) {
        return null;
      } else if (a == null) {
        return b;
      } else if (b == null) {
        return a;
      } else {
        float t = MathHelper.clamp(alpha, 0.0F, 1.0F);
        float inv = 1.0F - t;
        return new MovementStateMachine.SwingTransform(
          a.rotX * inv + b.rotX * t,
          a.rotY * inv + b.rotY * t,
          a.rotZ * inv + b.rotZ * t,
          a.offX * inv + b.offX * t,
          a.offY * inv + b.offY * t,
          a.offZ * inv + b.offZ * t
        );
      }
    }
  }
}
