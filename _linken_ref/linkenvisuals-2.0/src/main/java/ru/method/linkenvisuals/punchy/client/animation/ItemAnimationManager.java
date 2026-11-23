package ru.method.linkenvisuals.punchy.client.animation;

import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.bedrockitems.BedrockItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.modelparts.ModelPartsParticleSystem;
import ru.method.linkenvisuals.punchy.client.render.ToolTuning;
import ru.method.linkenvisuals.punchy.client.state.MovementStateMachine;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public final class ItemAnimationManager {
  private static final EnumMap<Arm, PoseHandler> HANDLERS = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, AnimationClip> ACTIVE_CLIPS = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, String> ACTIVE_TYPES = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, PunchyTuningConfig.CustomAnimationEntry> ACTIVE_ENTRIES = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Boolean> SWIM_SUPPRESSION = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, AnimationClip> IDLE_CLIPS = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Float> IDLE_TIMES = new EnumMap<>(Arm.class);
  private static final EnumMap<Hand, ItemAnimationManager.ForcedAction> FORCED_TYPES = new EnumMap<>(Hand.class);
  private static final EnumMap<Hand, ItemAnimationManager.PersistentAction> PERSISTENT_ACTIONS = new EnumMap<>(Hand.class);
  private static final float ITEM_BLEND_IN_SECONDS = 0.0F;
  private static final float ITEM_BLEND_TRANSITION_SECONDS = 0.4F;
  private static final float ITEM_BLEND_OUT_SECONDS = 3.0F;
  private static final float ITEM_BLEND_OUT_SLOW = 3.6F;
  private static final float ITEM_BASE_DELTA_SECONDS = 0.05F;

  private ItemAnimationManager() {
  }

  public static void forceTypeOnce(Hand hand, String type) {
    forceTypeOnce(hand, type, false);
  }

  public static void forceTypeOnce(Hand hand, String type, boolean immediate) {
    if (type != null && !type.isBlank()) {
      if (hand == null) {
        FORCED_TYPES.put(Hand.MAIN_HAND, new ItemAnimationManager.ForcedAction(type, immediate));
        FORCED_TYPES.put(Hand.OFF_HAND, new ItemAnimationManager.ForcedAction(type, immediate));
        BedrockItemAnimationManager.forceTypeOnce(Hand.MAIN_HAND, type, immediate);
        BedrockItemAnimationManager.forceTypeOnce(Hand.OFF_HAND, type, immediate);
      } else {
        FORCED_TYPES.put(hand, new ItemAnimationManager.ForcedAction(type, immediate));
        BedrockItemAnimationManager.forceTypeOnce(hand, type, immediate);
      }
    }
  }

  public static void setPersistentType(Hand hand, String type, Boolean loopOverride) {
    setPersistentType(hand, type, loopOverride, false);
  }

  public static void setPersistentType(Hand hand, String type, Boolean loopOverride, boolean immediate) {
    if (hand != null && type != null && !type.isBlank()) {
      PERSISTENT_ACTIONS.put(hand, new ItemAnimationManager.PersistentAction(type, loopOverride, immediate));
      BedrockItemAnimationManager.setPersistentType(hand, type, loopOverride, immediate);
    }
  }

  public static void clearPersistentType(Hand hand, String type) {
    if (hand != null) {
      ItemAnimationManager.PersistentAction current = PERSISTENT_ACTIONS.get(hand);
      if (current != null) {
        if (type == null || type.isBlank() || type.equals(current.type)) {
          PERSISTENT_ACTIONS.remove(hand);
          BedrockItemAnimationManager.clearPersistentType(hand, type);
        }
      }
    }
  }

  public static void clearAllPersistentTypes() {
    PERSISTENT_ACTIONS.clear();
    BedrockItemAnimationManager.clearAllPersistentTypes();
  }

  public static boolean isTypeActive(String type) {
    if (type != null && !type.isBlank()) {
      for (Arm arm : Arm.values()) {
        String activeType = ACTIVE_TYPES.get(arm);
        if (type.equals(activeType)) {
          PoseHandler handler = HANDLERS.get(arm);
          if (handler != null && handler.isPlaying()) {
            return true;
          }
        }
      }

      return false;
    } else {
      return false;
    }
  }

  public static boolean isAnyDualHandedActive() {
    for (Arm arm : Arm.values()) {
      PoseHandler handler = HANDLERS.get(arm);
      if (handler != null) {
        if (handler.isPlaying() && handler.isCurrentDualHandedActive()) {
          return true;
        }

        AnimationClip secondary = handler.getSecondaryClip();
        if (secondary != null && PunchyAnimationManager.isDualHandedActive(secondary, handler.getSecondaryTime())) {
          return true;
        }
      }
    }

    return false;
  }

  public static void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      float speed = PunchyAnimationManager.ANIMATION_SPEED;

      for (Arm arm : Arm.values()) {
        SWIM_SUPPRESSION.put(arm, false);
        PoseHandler handler = HANDLERS.computeIfAbsent(arm, key -> new PoseHandler());
        boolean swapTranslationYZ = true;
        boolean javaBlock = false;
        ItemStack stack = resolveStack(client, arm);
        Hand hand = PunchyAnimationManager.getHandForArm(client, arm);
        if (PunchyConfig.isHandBlacklisted(client.player, hand)) {
          FORCED_TYPES.remove(hand);
          PERSISTENT_ACTIONS.remove(hand);
          IDLE_CLIPS.remove(arm);
          IDLE_TIMES.remove(arm);
          if (handler.isPlaying()) {
            logPlaybackOnce(arm, stack, ACTIVE_TYPES.get(arm), ACTIVE_CLIPS.get(arm), ACTIVE_ENTRIES.get(arm), null, false, false, "blacklist_stop");
            handler.setLooping(false);
            handler.stopImmediateWithBlendOut();
          }

          ACTIVE_CLIPS.put(arm, null);
          ACTIVE_TYPES.remove(arm);
          ACTIVE_ENTRIES.remove(arm);
          ModelPartsParticleSystem.resetArm(arm);
        } else {
          if (hasItemSuppression(stack, true)) {
            SWIM_SUPPRESSION.put(arm, true);
          }

          ItemAnimationManager.ActionState desiredState = resolveDesiredState(client, arm, stack);
          String type = desiredState.type;
          AnimationClip desired = resolveDesiredClip(client, arm, stack, type);
          AnimationClip idleClip = resolveDesiredClip(client, arm, stack, "idle");
          float idleTime = updateIdleTime(arm, handler, idleClip, 0.05F, speed);
          PunchyTuningConfig.CustomAnimationEntry entry = resolveEntry(stack, type, client, arm);
          if (entry != null && entry.isJavaBlock != null) {
            javaBlock = entry.isJavaBlock;
          }

          if (entry != null) {
            handler.setLoopSpeedParams(entry.loop_speed_max, entry.loop_speed_ramp);
          } else {
            handler.resetLoopSpeedParams();
          }

          if (entry != null && Boolean.TRUE.equals(entry.disable_swim_animation)) {
            SWIM_SUPPRESSION.put(arm, true);
          }

          handler.setSwapTranslationYZ(swapTranslationYZ);
          handler.setJavaBlock(javaBlock);
          AnimationClip active = ACTIVE_CLIPS.get(arm);
          String activeType = ACTIVE_TYPES.get(arm);
          boolean allowActiveToFinish = active != null
            && handler.isPlaying()
            && handler.getCurrentClip() == active
            && !active.isLoop()
            && !active.isHoldOnLastFrame()
            && !handler.isForceLooping()
            && (desired == null || "idle".equals(type))
            && !"falling".equals(activeType);
          if (allowActiveToFinish) {
            desired = active;
          }

          if (!stack.isOf(Items.FISHING_ROD) && shouldSuppressMeshAnimation(desired)) {
            if (active != null) {
              logPlaybackOnce(arm, stack, activeType, active, ACTIVE_ENTRIES.get(arm), null, false, false, "mesh_suppressed");
              handler.setBlendOutDurationNext(3.0F);
              handler.setBlendOutSlowNext(3.6F);
              handler.setLooping(false);
              handler.stopImmediateWithBlendOut();
              ACTIVE_CLIPS.put(arm, null);
              ACTIVE_TYPES.remove(arm);
            }

            ModelPartsParticleSystem.clearArmAnimationState(arm);
          } else {
            if (desired != active) {
              PunchyTuningConfig.CustomAnimationEntry activeEntry = ACTIVE_ENTRIES.get(arm);
              boolean forceCutFromActive = activeEntry != null && Boolean.TRUE.equals(activeEntry.skip_blend_out);
              if (desired != null) {
                handler.setActiveArm(null);
                boolean loop = desiredState.loopOverride != null ? desiredState.loopOverride : shouldLoop(desired, type);
                handler.setLooping(loop);
                float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(desired);
                boolean hasPrevious = handler.isPlaying() && handler.getCurrentClip() != null;
                boolean isIdleDesired = desired == idleClip;
                boolean skipBlendIn = entry != null && Boolean.TRUE.equals(entry.skip_blend_in);
                if (forceCutFromActive) {
                  skipBlendIn = true;
                }

                if (skipBlendIn) {
                  handler.setBlendInDurationNext(0.0F);
                }

                if (desiredState.immediate) {
                  if (hasPrevious) {
                    if (!skipBlendIn) {
                      handler.setBlendInDurationNext(0.4F);
                    }

                    if (isIdleDesired) {
                      if (skipBlendIn) {
                        handler.playAtTime(desired, speedMultiplier, true, desired.isHoldOnLastFrame(), idleTime);
                      } else {
                        handler.playAtTimeWithBlendFromCurrent(desired, speedMultiplier, desired.isHoldOnLastFrame(), idleTime);
                      }
                    } else if (skipBlendIn) {
                      handler.play(desired, speedMultiplier, true, desired.isHoldOnLastFrame());
                    } else {
                      handler.playWithBlendFromCurrentDynamic(desired, speedMultiplier, desired.isHoldOnLastFrame());
                    }
                  } else {
                    if (!skipBlendIn) {
                      handler.setBlendInDurationNext(0.0F);
                    }

                    if (isIdleDesired) {
                      handler.playAtTime(desired, speedMultiplier, true, desired.isHoldOnLastFrame(), idleTime);
                    } else {
                      handler.play(desired, speedMultiplier, true, desired.isHoldOnLastFrame());
                    }
                  }
                } else {
                  if (!skipBlendIn) {
                    handler.setBlendInDurationNext(hasPrevious ? 0.4F : 0.0F);
                  }

                  if (isIdleDesired) {
                    if (skipBlendIn) {
                      handler.playAtTime(desired, speedMultiplier, true, desired.isHoldOnLastFrame(), idleTime);
                    } else {
                      handler.playAtTimeWithBlendFromCurrent(desired, speedMultiplier, desired.isHoldOnLastFrame(), idleTime);
                    }
                  } else if (skipBlendIn) {
                    handler.play(desired, speedMultiplier, true, desired.isHoldOnLastFrame());
                  } else {
                    handler.playWithBlendFromCurrentDynamic(desired, speedMultiplier, desired.isHoldOnLastFrame());
                  }
                }

                if (!isIdleDesired && (activeType == null || !activeType.equals(type))) {
                  MovementStateMachine.get().triggerActionAnimation(arm);
                }

                ACTIVE_TYPES.put(arm, type);
                ACTIVE_ENTRIES.put(arm, entry);
                logPlaybackOnce(
                  arm,
                  stack,
                  type,
                  desired,
                  entry,
                  PunchyTuningConfig.getMixPreferredOptionForEntry(stack, entry),
                  loop,
                  desiredState.immediate,
                  hasPrevious ? "switch" : "start"
                );
              } else if (active != null) {
                boolean skipBlendOut = activeEntry != null && Boolean.TRUE.equals(activeEntry.skip_blend_out);
                logPlaybackOnce(
                  arm,
                  stack,
                  activeType,
                  active,
                  activeEntry,
                  PunchyTuningConfig.getMixPreferredOptionForEntry(stack, activeEntry),
                  false,
                  false,
                  skipBlendOut ? "stop_skip_blend" : "stop_blend_out"
                );
                if (skipBlendOut) {
                  handler.setBlendOutDurationNext(0.0F);
                } else {
                  handler.setBlendOutDurationNext(3.0F);
                }

                handler.setBlendOutSlowNext(3.6F);
                handler.setLooping(false);
                handler.stopImmediateWithBlendOut();
                ACTIVE_TYPES.remove(arm);
                ACTIVE_ENTRIES.remove(arm);
              }

              ACTIVE_CLIPS.put(arm, desired);
            }

            handler.setMirrorX(arm == Arm.LEFT);
            syncIdleOverlay(handler, arm, idleClip, idleTime, ACTIVE_CLIPS.get(arm));
            handler.tick(0.05F, speed);
            ModelPartsParticleSystem.onHandlerTick(client, arm, handler);
          }
        }
      }
    }
  }

  public static void applyToParts(Arm arm, Map<String, ModelPart> parts, float partialTicks) {
    if (arm != null && parts != null && !parts.isEmpty()) {
      PoseHandler handler = HANDLERS.get(arm);
      if (handler != null) {
        handler.setMirrorX(arm == Arm.LEFT);
        handler.applyTransformations(parts, partialTicks, true);
      }
    }
  }

  private static AnimationClip resolveDesiredClip(MinecraftClient client, Arm arm, ItemStack stack, String type) {
    if (type == null) {
      return null;
    } else if (stack != null && !stack.isEmpty()) {
      PunchyTuningConfig.CustomAnimationEntry entry = resolveEntry(stack, type, client, arm);
      String name = resolveEntryName(entry);
      Hand hand = PunchyAnimationManager.getHandForArm(client, arm);
      String preferredOption = PunchyTuningConfig.getMixPreferredOptionForEntry(stack, entry);
      if (name != null && !name.isBlank()) {
        if (arm != null) {
          String suffix = arm == Arm.LEFT ? "_left" : "_right";
          PunchyAnimationManager.ClipResolution resolution = PunchyAnimationManager.resolveNamedClipWithSource(name + suffix, client, hand, preferredOption);
          if (resolution != null && resolution.clip() != null) {
            logResolutionOnce(arm, stack, type, name + suffix, preferredOption, entry, resolution);
            return resolution.clip();
          }
        }

        PunchyAnimationManager.ClipResolution resolution = PunchyAnimationManager.resolveNamedClipWithSource(name, client, hand, preferredOption);
        if (resolution != null && resolution.clip() != null) {
          logResolutionOnce(arm, stack, type, name, preferredOption, entry, resolution);
          return resolution.clip();
        } else {
          return null;
        }
      } else {
        PunchyAnimationManager.ClipResolution fallback = PunchyAnimationManager.resolveTypeFallbackClipWithSource(type, client, hand, preferredOption);
        if (fallback != null && fallback.clip() != null) {
          logResolutionOnce(arm, stack, type, type, preferredOption, entry, fallback);
          return fallback.clip();
        } else {
          return null;
        }
      }
    } else {
      return null;
    }
  }

  private static void logResolutionOnce(
    Arm arm,
    ItemStack stack,
    String type,
    String clipLookupName,
    String preferredOption,
    PunchyTuningConfig.CustomAnimationEntry entry,
    PunchyAnimationManager.ClipResolution resolution
  ) {
  }

  private static void logPlaybackOnce(
    Arm arm,
    ItemStack stack,
    String type,
    AnimationClip clip,
    PunchyTuningConfig.CustomAnimationEntry entry,
    String preferredOption,
    boolean loop,
    boolean immediate,
    String note
  ) {
  }

  private static float updateIdleTime(Arm arm, PoseHandler handler, AnimationClip idleClip, float baseDeltaSeconds, float speed) {
    if (idleClip == null) {
      IDLE_CLIPS.remove(arm);
      IDLE_TIMES.remove(arm);
      return 0.0F;
    } else {
      AnimationClip previous = IDLE_CLIPS.put(arm, idleClip);
      Float stored = IDLE_TIMES.get(arm);
      float idleTime = stored == null ? 0.0F : stored;
      if (previous != idleClip) {
        idleTime = 0.0F;
      }

      if (handler != null && handler.isPlaying() && handler.getCurrentClip() == idleClip) {
        idleTime = handler.getCurrentTime();
      } else if (handler != null && handler.getSecondaryClip() == idleClip) {
        idleTime = handler.getSecondaryTime();
      } else {
        float delta = baseDeltaSeconds * speed * PunchyAnimationManager.clipSpeedMultiplier(idleClip);
        idleTime = advanceLoopTime(idleClip, idleTime, delta);
      }

      IDLE_TIMES.put(arm, idleTime);
      return idleTime;
    }
  }

  private static void syncIdleOverlay(PoseHandler handler, Arm arm, AnimationClip idleClip, float idleTime, AnimationClip primaryClip) {
    if (handler != null) {
      if (idleClip != null && primaryClip != null && primaryClip != idleClip) {
        if (handler.getSecondaryClip() != idleClip) {
          handler.setSecondaryClipAtTime(idleClip, arm, PunchyAnimationManager.clipSpeedMultiplier(idleClip), idleTime);
        }
      } else {
        if (handler.getSecondaryClip() != null) {
          handler.clearSecondaryClip();
        }
      }
    }
  }

  private static float advanceLoopTime(AnimationClip clip, float time, float delta) {
    if (clip == null) {
      return 0.0F;
    } else {
      float length = clip.getLength();
      if (length <= 0.0F) {
        return 0.0F;
      } else {
        float next = time + delta;
        if (clip.isLoop()) {
          next %= length;
          if (next < 0.0F) {
            next += length;
          }

          return next;
        } else {
          return Math.min(next, length);
        }
      }
    }
  }

  private static ItemAnimationManager.ActionState resolveDesiredState(MinecraftClient client, Arm arm, ItemStack stack) {
    if (client == null || client.player == null) {
      return ItemAnimationManager.ActionState.EMPTY;
    } else if (!shouldAnimateArm(arm)) {
      return ItemAnimationManager.ActionState.EMPTY;
    } else {
      ItemAnimationManager.ForcedAction forced = consumeForcedTypeForArm(client, arm);
      if (forced != null) {
        return new ItemAnimationManager.ActionState(resolveTypeWithFallback(stack, forced.type), null, forced.immediate);
      } else {
        ItemAnimationManager.PersistentAction persistent = getPersistentForArm(client, arm);
        return persistent != null
          ? new ItemAnimationManager.ActionState(resolveTypeWithFallback(stack, persistent.type), persistent.loopOverride, persistent.immediate)
          : new ItemAnimationManager.ActionState(resolveTypeWithFallback(stack, "idle"), null, false);
      }
    }
  }

  private static ItemAnimationManager.ForcedAction consumeForcedTypeForArm(MinecraftClient client, Arm arm) {
    Hand hand = PunchyAnimationManager.getHandForArm(client, arm);
    return FORCED_TYPES.remove(hand);
  }

  private static ItemAnimationManager.PersistentAction getPersistentForArm(MinecraftClient client, Arm arm) {
    Hand hand = PunchyAnimationManager.getHandForArm(client, arm);
    return PERSISTENT_ACTIONS.get(hand);
  }

  private static boolean shouldAnimateArm(Arm arm) {
    return arm != null;
  }

  private static ItemStack resolveStack(MinecraftClient client, Arm arm) {
    if (client != null && client.player != null) {
      boolean mainRight = client.player.getMainArm() == Arm.RIGHT;
      return arm == Arm.RIGHT
        ? (mainRight ? client.player.getMainHandStack() : client.player.getOffHandStack())
        : (mainRight ? client.player.getOffHandStack() : client.player.getMainHandStack());
    } else {
      return ItemStack.EMPTY;
    }
  }

  private static boolean shouldLoop(AnimationClip clip, String type) {
    if (clip == null) {
      return false;
    } else {
      return type == null ? false : "mining".equals(type) || "useItem".equals(type) || "idle".equals(type);
    }
  }

  private static boolean shouldSuppressMeshAnimation(AnimationClip desired) {
    if (desired == null) {
      return false;
    } else if (!desired.hasEffectAny("suppress_mesh_animation")
      && !desired.hasEffectAny("start_mesh_animation")
      && !desired.hasEffectAny("loadstart")
      && !desired.hasEffectAny("load_start")) {
      return false;
    } else {
      AnimationClip poseClip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      if (poseClip != null && poseClip == desired) {
        float time = PunchyAnimationManager.POSE_HANDLER.getCurrentTime();
        float lastSuppress = getLastEffectTime(desired, "suppress_mesh_animation", time);
        float lastStart = Math.max(
          getLastEffectTime(desired, "start_mesh_animation", time),
          Math.max(getLastEffectTime(desired, "loadstart", time), getLastEffectTime(desired, "load_start", time))
        );
        return lastSuppress > lastStart ? true : lastStart < 0.0F;
      } else {
        return false;
      }
    }
  }

  private static float getLastEffectTime(AnimationClip clip, String effect, float time) {
    if (clip != null && effect != null && !effect.isEmpty()) {
      if (clip.hasEffect(effect)) {
        return 1.0F / 0.0F;
      } else {
        float lastTime = -1.0F / 0.0F;

        for (Entry<Float, Set<String>> entry : clip.getTimelineEffectsUpTo(time)) {
          if (entry.getValue().contains(effect)) {
            lastTime = entry.getKey();
          }
        }

        return lastTime;
      }
    } else {
      return -1.0F / 0.0F;
    }
  }

  private static String resolveTypeWithFallback(ItemStack stack, String type) {
    if (type != null && !type.isBlank()) {
      String preferredOption = PunchyTuningConfig.getMixPreferredOptionForStack(stack);
      if (!hasEntry(stack, type) && !PunchyAnimationManager.hasTypeFallbackClip(type, preferredOption)) {
        return "idle".equals(type) || !hasEntry(stack, "idle") && !PunchyAnimationManager.hasTypeFallbackClip("idle", preferredOption) ? null : "idle";
      } else {
        return type;
      }
    } else {
      return null;
    }
  }

  private static PunchyTuningConfig.CustomAnimationEntry resolveEntry(ItemStack stack, String targetType, MinecraftClient client, Arm arm) {
    if (stack != null && !stack.isEmpty() && targetType != null && !targetType.isBlank()) {
      List<PunchyTuningConfig.CustomAnimationEntry> entries = ToolTuning.getCustomItemAnimation(stack);
      if (entries != null && !entries.isEmpty()) {
        String normalizedTarget = normalizeType(targetType);
        PunchyTuningConfig.CustomAnimationEntry bestTriggered = null;
        int bestTriggeredScore = -1;
        PunchyTuningConfig.CustomAnimationEntry bestFallback = null;
        int bestFallbackScore = -1;

        for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
          if (entry != null
            && entry.type != null
            && normalizedTarget.equals(normalizeType(entry.type))
            && (entry.items == null || entry.items.isEmpty() || matchesItemList(stack, entry.items))
            && matchesWorldTriggers(entry, client, arm)) {
            int score = triggerSpecificityScore(entry);
            if (score > 0) {
              if (score > bestTriggeredScore) {
                bestTriggered = entry;
                bestTriggeredScore = score;
              }
            } else if (score > bestFallbackScore) {
              bestFallback = entry;
              bestFallbackScore = score;
            }
          }
        }

        PunchyTuningConfig.CustomAnimationEntry resolved = bestTriggered != null ? bestTriggered : bestFallback;
        logEntrySelectionOnce(arm, stack, targetType, entries, resolved, bestTriggered != null ? "triggered" : "fallback");
        return resolved;
      } else {
        logEntrySelectionOnce(arm, stack, targetType, entries, null, "no_entries");
        return null;
      }
    } else {
      return null;
    }
  }

  private static void logEntrySelectionOnce(
    Arm arm,
    ItemStack stack,
    String targetType,
    List<PunchyTuningConfig.CustomAnimationEntry> entries,
    PunchyTuningConfig.CustomAnimationEntry resolved,
    String reason
  ) {
  }

  private static String resolveEntryName(PunchyTuningConfig.CustomAnimationEntry entry) {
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

  private static boolean hasEntry(ItemStack stack, String targetType) {
    if (stack != null && !stack.isEmpty() && targetType != null && !targetType.isBlank()) {
      List<PunchyTuningConfig.CustomAnimationEntry> entries = ToolTuning.getCustomItemAnimation(stack);
      if (entries != null && !entries.isEmpty()) {
        String normalizedTarget = normalizeType(targetType);

        for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
          if (entry != null && entry.type != null && normalizedTarget.equals(normalizeType(entry.type))) {
            String name = resolveEntryName(entry);
            if (name != null && !name.isBlank()) {
              return true;
            }
          }
        }

        return false;
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private static String normalizeType(String type) {
    return type == null ? "" : type.trim().toLowerCase(Locale.ROOT).replace("_", "").replace("-", "").replace(" ", "");
  }

  public static boolean isSwimSuppressed(Arm arm) {
    return arm == null ? false : Boolean.TRUE.equals(SWIM_SUPPRESSION.get(arm));
  }

  private static boolean hasItemSuppression(ItemStack stack, boolean swim) {
    if (stack != null && !stack.isEmpty()) {
      List<PunchyTuningConfig.CustomAnimationEntry> entries = ToolTuning.getCustomItemAnimation(stack);
      if (entries != null && !entries.isEmpty()) {
        for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
          if (entry != null
            && (entry.items == null || entry.items.isEmpty() || matchesItemList(stack, entry.items))
            && swim
            && Boolean.TRUE.equals(entry.disable_swim_animation)) {
            return true;
          }
        }

        return false;
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private static int triggerSpecificityScore(PunchyTuningConfig.CustomAnimationEntry entry) {
    if (entry == null) {
      return 0;
    } else {
      int score = 0;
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

  private static boolean matchesWorldTriggers(PunchyTuningConfig.CustomAnimationEntry entry, MinecraftClient client, Arm arm) {
    if (entry == null) {
      return false;
    } else if (entry.in_water == null
      && entry.inside_water == null
      && entry.block_detection == null
      && entry.weather_detection == null
      && entry.time_detection == null
      && entry.biome_detection == null) {
      return true;
    } else if (client != null && client.player != null) {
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

  private record ActionState(String type, Boolean loopOverride, boolean immediate) {
    private static final ItemAnimationManager.ActionState EMPTY = new ItemAnimationManager.ActionState(null, null, false);
  }

  private record ForcedAction(String type, boolean immediate) {
  }

  private record PersistentAction(String type, Boolean loopOverride, boolean immediate) {
  }
}
