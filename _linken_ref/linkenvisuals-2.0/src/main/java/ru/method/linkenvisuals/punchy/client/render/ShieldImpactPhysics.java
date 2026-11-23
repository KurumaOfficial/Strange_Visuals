package ru.method.linkenvisuals.punchy.client.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ShieldItem;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.RotationAxis;

public class ShieldImpactPhysics {
  private static final ShieldImpactPhysics INSTANCE = new ShieldImpactPhysics();
  private static final int IMPACT_TICKS = 5;
  private static final float IMPACT_ROT_X = -18.0F;
  private static final float IMPACT_ROT_Z = 4.0F;
  private static final float IMPACT_OFF_Z = -0.12F;
  private static final float IMPACT_OFF_Y = -0.02F;
  private long startTick = -1L;
  private Arm impactArm = Arm.RIGHT;
  private float jitterPhase = 0.0F;

  public ShieldImpactPhysics() {
  }

  public static ShieldImpactPhysics get() {
    return INSTANCE;
  }

  public void trigger(ClientPlayerEntity player) {
    Arm arm = resolveImpactArm(player);
    if (arm != null) {
      this.trigger(arm);
    }
  }

  public void trigger(Arm arm) {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc.world != null) {
      this.startTick = mc.world.getTime();
      this.impactArm = arm;
      this.jitterPhase = (float)(Math.random() * 3.141592653589793 * 2.0);
    }
  }

  public static Arm resolveImpactArm(ClientPlayerEntity player) {
    if (player == null) {
      return null;
    } else {
      Arm arm = player.getMainArm();
      if (player.getOffHandStack().getItem() instanceof ShieldItem) {
        arm = arm == Arm.RIGHT ? Arm.LEFT : Arm.RIGHT;
      } else if (player.getMainHandStack().getItem() instanceof ShieldItem) {
        arm = player.getMainArm();
      } else {
        if (!player.isUsingItem() || !(player.getActiveItem().getItem() instanceof ShieldItem)) {
          return null;
        }

        Hand hand = player.getActiveHand();
        boolean right = player.getMainArm() == Arm.RIGHT;
        if (hand == Hand.MAIN_HAND) {
          arm = right ? Arm.RIGHT : Arm.LEFT;
        } else {
          arm = right ? Arm.LEFT : Arm.RIGHT;
        }
      }

      return arm;
    }
  }

  public void applyTo(MatrixStack poseStack, Arm arm, float partialTicks) {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc.world != null && this.startTick >= 0L && arm == this.impactArm) {
      long now = mc.world.getTime();
      long elapsed = now - this.startTick;
      if (elapsed < 0L) {
        elapsed = 0L;
      }

      if (elapsed < 5L) {
        float t = ((float)elapsed + partialTicks) / 5.0F;
        if (t > 1.0F) {
          t = 1.0F;
        }

        float impact;
        if (t < 0.4F) {
          impact = t / 0.4F;
        } else {
          impact = 1.0F - (t - 0.4F) / 0.6F;
        }

        impact = impact * impact * (3.0F - 2.0F * impact);
        float wobble = 1.0F + 0.05F * (float)Math.sin(this.jitterPhase + t * 3.1415927F * 2.0F);
        float strength = impact * wobble;
        float sign = arm == Arm.LEFT ? -1.0F : 1.0F;
        float rotX = -18.0F * strength;
        float rotZ = 4.0F * strength * sign;
        float offZ = -0.12F * strength;
        float offY = -0.02F * strength;
        poseStack.translate(0.0F, offY, offZ);
        poseStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(rotX));
        poseStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(rotZ));
      }
    }
  }
}
