package ru.method.linkenvisuals.punchy.client.render;

import java.util.HashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import ru.method.linkenvisuals.punchy.client.state.MovementStateMachine;

public class PendulumPhysics {
  private static final PendulumPhysics INSTANCE = new PendulumPhysics();
  public static float PENDULUM_LIMIT_DEG = 55.0F;
  public static float PENDULUM_FORCE = 0.75F;
  public static float PENDULUM_SPEED = 16.0F;
  public static float PENDULUM_CAMERA_SENS = 0.3F;
  public static float PENDULUM_GRAVITY = 25.0F;
  public static float PENDULUM_MOTION_SENS = 0.2F;
  private float lastYaw = 0.0F / 0.0F;
  private float lastPitch = 0.0F / 0.0F;
  private long lastUpdateTime = System.nanoTime();
  private float frameDt;
  private float frameYawDelta;
  private float framePitchDelta;
  private float framePitch;
  private float frameWalkSpeed;
  private float frameWalkPos;
  private float frameVelY;
  private boolean frameOnGround;
  private boolean frameShaderActive;
  private boolean frameValid;
  private long frameId;
  private Boolean lastLoggedShaderState;
  private final HashMap<PendulumPhysics.StateKey, PendulumPhysics.State> states = new HashMap<>();
  private final HashMap<PendulumPhysics.StateKey, Matrix4f> lastApplied = new HashMap<>();

  public PendulumPhysics() {
  }

  public static PendulumPhysics get() {
    return INSTANCE;
  }

  public void updateFrame(ClientPlayerEntity player, float partialTicks) {
    if (player == null) {
      this.reset();
    } else {
      long now = System.nanoTime();
      float dt = (float)(now - this.lastUpdateTime) / 1.0E9F;
      this.lastUpdateTime = now;
      if (!(dt <= 0.0F)) {
        if (dt > 0.033333335F) {
          dt = 0.033333335F;
        }

        float yaw = player.getYaw(partialTicks);
        float pitch = player.getPitch(partialTicks);
        if (Float.isNaN(this.lastYaw)) {
          this.lastYaw = yaw;
        }

        if (Float.isNaN(this.lastPitch)) {
          this.lastPitch = pitch;
        }

        float yawDelta = MathHelper.wrapDegrees(yaw - this.lastYaw);
        float pitchDelta = pitch - this.lastPitch;
        this.lastYaw = yaw;
        this.lastPitch = pitch;
        this.frameWalkSpeed = player.limbAnimator.getSpeed();
        this.frameWalkPos = player.limbAnimator.getPos();
        this.frameVelY = (float)player.getVelocity().y;
        this.frameOnGround = player.isOnGround();
        this.frameShaderActive = detectShaderStateStable();
        if (this.lastLoggedShaderState == null || this.lastLoggedShaderState != this.frameShaderActive) {
          this.lastLoggedShaderState = this.frameShaderActive;
        }

        this.frameDt = dt;
        this.frameYawDelta = yawDelta;
        this.framePitchDelta = pitchDelta;
        this.framePitch = pitch;
        this.frameValid = true;
        this.frameId++;
      }
    }
  }

  public void applyTo(MatrixStack poseStack, ToolTuning.PhysicsMode mode, Vector3f pivot, ToolTuning.PhysicsSettings overrides, Arm arm, float partialTicks) {
    if (poseStack != null && mode != null && mode != ToolTuning.PhysicsMode.NONE) {
      Matrix4f applied = this.computeAppliedMatrix(new Matrix4f(poseStack.peek().getPositionMatrix()), mode, pivot, overrides, arm, partialTicks, "default");
      if (applied != null) {
        poseStack.peek().getPositionMatrix().mul(applied);
        poseStack.peek().getNormalMatrix().set(new Matrix3f(poseStack.peek().getPositionMatrix()).invert().transpose());
        PendulumPhysics.StateKey stateKey = new PendulumPhysics.StateKey(arm, "default");
        this.lastApplied.put(stateKey, applied);
        PendulumPhysics.State state = this.states.get(stateKey);
        if (state != null) {
          state.lastAppliedFrameId = this.frameId;
        }
      }
    }
  }

  public Matrix4f computeAppliedMatrix(
    Matrix4f currentPose, ToolTuning.PhysicsMode mode, Vector3f pivot, ToolTuning.PhysicsSettings overrides, Arm arm, float partialTicks
  ) {
    return this.computeAppliedMatrix(currentPose, mode, pivot, overrides, arm, partialTicks, "default", 0.0F);
  }

  public Matrix4f computeAppliedMatrix(
    Matrix4f currentPose, ToolTuning.PhysicsMode mode, Vector3f pivot, ToolTuning.PhysicsSettings overrides, Arm arm, float partialTicks, String stateChannel
  ) {
    return this.computeAppliedMatrix(currentPose, mode, pivot, overrides, arm, partialTicks, stateChannel, 0.0F);
  }

  public Matrix4f computeAppliedMatrix(
    Matrix4f currentPose,
    ToolTuning.PhysicsMode mode,
    Vector3f pivot,
    ToolTuning.PhysicsSettings overrides,
    Arm arm,
    float partialTicks,
    String stateChannel,
    float referencePitchDeg
  ) {
    if (currentPose == null || mode == null || mode == ToolTuning.PhysicsMode.NONE) {
      return null;
    } else if (!this.frameValid || arm == null) {
      return null;
    } else if (!isFiniteMatrix(currentPose)) {
      return new Matrix4f();
    } else {
      PendulumPhysics.ResolvedSettings settings = resolveSettings(overrides);
      PendulumPhysics.StateKey stateKey = new PendulumPhysics.StateKey(arm, stateChannel != null && !stateChannel.isBlank() ? stateChannel : "default");
      PendulumPhysics.State state = this.states.computeIfAbsent(stateKey, key -> new PendulumPhysics.State());
      if (state.lastFrameId != this.frameId) {
        state.update(
          this.frameDt,
          this.frameYawDelta,
          this.framePitchDelta,
          this.framePitch,
          referencePitchDeg,
          this.frameWalkSpeed,
          this.frameWalkPos,
          this.frameVelY,
          this.frameOnGround,
          settings,
          arm
        );
        state.lastFrameId = this.frameId;
      }

      if (!state.isFinite()) {
        state.resetDynamic();
        state.lastFrameId = this.frameId;
      }

      float rotX = MathHelper.lerp(partialTicks, state.prevAngleX, state.angleX);
      float rotZ = MathHelper.lerp(partialTicks, state.prevAngleZ, state.angleZ);
      if (mode == ToolTuning.PhysicsMode.FORWARD_PENDULUM) {
        rotZ = 0.0F;
      }

      if (this.frameShaderActive) {
        rotZ = -rotZ;
      }

      if (settings.invert) {
        rotX = -rotX;
        rotZ = -rotZ;
      }

      if (!Float.isFinite(rotX)
        || !Float.isFinite(rotZ)
        || !Float.isFinite(state.angleX)
        || !Float.isFinite(state.angleZ)
        || !Float.isFinite(state.velocityX)
        || !Float.isFinite(state.velocityZ)) {
        state.resetDynamic();
        return new Matrix4f();
      } else if (rotX == 0.0F && rotZ == 0.0F) {
        return new Matrix4f();
      } else {
        float pivotX = pivot != null ? pivot.x : 0.0F;
        float pivotY = pivot != null ? pivot.y : 0.0F;
        float pivotZ = pivot != null ? pivot.z : 0.0F;
        Vector3f pivotWorld = new Vector3f(pivotX, pivotY, pivotZ);
        currentPose.transformPosition(pivotWorld);
        Vector3f translation = currentPose.getTranslation(new Vector3f());
        Quaternionf rotation = currentPose.getUnnormalizedRotation(new Quaternionf());
        if (rotation.lengthSquared() < 1.0E-8F) {
          rotation.identity();
        } else {
          rotation.normalize();
        }

        Matrix4f rigidPose = new Matrix4f().translationRotate(translation, rotation);
        Matrix4f worldPendulum = new Matrix4f();
        if (pivotWorld.x != 0.0F || pivotWorld.y != 0.0F || pivotWorld.z != 0.0F) {
          worldPendulum.translate(pivotWorld);
        }

        if (this.frameShaderActive) {
          if (rotZ != 0.0F) {
            worldPendulum.rotateZ((float)Math.toRadians(rotZ));
          }

          if (rotX != 0.0F) {
            worldPendulum.rotateX((float)Math.toRadians(rotX));
          }
        } else {
          float yawRad = (float)Math.toRadians(this.lastYaw);
          float pitchRad = (float)Math.toRadians(this.framePitch);
          float cosPitch = MathHelper.cos(pitchRad);
          Vector3f cameraForward = new Vector3f(
            -MathHelper.sin(yawRad) * cosPitch, -MathHelper.sin(pitchRad), MathHelper.cos(yawRad) * cosPitch
          );
          if (cameraForward.lengthSquared() < 1.0E-6F) {
            cameraForward.set(0.0F, 0.0F, 1.0F);
          } else {
            cameraForward.normalize();
          }

          Vector3f cameraRight = new Vector3f(-MathHelper.cos(yawRad), 0.0F, -MathHelper.sin(yawRad));
          if (cameraRight.lengthSquared() < 1.0E-6F) {
            cameraRight.set(1.0F, 0.0F, 0.0F);
          } else {
            cameraRight.normalize();
          }

          if (rotZ != 0.0F) {
            worldPendulum.rotate((float)Math.toRadians(rotZ), cameraForward.x, cameraForward.y, cameraForward.z);
          }

          if (rotX != 0.0F) {
            worldPendulum.rotate((float)Math.toRadians(rotX), cameraRight.x, cameraRight.y, cameraRight.z);
          }
        }

        if (pivotWorld.x != 0.0F || pivotWorld.y != 0.0F || pivotWorld.z != 0.0F) {
          worldPendulum.translate(-pivotWorld.x, -pivotWorld.y, -pivotWorld.z);
        }

        Matrix4f result = new Matrix4f(rigidPose).invert().mul(worldPendulum).mul(rigidPose);
        return isFiniteMatrix(result) ? result : new Matrix4f();
      }
    }
  }

  private static boolean isFiniteMatrix(Matrix4f matrix) {
    return matrix != null
      && Float.isFinite(matrix.m00())
      && Float.isFinite(matrix.m01())
      && Float.isFinite(matrix.m02())
      && Float.isFinite(matrix.m03())
      && Float.isFinite(matrix.m10())
      && Float.isFinite(matrix.m11())
      && Float.isFinite(matrix.m12())
      && Float.isFinite(matrix.m13())
      && Float.isFinite(matrix.m20())
      && Float.isFinite(matrix.m21())
      && Float.isFinite(matrix.m22())
      && Float.isFinite(matrix.m23())
      && Float.isFinite(matrix.m30())
      && Float.isFinite(matrix.m31())
      && Float.isFinite(matrix.m32())
      && Float.isFinite(matrix.m33());
  }

  private static boolean detectShaderStateStable() {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc == null) {
      return false;
    } else {
      Boolean irisState = queryIrisShaderPackInUse();
      if (irisState != null) {
        return irisState;
      } else {
        try {
          return MinecraftClient.isFabulousGraphicsOrBetter();
        } catch (Throwable var3) {
          return false;
        }
      }
    }
  }

  private static Boolean queryIrisShaderPackInUse() {
    try {
      Class<?> apiClass = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
      Object api = apiClass.getMethod("getInstance").invoke(null);
      if (apiClass.getMethod("isShaderPackInUse").invoke(api) instanceof Boolean bool) {
        return bool;
      }
    } catch (Throwable var5) {
    }

    try {
      Class<?> apiClass = Class.forName("net.coderbot.iris.api.v0.IrisApi");
      Object api = apiClass.getMethod("getInstance").invoke(null);
      if (apiClass.getMethod("isShaderPackInUse").invoke(api) instanceof Boolean bool) {
        return bool;
      }
    } catch (Throwable var4) {
    }

    return null;
  }

  public Matrix4f getLastAppliedMatrix(Arm arm) {
    if (arm == null) {
      return null;
    } else {
      PendulumPhysics.StateKey stateKey = new PendulumPhysics.StateKey(arm, "default");
      PendulumPhysics.State state = this.states.get(stateKey);
      if (state != null && state.lastAppliedFrameId == this.frameId) {
        Matrix4f matrix = this.lastApplied.get(stateKey);
        return matrix == null ? null : new Matrix4f(matrix);
      } else {
        return null;
      }
    }
  }

  private static float clampAngle(float value, float limit) {
    if (value > limit) {
      return limit;
    } else {
      return value < -limit ? -limit : value;
    }
  }

  private void reset() {
    this.lastYaw = 0.0F / 0.0F;
    this.lastPitch = 0.0F / 0.0F;
    this.frameValid = false;
    this.frameId = 0L;
    this.states.clear();
  }

  private static PendulumPhysics.ResolvedSettings resolveSettings(ToolTuning.PhysicsSettings overrides) {
    PendulumPhysics.ResolvedSettings settings = new PendulumPhysics.ResolvedSettings();
    settings.limitDeg = PENDULUM_LIMIT_DEG;
    settings.limitDegUp = PENDULUM_LIMIT_DEG;
    settings.limitDegDown = PENDULUM_LIMIT_DEG;
    settings.force = PENDULUM_FORCE;
    settings.speed = PENDULUM_SPEED;
    settings.cameraSens = PENDULUM_CAMERA_SENS;
    settings.gravity = PENDULUM_GRAVITY;
    settings.motionSens = PENDULUM_MOTION_SENS;
    settings.invert = false;
    boolean hasUpDown = false;
    boolean hasLimitDeg = false;
    if (overrides != null) {
      if (overrides.limitDeg != null) {
        settings.limitDeg = overrides.limitDeg;
        hasLimitDeg = true;
      }

      if (overrides.limitDegUp != null) {
        settings.limitDegUp = overrides.limitDegUp;
        hasUpDown = true;
      }

      if (overrides.limitDegDown != null) {
        settings.limitDegDown = overrides.limitDegDown;
        hasUpDown = true;
      }

      if (overrides.force != null) {
        settings.force = overrides.force;
      }

      if (overrides.speed != null) {
        settings.speed = overrides.speed;
      }

      if (overrides.cameraSens != null) {
        settings.cameraSens = overrides.cameraSens;
      }

      if (overrides.gravity != null) {
        settings.gravity = overrides.gravity;
      }

      if (overrides.motionSens != null) {
        settings.motionSens = overrides.motionSens;
      }

      if (overrides.invert != null) {
        settings.invert = overrides.invert;
      }
    }

    if (hasLimitDeg && !hasUpDown) {
      settings.limitDegUp = settings.limitDeg;
      settings.limitDegDown = settings.limitDeg;
    } else if (!hasUpDown && settings.limitDeg > 0.0F) {
      settings.limitDegUp = settings.limitDeg;
      settings.limitDegDown = settings.limitDeg;
    }

    settings.hasExplicitAngularLimits = hasLimitDeg || hasUpDown;
    return settings;
  }

  private static final class ResolvedSettings {
    float limitDeg;
    float limitDegUp;
    float limitDegDown;
    float force;
    float speed;
    float cameraSens;
    float gravity;
    float motionSens;
    boolean invert;
    boolean hasExplicitAngularLimits;

    private ResolvedSettings() {
    }
  }

  private static final class State {
    private static final float WALK_TO_YAW = 18.0F;
    private static final float WALK_TO_PITCH = 16.0F;
    private static final float WALK_BOB_TO_YAW = 12.0F;
    private static final float WALK_MOTION_REFERENCE_RATE = 60.0F;
    private static final float JUMP_TO_PITCH = 36.0F;
    private static final float IMPACT_TO_PITCH = 42.0F;
    private static final float SHIELD_TO_PITCH = 30.0F;
    private static final float ACTION_ANIM_TO_PITCH = 34.0F;
    private static final float ACTION_ANIM_KICK_TO_PITCH = 220.0F;
    private static final float ACTION_ANIM_KICK_ANGLE = 1.8F;
    private static final float VERTICAL_DV_TO_PITCH = 460.0F;
    private static final float VERTICAL_IMPULSE_MAX = 120.0F;
    private static final float TAKEOFF_IMPULSE = 180.0F;
    private static final float LANDING_IMPULSE = 240.0F;
    private static final float TAKEOFF_ANGLE_KICK = 4.5F;
    private static final float LANDING_ANGLE_KICK = 6.0F;
    private static final float VERTICAL_VEL_TO_TARGET = 28.0F;
    private static final float VERTICAL_TARGET_MAX = 18.0F;
    private static final float VERTICAL_REFERENCE_DT = 0.016666668F;
    private static final float GROUND_TRANSITION_COOLDOWN_S = 0.08F;
    float angleX;
    float angleZ;
    float prevAngleX;
    float prevAngleZ;
    float velocityX;
    float velocityZ;
    float lastOffsetX;
    float lastOffsetZ;
    float lastJumpValue;
    float lastImpactValue;
    float lastShieldImpactValue;
    float lastActionAnimValue;
    float lastVelY;
    boolean motionInitialized;
    boolean verticalInitialized;
    boolean prevOnGround = true;
    float groundTransitionCooldown;
    boolean hitLimitX;
    boolean hitLimitZ;
    long lastFrameId = -1L;
    long lastAppliedFrameId = -1L;

    private State() {
    }

    boolean isFinite() {
      return Float.isFinite(this.angleX)
        && Float.isFinite(this.angleZ)
        && Float.isFinite(this.prevAngleX)
        && Float.isFinite(this.prevAngleZ)
        && Float.isFinite(this.velocityX)
        && Float.isFinite(this.velocityZ)
        && Float.isFinite(this.lastOffsetX)
        && Float.isFinite(this.lastOffsetZ)
        && Float.isFinite(this.lastJumpValue)
        && Float.isFinite(this.lastImpactValue)
        && Float.isFinite(this.lastShieldImpactValue)
        && Float.isFinite(this.lastActionAnimValue)
        && Float.isFinite(this.lastVelY)
        && Float.isFinite(this.groundTransitionCooldown);
    }

    void resetDynamic() {
      this.angleX = 0.0F;
      this.angleZ = 0.0F;
      this.prevAngleX = 0.0F;
      this.prevAngleZ = 0.0F;
      this.velocityX = 0.0F;
      this.velocityZ = 0.0F;
      this.lastOffsetX = 0.0F;
      this.lastOffsetZ = 0.0F;
      this.lastJumpValue = 0.0F;
      this.lastImpactValue = 0.0F;
      this.lastShieldImpactValue = 0.0F;
      this.lastActionAnimValue = 0.0F;
      this.lastVelY = 0.0F;
      this.motionInitialized = false;
      this.verticalInitialized = false;
      this.prevOnGround = true;
      this.groundTransitionCooldown = 0.0F;
      this.hitLimitX = false;
      this.hitLimitZ = false;
      this.lastAppliedFrameId = -1L;
    }

    void update(
      float dt,
      float yawDeltaDeg,
      float pitchDeltaDeg,
      float playerPitchDeg,
      float referencePitchDeg,
      float walkSpeed,
      float walkPos,
      float velY,
      boolean onGround,
      PendulumPhysics.ResolvedSettings settings,
      Arm arm
    ) {
      if (!Float.isFinite(referencePitchDeg)) {
        referencePitchDeg = 0.0F;
      }

      float rebound = 0.1F;
      float limitDamp = 0.25F;
      float dampingBase = 2.2F;
      float settleEps = 2.5E-4F;
      this.prevAngleX = this.angleX;
      this.prevAngleZ = this.angleZ;
      float walkSprintScale = MovementStateMachine.get().getWalkAndSprintForceScale();
      float othersScale = MovementStateMachine.get().getRemainingProceduralForceScale();
      float inputYaw = -yawDeltaDeg * settings.cameraSens * othersScale;
      float inputPitch = -pitchDeltaDeg * settings.cameraSens * othersScale;
      float inertia = settings.force * 20.0F;
      this.velocityZ -= inputYaw * inertia * 5.0F;
      this.velocityX += inputPitch * inertia;
      MovementStateMachine movement = MovementStateMachine.get();
      if (movement != null) {
        float offsetX = movement.getOffsetX();
        float offsetZ = movement.getOffsetZ();
        float jumpValue = movement.getJumpValue();
        float impactValue = movement.getImpactValue();
        float shieldImpactValue = movement.getShieldImpactValue();
        float actionAnimValue = movement.getActionAnimValue(arm);
        float actionAnimKick = movement.consumeActionAnimKick(arm);
        if (!this.motionInitialized) {
          this.lastOffsetX = offsetX;
          this.lastOffsetZ = offsetZ;
          this.lastJumpValue = jumpValue;
          this.lastImpactValue = impactValue;
          this.lastShieldImpactValue = shieldImpactValue;
          this.lastActionAnimValue = actionAnimValue;
          this.motionInitialized = true;
        }

        float deltaOffsetX = offsetX - this.lastOffsetX;
        float deltaOffsetZ = offsetZ - this.lastOffsetZ;
        float deltaJump = (jumpValue - this.lastJumpValue) * othersScale;
        float deltaImpact = (impactValue - this.lastImpactValue) * othersScale;
        float deltaShield = (shieldImpactValue - this.lastShieldImpactValue) * othersScale;
        float deltaActionAnim = (actionAnimValue - this.lastActionAnimValue) * othersScale;
        this.lastOffsetX = offsetX;
        this.lastOffsetZ = offsetZ;
        this.lastJumpValue = jumpValue;
        this.lastImpactValue = impactValue;
        this.lastShieldImpactValue = shieldImpactValue;
        this.lastActionAnimValue = actionAnimValue;
        float walkYawVelocity = deltaOffsetX * 60.0F;
        float walkPitchVelocity = deltaOffsetZ * 60.0F;
        if (settings.motionSens != 0.0F) {
          float motionYaw = walkYawVelocity * 18.0F * walkSprintScale;
          float motionPitch = walkPitchVelocity * 16.0F * walkSprintScale + deltaJump * 36.0F + deltaImpact * 42.0F + deltaShield * 30.0F;
          if (walkSpeed > 0.01F) {
            float walkBob = (float)Math.sin(walkPos * 1.1F) * walkSpeed * walkSprintScale;
            motionYaw += walkBob * 12.0F;
          }

          this.velocityZ = this.velocityZ - motionYaw * settings.motionSens;
          this.velocityX = this.velocityX + motionPitch * settings.motionSens;
        }

        this.velocityX += deltaActionAnim * 34.0F;
        if (actionAnimKick != 0.0F) {
          float scaledKick = actionAnimKick * othersScale;
          this.velocityX += scaledKick * 220.0F;
          this.angleX += scaledKick * 1.8F;
        }
      }

      float motionWeight = Math.max(0.55F, Math.abs(settings.motionSens));
      if (this.groundTransitionCooldown > 0.0F) {
        this.groundTransitionCooldown = Math.max(0.0F, this.groundTransitionCooldown - dt);
      }

      if (!this.verticalInitialized) {
        this.lastVelY = velY;
        this.prevOnGround = onGround;
        this.verticalInitialized = true;
      } else {
        float deltaVelY = velY - this.lastVelY;
        this.lastVelY = velY;
        float dtScale = MathHelper.clamp(0.016666668F / Math.max(dt, 1.0E-4F), 0.35F, 1.25F);
        float verticalImpulse = MathHelper.clamp(-deltaVelY * 460.0F * dtScale, -120.0F, 120.0F) * othersScale;
        this.velocityX += verticalImpulse;
        if (this.groundTransitionCooldown <= 0.0F && this.prevOnGround && !onGround && velY > 0.08F) {
          this.angleX -= 4.5F * othersScale;
          this.velocityX -= 180.0F * othersScale;
          this.groundTransitionCooldown = 0.08F;
        } else if (this.groundTransitionCooldown <= 0.0F && !this.prevOnGround && onGround) {
          this.angleX += 6.0F * othersScale;
          this.velocityX += 240.0F * othersScale;
          this.groundTransitionCooldown = 0.08F;
        }

        this.prevOnGround = onGround;
      }

      float targetPitch = (playerPitchDeg - referencePitchDeg) * othersScale;
      float verticalTargetPitch = MathHelper.clamp(-velY * 28.0F, -18.0F, 18.0F) * othersScale;
      targetPitch += verticalTargetPitch * motionWeight;
      if (settings.hasExplicitAngularLimits || settings.limitDegUp > 0.0F || settings.limitDegDown > 0.0F) {
        float up = settings.limitDegUp > 0.0F ? settings.limitDegUp : settings.limitDegDown;
        float down = settings.limitDegDown > 0.0F ? settings.limitDegDown : settings.limitDegUp;
        targetPitch = MathHelper.clamp(targetPitch, -down, up);
      }

      float accelX = (targetPitch - this.angleX) * settings.gravity;
      float accelZ = -this.angleZ * (settings.gravity * 0.6F);
      float damping = 2.2F / Math.max(settings.speed, 0.001F);
      this.velocityX = this.velocityX + (accelX - this.velocityX * damping) * dt;
      this.velocityZ = this.velocityZ + (accelZ - this.velocityZ * damping) * dt;
      float velocityDecay = (float)Math.exp(-damping * dt);
      this.velocityX *= velocityDecay;
      this.velocityZ *= velocityDecay;
      this.angleX = this.angleX + this.velocityX * dt;
      this.angleZ = this.angleZ + this.velocityZ * dt;
      if (settings.hasExplicitAngularLimits || settings.limitDegUp > 0.0F || settings.limitDegDown > 0.0F) {
        float limitUp = settings.limitDegUp > 0.0F ? settings.limitDegUp : settings.limitDegDown;
        float limitDown = settings.limitDegDown > 0.0F ? settings.limitDegDown : settings.limitDegUp;
        float limitZ = Math.max(limitUp, limitDown);
        if (settings.hasExplicitAngularLimits && limitUp == 0.0F && limitDown == 0.0F) {
          this.angleX = 0.0F;
          this.velocityX = 0.0F;
        }

        if (settings.hasExplicitAngularLimits && limitZ == 0.0F) {
          this.angleZ = 0.0F;
          this.velocityZ = 0.0F;
        }

        boolean crossedLimitX = this.prevAngleX > -limitDown && this.prevAngleX < limitUp;
        boolean crossedLimitZ = Math.abs(this.prevAngleZ) < limitZ;
        if (this.angleX > limitUp) {
          this.angleX = limitUp;
          if (crossedLimitX && this.velocityX > 0.0F) {
            this.velocityX = -this.velocityX * 0.1F;
            this.velocityX *= 0.25F;
          }
        } else if (this.angleX < -limitDown) {
          this.angleX = -limitDown;
          if (crossedLimitX && this.velocityX < 0.0F) {
            this.velocityX = -this.velocityX * 0.1F;
            this.velocityX *= 0.25F;
          }
        }

        if (this.angleZ > limitZ) {
          this.angleZ = limitZ;
          if (crossedLimitZ && this.velocityZ > 0.0F) {
            this.velocityZ = -this.velocityZ * 0.1F;
            this.velocityZ *= 0.25F;
          }
        } else if (this.angleZ < -limitZ) {
          this.angleZ = -limitZ;
          if (crossedLimitZ && this.velocityZ < 0.0F) {
            this.velocityZ = -this.velocityZ * 0.1F;
            this.velocityZ *= 0.25F;
          }
        }
      }

      if (Math.abs(this.angleX) < 2.5E-4F && Math.abs(this.velocityX) < 2.5E-4F) {
        this.angleX = 0.0F;
        this.velocityX = 0.0F;
      }

      if (Math.abs(this.angleZ) < 2.5E-4F && Math.abs(this.velocityZ) < 2.5E-4F) {
        this.angleZ = 0.0F;
        this.velocityZ = 0.0F;
      }
    }
  }

  private record StateKey(Arm arm, String channel) {
  }
}
