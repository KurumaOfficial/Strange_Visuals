package ru.method.linkenvisuals.punchy.client.state;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Arm;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;

public final class MudStateMachine {
  private static final float MUD_GAIN_PER_TICK = 0.02F;
  private static float mudAmount = 0.0F;
  private static Arm mudArm = Arm.RIGHT;

  public MudStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      if (PunchyConfig.enableMud()) {
        boolean inWater = client.player.isTouchingWater() || client.player.isSubmergedInWater();
        boolean miningMud = MiningActionTracker.isMiningActive() && MiningActionTracker.isMiningMud() && !client.player.isSpectator();
        if (miningMud) {
          mudArm = client.player.getMainArm();
          mudAmount = Math.min(1.0F, mudAmount + 0.02F);
        } else if (mudAmount > 0.0F && inWater) {
          mudAmount = 0.0F;
        }
      }
    }
  }

  public static int getStageForArm(Arm arm) {
    if (arm == null || arm != mudArm) {
      return 0;
    } else if (mudAmount <= 0.0F) {
      return 0;
    } else if (mudAmount < 0.34F) {
      return 1;
    } else {
      return mudAmount < 0.67F ? 2 : 3;
    }
  }

  public static boolean hasMud() {
    return mudAmount > 0.0F;
  }

  public static float getMudAmount() {
    return mudAmount;
  }
}
