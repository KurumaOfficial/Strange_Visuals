package ru.method.linkenvisuals.punchy.client.render;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class AxolotlPhysics {
  private static final float ROLL_STIFFNESS = 0.18F;
  private static final float ROLL_DAMPING = 0.75F;
  private static final float ROLL_MAX_VELOCITY = 0.18F;
  private static final float ROLL_YAW_SCALE = 0.7F;
  private static final float LIFT_STIFFNESS = 0.12F;
  private static final float LIFT_DAMPING = 0.8F;
  private static final float LIFT_MAX_VELOCITY = 0.12F;
  private static final float LIFT_FALL_SCALE = 0.6F;
  private static final float LIFT_FALL_MAX = 0.28F;
  private static final float LIFT_MIN_FALL_SPEED = 0.05F;
  private static final float LANDING_SLOW_TIME = 0.2F;
  private static final float LANDING_RETURN_MULT = 0.5F;
  private static final float MAX_DT = 0.1F;
  private final AxolotlPhysics.SpringAxis rollSpring = new AxolotlPhysics.SpringAxis(0.18F, 0.75F, 0.18F);
  private final AxolotlPhysics.SpringAxis liftSpring = new AxolotlPhysics.SpringAxis(0.12F, 0.8F, 0.12F);
  private float roll;
  private float lift;
  private float lastYaw = 0.0F / 0.0F;
  private long lastUpdateTime = System.nanoTime();
  private boolean prevOnGround = true;
  private float landingSlowTimer;

  public AxolotlPhysics() {
  }

  public void update(ClientPlayerEntity player) {
    long now = System.nanoTime();
    float dt = (float)(now - this.lastUpdateTime) / 1.0E9F;
    this.lastUpdateTime = now;
    if (!(dt <= 0.0F)) {
      if (dt > 0.1F) {
        dt = 0.1F;
      }

      float rollTarget = 0.0F;
      float liftTarget = 0.0F;
      if (player != null) {
        float yaw = resolveCameraYaw(player);
        if (Float.isNaN(this.lastYaw)) {
          this.lastYaw = yaw;
        }

        float yawDelta = MathHelper.wrapDegrees(yaw - this.lastYaw);
        this.lastYaw = yaw;
        rollTarget = (float)Math.toRadians(-yawDelta) * 0.7F;
        float velY = (float)player.getVelocity().y;
        if (velY < -0.05F) {
          liftTarget = MathHelper.clamp(-velY * 0.6F, 0.0F, 0.28F);
        }

        boolean onGround = player.isOnGround();
        if (!this.prevOnGround && onGround) {
          this.landingSlowTimer = 0.2F;
        }

        this.prevOnGround = onGround;
      } else {
        this.lastYaw = 0.0F / 0.0F;
        this.prevOnGround = true;
        this.landingSlowTimer = 0.0F;
      }

      this.roll = this.rollSpring.update(rollTarget);
      if (this.landingSlowTimer > 0.0F) {
        this.landingSlowTimer = Math.max(0.0F, this.landingSlowTimer - dt);
      }

      float liftStiffness = 0.12F;
      float liftDamping = 0.8F;
      float liftMaxVelocity = 0.12F;
      if (this.landingSlowTimer > 0.0F && liftTarget == 0.0F) {
        liftStiffness *= 0.5F;
        liftMaxVelocity *= 0.5F;
      }

      this.lift = this.liftSpring.update(liftTarget, liftStiffness, liftDamping, liftMaxVelocity);
    }
  }

  public float getRoll() {
    return this.roll;
  }

  public float getLift() {
    return this.lift;
  }

  private static float resolveCameraYaw(ClientPlayerEntity player) {
    if (player == null) {
      return 0.0F;
    } else {
      Vec3d view = player.getRotationVec(1.0F);
      return view.lengthSquared() < 1.0E-6 ? player.getYaw() : (float)Math.toDegrees(Math.atan2(-view.x, view.z));
    }
  }

  private static final class SpringAxis {
    private final float stiffness;
    private final float damping;
    private final float maxVelocity;
    private float value;
    private float velocity;

    SpringAxis(float stiffness, float damping, float maxVelocity) {
      this.stiffness = stiffness;
      this.damping = damping;
      this.maxVelocity = maxVelocity;
    }

    float update(float target) {
      return this.update(target, this.stiffness, this.damping, this.maxVelocity);
    }

    float update(float target, float stiffness, float damping, float maxVelocity) {
      float accel = (target - this.value) * stiffness;
      this.velocity += accel;
      this.velocity = MathHelper.clamp(this.velocity, -maxVelocity, maxVelocity);
      this.velocity *= damping;
      this.value = this.value + this.velocity;
      float delta = target - this.value;
      if (Math.signum(this.velocity) != Math.signum(delta)) {
        this.velocity *= 0.25F;
      }

      if (Math.abs(delta) < 0.001F && Math.abs(this.velocity) < 0.001F) {
        this.value = target;
        this.velocity = 0.0F;
      }

      return this.value;
    }
  }
}
