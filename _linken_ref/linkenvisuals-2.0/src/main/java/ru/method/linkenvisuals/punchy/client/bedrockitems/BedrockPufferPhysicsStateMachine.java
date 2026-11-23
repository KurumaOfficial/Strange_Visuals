package ru.method.linkenvisuals.punchy.client.bedrockitems;

import java.util.EnumMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;

final class BedrockPufferPhysicsStateMachine {
  private static final float BASE_DT = 0.05F;
  private static final float TICK_TIME_SCALE = 2.16F;
  private static final float SPRING_INPUT = 0.32F;
  private static final float SPRING_GRAVITY = 0.055F;
  private static final float SPRING_DAMPING = 0.82F;
  private final EnumMap<Arm, BedrockPufferPhysicsStateMachine.ArmState> states = new EnumMap<>(Arm.class);

  BedrockPufferPhysicsStateMachine() {
  }

  void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      for (Arm arm : Arm.values()) {
        BedrockPufferPhysicsStateMachine.ArmState state = this.states.computeIfAbsent(arm, key -> new BedrockPufferPhysicsStateMachine.ArmState());
        ItemStack stack = resolveStack(client, arm);
        boolean enabled = state.resolveEnabled(client, stack);
        state.tick(client, enabled);
      }
    } else {
      for (Arm arm : Arm.values()) {
        this.states.computeIfAbsent(arm, key -> new BedrockPufferPhysicsStateMachine.ArmState()).tickDisabled();
      }
    }
  }

  BedrockPufferPhysicsStateMachine.FeedbackPose getPose(Arm arm, float partialTicks) {
    if (arm == null) {
      return null;
    } else {
      BedrockPufferPhysicsStateMachine.ArmState state = this.states.get(arm);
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
    private float spring;
    private float springSpeed;
    private float wobbleTime;
    private float landingPunch;
    private float finLift;
    private float walkWeight;
    private float walkPhase;
    private float camLat;
    private float camLatSpeed;
    private float camVert;
    private float camVertSpeed;
    private float highFallTiltGate;
    private float highFallPitchDrive;
    private float prevYaw;
    private float prevPitch;
    private boolean cameraPrimed;
    private float prevWeight;
    private float prevSpring;
    private float prevWobbleTime;
    private float prevLandingPunch;
    private float prevLandingPitchVisual;
    private float prevFinLift;
    private float prevWalkWeight;
    private float prevWalkPhase;
    private float prevCamLat;
    private float prevCamVert;
    private float prevHighFallTiltGate;
    private float prevHighFallPitchDrive;
    private float jumpTiltCap;
    private float prevJumpTiltCap;
    private boolean prevHighFallMode;
    private boolean prevOnGround;
    private int airTicks;
    private float landingPitchVisual;
    private ItemStack lastResolvedStack = ItemStack.EMPTY;
    private boolean lastResolvedEnabled;

    private ArmState() {
    }

    boolean resolveEnabled(MinecraftClient client, ItemStack stack) {
      if (stack == null) {
        stack = ItemStack.EMPTY;
      }

      if (!this.lastResolvedStack.isEmpty() && ItemStack.areItemsAndComponentsEqual(this.lastResolvedStack, stack)) {
        return this.lastResolvedEnabled;
      } else {
        BedrockItemDefinition def = BedrockItemSystem.get().resolveDefinition(stack);
        this.lastResolvedEnabled = def != null;
        this.lastResolvedStack = stack.copy();
        return this.lastResolvedEnabled;
      }
    }

    void tick(MinecraftClient client, boolean enabled) {
      this.prevWeight = this.weight;
      this.prevSpring = this.spring;
      this.prevWobbleTime = this.wobbleTime;
      this.prevLandingPunch = this.landingPunch;
      this.prevLandingPitchVisual = this.landingPitchVisual;
      this.prevFinLift = this.finLift;
      this.prevWalkWeight = this.walkWeight;
      this.prevWalkPhase = this.walkPhase;
      this.prevCamLat = this.camLat;
      this.prevCamVert = this.camVert;
      this.prevHighFallTiltGate = this.highFallTiltGate;
      this.prevHighFallPitchDrive = this.highFallPitchDrive;
      this.prevJumpTiltCap = this.jumpTiltCap;
      if (enabled && client != null && client.player != null) {
        ClientPlayerEntity player = client.player;
        float vy = (float)player.getVelocity().y;
        float vx = (float)player.getVelocity().x;
        float vz = (float)player.getVelocity().z;
        float yaw = player.getYaw();
        float pitchLook = player.getPitch();
        boolean onGround = player.isOnGround();
        float fallDistance = (float)player.fallDistance;
        boolean creativeFlight = player.getAbilities().flying;
        boolean descending = -vy > 0.08F;
        boolean airbornePhysics = !onGround && !creativeFlight;
        boolean meaningfulFall = airbornePhysics && (descending || fallDistance > 1.25F);
        this.weight = MathHelper.lerp(rate(0.48F), this.weight, 1.0F);
        this.springSpeed += -vy * 0.32F * 2.16F;
        this.springSpeed = this.springSpeed - 0.055F * this.spring * 2.16F;
        this.springSpeed = this.springSpeed * (float)Math.pow(0.8199999928474426, 2.1600000858306885);
        this.spring = this.spring + this.springSpeed * 2.16F;
        this.spring = MathHelper.clamp(this.spring, -2.2F, 2.8F);
        boolean justLanded = false;
        if (!this.prevOnGround && onGround) {
          this.landingPunch = 1.0F;
          this.spring *= 0.5F;
          this.springSpeed *= 0.45F;
          this.springSpeed -= 0.55F;
          this.spring -= 0.28F;
          justLanded = true;
          this.airTicks = 0;
        } else if (!onGround && !creativeFlight) {
          this.airTicks = Math.min(this.airTicks + 1, 200);
        } else {
          this.airTicks = 0;
        }

        if (!justLanded) {
          this.landingPunch = MathHelper.lerp(rate(0.22F), this.landingPunch, 0.0F);
        }

        float landingRise = rate(0.07F);
        float landingFall = rate(0.11F);
        this.landingPitchVisual = MathHelper.lerp(
          this.landingPunch > this.landingPitchVisual ? landingRise : landingFall, this.landingPitchVisual, this.landingPunch
        );
        float highFallTarget = meaningfulFall ? 1.0F : 0.0F;
        this.highFallTiltGate = moveTowards(this.highFallTiltGate, highFallTarget, 0.1F);
        if (meaningfulFall) {
          float velNorm = MathHelper.clamp((-vy - 0.05F) / 0.45F, 0.0F, 1.0F);
          float distNorm = MathHelper.clamp((fallDistance - 5.0F) / 7.0F, 0.0F, 1.0F);
          float targetDrive = Math.max(velNorm, distNorm);
          if (!this.prevHighFallMode) {
            float springSeed = MathHelper.clamp(Math.max(0.0F, this.spring) / 2.4F, 0.0F, 1.0F);
            this.highFallPitchDrive = Math.max(this.highFallPitchDrive, springSeed);
          }

          float step = targetDrive >= this.highFallPitchDrive ? 0.03125F : 0.008333334F;
          this.highFallPitchDrive = moveTowards(this.highFallPitchDrive, targetDrive, step);
        } else {
          this.highFallPitchDrive = moveTowards(this.highFallPitchDrive, 0.0F, 0.06666667F);
        }

        if (airbornePhysics) {
          float jumpRef = Math.abs(this.spring * 11.5F);
          this.jumpTiltCap = Math.max(this.jumpTiltCap, jumpRef);
        } else if (!justLanded) {
          this.jumpTiltCap = MathHelper.lerp(rate(0.3F), this.jumpTiltCap, 0.0F);
        }

        float finTarget = meaningfulFall && this.airTicks >= 2 ? 1.0F : 0.0F;
        float finStep = finTarget > this.finLift ? 0.055555556F : 0.0625F;
        this.finLift = moveTowards(this.finLift, finTarget, finStep);
        float horizontalSpeed = MathHelper.sqrt(vx * vx + vz * vz);
        float walkTarget = onGround && horizontalSpeed > 0.02F ? MathHelper.clamp((horizontalSpeed - 0.02F) / 0.1F, 0.0F, 1.0F) : 0.0F;
        this.walkWeight = MathHelper.lerp(rate(onGround ? 0.24F : 0.36F), this.walkWeight, walkTarget);
        this.walkPhase = this.walkPhase + 0.108F * (1.2F + this.walkWeight * 3.0F);
        if (!this.cameraPrimed) {
          this.prevYaw = yaw;
          this.prevPitch = pitchLook;
          this.cameraPrimed = true;
        }

        float yawDelta = MathHelper.wrapDegrees(yaw - this.prevYaw);
        float pitchDelta = pitchLook - this.prevPitch;
        this.prevYaw = yaw;
        this.prevPitch = pitchLook;
        float yawInput = Math.abs(yawDelta) > 0.9F ? yawDelta : 0.0F;
        float pitchInput = Math.abs(pitchDelta) > 0.9F ? pitchDelta : 0.0F;
        float sensitivity = 0.019F;
        float cameraSpring = 0.14F;
        float camLatTarget = MathHelper.clamp(-yawInput * sensitivity, -1.1F, 1.1F);
        float camVertTarget = MathHelper.clamp(-pitchInput * sensitivity, -1.0F, 1.0F);
        this.camLatSpeed += camLatTarget * cameraSpring * 2.16F;
        this.camVertSpeed += camVertTarget * cameraSpring * 2.16F;
        this.camLatSpeed = this.camLatSpeed - 0.07F * this.camLat * 2.16F;
        this.camVertSpeed = this.camVertSpeed - 0.07F * this.camVert * 2.16F;
        this.camLatSpeed = this.camLatSpeed * (float)Math.pow(0.8399999737739563, 2.1600000858306885);
        this.camVertSpeed = this.camVertSpeed * (float)Math.pow(0.8399999737739563, 2.1600000858306885);
        this.camLat = this.camLat + this.camLatSpeed * 2.16F;
        this.camVert = this.camVert + this.camVertSpeed * 2.16F;
        this.camLat = MathHelper.clamp(this.camLat, -1.1F, 1.1F);
        this.camVert = MathHelper.clamp(this.camVert, -1.0F, 1.0F);
        this.wobbleTime = this.wobbleTime + 0.108F * (1.1F + Math.abs(this.spring) * 0.7F);
        this.prevOnGround = onGround;
        this.prevHighFallMode = meaningfulFall;
      } else {
        this.tickDisabled();
      }
    }

    void tickDisabled() {
      this.prevWeight = this.weight;
      this.prevSpring = this.spring;
      this.prevWobbleTime = this.wobbleTime;
      this.prevLandingPunch = this.landingPunch;
      this.prevLandingPitchVisual = this.landingPitchVisual;
      this.prevFinLift = this.finLift;
      this.prevWalkWeight = this.walkWeight;
      this.prevWalkPhase = this.walkPhase;
      this.prevCamLat = this.camLat;
      this.prevCamVert = this.camVert;
      this.prevHighFallTiltGate = this.highFallTiltGate;
      this.prevHighFallPitchDrive = this.highFallPitchDrive;
      this.prevJumpTiltCap = this.jumpTiltCap;
      this.weight = MathHelper.lerp(rate(0.28F), this.weight, 0.0F);
      this.springSpeed = MathHelper.lerp(rate(0.28F), this.springSpeed, 0.0F);
      this.spring = MathHelper.lerp(rate(0.28F), this.spring, 0.0F);
      this.landingPunch = MathHelper.lerp(rate(0.24F), this.landingPunch, 0.0F);
      this.landingPitchVisual = MathHelper.lerp(rate(0.12F), this.landingPitchVisual, this.landingPunch);
      this.finLift = MathHelper.lerp(rate(0.4F), this.finLift, 0.0F);
      this.walkWeight = MathHelper.lerp(rate(0.36F), this.walkWeight, 0.0F);
      this.walkPhase += 0.108F;
      this.camLatSpeed = MathHelper.lerp(rate(0.35F), this.camLatSpeed, 0.0F);
      this.camVertSpeed = MathHelper.lerp(rate(0.35F), this.camVertSpeed, 0.0F);
      this.camLat = MathHelper.lerp(rate(0.35F), this.camLat, 0.0F);
      this.camVert = MathHelper.lerp(rate(0.35F), this.camVert, 0.0F);
      this.highFallTiltGate = moveTowards(this.highFallTiltGate, 0.0F, 0.06666667F);
      this.highFallPitchDrive = moveTowards(this.highFallPitchDrive, 0.0F, 0.06666667F);
      this.jumpTiltCap = MathHelper.lerp(rate(0.32F), this.jumpTiltCap, 0.0F);
      this.wobbleTime += 0.108F;
      this.airTicks = 0;
      this.prevOnGround = false;
      this.cameraPrimed = false;
      this.prevHighFallMode = false;
    }

    BedrockPufferPhysicsStateMachine.FeedbackPose sample(Arm arm, float partialTicks) {
      float t = MathHelper.clamp(partialTicks, 0.0F, 1.0F);
      float w = MathHelper.clamp(MathHelper.lerp(t, this.prevWeight, this.weight), 0.0F, 1.0F);
      float s = MathHelper.lerp(t, this.prevSpring, this.spring);
      float wt = MathHelper.lerp(t, this.prevWobbleTime, this.wobbleTime);
      float punch = MathHelper.clamp(MathHelper.lerp(t, this.prevLandingPunch, this.landingPunch), 0.0F, 1.0F);
      float landingPitch = smoothStep01(MathHelper.clamp(MathHelper.lerp(t, this.prevLandingPitchVisual, this.landingPitchVisual), 0.0F, 1.0F));
      float fin = MathHelper.clamp(MathHelper.lerp(t, this.prevFinLift, this.finLift), 0.0F, 1.0F);
      fin = smootherStep01(fin);
      float walkW = MathHelper.clamp(MathHelper.lerp(t, this.prevWalkWeight, this.walkWeight), 0.0F, 1.0F);
      float walkT = MathHelper.lerp(t, this.prevWalkPhase, this.walkPhase);
      float camLatNow = MathHelper.lerp(t, this.prevCamLat, this.camLat);
      float camVertNow = MathHelper.lerp(t, this.prevCamVert, this.camVert);
      float wave = (float)Math.sin(wt * 8.2F) * 0.012F * w;
      float walkBob = (float)Math.sin(walkT) * 0.5F * walkW;
      float walkRoll = (float)Math.sin(walkT + 0.75F) * 3.0F * walkW;
      float camLatNorm = MathHelper.clamp(camLatNow / 1.1F, -1.0F, 1.0F);
      float camLatEased = easeInOutSigned(camLatNorm) * 1.1F;
      float camVertNorm = MathHelper.clamp(camVertNow, -1.0F, 1.0F);
      float camVertEased = easeInOutSigned(camVertNorm);
      float armSign = arm == Arm.LEFT ? -1.0F : 1.0F;
      float translateX = camLatEased * 0.24F * w * armSign;
      float translateY = (s * 0.62F - punch * 0.92F) * w + walkBob - camVertEased * 0.2F * w;
      float translateZ = s * 0.26F * w;
      float highFallTiltNow = MathHelper.clamp(MathHelper.lerp(t, this.prevHighFallTiltGate, this.highFallTiltGate), 0.0F, 1.0F);
      float highFallPitchDriveNow = MathHelper.clamp(MathHelper.lerp(t, this.prevHighFallPitchDrive, this.highFallPitchDrive), 0.0F, 1.0F);
      float jumpCapNow = Math.max(0.0F, MathHelper.lerp(t, this.prevJumpTiltCap, this.jumpTiltCap));
      float highFallMul = MathHelper.lerp(highFallTiltNow, 1.0F, 1.22F);
      float fallPitchSource = Math.max(0.0F, s);
      float fallPitchTerm = (fallPitchSource * 11.5F + highFallPitchDriveNow * 5.0F) * highFallMul * w;
      fallPitchTerm *= 1.0F - landingPitch;
      float rawPitch = fallPitchTerm - landingPitch * 30.0F * w - camVertEased * 8.0F * w;
      float pitchCap = Math.max(2.0F, Math.max(8.0F + landingPitch * 15.0F, jumpCapNow));
      float pitch = MathHelper.clamp(rawPitch, -pitchCap, pitchCap);
      float roll = (float)Math.sin(wt * 1.6F) * 1.8F * w + walkRoll + camLatEased * 5.0F * w;
      return new BedrockPufferPhysicsStateMachine.FeedbackPose(translateX, translateY, translateZ, pitch, roll, 1.0F, 1.0F, 1.0F, fin, Math.abs(s) * w);
    }

    private static float rate(float base) {
      float b = MathHelper.clamp(base, 0.0F, 0.999F);
      return 1.0F - (float)Math.pow(1.0F - b, 2.1600000858306885);
    }

    private static float easeInOutSigned(float x) {
      float a = MathHelper.clamp(Math.abs(x), 0.0F, 1.0F);
      float eased = 0.5F - 0.5F * (float)Math.cos(3.141592653589793 * a);
      return Math.signum(x) * eased;
    }

    private static float moveTowards(float current, float target, float step) {
      float s = Math.abs(step);
      return current < target ? Math.min(current + s, target) : Math.max(current - s, target);
    }

    private static float smoothStep01(float t) {
      float x = MathHelper.clamp(t, 0.0F, 1.0F);
      return x * x * (3.0F - 2.0F * x);
    }

    private static float smootherStep01(float t) {
      float x = MathHelper.clamp(t, 0.0F, 1.0F);
      return x * x * x * (x * (x * 6.0F - 15.0F) + 10.0F);
    }
  }

  record FeedbackPose(
    float translateXUnits,
    float translateYUnits,
    float translateZUnits,
    float pitchDeg,
    float rollDeg,
    float scaleX,
    float scaleY,
    float scaleZ,
    float finLift,
    float impactWave
  ) {
    boolean isIdentity() {
      return Math.abs(this.translateXUnits) < 1.0E-4F
        && Math.abs(this.translateYUnits) < 1.0E-4F
        && Math.abs(this.translateZUnits) < 1.0E-4F
        && Math.abs(this.pitchDeg) < 1.0E-4F
        && Math.abs(this.rollDeg) < 1.0E-4F
        && Math.abs(this.scaleX - 1.0F) < 1.0E-4F
        && Math.abs(this.scaleY - 1.0F) < 1.0E-4F
        && Math.abs(this.scaleZ - 1.0F) < 1.0E-4F
        && Math.abs(this.finLift) < 1.0E-4F
        && Math.abs(this.impactWave) < 1.0E-4F;
    }
  }
}
