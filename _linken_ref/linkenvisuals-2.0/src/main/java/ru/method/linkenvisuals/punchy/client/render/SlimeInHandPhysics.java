package ru.method.linkenvisuals.punchy.client.render;

import java.util.EnumMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import org.joml.Quaternionf;

public final class SlimeInHandPhysics {
  private static final SlimeInHandPhysics INSTANCE = new SlimeInHandPhysics();
  private static final float STIFFNESS = 192.375F;
  private static final float DAMPING = 32.90625F;
  private static final float JUMP_IMPULSE = -1.8F;
  private static final float LAND_IMPULSE = -9.6F;
  private static final float FALL_STRETCH_MAX = 0.6F;
  private static final float FALL_SPEED_MAX = 0.6F;
  private static final float FALL_DISTANCE_MAX = 6.0F;
  private static final float RISE_SQUASH_MAX = 0.45F;
  private static final float RISE_SPEED_MAX = 0.6F;
  private static final float MAX_DEFORM = 0.9F;
  private static final float XZ_COMP = 0.5F;
  private long lastUpdateTime = System.nanoTime();
  private float frameDt;
  private boolean frameOnGround;
  private boolean frameNoGravity;
  private float frameDeltaY;
  private float frameFallDistance;
  private boolean frameJumpPressed;
  private boolean frameValid;
  private long frameId;
  private final EnumMap<Hand, SlimeInHandPhysics.State> states = new EnumMap<>(Hand.class);

  public static SlimeInHandPhysics get() {
    return INSTANCE;
  }

  private SlimeInHandPhysics() {
  }

  public void updateFrame(ClientPlayerEntity player) {
    if (player == null) {
      this.reset();
    } else {
      long now = System.nanoTime();
      float dt = (float)(now - this.lastUpdateTime) / 1.0E9F;
      this.lastUpdateTime = now;
      if (!(dt <= 0.0F)) {
        if (dt > 0.1F) {
          dt = 0.1F;
        }

        this.frameDt = dt;
        this.frameOnGround = player.isOnGround();
        this.frameNoGravity = player.hasNoGravity();
        this.frameDeltaY = (float)player.getVelocity().y;
        this.frameFallDistance = (float)player.fallDistance;
        this.frameJumpPressed = MinecraftClient.getInstance().options.jumpKey.isPressed();
        this.frameValid = true;
        this.frameId++;
      }
    }
  }

  public void applySlimeBall(MatrixStack poseStack, Hand hand, float partialTicks) {
    if (poseStack != null && hand != null) {
      float value = this.sampleDeform(hand, partialTicks);
      if (!(Math.abs(value) < 1.0E-4F)) {
        float scaleV = verticalScaleForDeform(value);
        float scaleH = horizontalScaleForDeform(value);
        applyCameraAlignedScale(poseStack, scaleH, scaleV);
      }
    }
  }

  public void applySlimeBlock(MatrixStack poseStack, Hand hand, float partialTicks) {
    if (poseStack != null && hand != null) {
      float value = this.sampleDeform(hand, partialTicks);
      if (!(Math.abs(value) < 1.0E-4F)) {
        float scaleV = verticalScaleForDeform(value);
        float scaleH = horizontalScaleForDeform(value);
        poseStack.translate(0.0F, -0.5F, 0.0F);
        applyCameraAlignedScale(poseStack, scaleH, scaleV);
        poseStack.translate(0.0F, 0.5F, 0.0F);
      }
    }
  }

  public float sampleSlimeBlockDeform(Hand hand, float partialTicks) {
    return this.sampleDeform(hand, partialTicks);
  }

  public static float horizontalScaleForDeform(float value) {
    return 1.0F - value * 0.5F;
  }

  public static float verticalScaleForDeform(float value) {
    return 1.0F + value;
  }

  private float sampleDeform(Hand hand, float partialTicks) {
    if (hand == null) {
      return 0.0F;
    } else if (!this.frameValid) {
      return 0.0F;
    } else {
      SlimeInHandPhysics.State state = this.states.computeIfAbsent(hand, key -> new SlimeInHandPhysics.State());
      if (state.lastFrameId != this.frameId) {
        state.update(this.frameDt, this.frameOnGround, this.frameNoGravity, this.frameDeltaY, this.frameFallDistance, this.frameJumpPressed);
        state.lastFrameId = this.frameId;
      }

      return MathHelper.lerp(partialTicks, state.prevValue, state.value);
    }
  }

  private void reset() {
    this.lastUpdateTime = System.nanoTime();
    this.frameValid = false;
    this.frameId = 0L;
    this.states.clear();
  }

  public void resetHand(Hand hand) {
    if (hand != null) {
      SlimeInHandPhysics.State state = this.states.get(hand);
      if (state != null) {
        state.reset();
      }
    }
  }

  private static void applyCameraAlignedScale(MatrixStack poseStack, float xzScale, float yScale) {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc != null && mc.gameRenderer != null && mc.gameRenderer.getCamera() != null) {
      Quaternionf camRot = mc.gameRenderer.getCamera().getRotation();
      if (camRot == null) {
        poseStack.scale(xzScale, yScale, xzScale);
      } else {
        poseStack.multiply(camRot);
        poseStack.scale(xzScale, yScale, xzScale);
        poseStack.multiply(new Quaternionf(camRot).invert());
      }
    } else {
      poseStack.scale(xzScale, yScale, xzScale);
    }
  }

  private static final class State {
    float value;
    float velocity;
    float prevValue;
    float lastFallSpeed;
    float lastFallDistance;
    boolean prevOnGround = true;
    long lastFrameId = -1L;

    private State() {
    }

    void reset() {
      this.value = 0.0F;
      this.velocity = 0.0F;
      this.prevValue = 0.0F;
      this.lastFallSpeed = 0.0F;
      this.lastFallDistance = 0.0F;
      this.prevOnGround = true;
      this.lastFrameId = -1L;
    }

    void update(float dt, boolean onGround, boolean noGravity, float deltaY, float fallDistance, boolean jumpPressed) {
      this.prevValue = this.value;
      if (this.prevOnGround && !onGround) {
        float impulse = jumpPressed ? -1.8F : -1.17F;
        this.velocity += impulse;
      } else if (!this.prevOnGround && onGround) {
        float impactFactor = Math.max(
          MathHelper.clamp(this.lastFallDistance / 6.0F, 0.0F, 1.0F), MathHelper.clamp(this.lastFallSpeed / 0.6F, 0.0F, 1.0F)
        );
        this.velocity += -9.6F * (0.6F + 0.7F * impactFactor);
        this.lastFallSpeed = 0.0F;
        this.lastFallDistance = 0.0F;
      }

      this.prevOnGround = onGround;
      float target = 0.0F;
      if (!onGround && !noGravity) {
        if (deltaY < -0.001F) {
          float fallSpeed = MathHelper.clamp(-deltaY, 0.0F, 0.6F);
          float speedFactor = fallSpeed / 0.6F;
          float distanceFactor = MathHelper.clamp(fallDistance / 6.0F, 0.0F, 1.0F);
          target = 0.6F * Math.max(speedFactor, distanceFactor);
          this.lastFallSpeed = Math.max(this.lastFallSpeed, fallSpeed);
          this.lastFallDistance = Math.max(this.lastFallDistance, fallDistance);
        } else if (deltaY > 0.001F) {
          float riseSpeed = MathHelper.clamp(deltaY, 0.0F, 0.6F);
          float speedFactor = riseSpeed / 0.6F;
          target = -0.45F * speedFactor;
        }
      }

      float accel = -192.375F * (this.value - target) - 32.90625F * this.velocity;
      this.velocity += accel * dt;
      this.value = this.value + this.velocity * dt;
      this.value = MathHelper.clamp(this.value, -0.9F, 0.9F);
      if (Math.abs(this.value) < 1.0E-4F && Math.abs(this.velocity) < 1.0E-4F && target == 0.0F) {
        this.value = 0.0F;
        this.velocity = 0.0F;
      }
    }
  }
}
