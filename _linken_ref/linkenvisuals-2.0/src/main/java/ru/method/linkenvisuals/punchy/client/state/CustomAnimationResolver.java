package ru.method.linkenvisuals.punchy.client.state;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.state.property.Property;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import org.joml.Vector3f;
import ru.method.linkenvisuals.punchy.client.animation.ItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.animation.data.BoneTrack;
import ru.method.linkenvisuals.punchy.client.animation.data.Keyframe;
import ru.method.linkenvisuals.punchy.client.render.ToolTuning;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

final class CustomAnimationResolver {
  private static final String EFFECT_BLEND_FROM_CURRENT_ORIGIN = "blend_from_current_origin";
  private static final String EFFECT_REBASE_BLEND_IN = "rebase_blend_in";
  static final float WALK_ON_WATER_ACTION_REBASE_SPEED = 0.95F;

  private CustomAnimationResolver() {
  }

  static PunchyTuningConfig.CustomAnimationEntry findEntry(ItemStack stack, String targetType) {
    List<PunchyTuningConfig.CustomAnimationEntry> matches = findEntries(stack, targetType, true);
    return matches.isEmpty() ? null : matches.get(0);
  }

  static PunchyTuningConfig.CustomAnimationEntry findEntry(ItemStack stack, String targetType, boolean includeDefaults) {
    List<PunchyTuningConfig.CustomAnimationEntry> matches = findEntries(stack, targetType, includeDefaults);
    return matches.isEmpty() ? null : matches.get(0);
  }

  static PunchyTuningConfig.CustomAnimationEntry findInteractionEntry(ItemStack stack, BlockState blockState) {
    if (stack == null) {
      return null;
    } else {
      List<PunchyTuningConfig.CustomAnimationEntry> entries = ToolTuning.getCustomAnimation(stack);
      if (entries != null && !entries.isEmpty()) {
        String normalizedTarget = normalizeType("interaction");

        for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
          if (entry != null
            && entry.type != null
            && normalizedTarget.equals(normalizeType(entry.type))
            && matchesWorldTriggers(entry)
            && matchesInteractionBlocks(entry.items, blockState, entry.blockState)) {
            return entry;
          }
        }

        return null;
      } else {
        return null;
      }
    }
  }

  static List<PunchyTuningConfig.CustomAnimationEntry> findEntries(ItemStack stack, String targetType) {
    return findEntries(stack, targetType, true);
  }

  static List<PunchyTuningConfig.CustomAnimationEntry> findEntries(ItemStack stack, String targetType, boolean includeDefaults) {
    if (stack != null && targetType != null && !targetType.isBlank()) {
      List<PunchyTuningConfig.CustomAnimationEntry> entries = includeDefaults
        ? ToolTuning.getCustomAnimation(stack)
        : ToolTuning.getCustomAnimationWithoutDefaults(stack);
      if (entries != null && !entries.isEmpty()) {
        String normalizedTarget = normalizeType(targetType);
        List<PunchyTuningConfig.CustomAnimationEntry> matches = new ArrayList<>();

        for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
          if (entry != null
            && entry.type != null
            && normalizedTarget.equals(normalizeType(entry.type))
            && (entry.items == null || entry.items.isEmpty() || matchesItemList(stack, entry.items))
            && matchesWorldTriggers(entry)) {
            matches.add(entry);
          }
        }

        if (matches.size() > 1) {
          matches.sort((a, b) -> Integer.compare(entrySpecificityScore(b), entrySpecificityScore(a)));
        }

        return matches;
      } else {
        return List.of();
      }
    } else {
      return List.of();
    }
  }

  static PunchyTuningConfig.BetterCombatEntry findBetterCombatEntry(ItemStack stack, String targetType) {
    List<PunchyTuningConfig.BetterCombatEntry> matches = findBetterCombatEntries(stack, targetType);
    return matches.isEmpty() ? null : matches.get(0);
  }

  static List<PunchyTuningConfig.BetterCombatEntry> findBetterCombatEntries(ItemStack stack, String targetType) {
    if (stack != null && targetType != null && !targetType.isBlank()) {
      List<PunchyTuningConfig.BetterCombatEntry> entries = ToolTuning.getBetterCombat(stack);
      if (entries != null && !entries.isEmpty()) {
        String normalizedTarget = normalizeType(targetType);
        List<PunchyTuningConfig.BetterCombatEntry> matches = new ArrayList<>();

        for (PunchyTuningConfig.BetterCombatEntry entry : entries) {
          if (entry != null && entry.type != null && normalizedTarget.equals(normalizeType(entry.type))) {
            matches.add(entry);
          }
        }

        return matches;
      } else {
        return List.of();
      }
    } else {
      return List.of();
    }
  }

  static List<String> resolveBetterCombatComboNames(PunchyTuningConfig.BetterCombatEntry entry) {
    List<String> names = new ArrayList<>(6);
    if (entry == null) {
      return names;
    } else {
      addIfPresent(names, entry.attack_1);
      addIfPresent(names, entry.attack_2);
      addIfPresent(names, entry.attack_3);
      addIfPresent(names, entry.attack_4);
      addIfPresent(names, entry.attack_5);
      addIfPresent(names, entry.attack_6);
      return names;
    }
  }

  static List<String> resolveComboNames(PunchyTuningConfig.CustomAnimationEntry entry) {
    List<String> names = new ArrayList<>(3);
    if (entry == null) {
      return names;
    } else {
      addIfPresent(names, entry.var_1);
      addIfPresent(names, entry.var_2);
      addIfPresent(names, entry.var_3);
      if (names.isEmpty()) {
        addIfPresent(names, entry.name);
      }

      return names;
    }
  }

  static String resolveSingleName(PunchyTuningConfig.CustomAnimationEntry entry) {
    if (entry == null) {
      return null;
    } else if (entry.animation != null && !entry.animation.isBlank()) {
      return entry.animation.trim();
    } else if (entry.name != null && !entry.name.isBlank()) {
      return entry.name.trim();
    } else {
      return entry.var_1 != null && !entry.var_1.isBlank() ? entry.var_1.trim() : null;
    }
  }

  static String resolveInteractionName(PunchyTuningConfig.CustomAnimationEntry entry) {
    if (entry == null) {
      return null;
    } else {
      return entry.animation != null && !entry.animation.isBlank() ? entry.animation.trim() : resolveSingleName(entry);
    }
  }

  static String resolveStartName(PunchyTuningConfig.CustomAnimationEntry entry) {
    if (entry == null) {
      return null;
    } else {
      return entry.start != null && !entry.start.isBlank() ? entry.start.trim() : resolveSingleName(entry);
    }
  }

  static String resolveLoopingName(PunchyTuningConfig.CustomAnimationEntry entry) {
    if (entry == null) {
      return null;
    } else if (entry.looping != null && !entry.looping.isBlank()) {
      return entry.looping.trim();
    } else {
      return entry.keep_looping != null && !entry.keep_looping.isBlank() ? entry.keep_looping.trim() : resolveSingleName(entry);
    }
  }

  static String resolveEndName(PunchyTuningConfig.CustomAnimationEntry entry) {
    if (entry == null) {
      return null;
    } else {
      return entry.end != null && !entry.end.isBlank() ? entry.end.trim() : resolveSingleName(entry);
    }
  }

  static boolean isInteractionEntry(PunchyTuningConfig.CustomAnimationEntry entry) {
    return entry != null && entry.type != null && "interaction".equalsIgnoreCase(entry.type.trim());
  }

  static String resolveCriticalName(PunchyTuningConfig.CustomAnimationEntry entry) {
    if (entry == null) {
      return null;
    } else {
      return entry.critical_hit != null && !entry.critical_hit.isBlank() ? entry.critical_hit.trim() : null;
    }
  }

  static void applyLoopSpeed(PunchyTuningConfig.CustomAnimationEntry entry) {
    if (entry == null) {
      PunchyAnimationManager.POSE_HANDLER.resetLoopSpeedParams();
    } else {
      PunchyAnimationManager.POSE_HANDLER.setLoopSpeedParams(entry.loop_speed_max, entry.loop_speed_ramp);
    }
  }

  static boolean shouldStopImmediately(PunchyTuningConfig.CustomAnimationEntry entry) {
    return entry != null && Boolean.TRUE.equals(entry.stop_immediate);
  }

  static boolean shouldSkipBlendIn(PunchyTuningConfig.CustomAnimationEntry entry) {
    return entry != null && Boolean.TRUE.equals(entry.skip_blend_in);
  }

  static boolean shouldSkipBlendOut(PunchyTuningConfig.CustomAnimationEntry entry) {
    return entry != null && Boolean.TRUE.equals(entry.skip_blend_out);
  }

  static boolean shouldSkipHandEquip(PunchyTuningConfig.CustomAnimationEntry entry) {
    return entry != null && Boolean.TRUE.equals(entry.skip_hand_equip);
  }

  static boolean shouldSkipBlendInOnIdlePose() {
    return !PunchyAnimationManager.POSE_HANDLER.isPlaying() && !PunchyAnimationManager.POSE_HANDLER.isBlendOutActive();
  }

  static boolean shouldBlendFromCurrentOrigin(PunchyTuningConfig.CustomAnimationEntry entry, AnimationClip clip) {
    return entry != null && Boolean.TRUE.equals(entry.blend_from_current_origin)
      ? true
      : clip != null && (clip.hasEffectAny("blend_from_current_origin") || clip.hasEffectAny("rebase_blend_in") || shouldAutoBlendFromWalkOnWater());
  }

  static boolean shouldAutoBlendFromWalkOnWater() {
    return ItemAnimationManager.isTypeActive("walk_on_water_v2")
      && PunchyAnimationManager.POSE_HANDLER.getCurrentClip() != null
      && (PunchyAnimationManager.POSE_HANDLER.isPlaying() || PunchyAnimationManager.POSE_HANDLER.isBlendOutActive());
  }

  static void playConfiguredClip(
    AnimationClip clip, PunchyTuningConfig.CustomAnimationEntry entry, float speedMultiplier, boolean skipBlendIn, boolean holdOnLastFrame
  ) {
    if (clip != null) {
      if (shouldBlendFromCurrentOrigin(entry, clip)) {
        float startTime = resolveBlendFromCurrentOriginStartTime(clip);
        if (shouldAutoBlendFromWalkOnWater()) {
          PunchyAnimationManager.POSE_HANDLER.setRebaseReturnSpeedNext(0.95F);
        }

        PunchyAnimationManager.POSE_HANDLER.playAtTimeRebasedFromCurrentReturnToOrigin(clip, speedMultiplier, holdOnLastFrame, startTime);
      } else {
        boolean effectiveSkipBlendIn = skipBlendIn || shouldSkipBlendInOnIdlePose();
        PunchyAnimationManager.POSE_HANDLER.play(clip, speedMultiplier, effectiveSkipBlendIn, holdOnLastFrame);
      }
    }
  }

  static CustomAnimationResolver.ClipLookup resolveNamedOrTypeFallback(
    ItemStack stack, String targetType, PunchyTuningConfig.CustomAnimationEntry entry, MinecraftClient client, Hand hand
  ) {
    if (targetType != null && !targetType.isBlank()) {
      boolean globalHandEquipType = isGlobalHandEquipType(targetType);
      String preferredOption = PunchyTuningConfig.getMixPreferredOptionForType(stack, targetType);
      if (globalHandEquipType && (preferredOption == null || preferredOption.isBlank())) {
        preferredOption = PunchyTuningConfig.getGlobalMixPriorityOptionId();
      }

      if (globalHandEquipType) {
        String explicitName = resolveSingleName(entry);
        if (explicitName != null && !explicitName.isBlank()) {
          PunchyAnimationManager.ClipResolution explicitResolution = PunchyAnimationManager.resolveNamedClipWithSource(
            explicitName, client, hand, preferredOption
          );
          if (explicitResolution != null && explicitResolution.clip() != null && optionMatchesPreferred(explicitResolution.optionId(), preferredOption)) {
            return new CustomAnimationResolver.ClipLookup(explicitResolution.clip(), entry, explicitName, false);
          }
        }

        PunchyAnimationManager.ClipResolution fallbackResolution = PunchyAnimationManager.resolveTypeFallbackClipWithSource(
          targetType, client, hand, preferredOption
        );
        return fallbackResolution != null && fallbackResolution.clip() != null
          ? new CustomAnimationResolver.ClipLookup(fallbackResolution.clip(), null, fallbackResolution.clip().getName(), true)
          : new CustomAnimationResolver.ClipLookup(null, null, explicitName, false);
      } else {
        PunchyTuningConfig.CustomAnimationEntry effectiveEntry = entry;
        if (entry != null && preferredOption != null && !preferredOption.isBlank()) {
          String entryOption = entry.mix_pack_option;
          if (entryOption != null && !entryOption.isBlank()) {
            String normalizedEntryOption = entryOption.trim().toLowerCase(Locale.ROOT);
            String normalizedPreferred = preferredOption.trim().toLowerCase(Locale.ROOT);
            if (!normalizedPreferred.equals(normalizedEntryOption) && PunchyTuningConfig.isMixCompatOption(normalizedEntryOption)) {
              effectiveEntry = null;
            }
          }
        }

        if (effectiveEntry != null) {
          String entryOption = effectiveEntry.mix_pack_option;
          if (entryOption != null && !entryOption.isBlank()) {
            preferredOption = entryOption.trim().toLowerCase(Locale.ROOT);
          }
        }

        if (preferredOption == null || preferredOption.isBlank()) {
          preferredOption = PunchyTuningConfig.getMixPreferredOptionForEntry(stack, effectiveEntry);
        }

        String resolvedName = resolveSingleName(effectiveEntry);
        AnimationClip clip = null;
        if (resolvedName != null && !resolvedName.isBlank()) {
          clip = PunchyAnimationManager.resolveNamedClip(resolvedName, client, hand, preferredOption);
        }

        if (clip != null) {
          return new CustomAnimationResolver.ClipLookup(clip, effectiveEntry, resolvedName, false);
        } else {
          PunchyAnimationManager.ClipResolution resolution = PunchyAnimationManager.resolveTypeFallbackClipWithSource(targetType, client, hand, preferredOption);
          return resolution != null && resolution.clip() != null
            ? new CustomAnimationResolver.ClipLookup(resolution.clip(), effectiveEntry, resolution.clip().getName(), true)
            : new CustomAnimationResolver.ClipLookup(null, effectiveEntry, resolvedName, false);
        }
      }
    } else {
      return new CustomAnimationResolver.ClipLookup(null, entry, null, false);
    }
  }

  static CustomAnimationResolver.ClipLookup resolveNamedOrTypeFallback(ItemStack stack, String targetType, MinecraftClient client, Hand hand) {
    return resolveNamedOrTypeFallback(stack, targetType, findEntry(stack, targetType), client, hand);
  }

  static void applySkipBlendOut(PunchyTuningConfig.CustomAnimationEntry entry) {
    if (shouldSkipBlendOut(entry)) {
      PunchyAnimationManager.POSE_HANDLER.setBlendOutDurationNext(0.0F);
    }
  }

  private static float resolveBlendFromCurrentOriginStartTime(AnimationClip clip) {
    if (clip == null) {
      return 0.0F;
    } else {
      float firstActiveTime = 1.0F / 0.0F;

      for (BoneTrack track : clip.getTracks().values()) {
        if (track != null) {
          for (Keyframe keyframe : track.getKeyframes()) {
            if (keyframe != null) {
              float time = keyframe.timeStamp();
              if (!(time <= 0.0F) && !isNeutralKeyframe(keyframe)) {
                firstActiveTime = Math.min(firstActiveTime, time);
                break;
              }
            }
          }
        }
      }

      return !Float.isFinite(firstActiveTime) ? 0.0F : Math.max(0.0F, Math.min(firstActiveTime, clip.getLength()));
    }
  }

  private static boolean isNeutralKeyframe(Keyframe keyframe) {
    return isZeroVector(keyframe.position()) && isZeroVector(keyframe.rotationEuler()) && isIdentityScale(keyframe.scale());
  }

  private static boolean isZeroVector(Vector3f vector) {
    return vector == null || Math.abs(vector.x) < 1.0E-4F && Math.abs(vector.y) < 1.0E-4F && Math.abs(vector.z) < 1.0E-4F;
  }

  private static boolean isIdentityScale(Vector3f vector) {
    return vector == null || Math.abs(vector.x - 1.0F) < 1.0E-4F && Math.abs(vector.y - 1.0F) < 1.0E-4F && Math.abs(vector.z - 1.0F) < 1.0E-4F;
  }

  private static void addIfPresent(List<String> names, String value) {
    if (value != null) {
      String trimmed = value.trim();
      if (!trimmed.isEmpty()) {
        names.add(trimmed);
      }
    }
  }

  private static String normalizeType(String type) {
    if (type == null) {
      return "";
    } else {
      String normalized = type.trim().toLowerCase(Locale.ROOT).replace("_", "").replace("-", "").replace(" ", "");
      return !"miningv2".equals(normalized) && !"mining".equals(normalized) ? normalized : "mining";
    }
  }

  private static boolean isGlobalHandEquipType(String type) {
    return false;
  }

  private static boolean optionMatchesPreferred(String resolvedOption, String preferredOption) {
    return resolvedOption != null && !resolvedOption.isBlank() && preferredOption != null && !preferredOption.isBlank()
      ? resolvedOption.trim().equalsIgnoreCase(preferredOption.trim())
      : false;
  }

  private static boolean matchesInteractionBlocks(List<String> blocks, BlockState state, JsonObject requiredState) {
    if (blocks != null && !blocks.isEmpty()) {
      if (state == null) {
        return false;
      } else {
        Identifier blockId = Registries.BLOCK.getId(state.getBlock());
        if (blockId == null) {
          return false;
        } else {
          String current = blockId.toString();

          for (String entry : blocks) {
            if (entry != null) {
              String trimmed = entry.trim();
              if (!trimmed.isEmpty()) {
                Identifier parsed = Identifier.tryParse(trimmed);
                if (parsed != null && current.equals(parsed.toString())) {
                  return matchesBlockState(state, requiredState);
                }
              }
            }
          }

          return false;
        }
      }
    } else {
      return matchesBlockState(state, requiredState);
    }
  }

  private static boolean matchesBlockState(BlockState state, JsonObject required) {
    if (required == null || required.isEmpty()) {
      return true;
    } else if (state == null) {
      return false;
    } else {
      for (Entry<String, JsonElement> entry : required.entrySet()) {
        String key = entry.getKey();
        if (key != null && !key.isBlank()) {
          Property<?> property = findProperty(state, key.trim());
          if (property == null) {
            return false;
          }

          JsonElement desiredElement = entry.getValue();
          if (desiredElement == null || !desiredElement.isJsonPrimitive()) {
            return false;
          }

          String desired = desiredElement.getAsString();
          if (desired == null) {
            return false;
          }

          String actual = String.valueOf(state.get(property));
          if (!desired.trim().equalsIgnoreCase(actual)) {
            return false;
          }
        }
      }

      return true;
    }
  }

  private static Property<?> findProperty(BlockState state, String name) {
    for (Property<?> property : state.getProperties()) {
      if (property.getName().equalsIgnoreCase(name)) {
        return property;
      }
    }

    return null;
  }

  private static int triggerSpecificityScore(PunchyTuningConfig.CustomAnimationEntry entry) {
    if (entry == null) {
      return 0;
    } else {
      int score = 0;
      if (entry.items != null && !entry.items.isEmpty()) {
        score += 100;
      }

      if (entry.in_water != null) {
        score++;
      }

      if (entry.inside_water != null) {
        score++;
      }

      if (entry.block_detection != null) {
        score++;
      }

      if (entry.weather_detection != null) {
        score++;
      }

      if (entry.time_detection != null) {
        score++;
      }

      if (entry.biome_detection != null) {
        score++;
      }

      return score;
    }
  }

  private static int entrySpecificityScore(PunchyTuningConfig.CustomAnimationEntry entry) {
    return triggerSpecificityScore(entry);
  }

  private static boolean matchesWorldTriggers(PunchyTuningConfig.CustomAnimationEntry entry) {
    if (entry == null) {
      return false;
    } else if (entry.in_water == null
      && entry.inside_water == null
      && entry.block_detection == null
      && entry.weather_detection == null
      && entry.time_detection == null
      && entry.biome_detection == null) {
      return true;
    } else {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client != null && client.player != null) {
        ClientPlayerEntity player = client.player;
        World level = client.world;
        if (level == null) {
          return false;
        } else {
          if (entry.in_water != null) {
            boolean inWater = isInWaterContact(level, player);
            if (entry.in_water != inWater) {
              return false;
            }
          }

          if (entry.inside_water != null) {
            boolean inside = player.isSubmergedIn(FluidTags.WATER);
            if (entry.inside_water != inside) {
              return false;
            }
          }

          if (entry.weather_detection != null && !matchesWeather(entry.weather_detection, level)) {
            return false;
          } else if (entry.time_detection != null && !matchesTime(entry.time_detection, level)) {
            return false;
          } else {
            return entry.block_detection != null && !matchesBlock(entry.block_detection, level, player.getBlockPos())
              ? false
              : entry.biome_detection == null || matchesBiome(entry.biome_detection, level, player.getBlockPos());
          }
        }
      } else {
        return false;
      }
    }
  }

  private static boolean isInWaterContact(World level, PlayerEntity player) {
    if (level != null && player != null) {
      if (!player.isTouchingWater() && !player.isSubmergedIn(FluidTags.WATER)) {
        double x = player.getX();
        double y = player.getY();
        double z = player.getZ();
        double[] ys = new double[]{y + 0.05, y + 0.6, y + 1.1};
        double[] xs = new double[]{x, x - 0.3, x + 0.3};
        double[] zs = new double[]{z, z - 0.3, z + 0.3};

        for (double sampleY : ys) {
          for (double sampleX : xs) {
            for (double sampleZ : zs) {
              if (level.getFluidState(BlockPos.ofFloored(sampleX, sampleY, sampleZ)).isIn(FluidTags.WATER)) {
                return true;
              }
            }
          }
        }

        return false;
      } else {
        return true;
      }
    } else {
      return false;
    }
  }

  private static boolean matchesWeather(PunchyTuningConfig.WeatherDetection weather, World level) {
    if (weather != null && level != null) {
      boolean raining = level.isRaining();
      boolean thundering = level.isThundering();
      if (weather.raining != null && weather.raining != raining) {
        return false;
      } else if (weather.thundering != null && weather.thundering != thundering) {
        return false;
      } else {
        if (weather.clear != null) {
          boolean clear = !raining && !thundering;
          if (weather.clear != clear) {
            return false;
          }
        }

        return true;
      }
    } else {
      return true;
    }
  }

  private static boolean matchesTime(PunchyTuningConfig.TimeDetection time, World level) {
    if (time != null && level != null) {
      int min = time.min != null ? time.min : -1;
      int max = time.max != null ? time.max : -1;
      if (time.range != null && time.range.size() >= 2) {
        min = time.range.get(0);
        max = time.range.get(1);
      }

      if (min < 0 && max < 0) {
        return true;
      } else {
        int dayTime = (int)(level.getTimeOfDay() % 24000L);
        if (min < 0) {
          return dayTime <= max;
        } else if (max < 0) {
          return dayTime >= min;
        } else {
          return min <= max ? dayTime >= min && dayTime <= max : dayTime >= min || dayTime <= max;
        }
      }
    } else {
      return true;
    }
  }

  private static boolean matchesBlock(PunchyTuningConfig.BlockDetection block, World level, BlockPos origin) {
    if (block != null && level != null && origin != null) {
      List<String> targets = block.blocks;
      if ((targets == null || targets.isEmpty()) && block.block != null) {
        targets = List.of(block.block);
      }

      if (targets != null && !targets.isEmpty()) {
        int radius = block.radius != null ? Math.max(0, block.radius) : 0;
        int offX = block.offsetX != null ? block.offsetX : 0;
        int offY = block.offsetY != null ? block.offsetY : 0;
        int offZ = block.offsetZ != null ? block.offsetZ : 0;
        BlockPos center = origin.add(offX, offY, offZ);
        if (radius == 0) {
          return matchesBlockList(level.getBlockState(center), targets);
        } else {
          Mutable cursor = new Mutable();

          for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -radius; dy <= radius; dy++) {
              for (int dz = -radius; dz <= radius; dz++) {
                cursor.set(center.getX() + dx, center.getY() + dy, center.getZ() + dz);
                if (matchesBlockList(level.getBlockState(cursor), targets)) {
                  return true;
                }
              }
            }
          }

          return false;
        }
      } else {
        return true;
      }
    } else {
      return true;
    }
  }

  private static boolean matchesBiome(PunchyTuningConfig.BiomeDetection biome, World level, BlockPos origin) {
    if (biome != null && level != null && origin != null) {
      List<String> targets = biome.biomes;
      if ((targets == null || targets.isEmpty()) && biome.biome != null) {
        targets = List.of(biome.biome);
      }

      if (targets != null && !targets.isEmpty()) {
        int radius = biome.radius != null ? Math.max(0, biome.radius) : 0;
        int offX = biome.offsetX != null ? biome.offsetX : 0;
        int offY = biome.offsetY != null ? biome.offsetY : 0;
        int offZ = biome.offsetZ != null ? biome.offsetZ : 0;
        BlockPos center = origin.add(offX, offY, offZ);
        if (radius == 0) {
          return matchesBiomeList(level, center, targets);
        } else {
          Mutable cursor = new Mutable();

          for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -radius; dy <= radius; dy++) {
              for (int dz = -radius; dz <= radius; dz++) {
                cursor.set(center.getX() + dx, center.getY() + dy, center.getZ() + dz);
                if (matchesBiomeList(level, cursor, targets)) {
                  return true;
                }
              }
            }
          }

          return false;
        }
      } else {
        return true;
      }
    } else {
      return true;
    }
  }

  private static boolean matchesBiomeList(World level, BlockPos pos, List<String> targets) {
    if (level != null && pos != null && targets != null && !targets.isEmpty()) {
      RegistryEntry<Biome> holder = level.getBiome(pos);

      for (String entry : targets) {
        if (entry != null && !entry.isBlank()) {
          String trimmed = entry.trim();
          if (trimmed.startsWith("#")) {
            Identifier tagId = Identifier.tryParse(trimmed.substring(1));
            if (tagId != null) {
              TagKey<Biome> tag = TagKey.of(RegistryKeys.BIOME, tagId);
              if (holder.isIn(tag)) {
                return true;
              }
            }
          } else {
            Identifier parsed = Identifier.tryParse(trimmed);
            if (parsed != null) {
              RegistryKey<Biome> key = RegistryKey.of(RegistryKeys.BIOME, parsed);
              if (holder.matchesKey(key)) {
                return true;
              }
            }
          }
        }
      }

      return false;
    } else {
      return false;
    }
  }

  private static boolean matchesBlockList(BlockState state, List<String> targets) {
    if (state != null && targets != null && !targets.isEmpty()) {
      Identifier id = Registries.BLOCK.getId(state.getBlock());
      String current = id == null ? null : id.toString();

      for (String entry : targets) {
        if (entry != null && !entry.isBlank()) {
          String trimmed = entry.trim();
          if (trimmed.startsWith("#")) {
            Identifier tagId = Identifier.tryParse(trimmed.substring(1));
            if (tagId != null) {
              TagKey<Block> tag = TagKey.of(RegistryKeys.BLOCK, tagId);
              if (state.isIn(tag)) {
                return true;
              }
            }
          } else {
            Identifier parsed = Identifier.tryParse(trimmed);
            if (parsed != null && current != null && current.equals(parsed.toString())) {
              return true;
            }
          }
        }
      }

      return false;
    } else {
      return false;
    }
  }

  private static boolean matchesItemList(ItemStack stack, List<String> items) {
    if (stack != null && !stack.isEmpty() && items != null && !items.isEmpty()) {
      Identifier itemId = Registries.ITEM.getId(stack.getItem());
      if (itemId == null) {
        return false;
      } else {
        String current = itemId.toString();

        for (String entry : items) {
          if (entry != null && !entry.isBlank()) {
            String trimmed = entry.trim();
            if (trimmed.startsWith("#")) {
              Identifier tagId = Identifier.tryParse(trimmed.substring(1));
              if (tagId != null) {
                TagKey<Item> tag = TagKey.of(RegistryKeys.ITEM, tagId);
                if (stack.isIn(tag)) {
                  return true;
                }
              }
            } else {
              Identifier parsed = Identifier.tryParse(trimmed);
              if (parsed != null && current.equals(parsed.toString())) {
                return true;
              }
            }
          }
        }

        return false;
      }
    } else {
      return false;
    }
  }

  record ClipLookup(AnimationClip clip, PunchyTuningConfig.CustomAnimationEntry entry, String resolvedName, boolean usedTypeFallback) {
  }
}
