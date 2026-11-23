package ru.method.linkenvisuals.punchy.client.bedrockitems;

import java.util.EnumMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;

final class BedrockAxolPhysicsStateMachine {
  private static final float BASE_DT = 0.05F;
  private static final float TICK_TIME_SCALE = 2.16F;
  private static final float FALL_INTENSITY = 0.24F;
  private static final float FALL_GRAVITY = 0.04F;
  private static final float FALL_DAMPING = 0.85F;
  private final EnumMap<Arm, BedrockAxolPhysicsStateMachine.ArmState> states = new EnumMap<>(Arm.class);

  BedrockAxolPhysicsStateMachine() {
  }

  void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      for (Arm arm : Arm.values()) {
        BedrockAxolPhysicsStateMachine.ArmState state = this.states.computeIfAbsent(arm, key -> new BedrockAxolPhysicsStateMachine.ArmState());
        ItemStack stack = resolveStack(client, arm);
        boolean enabled = state.resolveEnabled(stack);
        state.tick(client, enabled);
      }
    } else {
      for (Arm arm : Arm.values()) {
        this.states.computeIfAbsent(arm, key -> new BedrockAxolPhysicsStateMachine.ArmState()).tickDisabled();
      }
    }
  }

  BedrockAxolPhysicsStateMachine.FeedbackPose getPose(Arm arm, float partialTicks) {
    if (arm == null) {
      return null;
    } else {
      BedrockAxolPhysicsStateMachine.ArmState state = this.states.get(arm);
      return state == null ? null : state.sample(arm, partialTicks);
    }
  }

  private static ItemStack resolveStack(MinecraftClient client, Arm arm) {
    if (client != null && client.player != null && arm != null) {
      boolean mainRight = client.player.getMainArm() == Arm.RIGHT;
      if (arm == Arm.RIGHT) {
        return mainRight ? client.player.getMainHandStack() : client.player.getOffHandStack();
      } else {
        return mainRight ? client.player.getOffHandStack() : client.player.getMainHandStack();
      }
    } else {
      return ItemStack.EMPTY;
    }
  }

  private static final class ArmState {
    private float weight;
    private float fall;
    private float fallSpeed;
    private float fallFastGate;
    private float wobbleTime;
    private float prevWeight;
    private float prevFall;
    private float prevFallSpeed;
    private float prevFallFastGate;
    private float prevArmRaiseGate;
    private float prevLandingPunch;
    private float prevWobbleTime;
    private float prevWalkWeight;
    private float prevWalkPhase;
    private float prevCamLat;
    private float prevCamVert;
    private float prevPitchVisual;
    private float lastVy;
    private float armRaiseGate;
    private float landingPunch;
    private float walkWeight;
    private float walkPhase;
    private float camLat;
    private float camLatSpeed;
    private float camVert;
    private float camVertSpeed;
    private float pitchVisual;
    private float prevYaw;
    private float prevPitch;
    private boolean cameraPrimed;
    private int airTicks;
    private boolean prevOnGround;
    private ItemStack lastResolvedStack = ItemStack.EMPTY;
    private boolean lastResolvedEnabled;

    private ArmState() {
    }

    boolean resolveEnabled(ItemStack stack) {
      if (stack == null) {
        stack = ItemStack.EMPTY;
      }

      if (!this.lastResolvedStack.isEmpty() && ItemStack.areItemsAndComponentsEqual(this.lastResolvedStack, stack)) {
        return this.lastResolvedEnabled;
      } else {
        BedrockItemDefinition def = BedrockItemSystem.get().resolveDefinition(stack);
        this.lastResolvedEnabled = def != null && def.isPhysicsFeedbackEnabled();
        this.lastResolvedStack = stack.copy();
        return this.lastResolvedEnabled;
      }
    }

    void tick(MinecraftClient client, boolean enabled) {
      this.prevWeight = this.weight;
      this.prevFall = this.fall;
      this.prevFallSpeed = this.fallSpeed;
      this.prevFallFastGate = this.fallFastGate;
      this.prevArmRaiseGate = this.armRaiseGate;
      this.prevLandingPunch = this.landingPunch;
      this.prevWobbleTime = this.wobbleTime;
      this.prevWalkWeight = this.walkWeight;
      this.prevWalkPhase = this.walkPhase;
      this.prevCamLat = this.camLat;
      this.prevCamVert = this.camVert;
      this.prevPitchVisual = this.pitchVisual;
      ClientPlayerEntity player = client.player;
      float vy = (float)player.getVelocity().y;
      float vx = (float)player.getVelocity().x;
      float vz = (float)player.getVelocity().z;
      float yaw = player.getYaw();
      float pitchLook = player.getPitch();
      boolean onGround = player.isOnGround();
      float fallDistance = (float)player.fallDistance;
      if (!enabled) {
        this.tickDisabled();
      } else {
        this.weight = MathHelper.lerp(rate(0.42F), this.weight, 1.0F);
        this.fallSpeed += -vy * 0.24F * 2.16F;
        this.fallSpeed = this.fallSpeed - 0.04F * this.fall * 2.16F;
        this.fallSpeed = this.fallSpeed * (float)Math.pow(0.8500000238418579, 2.1600000858306885);
        this.fall = this.fall + this.fallSpeed * 2.16F;
        this.fall = MathHelper.clamp(this.fall, -1.8F, 2.4F);
        if (!onGround && -vy > 0.08F) {
          this.fallFastGate += 0.2592F;
        } else {
          this.fallFastGate -= 0.216F;
        }

        this.fallFastGate = MathHelper.clamp(this.fallFastGate, 0.0F, 1.0F);
        float armTarget = !onGround && fallDistance >= 5.0F ? 1.0F : 0.0F;
        this.armRaiseGate = moveTowards(this.armRaiseGate, armTarget, 0.06666667F);
        if (!onGround) {
          this.airTicks = Math.min(this.airTicks + 1, 200);
        }

        float horizontalSpeed = MathHelper.sqrt(vx * vx + vz * vz);
        float walkTarget = onGround && horizontalSpeed > 0.02F ? MathHelper.clamp((horizontalSpeed - 0.02F) / 0.1F, 0.0F, 1.0F) : 0.0F;
        this.walkWeight = MathHelper.lerp(rate(onGround ? 0.25F : 0.4F), this.walkWeight, walkTarget);
        this.walkPhase = this.walkPhase + 0.108F * (1.2F + this.walkWeight * 3.2F);
        if (!this.cameraPrimed) {
          this.prevYaw = yaw;
          this.prevPitch = pitchLook;
          this.cameraPrimed = true;
        }

        float yawDelta = MathHelper.wrapDegrees(yaw - this.prevYaw);
        float pitchDelta = pitchLook - this.prevPitch;
        this.prevYaw = yaw;
        this.prevPitch = pitchLook;
        float yawAbs = Math.abs(yawDelta);
        float pitchAbs = Math.abs(pitchDelta);
        float yawInput = yawAbs > 0.9F ? yawDelta : 0.0F;
        float pitchInput = pitchAbs > 0.9F ? pitchDelta : 0.0F;
        float cameraSensitivity = 0.0224F;
        float cameraSpring = 0.108F;
        float camLatTarget = MathHelper.clamp(-yawInput * cameraSensitivity, -1.25F, 1.25F);
        float camVertTarget = MathHelper.clamp(-pitchInput * cameraSensitivity, -1.0F, 1.0F);
        this.camLatSpeed += camLatTarget * cameraSpring * 2.16F;
        this.camVertSpeed += camVertTarget * cameraSpring * 2.16F;
        this.camLatSpeed = this.camLatSpeed - 0.06F * this.camLat * 2.16F;
        this.camVertSpeed = this.camVertSpeed - 0.06F * this.camVert * 2.16F;
        this.camLatSpeed = this.camLatSpeed * (float)Math.pow(0.8500000238418579, 2.1600000858306885);
        this.camVertSpeed = this.camVertSpeed * (float)Math.pow(0.8500000238418579, 2.1600000858306885);
        this.camLat = this.camLat + this.camLatSpeed * 2.16F;
        this.camVert = this.camVert + this.camVertSpeed * 2.16F;
        this.camLat = MathHelper.clamp(this.camLat, -1.25F, 1.25F);
        this.camVert = MathHelper.clamp(this.camVert, -1.0F, 1.0F);
        boolean justLanded = false;
        if (!this.prevOnGround && onGround) {
          float impactBase = 0.95F;
          float largeT = MathHelper.clamp((this.airTicks - 3.0F) / 12.0F, 0.0F, 1.0F);
          float impactScale = 0.5F + 0.5F * largeT;
          float impact = impactBase * impactScale;
          this.fallSpeed -= impact * 1.65F;
          this.fall -= impact * 0.45F;
          this.fallSpeed *= 0.9F;
          this.landingPunch = 1.0F;
          justLanded = true;
          this.airTicks = 0;
        } else if (onGround) {
          this.airTicks = 0;
        }

        if (!justLanded) {
          this.landingPunch = MathHelper.lerp(rate(0.35F), this.landingPunch, 0.0F);
        }

        float wf = MathHelper.clamp(this.fall * 0.4F, 0.0F, 2.0F) * (this.fallFastGate * this.fallFastGate);
        this.wobbleTime += 0.108F * (1.0F + wf * 1.8F);
        float camVertNormTick = MathHelper.clamp(this.camVert, -1.0F, 1.0F);
        float camVertEasedTick = easeInOutSigned(camVertNormTick);
        float fallSignedTick = MathHelper.clamp(this.fall - camVertEasedTick * 0.9F, -2.4F, 2.4F);
        float targetPitch = MathHelper.clamp(16.8F * fallSignedTick * (1.0F - this.landingPunch * 1.25F) - 4.14F * this.landingPunch, -44.0F, 44.0F)
          * this.weight;
        float pitchFollow = !onGround && fallDistance >= 5.0F ? rate(0.07F) : rate(0.16F);
        this.pitchVisual = MathHelper.lerp(pitchFollow, this.pitchVisual, targetPitch);
        this.prevOnGround = onGround;
        this.lastVy = vy;
      }
    }

    void tickDisabled() {
      this.prevWeight = this.weight;
      this.prevFall = this.fall;
      this.prevFallSpeed = this.fallSpeed;
      this.prevFallFastGate = this.fallFastGate;
      this.prevArmRaiseGate = this.armRaiseGate;
      this.prevLandingPunch = this.landingPunch;
      this.prevWobbleTime = this.wobbleTime;
      this.prevWalkWeight = this.walkWeight;
      this.prevWalkPhase = this.walkPhase;
      this.prevCamLat = this.camLat;
      this.prevCamVert = this.camVert;
      this.prevPitchVisual = this.pitchVisual;
      this.weight = MathHelper.lerp(rate(0.25F), this.weight, 0.0F);
      this.fallSpeed = MathHelper.lerp(rate(0.25F), this.fallSpeed, 0.0F);
      this.fall = MathHelper.lerp(rate(0.25F), this.fall, 0.0F);
      this.fallFastGate = MathHelper.lerp(rate(0.2F), this.fallFastGate, 0.0F);
      this.armRaiseGate = moveTowards(this.armRaiseGate, 0.0F, 0.06666667F);
      this.landingPunch = MathHelper.lerp(rate(0.45F), this.landingPunch, 0.0F);
      this.walkWeight = MathHelper.lerp(rate(0.4F), this.walkWeight, 0.0F);
      this.walkPhase += 0.108F;
      this.wobbleTime += 0.108F;
      this.camLatSpeed = MathHelper.lerp(rate(0.35F), this.camLatSpeed, 0.0F);
      this.camLat = MathHelper.lerp(rate(0.35F), this.camLat, 0.0F);
      this.camVertSpeed = MathHelper.lerp(rate(0.35F), this.camVertSpeed, 0.0F);
      this.camVert = MathHelper.lerp(rate(0.35F), this.camVert, 0.0F);
      this.pitchVisual = MathHelper.lerp(rate(0.2F), this.pitchVisual, 0.0F);
      this.airTicks = 0;
      this.cameraPrimed = false;
    }

    BedrockAxolPhysicsStateMachine.FeedbackPose sample(Arm arm, float partialTicks) {
      float t = MathHelper.clamp(partialTicks, 0.0F, 1.0F);
      float w = MathHelper.clamp(MathHelper.lerp(t, this.prevWeight, this.weight), 0.0F, 1.0F);
      float f = MathHelper.lerp(t, this.prevFall, this.fall);
      float ff = MathHelper.lerp(t, this.prevFallFastGate, this.fallFastGate);
      float armGateRaw = MathHelper.clamp(MathHelper.lerp(t, this.prevArmRaiseGate, this.armRaiseGate), 0.0F, 1.0F);
      float armGate = smoothStep01(armGateRaw);
      float punch = MathHelper.clamp(MathHelper.lerp(t, this.prevLandingPunch, this.landingPunch), 0.0F, 1.0F);
      float wt = MathHelper.lerp(t, this.prevWobbleTime, this.wobbleTime);
      float walkW = MathHelper.clamp(MathHelper.lerp(t, this.prevWalkWeight, this.walkWeight), 0.0F, 1.0F);
      float walkT = MathHelper.lerp(t, this.prevWalkPhase, this.walkPhase);
      float camLatNow = MathHelper.lerp(t, this.prevCamLat, this.camLat);
      float camVertNow = MathHelper.lerp(t, this.prevCamVert, this.camVert);
      float pitchNow = MathHelper.lerp(t, this.prevPitchVisual, this.pitchVisual);
      float wf = MathHelper.clamp(f * 0.4F, 0.0F, 2.0F) * (ff * ff * ff);
      float walkBob = (float)Math.sin(walkT) * 0.70686F * walkW;
      float walkPitch = (float)Math.sin(walkT + 0.65F) * 7.084F * walkW;
      float camLatNorm = MathHelper.clamp(camLatNow / 1.25F, -1.0F, 1.0F);
      float camLatEased = easeInOutSigned(camLatNorm) * 1.25F;
      float camVertNorm = MathHelper.clamp(camVertNow, -1.0F, 1.0F);
      float camVertEased = easeInOutSigned(camVertNorm);
      float fallSigned = MathHelper.clamp(f - camVertEased * 0.9F, -2.4F, 2.4F);
      float armLatSign = arm == Arm.LEFT ? -1.0F : 1.0F;
      float translateX = camLatEased * 0.42F * w * armLatSign;
      float translateY = (fallSigned * 0.38F - punch * 0.85F) * w + walkBob - camVertEased * 0.34F * w;
      float translateZ = fallSigned * 0.44F * w;
      float armSign = arm == Arm.LEFT ? 1.0F : -1.0F;
      float roll = armSign * (wf * 3.0F) * w;
      float wobble = (float)Math.sin(wt * 7.2F) * wf * 0.004F * w;
      float stretchY = 1.0F + 0.02F * fallSigned * w + wobble;
      float squashXZ = 1.0F - 0.02F * fallSigned * w - wobble * 0.25F;
      stretchY = MathHelper.clamp(stretchY, 0.97F, 1.05F);
      squashXZ = MathHelper.clamp(squashXZ, 0.95F, 1.03F);
      return new BedrockAxolPhysicsStateMachine.FeedbackPose(
        translateX, translateY, translateZ, 0.0F, armGate, punch * w, walkPitch, pitchNow, roll, squashXZ, stretchY, squashXZ, wf * w
      );
    }

    private static float rate(float base) {
      float b = MathHelper.clamp(base, 0.0F, 0.999F);
      return 1.0F - (float)Math.pow(1.0F - b, 2.1600000858306885);
    }

    private static float easeOutBack(float t) {
      float x = MathHelper.clamp(t, 0.0F, 1.0F) - 1.0F;
      float c1 = 2.6F;
      float c3 = c1 + 1.0F;
      return 1.0F + c3 * x * x * x + c1 * x * x;
    }

    private static float smoothStep01(float t) {
      float x = MathHelper.clamp(t, 0.0F, 1.0F);
      return x * x * (3.0F - 2.0F * x);
    }

    private static float moveTowards(float current, float target, float step) {
      float s = Math.abs(step);
      return current < target ? Math.min(current + s, target) : Math.max(current - s, target);
    }

    private static float easeInOutSigned(float x) {
      float a = MathHelper.clamp(Math.abs(x), 0.0F, 1.0F);
      float eased = 0.5F - 0.5F * (float)Math.cos(3.141592653589793 * a);
      return Math.signum(x) * eased;
    }
  }

  record FeedbackPose(
    float translateXUnits,
    float translateYUnits,
    float translateZUnits,
    float highFallLiftUnits,
    float armRaiseGate,
    float landingPunch,
    float walkPitchDeg,
    float pitchDeg,
    float rollDeg,
    float scaleX,
    float scaleY,
    float scaleZ,
    float impactWave
  ) {
    boolean isIdentity() {
      return Math.abs(this.translateXUnits) < 1.0E-4F
        && Math.abs(this.translateYUnits) < 1.0E-4F
        && Math.abs(this.translateZUnits) < 1.0E-4F
        && Math.abs(this.highFallLiftUnits) < 1.0E-4F
        && Math.abs(this.armRaiseGate) < 1.0E-4F
        && Math.abs(this.landingPunch) < 1.0E-4F
        && Math.abs(this.walkPitchDeg) < 1.0E-4F
        && Math.abs(this.pitchDeg) < 1.0E-4F
        && Math.abs(this.rollDeg) < 1.0E-4F
        && Math.abs(this.scaleX - 1.0F) < 1.0E-4F
        && Math.abs(this.scaleY - 1.0F) < 1.0E-4F
        && Math.abs(this.scaleZ - 1.0F) < 1.0E-4F
        && Math.abs(this.impactWave) < 1.0E-4F;
    }
  }
}
