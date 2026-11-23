package ru.method.linkenvisuals.punchy.client.state;

import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;

public final class SweatStateMachine {
  private static final TagKey<Biome> DESERT_BIOME_TAG = TagKey.of(RegistryKeys.BIOME, Identifier.of("minecraft", "is_desert"));
  private static final int STAGE_COUNT = 4;
  private static final int STAGE_TICKS = 5;
  private static final int FADE_TICKS = 40;
  private static int stage = 0;
  private static float stageProgress = 0.0F;
  private static float fadeAlpha = 0.0F;
  private static boolean active = false;
  private static boolean fadingOut = false;
  private static boolean wetActive = false;
  private static boolean wetAnimate = false;
  private static int fadeTicks = 0;
  private static int fadeOutTicks = 0;
  private static int ticks;
  private static boolean suppressInWater = false;

  public SweatStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      if (!PunchyConfig.enableSweat()) {
        reset();
      } else {
        suppressInWater = client.player.isSubmergedIn(FluidTags.WATER);
        if (!wetActive) {
          boolean inDesert = isInDesert(client);
          if (!inDesert) {
            if (active) {
              if (!fadingOut) {
                fadingOut = true;
                fadeOutTicks = 40;
              }

              if (fadeOutTicks > 0) {
                fadeOutTicks--;
                fadeAlpha = MathHelper.clamp(fadeOutTicks / 40.0F, 0.0F, 1.0F);
              } else {
                reset();
              }
            }
          } else {
            if (fadingOut) {
              fadingOut = false;
              fadeTicks = MathHelper.clamp((int)(fadeAlpha * 40.0F), 0, 40);
            }

            if (!active) {
              active = true;
              fadeTicks = 0;
            }

            if (fadeTicks < 40) {
              fadeTicks++;
              fadeAlpha = MathHelper.clamp(fadeTicks / 40.0F, 0.0F, 1.0F);
              stage = 1;
              stageProgress = 0.0F;
            } else {
              ticks++;
              fadeAlpha = 1.0F;
              int frame = ticks / 5 % 4;
              stage = frame + 1;
              stageProgress = ticks % 5 / 5.0F;
            }
          }
        } else if (fadeTicks < 40) {
          fadeTicks++;
          fadeAlpha = MathHelper.clamp(fadeTicks / 40.0F, 0.0F, 1.0F);
          stage = 1;
          stageProgress = 0.0F;
        } else {
          fadeAlpha = 1.0F;
          if (wetAnimate) {
            ticks++;
            int frame = ticks / 5 % 4;
            stage = frame + 1;
            stageProgress = ticks % 5 / 5.0F;
          } else {
            stage = 1;
            stageProgress = 0.0F;
          }
        }
      }
    }
  }

  public static int getStage() {
    return stage;
  }

  public static float getStageProgress() {
    return stageProgress;
  }

  public static float getFadeAlpha() {
    return suppressInWater ? 0.0F : fadeAlpha;
  }

  public static void startWet(boolean animateAfterFade) {
    if (wetActive) {
      wetAnimate = animateAfterFade;
    } else {
      wetActive = true;
      wetAnimate = animateAfterFade;
      active = true;
      fadingOut = false;
      fadeTicks = 0;
      fadeOutTicks = 0;
      fadeAlpha = 0.0F;
      ticks = 0;
      stage = 1;
      stageProgress = 0.0F;
    }
  }

  public static void startWet() {
    startWet(true);
  }

  public static void stopWet() {
    if (wetActive) {
      wetActive = false;
      wetAnimate = false;
      reset();
    }
  }

  private static void reset() {
    ticks = 0;
    stage = 0;
    stageProgress = 0.0F;
    fadeAlpha = 0.0F;
    active = false;
    fadeTicks = 0;
    fadingOut = false;
    fadeOutTicks = 0;
    wetActive = false;
    wetAnimate = false;
    suppressInWater = false;
  }

  private static boolean isInDesert(MinecraftClient client) {
    World level = client.player.getWorld();
    if (level == null) {
      return false;
    } else {
      BlockPos pos = client.player.getBlockPos();
      RegistryEntry<Biome> holder = level.getBiome(pos);
      if (holder.isIn(DESERT_BIOME_TAG)) {
        return true;
      } else {
        String biomeName = String.valueOf(holder).toLowerCase(Locale.ROOT);
        return biomeName.contains("desert");
      }
    }
  }
}
