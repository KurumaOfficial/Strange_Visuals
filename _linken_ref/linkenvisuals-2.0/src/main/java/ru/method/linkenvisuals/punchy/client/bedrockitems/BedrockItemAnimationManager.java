package ru.method.linkenvisuals.punchy.client.bedrockitems;

import java.lang.reflect.Method;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import net.minecraft.item.consume.UseAction;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.text.Text;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import ru.method.linkenvisuals.punchy.client.animation.PoseHandler;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.modelparts.ModelPartsParticleSystem;
import ru.method.linkenvisuals.punchy.client.state.AttackActionTracker;
import ru.method.linkenvisuals.punchy.client.state.ConsumeStateMachine;
import ru.method.linkenvisuals.punchy.client.state.HandEquipStateMachine;
import ru.method.linkenvisuals.punchy.client.state.MovementStateMachine;
import ru.method.linkenvisuals.punchy.client.state.SpearStateMachine;
import ru.method.linkenvisuals.punchy.client.state.UseItemStateMachine;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public final class BedrockItemAnimationManager {
  private static final EnumMap<Arm, PoseHandler> HANDLERS = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, AnimationClip> ACTIVE_CLIPS = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, String> ACTIVE_TYPES = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, PunchyTuningConfig.CustomAnimationEntry> ACTIVE_ENTRIES = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, PunchyTuningConfig.CustomAnimationEntry> CLIP_ENTRIES = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, PunchyTuningConfig.CustomAnimationEntry> KEEP_LOOP_ACTIVE_ENTRY = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, String> KEEP_LOOP_ACTIVE_NAME = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Boolean> LAST_PLAYING = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Boolean> SWIM_SUPPRESSION = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Integer> RAIN_GRACE_TICKS = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Integer> INSIDE_WATER_GRACE_TICKS = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Integer> KEEP_LOOP_FALSE_GRACE_TICKS_MAP = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Boolean> ANIM_MIRROR = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, String> LAST_STACK_KEY = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, AnimationClip> IDLE_CLIPS = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Float> IDLE_TIMES = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Long> LAST_ATTACK_TRIGGER_EPOCH = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Long> LAST_VISUAL_USE_ITEM_EPOCH = new EnumMap<>(Arm.class);
  private static final EnumMap<Hand, BedrockItemAnimationManager.ForcedAction> FORCED_TYPES = new EnumMap<>(Hand.class);
  private static final EnumMap<Hand, BedrockItemAnimationManager.PersistentAction> PERSISTENT_ACTIONS = new EnumMap<>(Hand.class);
  private static final float ITEM_BLEND_IN_SECONDS = 0.0F;
  private static final float ITEM_BLEND_TRANSITION_SECONDS = 0.4F;
  private static final float ITEM_KEEP_LOOP_BLEND_SECONDS = 0.55F;
  private static final float ITEM_IDLE_BLEND_SECONDS = 0.6F;
  private static final float ITEM_TRIGGER_BLEND_OUT_SECONDS = 1.0F;
  private static final float ITEM_INSPECT_BLEND_IN_SECONDS = 0.0F;
  private static final float ITEM_INSPECT_BLEND_OUT_SECONDS = 0.18F;
  private static final float ITEM_INSPECT_BLEND_OUT_SLOW = 1.0F;
  private static final int RAIN_FALSE_GRACE_TICKS = 100;
  private static final float ITEM_BLEND_OUT_SECONDS = 3.0F;
  private static final float ITEM_BLEND_OUT_SLOW = 3.6F;
  private static final float ITEM_BASE_DELTA_SECONDS = 0.05F;
  private static final int INSIDE_WATER_FALSE_GRACE_TICKS = 4;
  private static final int KEEP_LOOP_FALSE_GRACE_TICKS = 6;
  private static final String TYPE_USE_DRINK = "useDrink";
  private static final String TYPE_USE_EAT = "useEat";

  private BedrockItemAnimationManager() {
  }

  public static void forceTypeOnce(Hand hand, String type, boolean immediate) {
    if (type != null && !type.isBlank()) {
      if (hand == null) {
        putForcedType(Hand.MAIN_HAND, type, immediate);
        putForcedType(Hand.OFF_HAND, type, immediate);
      } else {
        putForcedType(hand, type, immediate);
      }
    }
  }

  public static void setPersistentType(Hand hand, String type, Boolean loopOverride, boolean immediate) {
    if (hand != null && type != null && !type.isBlank()) {
      PERSISTENT_ACTIONS.put(hand, new BedrockItemAnimationManager.PersistentAction(type, loopOverride, immediate));
    }
  }

  public static void clearPersistentType(Hand hand, String type) {
    if (hand != null) {
      BedrockItemAnimationManager.PersistentAction current = PERSISTENT_ACTIONS.get(hand);
      if (current != null) {
        if (type == null || type.isBlank() || type.equals(current.type)) {
          PERSISTENT_ACTIONS.remove(hand);
        }
      }
    }
  }

  public static void clearAllPersistentTypes() {
    PERSISTENT_ACTIONS.clear();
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
      for (Arm arm : Arm.values()) {
        SWIM_SUPPRESSION.put(arm, false);
        RAIN_GRACE_TICKS.putIfAbsent(arm, 0);
        INSIDE_WATER_GRACE_TICKS.putIfAbsent(arm, 0);
        KEEP_LOOP_FALSE_GRACE_TICKS_MAP.putIfAbsent(arm, 0);
        ANIM_MIRROR.putIfAbsent(arm, false);
        PoseHandler handler = HANDLERS.computeIfAbsent(arm, key -> new PoseHandler());
        boolean swapTranslationYZ = false;
        boolean javaBlock = false;
        handler.setSwapTranslationYZ(swapTranslationYZ);
        handler.setJavaBlock(javaBlock);
        boolean wasPlaying = Boolean.TRUE.equals(LAST_PLAYING.get(arm));
        ItemStack stack = resolveStack(client, arm);
        Hand hand = PunchyAnimationManager.getHandForArm(client, arm);
        if (!stack.isEmpty() && !PunchyConfig.isHandBlacklisted(client.player, hand)) {
          if (BedrockItemSystem.get().isBlockedByCustomName(stack)) {
            stopHandler(handler, arm);
            CLIP_ENTRIES.remove(arm);
            KEEP_LOOP_ACTIVE_ENTRY.remove(arm);
            KEEP_LOOP_ACTIVE_NAME.remove(arm);
            LAST_STACK_KEY.remove(arm);
            LAST_ATTACK_TRIGGER_EPOCH.remove(arm);
            ModelPartsParticleSystem.clearArmAnimationState(arm);
          } else {
            BedrockItemDefinition def = BedrockItemSystem.get().resolveDefinition(stack);
            String currentKey = getStackKey(stack, def);
            String lastKey = LAST_STACK_KEY.get(arm);
            if (currentKey != null && !currentKey.equals(lastKey)) {
              stopHandler(handler, arm);
              ACTIVE_CLIPS.put(arm, null);
              ACTIVE_TYPES.remove(arm);
              ACTIVE_ENTRIES.remove(arm);
              CLIP_ENTRIES.remove(arm);
              KEEP_LOOP_ACTIVE_ENTRY.remove(arm);
              KEEP_LOOP_ACTIVE_NAME.remove(arm);
              ModelPartsParticleSystem.resetArm(arm);
            }

            LAST_STACK_KEY.put(arm, currentKey);
            if (def == null) {
              stopHandler(handler, arm);
              CLIP_ENTRIES.remove(arm);
              KEEP_LOOP_ACTIVE_ENTRY.remove(arm);
              KEEP_LOOP_ACTIVE_NAME.remove(arm);
              ModelPartsParticleSystem.clearArmAnimationState(arm);
            } else {
              if (hasItemSuppression(def, stack, true)) {
                SWIM_SUPPRESSION.put(arm, true);
              }

              BedrockItemAnimationManager.ActionState desiredState = resolveDesiredState(client, arm, stack);
              String type = desiredState.type;
              PunchyTuningConfig.CustomAnimationEntry entry = resolveEntry(def, stack, type, client, arm);
              PunchyTuningConfig.CustomAnimationEntry idleEntry = resolveEntry(def, stack, "idle", client, arm);
              AnimationClip idleClip = resolveDesiredClip(def, idleEntry, arm, null);
              if (entry == null && idleEntry != null && !"idle".equals(type)) {
                entry = idleEntry;
                type = "idle";
              }

              String keepLoopOverride = null;
              if (entry != null) {
                PunchyTuningConfig.CustomAnimationEntry activeKeepEntry = KEEP_LOOP_ACTIVE_ENTRY.get(arm);
                String activeKeepName = KEEP_LOOP_ACTIVE_NAME.get(arm);
                if (activeKeepEntry == entry && activeKeepName != null && !activeKeepName.isBlank() && matchesWorldTriggersStable(entry, client, arm)) {
                  keepLoopOverride = activeKeepName;
                } else {
                  KEEP_LOOP_ACTIVE_ENTRY.remove(arm);
                  KEEP_LOOP_ACTIVE_NAME.remove(arm);
                }
              } else {
                KEEP_LOOP_ACTIVE_ENTRY.remove(arm);
                KEEP_LOOP_ACTIVE_NAME.remove(arm);
              }

              AnimationClip desired = resolveDesiredClip(def, entry, arm, keepLoopOverride);
              if (desired == null && idleClip != null && !"idle".equals(type)) {
                entry = idleEntry;
                type = "idle";
                desired = idleClip;
              }

              if (desired == null && entry != null) {
                if (idleClip != null) {
                  entry = idleEntry;
                  type = "idle";
                  desired = idleClip;
                } else if (handler.isPlaying() && handler.getCurrentClip() != null && ACTIVE_TYPES.get(arm) != null && ACTIVE_TYPES.get(arm).equals(type)) {
                  desired = handler.getCurrentClip();
                  type = ACTIVE_TYPES.getOrDefault(arm, type);
                  PunchyTuningConfig.CustomAnimationEntry activeEntry = CLIP_ENTRIES.get(arm);
                  if (activeEntry != null) {
                    entry = activeEntry;
                  }
                }
              }

              boolean mirrorAnim = false;
              if (arm == Arm.LEFT && desired != null) {
                String name = desired.getName();
                if (name != null && name.endsWith("_left")) {
                  mirrorAnim = true;
                }
              }

              ANIM_MIRROR.put(arm, mirrorAnim);
              AnimationClip active = ACTIVE_CLIPS.get(arm);
              String activeType = ACTIVE_TYPES.get(arm);
              PunchyTuningConfig.CustomAnimationEntry previousActiveEntry = ACTIVE_ENTRIES.get(arm);
              PunchyTuningConfig.CustomAnimationEntry clipEntry = CLIP_ENTRIES.get(arm);
              if (active != null
                && clipEntry != null
                && clipEntry.keep_looping != null
                && !clipEntry.keep_looping.isBlank()
                && !handler.isPlaying()
                && matchesWorldTriggersStable(clipEntry, client, arm)) {
                AnimationClip introClip = resolveDesiredClip(def, clipEntry, arm, null);
                boolean introEnded = isEndedClipForEntry(def, active, clipEntry, arm) || introClip != null && active == introClip;
                if (introEnded) {
                  String transitionType = activeType != null ? activeType : type;
                  if (startKeepLoopTransition(def, handler, arm, transitionType, clipEntry, clipEntry.keep_looping.trim(), handler.getCurrentTime())) {
                    handler.tick(0.05F, 1.0F);
                    ModelPartsParticleSystem.onHandlerTick(client, arm, handler);
                    LAST_PLAYING.put(arm, handler.isPlaying());
                    continue;
                  }
                }
              }

              float idleTime = updateIdleTime(arm, handler, idleClip, 0.05F);
              boolean triggerInvalid = active != null
                && handler.isPlaying()
                && handler.getCurrentClip() == active
                && clipEntry != null
                && !matchesWorldTriggersStable(clipEntry, client, arm);
              if (triggerInvalid) {
                KEEP_LOOP_ACTIVE_ENTRY.remove(arm);
                KEEP_LOOP_ACTIVE_NAME.remove(arm);
                if (idleClip == null) {
                  handler.setLooping(false);
                  boolean skipBlendOut = Boolean.TRUE.equals(clipEntry.skip_blend_out);
                  handler.setBlendOutDurationNext(skipBlendOut ? 0.0F : 1.0F);
                  handler.stopImmediateWithBlendOut();
                  ACTIVE_CLIPS.put(arm, null);
                  ACTIVE_TYPES.remove(arm);
                  ACTIVE_ENTRIES.remove(arm);
                  CLIP_ENTRIES.remove(arm);
                  AnimationClip var51 = null;
                  activeType = null;
                  ModelPartsParticleSystem.clearArmAnimationState(arm);
                  LAST_PLAYING.put(arm, handler.isPlaying());
                  continue;
                }

                desired = idleClip;
                entry = idleEntry;
                type = "idle";
              }

              boolean consumeFinishLock = ConsumeStateMachine.isEquipBlockedByConsumeAnimation();
              boolean transitioningToWaterState = entry != null
                && (Boolean.TRUE.equals(entry.inside_water) || Boolean.TRUE.equals(entry.in_water))
                && desired != null
                && desired != active;
              boolean allowActiveToFinish = !triggerInvalid
                && active != null
                && handler.isPlaying()
                && handler.getCurrentClip() == active
                && !active.isLoop()
                && !active.isHoldOnLastFrame()
                && !handler.isForceLooping()
                && (desired == null || "idle".equals(type))
                && !"falling".equals(activeType)
                && !transitioningToWaterState
                && (!isConsumeType(activeType) || consumeFinishLock);
              boolean preserveHoldOnLastFrameDuringFalling = !triggerInvalid
                && active != null
                && handler.getCurrentClip() == active
                && active.isHoldOnLastFrame()
                && "falling".equals(type)
                && !"falling".equals(activeType)
                && !transitioningToWaterState;
              if (allowActiveToFinish) {
                desired = active;
                if (activeType != null) {
                  type = activeType;
                }

                PunchyTuningConfig.CustomAnimationEntry activeEntry = CLIP_ENTRIES.get(arm);
                if (activeEntry != null) {
                  entry = activeEntry;
                }
              }

              if (preserveHoldOnLastFrameDuringFalling) {
                desired = active;
                if (activeType != null) {
                  type = activeType;
                }

                PunchyTuningConfig.CustomAnimationEntry activeEntry = CLIP_ENTRIES.get(arm);
                if (activeEntry != null) {
                  entry = activeEntry;
                }
              }

              boolean repeatConsumeWhileHolding = desired != null
                && desired == active
                && isConsumeType(type)
                && !handler.isPlaying()
                && !handler.isBlendOutActive();
              if (repeatConsumeWhileHolding) {
                active = null;
                ACTIVE_CLIPS.put(arm, null);
              }

              if (active == null && desired != null && !desiredState.immediate && handler.isBlendOutActive() && handler.getCurrentClip() != null) {
                handler.tick(0.05F, 1.0F);
                ModelPartsParticleSystem.onHandlerTick(client, arm, handler);
                LAST_PLAYING.put(arm, handler.isPlaying());
              } else {
                ACTIVE_ENTRIES.put(arm, entry);
                if (entry != null) {
                  if (entry.isJavaBlock != null) {
                    javaBlock = entry.isJavaBlock;
                  }

                  handler.setLoopSpeedParams(entry.loop_speed_max, entry.loop_speed_ramp);
                } else {
                  handler.resetLoopSpeedParams();
                }

                handler.setSwapTranslationYZ(swapTranslationYZ);
                handler.setJavaBlock(javaBlock);
                if (entry != null && Boolean.TRUE.equals(entry.disable_swim_animation)) {
                  SWIM_SUPPRESSION.put(arm, true);
                }

                boolean restartVisualForcedUseItem = shouldRestartVisualForcedUseItem(arm, type, desired);
                if (restartVisualForcedUseItem) {
                  active = null;
                  ACTIVE_CLIPS.put(arm, null);
                }

                boolean typeChanged = !Objects.equals(activeType, type);
                if (desired == active && typeChanged) {
                  ACTIVE_TYPES.put(arm, type);
                  CLIP_ENTRIES.put(arm, entry);
                  ACTIVE_CLIPS.put(arm, desired);
                } else if (desired != active || typeChanged) {
                  PunchyTuningConfig.CustomAnimationEntry activeEntry = previousActiveEntry != null ? previousActiveEntry : CLIP_ENTRIES.get(arm);
                  boolean forceCutFromActive = activeEntry != null && Boolean.TRUE.equals(activeEntry.skip_blend_out);
                  boolean forceCutToDesired = entry != null && Boolean.TRUE.equals(entry.skip_blend_in);
                  boolean hardCut = forceCutFromActive || forceCutToDesired;
                  if (desired != null) {
                    boolean inspectTransition = "inspect".equals(type);
                    if (hardCut && (handler.isPlaying() || handler.isBlendOutActive())) {
                      handler.resetImmediate();
                    }

                    handler.setActiveArm(null);
                    boolean loop = desiredState.loopOverride != null ? desiredState.loopOverride : shouldLoop(type);
                    if (entry != null && entry.keep_looping != null && !entry.keep_looping.isBlank()) {
                      loop = false;
                    }

                    if (keepLoopOverride != null) {
                      loop = true;
                    }

                    handler.setLooping(loop);
                    boolean hasPrevious = handler.isPlaying() && handler.getCurrentClip() != null;
                    boolean isIdleDesired = desired == idleClip;
                    float speedMultiplier = 1.0F;
                    boolean blendFromCurrentOrigin = shouldBlendFromCurrentOrigin(entry);
                    boolean skipBlendIn = entry != null && Boolean.TRUE.equals(entry.skip_blend_in);
                    if (forceCutFromActive || forceCutToDesired) {
                      skipBlendIn = true;
                    }

                    if (skipBlendIn) {
                      handler.setBlendInDurationNext(0.0F);
                    }

                    if (desiredState.immediate) {
                      if (!hasPrevious) {
                        if (!skipBlendIn) {
                          float blend = inspectTransition ? 0.0F : 0.0F;
                          if (isIdleDesired && wasPlaying) {
                            blend = 0.6F;
                          }

                          handler.setBlendInDurationNext(blend);
                        }

                        if (isIdleDesired) {
                          handler.playAtTime(desired, speedMultiplier, true, desired.isHoldOnLastFrame(), idleTime);
                        } else if (blendFromCurrentOrigin && wasPlaying) {
                          handler.setBlendInEasingNext(PoseHandler.BlendInEasing.STRONG_OUT_BACK);
                          handler.playAtTimeRebasedFromCurrentReturnToOrigin(desired, speedMultiplier, desired.isHoldOnLastFrame(), 0.0F);
                        } else {
                          handler.play(desired, speedMultiplier, true, desired.isHoldOnLastFrame());
                        }
                      } else {
                        if (!skipBlendIn) {
                          handler.setBlendInDurationNext(inspectTransition ? 0.0F : (isIdleDesired && "idle".equals(activeType) ? 0.6F : 0.4F));
                        }

                        if (isIdleDesired) {
                          if (skipBlendIn) {
                            handler.playAtTime(desired, speedMultiplier, true, desired.isHoldOnLastFrame(), idleTime);
                          } else if (blendFromCurrentOrigin) {
                            handler.setBlendInEasingNext(PoseHandler.BlendInEasing.STRONG_OUT_BACK);
                            handler.playAtTimeRebasedFromCurrentReturnToOrigin(desired, speedMultiplier, desired.isHoldOnLastFrame(), idleTime);
                          } else {
                            handler.playAtTime(desired, speedMultiplier, true, desired.isHoldOnLastFrame(), idleTime);
                          }
                        } else if (skipBlendIn) {
                          handler.play(desired, speedMultiplier, true, desired.isHoldOnLastFrame());
                        } else if (blendFromCurrentOrigin) {
                          handler.setBlendInEasingNext(PoseHandler.BlendInEasing.STRONG_OUT_BACK);
                          handler.playAtTimeRebasedFromCurrentReturnToOrigin(desired, speedMultiplier, desired.isHoldOnLastFrame(), 0.0F);
                        } else {
                          handler.play(desired, speedMultiplier, true, desired.isHoldOnLastFrame());
                        }
                      }
                    } else {
                      if (!skipBlendIn) {
                        float blend = inspectTransition ? 0.0F : (hasPrevious ? 0.4F : 0.0F);
                        if (hasPrevious && isIdleDesired && "idle".equals(activeType)) {
                          blend = 0.6F;
                        } else if (!hasPrevious && isIdleDesired && wasPlaying) {
                          blend = 0.6F;
                        }

                        handler.setBlendInDurationNext(blend);
                      }

                      if (isIdleDesired) {
                        if (skipBlendIn) {
                          handler.playAtTime(desired, speedMultiplier, true, desired.isHoldOnLastFrame(), idleTime);
                        } else if (blendFromCurrentOrigin) {
                          handler.setBlendInEasingNext(PoseHandler.BlendInEasing.STRONG_OUT_BACK);
                          handler.playAtTimeRebasedFromCurrentReturnToOrigin(desired, speedMultiplier, desired.isHoldOnLastFrame(), idleTime);
                        } else {
                          handler.playAtTime(desired, speedMultiplier, true, desired.isHoldOnLastFrame(), idleTime);
                        }
                      } else if (skipBlendIn) {
                        handler.play(desired, speedMultiplier, true, desired.isHoldOnLastFrame());
                      } else if (blendFromCurrentOrigin) {
                        handler.setBlendInEasingNext(PoseHandler.BlendInEasing.STRONG_OUT_BACK);
                        handler.playAtTimeRebasedFromCurrentReturnToOrigin(desired, speedMultiplier, desired.isHoldOnLastFrame(), 0.0F);
                      } else {
                        handler.play(desired, speedMultiplier, true, desired.isHoldOnLastFrame());
                      }
                    }

                    if (!Objects.equals(type, activeType)) {
                      MovementStateMachine.get().triggerActionAnimation(arm);
                    }

                    ACTIVE_TYPES.put(arm, type);
                    CLIP_ENTRIES.put(arm, entry);
                  } else if (active != null) {
                    boolean skipBlendOut = activeEntry != null && Boolean.TRUE.equals(activeEntry.skip_blend_out);
                    if (skipBlendOut) {
                      handler.resetImmediate();
                    } else {
                      boolean inspectBlendOut = "inspect".equals(activeType);
                      handler.setBlendOutDurationNext(inspectBlendOut ? 0.18F : 3.0F);
                      handler.setBlendOutSlowNext(inspectBlendOut ? 1.0F : 3.6F);
                      handler.setLooping(false);
                      handler.stopImmediateWithBlendOut();
                    }

                    ACTIVE_TYPES.remove(arm);
                    ACTIVE_ENTRIES.remove(arm);
                    CLIP_ENTRIES.remove(arm);
                  }

                  ACTIVE_CLIPS.put(arm, desired);
                }

                syncIdleOverlay(handler, arm, idleClip, idleTime, ACTIVE_CLIPS.get(arm));
                PunchyTuningConfig.CustomAnimationEntry liveEntry = CLIP_ENTRIES.get(arm);
                String liveKeepName = liveEntry != null ? liveEntry.keep_looping : null;
                AnimationClip liveClip = ACTIVE_CLIPS.get(arm);
                if (liveEntry != null
                  && liveKeepName != null
                  && !liveKeepName.isBlank()
                  && liveClip != null
                  && handler.isPlaying()
                  && handler.getCurrentClip() == liveClip
                  && !liveClip.isLoop()
                  && !liveClip.isHoldOnLastFrame()
                  && !handler.isForceLooping()
                  && isEndedClipForEntry(def, liveClip, liveEntry, arm)
                  && matchesWorldTriggersStable(liveEntry, client, arm)) {
                  float remaining = Math.max(0.0F, liveClip.getLength() - handler.getCurrentTime());
                  if (remaining <= 0.3F && startKeepLoopTransition(def, handler, arm, type, liveEntry, liveKeepName.trim(), handler.getCurrentTime())) {
                    handler.tick(0.05F, 1.0F);
                    ModelPartsParticleSystem.onHandlerTick(client, arm, handler);
                    LAST_PLAYING.put(arm, handler.isPlaying());
                    continue;
                  }
                }

                handler.tick(0.05F, 1.0F);
                ModelPartsParticleSystem.onHandlerTick(client, arm, handler);
                if (!handler.isPlaying()) {
                  clipEntry = CLIP_ENTRIES.get(arm);
                  String keepName = clipEntry != null ? clipEntry.keep_looping : null;
                  if (keepName != null && !keepName.isBlank() && matchesWorldTriggersStable(clipEntry, client, arm)) {
                    AnimationClip introClip = resolveDesiredClip(def, clipEntry, arm, null);
                    AnimationClip endedClip = handler.getCurrentClip();
                    AnimationClip activeClip = ACTIVE_CLIPS.get(arm);
                    boolean introEnded = isEndedClipForEntry(def, endedClip, clipEntry, arm)
                      || endedClip == null && introClip != null && activeClip == introClip;
                    if (!introEnded) {
                      ModelPartsParticleSystem.onHandlerTick(client, arm, handler);
                      LAST_PLAYING.put(arm, handler.isPlaying());
                      continue;
                    }

                    if (startKeepLoopTransition(def, handler, arm, type, clipEntry, keepName.trim(), handler.getCurrentTime())) {
                    }
                  }
                }

                LAST_PLAYING.put(arm, handler.isPlaying());
              }
            }
          }
        } else {
          stopHandler(handler, arm);
          CLIP_ENTRIES.remove(arm);
          KEEP_LOOP_ACTIVE_ENTRY.remove(arm);
          KEEP_LOOP_ACTIVE_NAME.remove(arm);
          LAST_STACK_KEY.remove(arm);
          LAST_ATTACK_TRIGGER_EPOCH.remove(arm);
          ModelPartsParticleSystem.resetArm(arm);
        }
      }
    }
  }

  public static void applyToParts(Arm arm, Map<String, ModelPart> parts, float partialTicks) {
    if (arm != null && parts != null && !parts.isEmpty()) {
      PoseHandler handler = HANDLERS.get(arm);
      if (handler != null) {
        boolean mirrorX = Boolean.TRUE.equals(ANIM_MIRROR.get(arm));
        handler.setMirrorX(mirrorX);
        handler.applyTransformations(parts, partialTicks, true);
      }
    }
  }

  public static boolean isSwimSuppressed(Arm arm) {
    return arm == null ? false : Boolean.TRUE.equals(SWIM_SUPPRESSION.get(arm));
  }

  public static boolean isAnimMirrorActive(Arm arm) {
    return arm == null ? false : Boolean.TRUE.equals(ANIM_MIRROR.get(arm));
  }

  public static PunchyTuningConfig.CustomAnimationEntry getActiveEntry(Arm arm) {
    return arm == null ? null : ACTIVE_ENTRIES.get(arm);
  }

  private static boolean hasItemSuppression(BedrockItemDefinition def, ItemStack stack, boolean swim) {
    if (def != null && stack != null && !stack.isEmpty()) {
      List<PunchyTuningConfig.CustomAnimationEntry> entries = def.getModelPartsAnimation();
      if (entries != null && !entries.isEmpty()) {
        for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
          if (entry != null
            && (entry.items == null || entry.items.isEmpty() || BedrockItemSystem.matchesItemList(stack, entry.items))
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

  private static String getStackKey(ItemStack stack, BedrockItemDefinition def) {
    if (stack != null && !stack.isEmpty()) {
      Identifier itemId = Registries.ITEM.getId(stack.getItem());
      if (itemId == null) {
        return null;
      } else {
        int cmd = -1;

        try {
          Object cmdObj = stack.get(DataComponentTypes.CUSTOM_MODEL_DATA);
          if (cmdObj instanceof Integer i) {
            cmd = i;
          } else if (cmdObj != null) {
            try {
              Method method = cmdObj.getClass().getMethod("value");
              Object value = method.invoke(cmdObj);
              if (value instanceof Integer i) {
                cmd = i;
              } else if (value instanceof List<?> list && !list.isEmpty() && list.get(0) instanceof Integer i2) {
                cmd = i2;
              }
            } catch (Throwable var14) {
            }

            if (cmd == -1) {
              try {
                Method method = cmdObj.getClass().getMethod("getValue");
                Object value = method.invoke(cmdObj);
                if (value instanceof Integer i) {
                  cmd = i;
                } else if (value instanceof List<?> list && !list.isEmpty() && list.get(0) instanceof Integer i2) {
                  cmd = i2;
                }
              } catch (Throwable var13) {
              }
            }
          }
        } catch (Throwable var15) {
        }

        String customName = "";

        try {
          Text hover = stack.getName();
          if (hover != null) {
            String raw = hover.getString();
            customName = raw == null ? "" : raw.trim().toLowerCase(Locale.ROOT);
          }
        } catch (Throwable var12) {
        }

        String defKey = def != null && def.getId() != null ? def.getId().toString() : "null";
        return itemId + ":" + cmd + "|name=" + customName + "|def=" + defKey;
      }
    } else {
      return null;
    }
  }

  private static void stopHandler(PoseHandler handler, Arm arm) {
    handler.setLooping(false);
    handler.resetImmediate();
    ACTIVE_CLIPS.put(arm, null);
    ACTIVE_TYPES.remove(arm);
    ACTIVE_ENTRIES.remove(arm);
  }

  private static BedrockItemAnimationManager.ActionState resolveDesiredState(MinecraftClient client, Arm arm, ItemStack stack) {
    if (client != null && client.player != null) {
      BedrockItemAnimationManager.ActionState forcedVisualUseItem = resolveVisualForcedUseItemState(client, arm, stack);
      if (forcedVisualUseItem != null) {
        return forcedVisualUseItem;
      } else {
        BedrockItemAnimationManager.ForcedAction forced = consumeForcedTypeForArm(client, arm);
        if (forced != null) {
          return new BedrockItemAnimationManager.ActionState(resolveTypeWithFallback(stack, forced.type), null, forced.immediate);
        } else {
          BedrockItemAnimationManager.PersistentAction persistent = getPersistentForArm(client, arm);
          if (persistent != null) {
            return new BedrockItemAnimationManager.ActionState(resolveTypeWithFallback(stack, persistent.type), persistent.loopOverride, persistent.immediate);
          } else {
            String consumeTypeFinishing = resolveConsumeTypeForArmDuringFinish(client, arm);
            if (consumeTypeFinishing != null) {
              return new BedrockItemAnimationManager.ActionState(resolveTypeWithFallback(stack, consumeTypeFinishing), null, true);
            } else if (consumeAttackPulseForArm(client, arm)) {
              return new BedrockItemAnimationManager.ActionState(resolveTypeWithFallback(stack, "attack"), null, true);
            } else {
              String consumeType = resolveConsumeTypeForArm(client, arm);
              if (consumeType != null) {
                return new BedrockItemAnimationManager.ActionState(resolveTypeWithFallback(stack, consumeType), null, true);
              } else {
                return isChargeUseActiveForArm(client, arm)
                  ? new BedrockItemAnimationManager.ActionState(resolveTypeWithFallback(stack, "useItem"), true, true)
                  : new BedrockItemAnimationManager.ActionState(resolveTypeWithFallback(stack, "idle"), null, false);
              }
            }
          }
        }
      }
    } else {
      return BedrockItemAnimationManager.ActionState.EMPTY;
    }
  }

  private static BedrockItemAnimationManager.ActionState resolveVisualForcedUseItemState(MinecraftClient client, Arm arm, ItemStack stack) {
    if (client == null || client.player == null || arm == null || stack == null || stack.isEmpty()) {
      return null;
    } else if (!PunchyAnimationManager.isItemForceShown(arm)) {
      return null;
    } else {
      AnimationClip poseClip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      if (poseClip != null && PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
        String poseName = poseClip.getName();
        if (poseName == null || poseName.isBlank()) {
          return null;
        } else if (!isVisualUseItemPose(poseName)) {
          return null;
        } else {
          String resolved = resolveTypeWithFallback(stack, "useItem");
          return resolved == null ? null : new BedrockItemAnimationManager.ActionState(resolved, false, true);
        }
      } else {
        return null;
      }
    }
  }

  private static boolean isVisualUseItemPose(String poseName) {
    String normalized = normalizeType(poseName);
    if (normalized.isEmpty()) {
      return false;
    } else if (normalized.contains("strikefire")) {
      return true;
    } else {
      return !normalized.contains("interact") && !normalized.contains("interaction") ? normalized.startsWith("use") || normalized.contains("flintsteel") : true;
    }
  }

  private static boolean shouldRestartVisualForcedUseItem(Arm arm, String type, AnimationClip desired) {
    if (arm == null || desired == null || !"useItem".equals(type)) {
      return false;
    } else if (!PunchyAnimationManager.isItemForceShown(arm)) {
      return false;
    } else {
      long currentEpoch = UseItemStateMachine.getVisualUseItemEpoch();
      if (currentEpoch <= 0L) {
        return false;
      } else {
        long lastEpoch = LAST_VISUAL_USE_ITEM_EPOCH.getOrDefault(arm, 0L);
        LAST_VISUAL_USE_ITEM_EPOCH.put(arm, currentEpoch);
        return currentEpoch > lastEpoch;
      }
    }
  }

  private static String resolveConsumeTypeForArm(MinecraftClient client, Arm arm) {
    if (client == null || client.player == null || arm == null) {
      return null;
    } else if (client.player.isUsingItem() && client.options != null && client.options.useKey.isPressed()) {
      Hand usedHand = client.player.getActiveHand();
      Hand expected = resolveHand(client, arm);
      if (usedHand != expected) {
        return null;
      } else {
        ItemStack usingStack = client.player.getActiveItem();
        if (usingStack != null && !usingStack.isEmpty()) {
          UseAction useAnim = usingStack.getUseAction();
          if (useAnim == UseAction.DRINK) {
            return "useDrink";
          } else {
            return useAnim == UseAction.EAT ? "useEat" : null;
          }
        } else {
          return null;
        }
      }
    } else {
      return null;
    }
  }

  private static String resolveConsumeTypeForArmDuringFinish(MinecraftClient client, Arm arm) {
    if (!ConsumeStateMachine.isEquipBlockedByConsumeAnimation()) {
      return null;
    } else if (client != null && client.player != null && arm != null) {
      String forcedType = ConsumeStateMachine.getForcedConsumeTypeForArm(arm);
      if (forcedType != null) {
        return forcedType;
      } else if (!PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
        return null;
      } else {
        AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
        if (clip == null) {
          return null;
        } else {
          Arm clipArm = PunchyAnimationManager.POSE_HANDLER.getActiveArm();
          if (clipArm != null && clipArm != arm) {
            return null;
          } else if (PunchyAnimationManager.isClipNamed(clip, "use_drink")) {
            return "useDrink";
          } else {
            return PunchyAnimationManager.isClipNamed(clip, "use_eat") ? "useEat" : null;
          }
        }
      }
    } else {
      return null;
    }
  }

  private static boolean isChargeUseActiveForArm(MinecraftClient client, Arm arm) {
    if (client == null || client.player == null || arm == null) {
      return false;
    } else if (client.player.isUsingItem() && client.options != null && client.options.useKey.isPressed()) {
      Hand usedHand = client.player.getActiveHand();
      Hand expected = resolveHand(client, arm);
      if (usedHand != expected) {
        return false;
      } else {
        ItemStack usingStack = client.player.getActiveItem();
        return usingStack != null && !usingStack.isEmpty()
          ? usingStack.getItem() instanceof BowItem
            || usingStack.getItem() instanceof CrossbowItem
            || usingStack.getItem() instanceof TridentItem
            || SpearStateMachine.isSpearStack(usingStack)
          : false;
      }
    } else {
      return false;
    }
  }

  private static BedrockItemAnimationManager.ForcedAction consumeForcedTypeForArm(MinecraftClient client, Arm arm) {
    Hand hand = resolveHand(client, arm);
    return FORCED_TYPES.remove(hand);
  }

  private static BedrockItemAnimationManager.PersistentAction getPersistentForArm(MinecraftClient client, Arm arm) {
    Hand hand = resolveHand(client, arm);
    BedrockItemAnimationManager.PersistentAction current = PERSISTENT_ACTIONS.get(hand);
    if (current != null) {
      return current;
    } else if (client == null || client.player == null || arm == null) {
      return null;
    } else if (!PunchyAnimationManager.isItemForceShown(arm)) {
      return null;
    } else {
      Arm sourceArm = PunchyAnimationManager.getSourceArm();
      if (sourceArm != null && sourceArm != arm) {
        AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
        if (clip != null && PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
          float time = PunchyAnimationManager.POSE_HANDLER.getCurrentTime();
          if (!PunchyAnimationManager.isDualHandedActive(clip, time)) {
            return null;
          } else {
            Hand sourceHand = resolveHand(client, sourceArm);
            return PERSISTENT_ACTIONS.get(sourceHand);
          }
        } else {
          return null;
        }
      } else {
        return null;
      }
    }
  }

  private static boolean consumeAttackPulseForArm(MinecraftClient client, Arm arm) {
    if (client != null && client.player != null && arm != null) {
      Hand armHand = resolveHand(client, arm);
      Hand attackHand = AttackActionTracker.peekLastRecordedHand();
      if (attackHand != armHand) {
        return false;
      } else {
        long epoch = AttackActionTracker.peekEpoch();
        long seen = LAST_ATTACK_TRIGGER_EPOCH.getOrDefault(arm, 0L);
        if (epoch <= seen) {
          return false;
        } else {
          LAST_ATTACK_TRIGGER_EPOCH.put(arm, epoch);
          return true;
        }
      }
    } else {
      return false;
    }
  }

  private static ItemStack resolveStack(MinecraftClient client, Arm arm) {
    ItemStack forcedConsumeStack = ConsumeStateMachine.getForcedRenderStack(arm);
    if (forcedConsumeStack != null && !forcedConsumeStack.isEmpty()) {
      return forcedConsumeStack;
    } else if (client != null && client.player != null && arm != null) {
      boolean mainRight = client.player.getMainArm() == Arm.RIGHT;
      Hand hand = arm == Arm.RIGHT ? (mainRight ? Hand.MAIN_HAND : Hand.OFF_HAND) : (mainRight ? Hand.OFF_HAND : Hand.MAIN_HAND);
      ItemStack baseStack;
      if (hand == Hand.OFF_HAND) {
        baseStack = HandEquipStateMachine.getVisualOffhandStack(client.player);
      } else {
        baseStack = client.player.getMainHandStack();
      }

      return PunchyAnimationManager.resolveRenderStack(client.player, arm, baseStack);
    } else {
      return ItemStack.EMPTY;
    }
  }

  private static Hand resolveHand(MinecraftClient client, Arm arm) {
    boolean mainRight = client.player.getMainArm() == Arm.RIGHT;
    if (arm == Arm.RIGHT) {
      return mainRight ? Hand.MAIN_HAND : Hand.OFF_HAND;
    } else {
      return mainRight ? Hand.OFF_HAND : Hand.MAIN_HAND;
    }
  }

  private static AnimationClip resolveDesiredClip(BedrockItemDefinition def, ItemStack stack, String type, MinecraftClient client, Arm arm) {
    if (def != null && type != null && !type.isBlank()) {
      PunchyTuningConfig.CustomAnimationEntry entry = resolveEntry(def, stack, type, client, arm);
      return resolveDesiredClip(def, entry, arm, null);
    } else {
      return null;
    }
  }

  private static AnimationClip resolveDesiredClip(BedrockItemDefinition def, PunchyTuningConfig.CustomAnimationEntry entry, Arm arm, String overrideName) {
    if (def == null) {
      return null;
    } else {
      if (overrideName != null && !overrideName.isBlank()) {
        AnimationClip overrideClip = resolveClipByName(def, overrideName.trim());
        if (overrideClip != null) {
          if (arm != null) {
            String suffix = arm == Arm.LEFT ? "_left" : "_right";
            AnimationClip sided = resolveClipByName(def, overrideName.trim() + suffix);
            if (sided != null) {
              return sided;
            }
          }

          return overrideClip;
        }
      }

      String name = resolveEntryName(entry);
      if (name != null && !name.isBlank()) {
        if (arm != null) {
          String suffix = arm == Arm.LEFT ? "_left" : "_right";
          AnimationClip sided = resolveClipByName(def, name + suffix);
          if (sided != null) {
            return sided;
          }
        }

        return resolveClipByName(def, name);
      } else {
        return null;
      }
    }
  }

  private static AnimationClip resolveClipByName(BedrockItemDefinition def, String name) {
    if (def != null && name != null && !name.isBlank()) {
      AnimationClip clip = def.getAnimations().get(name);
      return clip != null ? clip : def.getAnimations().get(def.getId().getNamespace() + ":" + name);
    } else {
      return null;
    }
  }

  private static AnimationClip resolveKeepLoopClip(BedrockItemDefinition def, String name, Arm arm) {
    if (def != null && name != null && !name.isBlank()) {
      if (arm != null) {
        String suffix = arm == Arm.LEFT ? "_left" : "_right";
        AnimationClip sided = resolveClipByName(def, name + suffix);
        if (sided != null) {
          return sided;
        }
      }

      return resolveClipByName(def, name);
    } else {
      return null;
    }
  }

  private static boolean isEndedClipForEntry(BedrockItemDefinition def, AnimationClip ended, PunchyTuningConfig.CustomAnimationEntry entry, Arm arm) {
    if (def != null && ended != null && entry != null) {
      String baseName = resolveEntryName(entry);
      if (baseName != null && !baseName.isBlank()) {
        AnimationClip base = resolveClipByName(def, baseName);
        if (base != null && ended == base) {
          return true;
        } else if (arm != null) {
          String suffix = arm == Arm.LEFT ? "_left" : "_right";
          AnimationClip sided = resolveClipByName(def, baseName + suffix);
          return ended == sided;
        } else {
          return false;
        }
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private static boolean startKeepLoopTransition(
    BedrockItemDefinition def,
    PoseHandler handler,
    Arm arm,
    String type,
    PunchyTuningConfig.CustomAnimationEntry clipEntry,
    String keepName,
    float keepStartTime
  ) {
    if (def != null && handler != null && clipEntry != null && keepName != null && !keepName.isBlank()) {
      AnimationClip keepClip = resolveKeepLoopClip(def, keepName, arm);
      if (keepClip == null) {
        return false;
      } else {
        boolean skipBlendIn = Boolean.TRUE.equals(clipEntry.skip_blend_in);
        boolean blendFromCurrentOrigin = shouldBlendFromCurrentOrigin(clipEntry);
        boolean noActiveClipNow = !handler.isPlaying() || handler.getCurrentClip() == null;
        handler.setLooping(true);
        if (!skipBlendIn && !noActiveClipNow) {
          handler.setBlendInDurationNext(0.55F);
          if (blendFromCurrentOrigin) {
            handler.setBlendInEasingNext(PoseHandler.BlendInEasing.STRONG_OUT_BACK);
            handler.playAtTimeRebasedFromCurrentReturnToOrigin(keepClip, 1.0F, false, keepStartTime);
          } else {
            handler.playAtTime(keepClip, 1.0F, true, false, keepStartTime);
          }
        } else {
          handler.playAtTime(keepClip, 1.0F, true, false, keepStartTime);
        }

        ACTIVE_CLIPS.put(arm, keepClip);
        ACTIVE_TYPES.put(arm, type);
        KEEP_LOOP_ACTIVE_ENTRY.put(arm, clipEntry);
        KEEP_LOOP_ACTIVE_NAME.put(arm, keepName);
        return true;
      }
    } else {
      return false;
    }
  }

  private static PunchyTuningConfig.CustomAnimationEntry resolveEntry(BedrockItemDefinition def, ItemStack stack, String type, MinecraftClient client, Arm arm) {
    if (def == null) {
      return null;
    } else {
      List<PunchyTuningConfig.CustomAnimationEntry> entries = def.getModelPartsAnimation();
      if (entries != null && !entries.isEmpty()) {
        String normalized = normalizeType(type);
        PunchyTuningConfig.CustomAnimationEntry bestTriggered = null;
        int bestTriggeredScore = -1;
        PunchyTuningConfig.CustomAnimationEntry bestFallback = null;
        int bestFallbackScore = -1;

        for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
          if (entry != null
            && entry.type != null
            && matchesRequestedType(normalized, normalizeType(entry.type))
            && (entry.items == null || entry.items.isEmpty() || BedrockItemSystem.matchesItemList(stack, entry.items))
            && matchesWorldTriggersStable(entry, client, arm)) {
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

        return bestTriggered != null ? bestTriggered : bestFallback;
      } else {
        return null;
      }
    }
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

  private static float updateIdleTime(Arm arm, PoseHandler handler, AnimationClip idleClip, float baseDeltaSeconds) {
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
        idleTime = advanceLoopTime(idleClip, idleTime, baseDeltaSeconds);
      }

      IDLE_TIMES.put(arm, idleTime);
      return idleTime;
    }
  }

  private static void syncIdleOverlay(PoseHandler handler, Arm arm, AnimationClip idleClip, float idleTime, AnimationClip primaryClip) {
    if (handler != null) {
      if (idleClip != null && primaryClip != null && primaryClip != idleClip) {
        if (handler.getSecondaryClip() != idleClip) {
          handler.setSecondaryClipAtTime(idleClip, arm, 1.0F, idleTime);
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

  private static boolean shouldLoop(String type) {
    return type == null ? false : "mining".equals(type) || "useItem".equals(type) || "idle".equals(type);
  }

  private static boolean isConsumeType(String type) {
    return "useDrink".equals(type) || "useEat".equals(type);
  }

  private static boolean shouldBlendFromCurrentOrigin(PunchyTuningConfig.CustomAnimationEntry entry) {
    return entry != null && Boolean.TRUE.equals(entry.blend_from_current_origin);
  }

  private static String resolveTypeWithFallback(ItemStack stack, String type) {
    return type;
  }

  private static String normalizeType(String type) {
    return type == null ? "" : type.trim().toLowerCase(Locale.ROOT).replace("_", "").replace("-", "").replace(" ", "");
  }

  private static void putForcedType(Hand hand, String type, boolean immediate) {
    if (hand != null && type != null && !type.isBlank()) {
      BedrockItemAnimationManager.ForcedAction incoming = new BedrockItemAnimationManager.ForcedAction(type, immediate);
      BedrockItemAnimationManager.ForcedAction current = FORCED_TYPES.get(hand);
      if (current == null) {
        FORCED_TYPES.put(hand, incoming);
      } else {
        int currentPriority = forcedTypePriority(current.type);
        int incomingPriority = forcedTypePriority(incoming.type);
        if (incomingPriority > currentPriority) {
          FORCED_TYPES.put(hand, incoming);
        } else {
          if (incomingPriority == currentPriority) {
            FORCED_TYPES.put(hand, incoming);
          }
        }
      }
    }
  }

  private static int forcedTypePriority(String type) {
    String normalized = normalizeType(type);
    if ("attack".equals(normalized)) {
      return 100;
    } else if ("triggerable".equals(normalized)) {
      return 90;
    } else if ("inspect".equals(normalized)) {
      return 80;
    } else if ("handout".equals(normalized)) {
      return 60;
    } else if ("handin".equals(normalized)) {
      return 55;
    } else if ("mining".equals(normalized)) {
      return 50;
    } else if ("useitem".equals(normalized)) {
      return 45;
    } else if ("usedrink".equals(normalized) || "useeat".equals(normalized)) {
      return 44;
    } else {
      return "idle".equals(normalized) ? 0 : 40;
    }
  }

  private static boolean matchesRequestedType(String requestedType, String entryType) {
    if (requestedType == null || entryType == null) {
      return false;
    } else {
      return requestedType.equals(entryType) ? true : "idle".equals(requestedType) && "inwater".equals(entryType);
    }
  }

  private static int triggerSpecificityScore(PunchyTuningConfig.CustomAnimationEntry entry) {
    if (entry == null) {
      return 0;
    } else {
      int score = 0;
      if (entry.in_water != null) {
        score += 2;
      }

      if (entry.inside_water != null) {
        score += 3;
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
        String normalizedType = normalizeType(entry.type);
        if ("inwater".equals(normalizedType) && entry.in_water == null && !isInWaterContact(level, player)) {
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
            if (Boolean.TRUE.equals(entry.inside_water) && arm != null) {
              int grace = INSIDE_WATER_GRACE_TICKS.getOrDefault(arm, 0);
              if (inside) {
                grace = 4;
              } else if (grace > 0) {
                grace--;
                inside = true;
              }

              INSIDE_WATER_GRACE_TICKS.put(arm, grace);
            }

            if (entry.inside_water != inside) {
              return false;
            }
          }

          if (entry.weather_detection != null && !matchesWeather(entry.weather_detection, level, player, arm)) {
            return false;
          } else if (entry.time_detection != null && !matchesTime(entry.time_detection, level)) {
            return false;
          } else {
            return entry.block_detection != null && !matchesBlock(entry.block_detection, level, player.getBlockPos())
              ? false
              : entry.biome_detection == null || matchesBiome(entry.biome_detection, level, player.getBlockPos());
          }
        }
      }
    } else {
      return false;
    }
  }

  private static boolean matchesWorldTriggersStable(PunchyTuningConfig.CustomAnimationEntry entry, MinecraftClient client, Arm arm) {
    boolean matched = matchesWorldTriggers(entry, client, arm);
    if (entry != null && entry.weather_detection != null) {
      return matched;
    } else if (arm != null && entry != null && entry.keep_looping != null && !entry.keep_looping.isBlank()) {
      int grace = KEEP_LOOP_FALSE_GRACE_TICKS_MAP.getOrDefault(arm, 0);
      if (matched) {
        KEEP_LOOP_FALSE_GRACE_TICKS_MAP.put(arm, 6);
        return true;
      } else if (grace > 0) {
        KEEP_LOOP_FALSE_GRACE_TICKS_MAP.put(arm, grace - 1);
        return true;
      } else {
        KEEP_LOOP_FALSE_GRACE_TICKS_MAP.put(arm, 0);
        return false;
      }
    } else {
      return matched;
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

  private static boolean matchesWeather(PunchyTuningConfig.WeatherDetection weather, World level, PlayerEntity player, Arm arm) {
    if (weather != null && level != null) {
      boolean isRainingAt = level.isRaining();
      boolean isThundering = level.isThundering();
      if (player != null) {
        BlockPos pos = BlockPos.ofFloored(player.getX(), player.getY() + 1.0, player.getZ());
        isRainingAt = level.isRaining() || level.hasRain(pos) || level.hasRain(pos.up());
        isThundering = level.isThundering() && isRainingAt;
      }

      if (weather.raining != null) {
        boolean desired = weather.raining;
        boolean effectiveRaining = isRainingAt;
        if (desired && arm != null) {
          int grace = RAIN_GRACE_TICKS.getOrDefault(arm, 0);
          if (isRainingAt) {
            grace = 100;
          } else if (grace > 0) {
            grace--;
            effectiveRaining = true;
          }

          RAIN_GRACE_TICKS.put(arm, grace);
        }

        if (desired != effectiveRaining) {
          return false;
        }
      }

      if (weather.thundering != null && weather.thundering != isThundering) {
        return false;
      } else {
        if (weather.clear != null) {
          boolean clear = !isRainingAt && !isThundering;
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

  private record ActionState(String type, Boolean loopOverride, boolean immediate) {
    private static final BedrockItemAnimationManager.ActionState EMPTY = new BedrockItemAnimationManager.ActionState(null, null, false);
  }

  private record ForcedAction(String type, boolean immediate) {
  }

  private record PersistentAction(String type, Boolean loopOverride, boolean immediate) {
  }
}
