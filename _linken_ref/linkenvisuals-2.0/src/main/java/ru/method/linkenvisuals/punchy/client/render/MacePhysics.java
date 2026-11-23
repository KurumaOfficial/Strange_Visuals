package ru.method.linkenvisuals.punchy.client.render;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.MaceItem;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.joml.Matrix4f;

public class MacePhysics {
  private static final MacePhysics INSTANCE = new MacePhysics();
  private static final float FALL_THRESHOLD = -0.15F;
  private static final float TARGET_PITCH_UP = -50.0F;
  private static final float BLEND_SPEED = 0.25F;
  private static final double MIN_FALL_DIST = 5.0;
  private float pitch;
  private float prevPitch;
  private float targetPitch;
  private double fallStartY = 0.0 / 0.0;

  public MacePhysics() {
  }

  public static MacePhysics get() {
    return INSTANCE;
  }

  public void tick(ClientPlayerEntity player) {
    this.prevPitch = this.pitch;
    if (player == null) {
      this.pitch = 0.0F;
      this.targetPitch = 0.0F;
      this.fallStartY = 0.0 / 0.0;
    } else {
      boolean falling = player.getVelocity().y < -0.15000000596046448 && !player.isOnGround() && !player.hasNoGravity();
      if (falling) {
        if (Double.isNaN(this.fallStartY)) {
          this.fallStartY = player.getY();
        }
      } else {
        this.fallStartY = 0.0 / 0.0;
      }

      double currentFallDist = Double.isNaN(this.fallStartY) ? 0.0 : this.fallStartY - player.getY();
      double distToGround = this.getDistanceToGround(player);
      double totalPotentialFall = currentFallDist + distToGround;
      boolean holdingMace = this.isHoldingMace(player);
      if (holdingMace && falling && totalPotentialFall > 5.0) {
        this.targetPitch = -50.0F;
      } else {
        this.targetPitch = 0.0F;
      }

      this.pitch = MathHelper.lerp(0.25F, this.pitch, this.targetPitch);
    }
  }

  private double getDistanceToGround(ClientPlayerEntity player) {
    Vec3d start = player.getPos();
    Vec3d end = start.add(0.0, -20.0, 0.0);
    BlockHitResult result = player.getWorld().raycast(new RaycastContext(start, end, ShapeType.COLLIDER, FluidHandling.NONE, player));
    return result.getType() == Type.MISS ? 20.0 : start.y - result.getPos().y;
  }

  public void applyTo(MatrixStack poseStack, ClientPlayerEntity player, Arm arm, float partialTicks) {
    float interpolatedPitch = MathHelper.lerp(partialTicks, this.prevPitch, this.pitch);
    if (player != null && !(Math.abs(interpolatedPitch) < 0.01F)) {
      if (this.isArmHoldingMace(player, arm)) {
        poseStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(interpolatedPitch));
      }
    }
  }

  public void applyTo(Matrix4f matrix, ClientPlayerEntity player, Arm arm, float partialTicks) {
    float interpolatedPitch = MathHelper.lerp(partialTicks, this.prevPitch, this.pitch);
    if (player != null && !(Math.abs(interpolatedPitch) < 0.01F)) {
      if (this.isArmHoldingMace(player, arm)) {
        matrix.rotateX((float)Math.toRadians(interpolatedPitch));
      }
    }
  }

  private boolean isHoldingMace(ClientPlayerEntity player) {
    return player.getMainHandStack().getItem() instanceof MaceItem || player.getOffHandStack().getItem() instanceof MaceItem;
  }

  private boolean isArmHoldingMace(ClientPlayerEntity player, Arm arm) {
    boolean mainRight = player.getMainArm() == Arm.RIGHT;
    Hand hand = arm == Arm.RIGHT == mainRight ? Hand.MAIN_HAND : Hand.OFF_HAND;
    return player.getStackInHand(hand).getItem() instanceof MaceItem;
  }
}
