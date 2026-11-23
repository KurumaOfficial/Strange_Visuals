package ru.method.linkenvisuals.punchy.client.modelparts;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.systems.RenderSystem;
import java.io.Reader;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.LongConsumer;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleType;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.Resource;
import net.minecraft.state.property.Property;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.TriState;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import net.minecraft.world.biome.Biome;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import ru.method.linkenvisuals.punchy.client.animation.PoseHandler;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.bedrockitems.BedrockItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.modelparts.util.ModelPartMath;
import ru.method.linkenvisuals.punchy.client.state.AttackActionTracker;
import ru.method.linkenvisuals.punchy.client.state.MiningActionTracker;
import ru.method.linkenvisuals.punchy.client.state.UseActionTracker;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;
import ru.method.linkenvisuals.punchy.mixin.client.accessor.ModelPartAccessor;

public final class ModelPartsParticleSystem {
  private static final float EPS = 1.0E-4F;
  private static final float TWO_PI = 6.2831855F;
  private static final float EMISSIVE_BLUR_SCALE = 1.08F;
  private static final float EMISSIVE_BLUR_ALPHA = 0.4F;
  private static final float EMISSIVE_BLUR_COLOR = 0.6F;
  private static final long ITEM_PARTICLE_WORLD_RELEASE_DELAY_NANOS = 25000000L;
  private static final long BEDROCK_BONE_PARTICLE_WORLD_RELEASE_DELAY_NANOS = 0L;
  private static final float DEFAULT_WORLD_PREVIEW_BEHIND_LOCAL_BIAS = 0.0015F;
  private static final double BLOCK_FACE_SURFACE_EPSILON = 0.0015;
  private static final double PARTICLE_COLLISION_SURFACE_EPSILON = 0.0025;
  private static final double PARTICLE_COLLISION_REST_EPSILON = 0.0035;
  private static final Vector3f GHOST_ANCHOR_RENDER_OFFSET = new Vector3f(0.0F, 0.0F, 0.0F);
  private static final double PARTICLE_OCCLUSION_ENTRY_MARGIN = 0.22;
  private static final double PARTICLE_OCCLUSION_EPSILON = 0.01;
  private static final float PARTICLE_TEXTURE_ANIMATION_FPS = 12.0F;
  private static final int MAX_PARTICLES_PER_EVENT = 120;
  private static final EnumMap<Arm, ModelPartsParticleSystem.PlaybackState> PLAYBACK = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, List<ModelPartsParticleSystem.PendingParticleEvent>> PENDING = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Long> PENDING_TICK = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Long> EMITTED_TICK = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, List<ModelPartsParticleSystem.ActiveEmitter>> EMITTERS = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Long> LAST_EMITTER_RENDER_NANOS = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Map<String, ModelPartsParticleSystem.PassiveEmitter>> DEFINITION_EMITTERS = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Long> LAST_DEFINITION_EMITTER_NANOS = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, ModelPartsParticleSystem.TriggerRuntimeState> LAST_TRIGGER_STATE = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Long> LAST_USE_TRIGGER_EPOCH = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Long> LAST_ATTACK_TRIGGER_EPOCH = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Long> LAST_MINING_TRIGGER_EPOCH = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, List<ModelPartsParticleSystem.RenderParticle>> ACTIVE_RENDER_PARTICLES = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, ModelPartsParticleSystem.AnimationTriggerWindow> ANIMATION_TRIGGER_WINDOWS = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Matrix4f> LAST_SIM_ROOT = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Long> LAST_SIM_NANOS = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Vec3d> LAST_CAMERA_POS = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Quaternionf> LAST_CAMERA_ROT = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Quaternionf> LAST_CAMERA_TURN_DELTA_CAMERA_LOCAL = new EnumMap<>(Arm.class);
  private static final Map<String, Identifier> PARTICLE_TEXTURE_CACHE = new HashMap<>();
  private static final Map<Identifier, Integer> PARTICLE_ANIM_FRAME_COUNT_CACHE = new HashMap<>();
  private static final EnumMap<Arm, Matrix4f> RENDER_ROOT = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Matrix4f> RENDER_ROOT_INV = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Matrix4f> EXACT_INHAND_GHOST_ROOT = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, String> ACTIVE_DEFINITION_SOURCE = new EnumMap<>(Arm.class);
  private static final Identifier DEFAULT_PARTICLE_TEXTURE = Identifier.of("minecraft", "textures/particle/flame.png");
  private static final Map<ModelPartsParticleSystem.ParticleEmissiveKey, RenderLayer> PARTICLE_EMISSIVE_OVERLAY_TYPES = new HashMap<>();

  private ModelPartsParticleSystem() {
  }

  public static void resetArm(Arm arm) {
    if (arm != null) {
      clearArmControllerState(arm);
      purgeArmParticles(arm);
    }
  }

  public static void clearArmAnimationState(Arm arm) {
    if (arm != null) {
      PLAYBACK.remove(arm);
      PENDING.remove(arm);
      PENDING_TICK.remove(arm);
      EMITTED_TICK.remove(arm);
      EMITTERS.remove(arm);
      LAST_EMITTER_RENDER_NANOS.remove(arm);
      ANIMATION_TRIGGER_WINDOWS.remove(arm);
    }
  }

  public static void clearArmControllerState(Arm arm) {
    if (arm != null) {
      clearArmAnimationState(arm);
      DEFINITION_EMITTERS.remove(arm);
      LAST_DEFINITION_EMITTER_NANOS.remove(arm);
      ACTIVE_DEFINITION_SOURCE.remove(arm);
      LAST_TRIGGER_STATE.remove(arm);
      LAST_ATTACK_TRIGGER_EPOCH.remove(arm);
      LAST_MINING_TRIGGER_EPOCH.remove(arm);
    }
  }

  public static void resetArmPlayback(Arm arm) {
    clearArmAnimationState(arm);
  }

  public static void purgeArmParticles(Arm arm) {
    if (arm != null) {
      ACTIVE_RENDER_PARTICLES.remove(arm);
      LAST_SIM_ROOT.remove(arm);
      LAST_SIM_NANOS.remove(arm);
      LAST_CAMERA_POS.remove(arm);
      LAST_CAMERA_ROT.remove(arm);
      LAST_CAMERA_TURN_DELTA_CAMERA_LOCAL.remove(arm);
      RENDER_ROOT.remove(arm);
      RENDER_ROOT_INV.remove(arm);
      EXACT_INHAND_GHOST_ROOT.remove(arm);
    }
  }

  public static void resetAll() {
    for (Arm arm : Arm.values()) {
      resetArm(arm);
    }
  }

  public static void setRenderRoot(Arm arm, Matrix4f rootRenderMatrix) {
    if (arm != null && rootRenderMatrix != null) {
      Matrix4f root = new Matrix4f(rootRenderMatrix);
      RENDER_ROOT.put(arm, root);
      RENDER_ROOT_INV.put(arm, new Matrix4f(root).invert());
    }
  }

  public static void setExactInHandGhostRoot(Arm arm, Matrix4f rootRenderMatrix) {
    if (arm != null && rootRenderMatrix != null) {
      EXACT_INHAND_GHOST_ROOT.put(arm, new Matrix4f(rootRenderMatrix));
    }
  }

  public static void onHandlerTick(MinecraftClient client, Arm arm, PoseHandler handler) {
    if (!PunchyConfig.enableParticles()) {
      if (arm != null) {
        resetArm(arm);
      }
    } else if (client != null && client.world != null && arm != null && handler != null) {
      long gameTick = client.world.getTime();
      ModelPartsParticleSystem.PlaybackState state = PLAYBACK.computeIfAbsent(arm, key -> new ModelPartsParticleSystem.PlaybackState());
      if (state.lastProcessedTick != gameTick) {
        state.lastProcessedTick = gameTick;
        AnimationClip clip = handler.getCurrentClip();
        boolean active = handler.isPlaying() && clip != null;
        if (!active) {
          state.lastClip = null;
          state.lastTime = 0.0F;
          PENDING.remove(arm);
          PENDING_TICK.remove(arm);
          EMITTERS.remove(arm);
          LAST_EMITTER_RENDER_NANOS.remove(arm);
          ANIMATION_TRIGGER_WINDOWS.remove(arm);
        } else {
          float currentTime = handler.getCurrentTime();
          updateAnimationTriggerWindow(arm, state.lastClip, state.lastTime, clip, currentTime);
          PENDING.remove(arm);
          PENDING_TICK.remove(arm);
          EMITTERS.remove(arm);
          LAST_EMITTER_RENDER_NANOS.remove(arm);
          state.lastClip = clip;
          state.lastTime = currentTime;
        }
      }
    }
  }

  public static void emitPendingForParts(MinecraftClient client, Arm arm, Map<String, ModelPart> parts) {
    if (!PunchyConfig.enableParticles()) {
      if (arm != null) {
        resetArm(arm);
      }
    } else if (client != null && client.world != null && client.player != null && arm != null && parts != null && !parts.isEmpty()) {
      Long pendingTick = PENDING_TICK.get(arm);
      if (pendingTick != null && pendingTick == client.world.getTime()) {
        if (EMITTED_TICK.getOrDefault(arm, -9223372036854775808L) != pendingTick) {
          List<ModelPartsParticleSystem.PendingParticleEvent> events = PENDING.get(arm);
          if (events != null && !events.isEmpty()) {
            ClientPlayerEntity player = client.player;

            for (ModelPartsParticleSystem.PendingParticleEvent pending : events) {
              spawnEvent(client, player, arm, parts, pending);
            }

            events.clear();
            EMITTED_TICK.put(arm, pendingTick);
          } else {
            EMITTED_TICK.put(arm, pendingTick);
          }
        }
      }
    }
  }

  public static void emitPendingForRenderBones(MinecraftClient client, Arm arm, Map<String, Matrix4f> renderBoneTransforms) {
    if (!PunchyConfig.enableParticles()) {
      if (arm != null) {
        resetArm(arm);
      }
    } else if (isParticleSuppressedByActiveItemAnimation(arm)) {
      resetArm(arm);
    } else if (client != null
      && client.world != null
      && client.player != null
      && arm != null
      && renderBoneTransforms != null
      && !renderBoneTransforms.isEmpty()) {
      ClientPlayerEntity player = client.player;
      emitFromActiveEmittersRender(client, player, arm, renderBoneTransforms);
      Long pendingTick = PENDING_TICK.get(arm);
      if (pendingTick != null && pendingTick == client.world.getTime()) {
        if (EMITTED_TICK.getOrDefault(arm, -9223372036854775808L) != pendingTick) {
          List<ModelPartsParticleSystem.PendingParticleEvent> events = PENDING.get(arm);
          if (events != null && !events.isEmpty()) {
            for (ModelPartsParticleSystem.PendingParticleEvent pending : events) {
              spawnEventFromRender(client, player, arm, renderBoneTransforms, pending);
            }

            events.clear();
            EMITTED_TICK.put(arm, pendingTick);
          } else {
            EMITTED_TICK.put(arm, pendingTick);
          }
        }
      }
    }
  }

  public static void emitDefinitionForRenderBones(MinecraftClient client, Arm arm, Map<String, Matrix4f> renderBoneTransforms, List<String> definitionEffects) {
    if (!PunchyConfig.enableParticles()) {
      if (arm != null) {
        resetArm(arm);
      }
    } else if (isParticleSuppressedByActiveItemAnimation(arm)) {
      resetArm(arm);
    } else if (client != null
      && client.world != null
      && client.player != null
      && arm != null
      && renderBoneTransforms != null
      && !renderBoneTransforms.isEmpty()) {
      resetDefinitionEmittersIfSourceChanged(arm, "render_bones");
      if (definitionEffects != null && !definitionEffects.isEmpty()) {
        long now = System.nanoTime();
        long last = LAST_DEFINITION_EMITTER_NANOS.getOrDefault(arm, 0L);
        LAST_DEFINITION_EMITTER_NANOS.put(arm, now);
        float dt = last <= 0L ? 0.016666668F : (float)((now - last) / 1.0E9);
        dt = MathHelper.clamp(dt, 0.0F, 0.1F);
        Map<String, ModelPartsParticleSystem.PassiveEmitter> emitters = DEFINITION_EMITTERS.computeIfAbsent(arm, key -> new HashMap());
        Set<String> activeKeys = new HashSet<>();
        ClientPlayerEntity player = client.player;
        long gameTick = client.world.getTime();
        ModelPartsParticleSystem.TriggerContext triggerContext = resolveTriggerContext(client, arm);
        Iterator var15 = definitionEffects.iterator();

        while (true) {
          ModelPartsParticleSystem.PassiveEmitter emitter;
          while (true) {
            while (true) {
              if (!var15.hasNext()) {
                if (!emitters.isEmpty()) {
                  emitters.entrySet().removeIf(entry -> !activeKeys.contains(entry.getKey()));
                  if (emitters.isEmpty()) {
                    DEFINITION_EMITTERS.remove(arm);
                  }
                }

                return;
              }

              String rawEffect = (String)var15.next();
              if (rawEffect != null && !rawEffect.isBlank()) {
                String effect = rawEffect.trim();
                activeKeys.add(effect);
                emitter = emitters.get(effect);
                if (emitter != null) {
                  break;
                }

                ModelPartsParticleSystem.ParticleScriptSpec spec = parseParticleSpec(effect);
                if (spec != null) {
                  emitter = new ModelPartsParticleSystem.PassiveEmitter(spec);
                  emitters.put(effect, emitter);
                  break;
                }
              }
            }

            emitter.ageSeconds += dt;
            if ((!(emitter.spec.emitForSeconds > 0.0F) || !(emitter.ageSeconds > emitter.spec.emitForSeconds + 1.0E-4F))
              && matchesDefinitionTriggers(client, emitter.spec, triggerContext)) {
              boolean pulseOnly = hasPulseTriggers(emitter.spec);
              boolean pulseConfigured = hasAnyPulseTriggers(emitter.spec);
              if (!pulseConfigured) {
                break;
              }

              if (consumePulseEvents(emitter, arm, triggerContext)) {
                spawnEventFromRender(client, player, arm, renderBoneTransforms, new ModelPartsParticleSystem.PendingParticleEvent(emitter.spec, -1.0F, 1.0F));
              }

              if (!pulseOnly) {
                break;
              }
            }
          }

          if (emitter.spec.emitIntervalSeconds > 0.0F) {
            if (canEmitByInterval(emitter.spec, emitter, now)) {
              spawnEventFromRender(client, player, arm, renderBoneTransforms, new ModelPartsParticleSystem.PendingParticleEvent(emitter.spec, -1.0F, 1.0F));
            }
          } else if (emitter.spec.ratePerSecond > 0.0F) {
            emitter.accumulator = emitter.accumulator + emitter.spec.ratePerSecond * dt;
            int pulses = MathHelper.clamp((int)Math.floor(emitter.accumulator), 0, 24);
            if (pulses > 0) {
              emitter.accumulator -= pulses;

              for (int i = 0; i < pulses; i++) {
                spawnEventFromRender(client, player, arm, renderBoneTransforms, new ModelPartsParticleSystem.PendingParticleEvent(emitter.spec, -1.0F, 1.0F));
              }
            }
          } else if (emitter.lastTick != gameTick) {
            emitter.lastTick = gameTick;
            if (canEmitByInterval(emitter.spec, emitter, now)) {
              spawnEventFromRender(client, player, arm, renderBoneTransforms, new ModelPartsParticleSystem.PendingParticleEvent(emitter.spec, -1.0F, 1.0F));
            }
          }
        }
      } else {
        DEFINITION_EMITTERS.remove(arm);
        LAST_DEFINITION_EMITTER_NANOS.remove(arm);
      }
    }
  }

  public static void emitDefinitionForItemRender(MinecraftClient client, Arm arm, Matrix4f itemRenderMatrix, List<String> definitionEffects) {
    if (!PunchyConfig.enableParticles()) {
      if (arm != null) {
        resetArm(arm);
      }
    } else if (isParticleSuppressedByActiveItemAnimation(arm)) {
      resetArm(arm);
    } else if (client != null && client.world != null && client.player != null && arm != null && itemRenderMatrix != null) {
      resetDefinitionEmittersIfSourceChanged(arm, "item_render");
      if (definitionEffects != null && !definitionEffects.isEmpty()) {
        long now = System.nanoTime();
        long last = LAST_DEFINITION_EMITTER_NANOS.getOrDefault(arm, 0L);
        LAST_DEFINITION_EMITTER_NANOS.put(arm, now);
        float dt = last <= 0L ? 0.016666668F : (float)((now - last) / 1.0E9);
        dt = MathHelper.clamp(dt, 0.0F, 0.1F);
        Map<String, ModelPartsParticleSystem.PassiveEmitter> emitters = DEFINITION_EMITTERS.computeIfAbsent(arm, key -> new HashMap());
        Set<String> activeKeys = new HashSet<>();
        ClientPlayerEntity player = client.player;
        long gameTick = client.world.getTime();
        ModelPartsParticleSystem.TriggerContext triggerContext = resolveTriggerContext(client, arm);
        Iterator var15 = definitionEffects.iterator();

        while (true) {
          ModelPartsParticleSystem.PassiveEmitter emitter;
          while (true) {
            while (true) {
              if (!var15.hasNext()) {
                if (!emitters.isEmpty()) {
                  emitters.entrySet().removeIf(entry -> !activeKeys.contains(entry.getKey()));
                  if (emitters.isEmpty()) {
                    DEFINITION_EMITTERS.remove(arm);
                  }
                }

                return;
              }

              String rawEffect = (String)var15.next();
              if (rawEffect != null && !rawEffect.isBlank()) {
                String effect = rawEffect.trim();
                activeKeys.add(effect);
                emitter = emitters.get(effect);
                if (emitter != null) {
                  break;
                }

                ModelPartsParticleSystem.ParticleScriptSpec spec = parseParticleSpec(effect);
                if (spec != null) {
                  emitter = new ModelPartsParticleSystem.PassiveEmitter(spec);
                  emitters.put(effect, emitter);
                  break;
                }
              }
            }

            emitter.ageSeconds += dt;
            if ((!(emitter.spec.emitForSeconds > 0.0F) || !(emitter.ageSeconds > emitter.spec.emitForSeconds + 1.0E-4F))
              && matchesDefinitionTriggers(client, emitter.spec, triggerContext)) {
              boolean pulseOnly = hasPulseTriggers(emitter.spec);
              boolean pulseConfigured = hasAnyPulseTriggers(emitter.spec);
              if (!pulseConfigured) {
                break;
              }

              if (consumePulseEvents(emitter, arm, triggerContext)) {
                spawnEventForItemRender(client, player, arm, itemRenderMatrix, new ModelPartsParticleSystem.PendingParticleEvent(emitter.spec, -1.0F, 1.0F));
              }

              if (!pulseOnly) {
                break;
              }
            }
          }

          if (emitter.spec.emitIntervalSeconds > 0.0F) {
            if (canEmitByInterval(emitter.spec, emitter, now)) {
              spawnEventForItemRender(client, player, arm, itemRenderMatrix, new ModelPartsParticleSystem.PendingParticleEvent(emitter.spec, -1.0F, 1.0F));
            }
          } else if (emitter.spec.ratePerSecond > 0.0F) {
            emitter.accumulator = emitter.accumulator + emitter.spec.ratePerSecond * dt;
            int pulses = MathHelper.clamp((int)Math.floor(emitter.accumulator), 0, 24);
            if (pulses > 0) {
              emitter.accumulator -= pulses;

              for (int i = 0; i < pulses; i++) {
                spawnEventForItemRender(client, player, arm, itemRenderMatrix, new ModelPartsParticleSystem.PendingParticleEvent(emitter.spec, -1.0F, 1.0F));
              }
            }
          } else if (emitter.lastTick != gameTick) {
            emitter.lastTick = gameTick;
            if (canEmitByInterval(emitter.spec, emitter, now)) {
              spawnEventForItemRender(client, player, arm, itemRenderMatrix, new ModelPartsParticleSystem.PendingParticleEvent(emitter.spec, -1.0F, 1.0F));
            }
          }
        }
      } else {
        DEFINITION_EMITTERS.remove(arm);
        LAST_DEFINITION_EMITTER_NANOS.remove(arm);
      }
    }
  }

  private static void resetDefinitionEmittersIfSourceChanged(Arm arm, String sourceKey) {
    if (arm != null && sourceKey != null) {
      String last = ACTIVE_DEFINITION_SOURCE.get(arm);
      if (last != null && !last.equals(sourceKey)) {
        DEFINITION_EMITTERS.remove(arm);
        LAST_DEFINITION_EMITTER_NANOS.remove(arm);
        purgeArmParticles(arm);
      }

      ACTIVE_DEFINITION_SOURCE.put(arm, sourceKey);
    }
  }

  private static ModelPartsParticleSystem.TriggerContext resolveTriggerContext(MinecraftClient client, Arm arm) {
    if (client != null && client.player != null && client.world != null && arm != null) {
      ClientPlayerEntity player = client.player;
      ModelPartsParticleSystem.TriggerRuntimeState runtime = LAST_TRIGGER_STATE.computeIfAbsent(arm, key -> new ModelPartsParticleSystem.TriggerRuntimeState());
      boolean onGround = player.isOnGround();
      Vec3d move = player.getVelocity();
      double horizontalSq = move.x * move.x + move.z * move.z;
      boolean movingHorizontal = horizontalSq > 1.0E-4;
      boolean movementInput = client.options != null
        && (
          client.options.forwardKey.isPressed()
            || client.options.backKey.isPressed()
            || client.options.leftKey.isPressed()
            || client.options.rightKey.isPressed()
        );
      boolean swimming = player.isSwimming() || player.isTouchingWater();
      boolean sprinting = player.isSprinting() && (movingHorizontal || movementInput);
      boolean walking = (movingHorizontal || movementInput) && onGround && !sprinting && !swimming;
      float fallDistance = Math.max(0.0F, (float)player.fallDistance);
      boolean falling = !onGround && move.y < -0.03 && fallDistance > 0.0F;
      boolean attackKeyDown = client.options != null && client.options.attackKey.isPressed();
      boolean useKeyDown = client.options != null && client.options.useKey.isPressed();
      HitResult hit = client.crosshairTarget;
      boolean aimingBlock = hit != null && hit.getType() == Type.BLOCK;
      boolean isMainArm = arm == player.getMainArm();
      Hand armHand = resolveHand(player, arm);
      boolean usingItem = player.isUsingItem() && useKeyDown;
      Hand usedHand = usingItem ? player.getActiveHand() : null;
      boolean useItem = usingItem && usedHand == armHand;
      UseActionTracker.Trigger useTrigger = UseActionTracker.peekTrigger();
      long useEpoch = UseActionTracker.peekEpoch();
      Hand useEventHand = useTrigger != null ? useTrigger.hand() : UseActionTracker.peekLastHand();
      boolean useHandMatches = useEventHand == armHand;
      Hand trackedAttackHand = AttackActionTracker.peekHand();
      long attackEpoch = AttackActionTracker.peekEpoch();
      long miningEpoch = MiningActionTracker.peekEpoch();
      boolean attackHandMatches = trackedAttackHand == null ? isMainArm : trackedAttackHand == armHand;
      boolean mining = isMainArm && MiningActionTracker.isMiningActive() && aimingBlock;
      boolean jumpPulse = false;
      boolean landingPulse = false;
      boolean attackingPulse = false;
      boolean miningPulse = false;
      boolean useItemPulse = false;
      boolean attackTrackerPulse = false;
      if (attackHandMatches) {
        long lastSeenAttackEpoch = LAST_ATTACK_TRIGGER_EPOCH.getOrDefault(arm, 0L);
        if (attackEpoch > lastSeenAttackEpoch) {
          attackTrackerPulse = true;
          LAST_ATTACK_TRIGGER_EPOCH.put(arm, attackEpoch);
        }
      }

      boolean miningTrackerPulse = false;
      if (isMainArm) {
        long lastSeenMiningEpoch = LAST_MINING_TRIGGER_EPOCH.getOrDefault(arm, 0L);
        if (miningEpoch > lastSeenMiningEpoch) {
          miningTrackerPulse = true;
          LAST_MINING_TRIGGER_EPOCH.put(arm, miningEpoch);
        }
      }

      if (runtime.initialized) {
        boolean jumpTransition = !onGround
          && runtime.lastOnGround
          && (move.y > 0.04 || client.options != null && client.options.jumpKey.isPressed());
        if (jumpTransition) {
          runtime.jumpEventId++;
          runtime.jumpGraceTicks = 2;
        }

        if (runtime.jumpGraceTicks > 0) {
          jumpPulse = true;
          runtime.jumpGraceTicks--;
        }

        boolean landingTransition = onGround && !runtime.lastOnGround;
        if (landingTransition) {
          runtime.landingEventId++;
          runtime.landingGraceTicks = 2;
        }

        if (onGround && runtime.landingGraceTicks > 0) {
          landingPulse = true;
          runtime.landingGraceTicks--;
        } else if (!onGround) {
          runtime.landingGraceTicks = 0;
        }

        boolean attackTransition = attackHandMatches && (player.handSwinging && !runtime.lastSwinging || attackKeyDown && !runtime.lastAttackKeyDown);
        if (attackTransition || attackTrackerPulse) {
          runtime.attackEventId++;
          runtime.attackGraceTicks = 2;
        }

        if (runtime.attackGraceTicks > 0) {
          attackingPulse = true;
          runtime.attackGraceTicks--;
        }

        if (miningTrackerPulse) {
          runtime.miningEventId++;
          runtime.miningGraceTicks = 2;
        }

        if (runtime.miningGraceTicks > 0) {
          miningPulse = true;
          runtime.miningGraceTicks--;
        }

        if (useHandMatches) {
          long lastSeenEpoch = LAST_USE_TRIGGER_EPOCH.getOrDefault(arm, 0L);
          if (useEpoch > lastSeenEpoch) {
            useItemPulse = true;
            LAST_USE_TRIGGER_EPOCH.put(arm, useEpoch);
          }
        }
      } else {
        runtime.initialized = true;
        if (attackTrackerPulse) {
          runtime.attackEventId++;
          runtime.attackGraceTicks = 1;
          attackingPulse = true;
        }

        if (miningTrackerPulse) {
          runtime.miningEventId++;
          runtime.miningGraceTicks = 1;
          miningPulse = true;
        }

        if (useHandMatches) {
          long lastSeenEpoch = LAST_USE_TRIGGER_EPOCH.getOrDefault(arm, 0L);
          if (useEpoch > lastSeenEpoch) {
            useItemPulse = true;
            LAST_USE_TRIGGER_EPOCH.put(arm, useEpoch);
          }
        }
      }

      runtime.lastOnGround = onGround;
      runtime.lastAttackKeyDown = attackKeyDown;
      runtime.lastSwinging = player.handSwinging;
      mining = mining || miningPulse;
      useItem = useItem || useItemPulse;
      long useItemEventId = useItemPulse ? useEpoch : 0L;
      return new ModelPartsParticleSystem.TriggerContext(
        jumpPulse,
        landingPulse,
        walking,
        sprinting,
        swimming,
        falling,
        fallDistance,
        attackingPulse,
        useItem,
        mining,
        runtime.jumpEventId,
        runtime.landingEventId,
        runtime.attackEventId,
        runtime.miningEventId,
        useItemEventId
      );
    } else {
      return ModelPartsParticleSystem.TriggerContext.EMPTY;
    }
  }

  private static boolean isDamageableAttackTarget(HitResult hit) {
    if (hit instanceof EntityHitResult entityHit) {
      Entity entity = entityHit.getEntity();
      if (entity == null) {
        return false;
      } else if (!entity.isAlive() || entity.isSpectator()) {
        return false;
      } else {
        return !entity.isAttackable() ? false : !entity.isInvulnerable();
      }
    } else {
      return false;
    }
  }

  private static Hand resolveHand(ClientPlayerEntity player, Arm arm) {
    if (player != null && arm != null) {
      boolean mainRight = player.getMainArm() == Arm.RIGHT;
      if (arm == Arm.RIGHT) {
        return mainRight ? Hand.MAIN_HAND : Hand.OFF_HAND;
      } else {
        return mainRight ? Hand.OFF_HAND : Hand.MAIN_HAND;
      }
    } else {
      return Hand.MAIN_HAND;
    }
  }

  private static boolean isParticleSuppressedByActiveItemAnimation(Arm arm) {
    if (arm == null) {
      return false;
    } else {
      PunchyTuningConfig.CustomAnimationEntry entry = BedrockItemAnimationManager.getActiveEntry(arm);
      return entry != null && Boolean.TRUE.equals(entry.disable_all_particles);
    }
  }

  private static boolean matchesDefinitionTriggers(
    MinecraftClient client, ModelPartsParticleSystem.ParticleScriptSpec spec, ModelPartsParticleSystem.TriggerContext context
  ) {
    if (spec != null && context != null && hasDefinitionTriggers(spec)) {
      MiningActionTracker.Target miningTarget = resolveMiningTarget(client, spec);
      if (spec.triggerModeAny) {
        boolean anyConfigured = false;
        boolean anyMatched = false;
        if (spec.triggerJump) {
          anyConfigured = true;
          anyMatched |= context.jump;
        }

        if (spec.triggerLanding) {
          anyConfigured = true;
          anyMatched |= context.landing;
        }

        if (spec.triggerWalking) {
          anyConfigured = true;
          anyMatched |= context.walking;
        }

        if (spec.triggerSprinting) {
          anyConfigured = true;
          anyMatched |= context.sprinting;
        }

        if (spec.triggerSwimming) {
          anyConfigured = true;
          anyMatched |= context.swimming;
        }

        if (spec.triggerFalling) {
          anyConfigured = true;
          anyMatched |= context.falling && context.fallDistance + 1.0E-4F >= spec.triggerFallingMinBlocks;
        }

        if (spec.triggerAttacking) {
          anyConfigured = true;
          anyMatched |= context.attacking;
        }

        if (spec.triggerUseItem) {
          anyConfigured = true;
          anyMatched |= context.useItem;
        }

        if (spec.triggerMining) {
          anyConfigured = true;
          anyMatched |= context.mining;
        }

        if (spec.triggerBiomeNames != null && !spec.triggerBiomeNames.isEmpty()) {
          anyConfigured = true;
          anyMatched |= matchesBiomeNames(client, spec.triggerBiomeNames);
        }

        if (hasMiningTargetFilter(spec)) {
          if (!anyConfigured) {
            return matchesMiningTarget(spec, miningTarget);
          }

          if (!matchesMiningTarget(spec, miningTarget)) {
            return false;
          }
        }

        return !anyConfigured || anyMatched;
      } else if (spec.triggerJump && !context.jump) {
        return false;
      } else if (spec.triggerLanding && !context.landing) {
        return false;
      } else if (spec.triggerWalking && !context.walking) {
        return false;
      } else if (spec.triggerSprinting && !context.sprinting) {
        return false;
      } else if (spec.triggerSwimming && !context.swimming) {
        return false;
      } else {
        if (spec.triggerFalling) {
          if (!context.falling) {
            return false;
          }

          if (context.fallDistance + 1.0E-4F < spec.triggerFallingMinBlocks) {
            return false;
          }
        }

        if (spec.triggerAttacking && !context.attacking) {
          return false;
        } else if (spec.triggerUseItem && !context.useItem) {
          return false;
        } else if (spec.triggerMining && !context.mining) {
          return false;
        } else {
          return spec.triggerBiomeNames != null && !spec.triggerBiomeNames.isEmpty() && !matchesBiomeNames(client, spec.triggerBiomeNames)
            ? false
            : !hasMiningTargetFilter(spec) || matchesMiningTarget(spec, miningTarget);
        }
      }
    } else {
      return true;
    }
  }

  private static boolean matchesBiomeNames(MinecraftClient client, Set<String> targets) {
    if (client != null && client.world != null && client.player != null && targets != null && !targets.isEmpty()) {
      World level = client.world;
      BlockPos pos = client.player.getBlockPos();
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

  private static MiningActionTracker.Target resolveMiningTarget(MinecraftClient client, ModelPartsParticleSystem.ParticleScriptSpec spec) {
    if (!hasMiningTargetFilter(spec)) {
      return null;
    } else {
      MiningActionTracker.Target tracked = MiningActionTracker.peekTarget();
      if (tracked != null) {
        return tracked;
      } else {
        tracked = MiningActionTracker.peekRecentTarget(250000000L);
        if (tracked != null) {
          return tracked;
        } else if (isAnyBlockFaceTarget(spec) && client != null && client.world != null && client.crosshairTarget instanceof BlockHitResult blockHit) {
          BlockPos var7 = blockHit.getBlockPos();
          BlockState state = client.world.getBlockState(var7);
          return var7 != null && state != null && !state.isAir()
            ? new MiningActionTracker.Target(var7, blockHit.getSide(), state, blockHit.getPos())
            : null;
        } else {
          return null;
        }
      }
    }
  }

  private static boolean hasMiningTargetFilter(ModelPartsParticleSystem.ParticleScriptSpec spec) {
    return spec == null
      ? false
      : isAnyBlockFaceTarget(spec)
        || spec.triggerBlockIds != null && !spec.triggerBlockIds.isEmpty()
        || spec.triggerBlockState != null && !spec.triggerBlockState.isEmpty();
  }

  private static boolean matchesMiningTarget(ModelPartsParticleSystem.ParticleScriptSpec spec, MiningActionTracker.Target target) {
    if (!hasMiningTargetFilter(spec)) {
      return true;
    } else if (target != null && target.state() != null && !target.state().isAir()) {
      return spec.triggerBlockIds != null && !spec.triggerBlockIds.isEmpty() && !matchesBlockSelectors(target.state(), spec.triggerBlockIds)
        ? false
        : spec.triggerBlockState == null || spec.triggerBlockState.isEmpty() || matchesRequiredBlockState(target.state(), spec.triggerBlockState);
    } else {
      return false;
    }
  }

  private static boolean matchesBlockSelectors(BlockState state, Set<String> selectors) {
    if (state != null && selectors != null && !selectors.isEmpty()) {
      Identifier blockId = Registries.BLOCK.getId(state.getBlock());
      if (blockId == null) {
        return false;
      } else {
        String current = blockId.toString();

        for (String entry : selectors) {
          if (entry != null && !entry.isBlank()) {
            String normalized = entry.trim().toLowerCase(Locale.ROOT);
            if (normalized.startsWith("#")) {
              Identifier tagId = Identifier.tryParse(normalized.substring(1));
              if (tagId != null && state.isIn(TagKey.of(RegistryKeys.BLOCK, tagId))) {
                return true;
              }
            } else {
              Identifier parsed = Identifier.tryParse(normalized);
              if (parsed != null && current.equals(parsed.toString())) {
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
  }

  private static boolean matchesRequiredBlockState(BlockState state, Map<String, String> required) {
    if (required != null && !required.isEmpty()) {
      if (state == null) {
        return false;
      } else {
        for (Entry<String, String> entry : required.entrySet()) {
          String key = entry.getKey();
          String wanted = entry.getValue();
          if (key != null && !key.isBlank() && wanted != null && !wanted.isBlank()) {
            Property<?> property = findBlockProperty(state, key.trim());
            if (property == null) {
              return false;
            }

            String actual = String.valueOf(state.get(property));
            if (!wanted.trim().equalsIgnoreCase(actual)) {
              return false;
            }
          }
        }

        return true;
      }
    } else {
      return true;
    }
  }

  private static Property<?> findBlockProperty(BlockState state, String name) {
    if (state != null && name != null && !name.isBlank()) {
      for (Property<?> property : state.getProperties()) {
        if (property.getName().equalsIgnoreCase(name)) {
          return property;
        }
      }

      return null;
    } else {
      return null;
    }
  }

  private static boolean hasDefinitionTriggers(ModelPartsParticleSystem.ParticleScriptSpec spec) {
    return spec == null
      ? false
      : spec.triggerJump
        || spec.triggerLanding
        || spec.triggerWalking
        || spec.triggerSprinting
        || spec.triggerSwimming
        || spec.triggerFalling
        || spec.triggerAttacking
        || spec.triggerUseItem
        || spec.triggerMining
        || spec.hasAnimationTrigger()
        || spec.triggerBiomeNames != null && !spec.triggerBiomeNames.isEmpty()
        || hasMiningTargetFilter(spec);
  }

  private static boolean hasPulseTriggers(ModelPartsParticleSystem.ParticleScriptSpec spec) {
    if (spec == null) {
      return false;
    } else {
      boolean hasPulse = hasAnyPulseTriggers(spec);
      if (!hasPulse) {
        return false;
      } else {
        boolean hasContinuous = spec.triggerWalking
          || spec.triggerSprinting
          || spec.triggerSwimming
          || spec.triggerFalling
          || spec.triggerMining
          || spec.triggerBiomeNames != null && !spec.triggerBiomeNames.isEmpty();
        return !hasContinuous;
      }
    }
  }

  private static boolean hasAnyPulseTriggers(ModelPartsParticleSystem.ParticleScriptSpec spec) {
    return spec == null
      ? false
      : spec.triggerJump || spec.triggerLanding || spec.triggerAttacking || spec.triggerUseItem || spec.triggerMining || spec.hasAnimationTrigger();
  }

  private static boolean consumePulseEvents(ModelPartsParticleSystem.PassiveEmitter emitter, Arm arm, ModelPartsParticleSystem.TriggerContext context) {
    if (emitter != null && context != null && emitter.spec != null) {
      boolean emit = false;
      if (emitter.spec.triggerJump && context.jump && context.jumpEventId > emitter.lastJumpEventId) {
        emitter.lastJumpEventId = context.jumpEventId;
        emit = true;
      }

      if (emitter.spec.triggerLanding && context.landing && context.landingEventId > emitter.lastLandingEventId) {
        emitter.lastLandingEventId = context.landingEventId;
        emit = true;
      }

      if (emitter.spec.triggerAttacking && context.attacking && context.attackEventId > emitter.lastAttackEventId) {
        emitter.lastAttackEventId = context.attackEventId;
        emit = true;
      }

      if (emitter.spec.triggerMining && context.mining && context.miningEventId > emitter.lastMiningEventId) {
        emitter.lastMiningEventId = context.miningEventId;
        emit = true;
      }

      if (emitter.spec.triggerUseItem && context.useItemEventId > emitter.lastUseItemEventId) {
        emitter.lastUseItemEventId = context.useItemEventId;
        emit = true;
      }

      if (consumeAnimationPulse(emitter, arm)) {
        emit = true;
      }

      return emit;
    } else {
      return false;
    }
  }

  private static boolean consumeAnimationPulse(ModelPartsParticleSystem.PassiveEmitter emitter, Arm arm) {
    if (emitter != null && emitter.spec != null && arm != null && emitter.spec.hasAnimationTrigger()) {
      ModelPartsParticleSystem.AnimationTriggerWindow window = ANIMATION_TRIGGER_WINDOWS.get(arm);
      if (window == null || !window.active || window.serial <= 0L) {
        return false;
      } else if (emitter.lastAnimationWindowSerial == window.serial) {
        return false;
      } else {
        emitter.lastAnimationWindowSerial = window.serial;
        String wantedName = emitter.spec.triggerAnimationName == null ? "" : emitter.spec.triggerAnimationName.trim();
        String currentName = window.currentClipName == null ? "" : window.currentClipName;
        if (!wantedName.isBlank() && !currentName.isBlank() && wantedName.equalsIgnoreCase(currentName)) {
          float targetTime = MathHelper.clamp(emitter.spec.triggerAnimationTimecode, 0.0F, Math.max(0.0F, window.clipLengthSeconds));
          float start = window.previousTimeSeconds;
          float end = window.currentTimeSeconds;
          if (window.clipChanged) {
            start = -1.0E-4F;
          }

          if (window.looping && end + 1.0E-4F < start && window.clipLengthSeconds > 1.0E-4F) {
            boolean tail = targetTime > start + 1.0E-4F && targetTime <= window.clipLengthSeconds + 1.0E-4F;
            boolean head = targetTime >= -1.0E-4F && targetTime <= end + 1.0E-4F;
            return tail || head;
          } else {
            return targetTime > start + 1.0E-4F && targetTime <= end + 1.0E-4F;
          }
        } else {
          return false;
        }
      }
    } else {
      return false;
    }
  }

  private static void updateAnimationTriggerWindow(Arm arm, AnimationClip previousClip, float previousTime, AnimationClip currentClip, float currentTime) {
    if (arm != null && currentClip != null) {
      ModelPartsParticleSystem.AnimationTriggerWindow window = ANIMATION_TRIGGER_WINDOWS.computeIfAbsent(
        arm, key -> new ModelPartsParticleSystem.AnimationTriggerWindow()
      );
      window.serial++;
      window.active = true;
      window.currentClipName = currentClip.getName();
      window.currentTimeSeconds = currentTime;
      window.previousTimeSeconds = previousClip != currentClip ? -1.0E-4F : previousTime;
      window.clipLengthSeconds = Math.max(0.0F, currentClip.getLength());
      window.looping = currentClip.isLoop();
      window.clipChanged = previousClip != currentClip;
    } else {
      ANIMATION_TRIGGER_WINDOWS.remove(arm);
    }
  }

  private static boolean canEmitByInterval(ModelPartsParticleSystem.ParticleScriptSpec spec, ModelPartsParticleSystem.PassiveEmitter emitter, long nowNanos) {
    return spec != null && emitter != null
      ? canEmitByInterval(spec.emitIntervalSeconds, nowNanos, emitter.lastEmitNanos, n -> emitter.lastEmitNanos = n)
      : false;
  }

  private static boolean canEmitByInterval(ModelPartsParticleSystem.ParticleScriptSpec spec, ModelPartsParticleSystem.ActiveEmitter emitter, long nowNanos) {
    return spec != null && emitter != null
      ? canEmitByInterval(spec.emitIntervalSeconds, nowNanos, emitter.lastEmitNanos, n -> emitter.lastEmitNanos = n)
      : false;
  }

  private static boolean canEmitByInterval(float intervalSeconds, long nowNanos, long lastEmitNanos, LongConsumer setter) {
    if (intervalSeconds <= 0.0F) {
      if (setter != null) {
        setter.accept(nowNanos);
      }

      return true;
    } else {
      long intervalNanos = (long)Math.max(1.0F, intervalSeconds * 1.0E9F);
      if (lastEmitNanos > 0L && nowNanos - lastEmitNanos < intervalNanos) {
        return false;
      } else {
        if (setter != null) {
          setter.accept(nowNanos);
        }

        return true;
      }
    }
  }

  private static void emitFromActiveEmittersRender(MinecraftClient client, ClientPlayerEntity player, Arm arm, Map<String, Matrix4f> renderBoneTransforms) {
    List<ModelPartsParticleSystem.ActiveEmitter> emitters = EMITTERS.get(arm);
    if (emitters != null && !emitters.isEmpty() && client != null && renderBoneTransforms != null && !renderBoneTransforms.isEmpty()) {
      long now = System.nanoTime();
      long last = LAST_EMITTER_RENDER_NANOS.getOrDefault(arm, 0L);
      LAST_EMITTER_RENDER_NANOS.put(arm, now);
      float dt = last <= 0L ? 0.016666668F : (float)((now - last) / 1.0E9);
      dt = MathHelper.clamp(dt, 0.0F, 0.1F);

      for (int i = emitters.size() - 1; i >= 0; i--) {
        ModelPartsParticleSystem.ActiveEmitter emitter = emitters.get(i);
        if (emitter != null && emitter.spec != null) {
          emitter.ageSeconds += dt;
          float totalSeconds = Math.max(0.05F, emitter.totalTicks / 20.0F);
          if (emitter.ageSeconds > totalSeconds + 1.0E-4F) {
            emitters.remove(i);
          } else {
            float progress = MathHelper.clamp(emitter.ageSeconds / totalSeconds, 0.0F, 1.0F);
            float lifeScale = emitter.spec.emitFullAnimation ? 1.0F : applyEase(emitter.spec.emitEase, progress);
            if (emitter.spec.emitIntervalSeconds > 0.0F) {
              if (canEmitByInterval(emitter.spec, emitter, now)) {
                spawnEventFromRender(
                  client, player, arm, renderBoneTransforms, new ModelPartsParticleSystem.PendingParticleEvent(emitter.spec, -1.0F, lifeScale)
                );
              }
            } else {
              emitter.accumulator = emitter.accumulator + emitter.spec.ratePerSecond * lifeScale * dt;
              int pulses = (int)Math.floor(emitter.accumulator);
              if (pulses > 0) {
                emitter.accumulator -= pulses;

                for (int j = 0; j < pulses; j++) {
                  spawnEventFromRender(
                    client, player, arm, renderBoneTransforms, new ModelPartsParticleSystem.PendingParticleEvent(emitter.spec, -1.0F, lifeScale)
                  );
                }
              }
            }
          }
        } else {
          emitters.remove(i);
        }
      }
    }
  }

  public static void renderForArm(MinecraftClient client, Arm arm, VertexConsumerProvider buffer, MatrixStack poseStack, int packedLight) {
    if (!PunchyConfig.enableParticles()) {
      if (arm != null) {
        resetArm(arm);
      }
    } else if (isParticleSuppressedByActiveItemAnimation(arm)) {
      resetArm(arm);
    } else if (client != null && client.world != null && arm != null && buffer != null && poseStack != null) {
      tickRenderParticles(client, arm);
      List<ModelPartsParticleSystem.RenderParticle> particles = ACTIVE_RENDER_PARTICLES.get(arm);
      if (particles != null && !particles.isEmpty()) {
        Camera camera = client.gameRenderer == null ? null : client.gameRenderer.getCamera();
        if (camera != null && camera.getPos() != null && camera.getRotation() != null) {
          Quaternionf cameraRot = new Quaternionf(camera.getRotation());
          Vec3d cameraPos = camera.getPos();
          boolean shaderPackInUse = isShaderPackInUse();
          Matrix4f localRenderPose = RENDER_ROOT.get(arm);
          if (localRenderPose == null) {
            localRenderPose = poseStack.peek().getPositionMatrix();
          }

          int renderedCount = 0;
          int skippedTiny = 0;
          int skippedInvalid = 0;
          int localPendingCount = 0;
          int localReleasedWaitingCount = 0;
          int worldCount = 0;

          for (ModelPartsParticleSystem.RenderParticle particle : particles) {
            if (particle != null
              && (!particle.brightAtDark && !particle.glowTargetMenu || PunchyConfig.enableBlurGlowAtDark())
              && (!particle.renderInWorldPass || particle.localSpace)) {
              if (particle.localSpace) {
                if (particle.pendingWorldRelease) {
                  localPendingCount++;
                } else {
                  localReleasedWaitingCount++;
                }
              } else {
                worldCount++;
              }

              float progress = particle.totalTicks <= 1 ? 1.0F : MathHelper.clamp(particle.ageTicks / particle.totalTicks, 0.0F, 1.0F);
              float eased = applyEase(particle.ease, progress);
              float size = MathHelper.lerp(eased, particle.sizeStart, particle.sizeEnd);
              float alpha = MathHelper.lerp(eased, particle.alphaStart, particle.alphaEnd);
              if (!(size <= 1.0E-4F) && !(alpha <= 0.001F)) {
                MatrixStack worldStack = new MatrixStack();
                Vector3f renderPos;
                if (particle.localSpace) {
                  renderPos = particle.ignoreItemRotationForLayer
                    ? renderPointIgnoringPoseRotation(localRenderPose, particle.position, cameraRot, shaderPackInUse)
                    : transformRenderPoint(localRenderPose, particle.position);
                  worldStack.translate(renderPos.x, renderPos.y, renderPos.z);
                  if (!shaderPackInUse || particle.pendingWorldRelease) {
                    worldStack.multiply(cameraRot);
                  }

                  tryReleaseParticleFromRenderedPose(client, arm, particle, localRenderPose, cameraPos, cameraRot, renderPos, shaderPackInUse);
                  boolean immediateWorldRelease = particle.pendingWorldRelease
                    && (shaderPackInUse || particle.worldReleaseDelayNanos <= 0L)
                    && particle.renderInWorldPass;
                  if (immediateWorldRelease) {
                    continue;
                  }
                } else {
                  if (isParticleOccludedByWorld(client, cameraPos, particle.position)) {
                    continue;
                  }

                  Vec3d delta = particle.position.subtract(cameraPos);
                  renderPos = new Vector3f((float)delta.x, (float)delta.y, (float)delta.z);
                  worldStack.translate(renderPos.x, renderPos.y, renderPos.z);
                  if (!shaderPackInUse) {
                    worldStack.multiply(cameraRot);
                  }
                }

                if (!isFinite(renderPos)) {
                  skippedInvalid++;
                } else {
                  Identifier baseTexture = particle.texture != null ? particle.texture : DEFAULT_PARTICLE_TEXTURE;
                  Identifier texture = resolveAnimatedParticleTexture(client, particle, baseTexture);
                  int sampledLight = resolveParticleWorldLight(client, particle, arm, cameraPos, renderPos, packedLight);
                  float darkGlowFactor = resolveBrightAtDarkGlowFactor(client, particle, sampledLight);
                  alpha = resolveParticleRenderAlpha(client, particle, sampledLight, alpha);
                  if (alpha <= 0.001F) {
                    skippedInvalid++;
                  } else {
                    int light = resolveParticleLight(client, particle, sampledLight);
                    float baseRed = MathHelper.clamp(particle.red, 0.0F, 1.0F);
                    float baseGreen = MathHelper.clamp(particle.green, 0.0F, 1.0F);
                    float baseBlue = MathHelper.clamp(particle.blue, 0.0F, 1.0F);
                    boolean emissiveActive = isParticleEmissiveActive(client, particle) || darkGlowFactor > 0.001F;
                    if (particle.lockInModel && emissiveActive) {
                      RenderLayer lockType = emissiveOverlayRenderType(texture, shaderPackInUse, false, particle.emissiveClamp);
                      VertexConsumer lockConsumer = buffer.getBuffer(lockType);
                      float lockAlpha = particle.brightAtDark ? Math.min(1.0F, alpha * darkGlowFactor) : alpha;
                      addBillboardQuad(
                        worldStack.peek(), lockConsumer, new Vector3f(0.0F, 0.0F, 0.0F), size, lockAlpha, 15728880, baseRed, baseGreen, baseBlue
                      );
                      renderedCount++;
                    } else {
                      boolean allowEmissiveOverlay = emissiveActive
                        && (particle.lightPercent < 0.0F || particle.lightPercent >= 99.999F)
                        && !particle.lockInModel;
                      boolean emissiveOnlyPass = allowEmissiveOverlay && !particle.emissiveBlur && particle.emissiveStrength >= 100;
                      if (!emissiveOnlyPass) {
                        VertexConsumer baseConsumer = buffer.getBuffer(RenderLayer.getEntityTranslucent(texture));
                        addBillboardQuad(
                          worldStack.peek(), baseConsumer, new Vector3f(0.0F, 0.0F, 0.0F), size, alpha, light, baseRed, baseGreen, baseBlue
                        );
                      }

                      if (allowEmissiveOverlay) {
                        float emissiveBase = emissionToBaseIntensity(particle.emissiveStrength);
                        float emissiveGlow = emissionToExtraGlow(particle.emissiveStrength);
                        if (emissiveBase > 0.0F || emissiveGlow > 0.0F) {
                          float colorScale = Math.min(1.0F, emissiveBase);
                          float red = MathHelper.clamp(baseRed * colorScale, 0.0F, 1.0F);
                          float green = MathHelper.clamp(baseGreen * colorScale, 0.0F, 1.0F);
                          float blue = MathHelper.clamp(baseBlue * colorScale, 0.0F, 1.0F);
                          float overlayAlpha = emissiveOnlyPass ? alpha : Math.min(1.0F, alpha * 0.55F);
                          if (particle.brightAtDark) {
                            overlayAlpha *= darkGlowFactor;
                          }

                          RenderLayer emissiveType = emissiveOverlayRenderType(texture, shaderPackInUse, particle.emissiveBlur, particle.emissiveClamp);
                          VertexConsumer emissiveConsumer = buffer.getBuffer(emissiveType);
                          addBillboardQuad(
                            worldStack.peek(), emissiveConsumer, new Vector3f(0.0F, 0.0F, 0.0F), size, overlayAlpha, 15728880, red, green, blue
                          );
                        }

                        if (particle.emissiveBlur && emissiveGlow > 0.0F) {
                          float red = MathHelper.clamp(baseRed * Math.min(1.0F, emissiveBase), 0.0F, 1.0F);
                          float green = MathHelper.clamp(baseGreen * Math.min(1.0F, emissiveBase), 0.0F, 1.0F);
                          float blue = MathHelper.clamp(baseBlue * Math.min(1.0F, emissiveBase), 0.0F, 1.0F);
                          float glowBoost = 1.0F + emissiveGlow * 1.5F;
                          float blurScale = 1.08F + emissiveGlow * 0.08F;
                          float blurColor = Math.min(1.0F, 0.6F + emissiveGlow * 0.4F);
                          float blurAlpha = Math.min(1.0F, alpha * 0.4F * glowBoost);
                          if (particle.brightAtDark) {
                            blurAlpha *= darkGlowFactor;
                          }

                          addEmissiveBlurHalo(
                            worldStack.peek(),
                            buffer,
                            texture,
                            shaderPackInUse,
                            particle.emissiveClamp,
                            size,
                            blurScale,
                            blurAlpha,
                            MathHelper.clamp(red * blurColor, 0.0F, 1.0F),
                            MathHelper.clamp(green * blurColor, 0.0F, 1.0F),
                            MathHelper.clamp(blue * blurColor, 0.0F, 1.0F)
                          );
                        }
                      }

                      renderedCount++;
                    }
                  }
                }
              } else {
                skippedTiny++;
              }
            }
          }

          if (renderedCount == 0 && !particles.isEmpty()) {
          }
        }
      }
    }
  }

  public static void renderReleasedParticlesInWorld(MinecraftClient client, VertexConsumerProvider buffer, MatrixStack worldBasePose) {
    if (client != null && client.world != null && buffer != null && worldBasePose != null) {
      Camera camera = client.gameRenderer == null ? null : client.gameRenderer.getCamera();
      if (camera != null && camera.getPos() != null && camera.getRotation() != null) {
        Quaternionf cameraRot = new Quaternionf(camera.getRotation());
        Vec3d cameraPos = camera.getPos();
        boolean shaderPackInUse = isShaderPackInUse();
        int submitted = 0;

        for (Arm arm : Arm.values()) {
          List<ModelPartsParticleSystem.RenderParticle> particles = ACTIVE_RENDER_PARTICLES.get(arm);
          if (particles != null && !particles.isEmpty()) {
            for (ModelPartsParticleSystem.RenderParticle particle : particles) {
              if (particle != null
                && particle.renderInWorldPass
                && (!particle.brightAtDark && !particle.glowTargetMenu || PunchyConfig.enableBlurGlowAtDark())
                && !particle.lockInModel) {
                boolean previewBehindLocal = particle.localSpace
                  && particle.pendingWorldRelease
                  && particle.pendingReleaseSnapshotReady
                  && particle.worldPreviewBehindLocal;
                if (!particle.localSpace || previewBehindLocal) {
                  float progress = particle.totalTicks <= 1 ? 1.0F : MathHelper.clamp(particle.ageTicks / particle.totalTicks, 0.0F, 1.0F);
                  float eased = applyEase(particle.ease, progress);
                  float size = MathHelper.lerp(eased, particle.sizeStart, particle.sizeEnd);
                  float alpha = MathHelper.lerp(eased, particle.alphaStart, particle.alphaEnd);
                  if (!(size <= 1.0E-4F) && !(alpha <= 0.001F)) {
                    Vec3d worldPos = previewBehindLocal && particle.pendingReleaseWorldPos != null ? particle.pendingReleaseWorldPos : particle.position;
                    if (previewBehindLocal) {
                      worldPos = pushBehindLocalLayer(cameraPos, worldPos, particle.worldPreviewBehindLocalBias, cameraRot);
                    }

                    if (!isParticleOccludedByWorld(client, cameraPos, worldPos)) {
                      Vec3d delta = worldPos.subtract(cameraPos);
                      Vector3f renderPos = new Vector3f((float)delta.x, (float)delta.y, (float)delta.z);
                      if (isFinite(renderPos)) {
                        MatrixStack worldStack = new MatrixStack();
                        worldStack.peek().getPositionMatrix().set(worldBasePose.peek().getPositionMatrix());
                        worldStack.peek().getNormalMatrix().set(worldBasePose.peek().getNormalMatrix());
                        worldStack.translate(renderPos.x, renderPos.y, renderPos.z);
                        worldStack.multiply(cameraRot);
                        Identifier baseTexture = particle.texture != null ? particle.texture : DEFAULT_PARTICLE_TEXTURE;
                        Identifier texture = resolveAnimatedParticleTexture(client, particle, baseTexture);
                        int sampledLight = resolveParticleWorldLight(client, particle, arm, cameraPos, renderPos, 0);
                        float darkGlowFactor = resolveBrightAtDarkGlowFactor(client, particle, sampledLight);
                        alpha = resolveParticleRenderAlpha(client, particle, sampledLight, alpha);
                        if (!(alpha <= 0.001F)) {
                          int light = resolveParticleLight(client, particle, sampledLight);
                          float baseRed = MathHelper.clamp(particle.red, 0.0F, 1.0F);
                          float baseGreen = MathHelper.clamp(particle.green, 0.0F, 1.0F);
                          float baseBlue = MathHelper.clamp(particle.blue, 0.0F, 1.0F);
                          boolean allowEmissiveOverlay = (isParticleEmissiveActive(client, particle) || darkGlowFactor > 0.001F)
                            && (particle.lightPercent < 0.0F || particle.lightPercent >= 99.999F);
                          boolean emissiveOnlyPass = allowEmissiveOverlay && !particle.emissiveBlur && particle.emissiveStrength >= 100;
                          if (!emissiveOnlyPass) {
                            VertexConsumer baseConsumer = buffer.getBuffer(RenderLayer.getEntityTranslucent(texture));
                            addBillboardQuad(
                              worldStack.peek(), baseConsumer, new Vector3f(0.0F, 0.0F, 0.0F), size, alpha, light, baseRed, baseGreen, baseBlue
                            );
                            submitted++;
                          }

                          if (allowEmissiveOverlay) {
                            float emissiveBase = emissionToBaseIntensity(particle.emissiveStrength);
                            float emissiveGlow = emissionToExtraGlow(particle.emissiveStrength);
                            if (emissiveBase > 0.0F || emissiveGlow > 0.0F) {
                              float colorScale = Math.min(1.0F, emissiveBase);
                              float red = MathHelper.clamp(baseRed * colorScale, 0.0F, 1.0F);
                              float green = MathHelper.clamp(baseGreen * colorScale, 0.0F, 1.0F);
                              float blue = MathHelper.clamp(baseBlue * colorScale, 0.0F, 1.0F);
                              float overlayAlpha = emissiveOnlyPass ? alpha : Math.min(1.0F, alpha * 0.55F);
                              if (particle.brightAtDark) {
                                overlayAlpha *= darkGlowFactor;
                              }

                              RenderLayer emissiveType = emissiveOverlayRenderType(texture, shaderPackInUse, particle.emissiveBlur, particle.emissiveClamp);
                              VertexConsumer emissiveConsumer = buffer.getBuffer(emissiveType);
                              addBillboardQuad(
                                worldStack.peek(), emissiveConsumer, new Vector3f(0.0F, 0.0F, 0.0F), size, overlayAlpha, 15728880, red, green, blue
                              );
                            }

                            if (particle.emissiveBlur && emissiveGlow > 0.0F) {
                              float red = MathHelper.clamp(baseRed * Math.min(1.0F, emissiveBase), 0.0F, 1.0F);
                              float green = MathHelper.clamp(baseGreen * Math.min(1.0F, emissiveBase), 0.0F, 1.0F);
                              float blue = MathHelper.clamp(baseBlue * Math.min(1.0F, emissiveBase), 0.0F, 1.0F);
                              float glowBoost = 1.0F + emissiveGlow * 1.5F;
                              float blurScale = 1.08F + emissiveGlow * 0.08F;
                              float blurColor = Math.min(1.0F, 0.6F + emissiveGlow * 0.4F);
                              float blurAlpha = Math.min(1.0F, alpha * 0.4F * glowBoost);
                              if (particle.brightAtDark) {
                                blurAlpha *= darkGlowFactor;
                              }

                              addEmissiveBlurHalo(
                                worldStack.peek(),
                                buffer,
                                texture,
                                shaderPackInUse,
                                particle.emissiveClamp,
                                size,
                                blurScale,
                                blurAlpha,
                                MathHelper.clamp(red * blurColor, 0.0F, 1.0F),
                                MathHelper.clamp(green * blurColor, 0.0F, 1.0F),
                                MathHelper.clamp(blue * blurColor, 0.0F, 1.0F)
                              );
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }

  private static void collectFromRange(AnimationClip clip, float startExclusive, float endInclusive, List<ModelPartsParticleSystem.PendingParticleEvent> out) {
    if (clip != null && out != null && !(endInclusive + 1.0E-4F < startExclusive)) {
      for (Entry<Float, Set<String>> entry : clip.getTimelineEffectsUpTo(endInclusive)) {
        float time = entry.getKey();
        if (!(time < startExclusive + 1.0E-4F) && !(time > endInclusive + 1.0E-4F)) {
          for (String effect : entry.getValue()) {
            ModelPartsParticleSystem.ParticleScriptSpec spec = parseParticleSpec(effect);
            if (spec != null) {
              out.add(new ModelPartsParticleSystem.PendingParticleEvent(spec, time, 1.0F));
            }
          }
        }
      }
    }
  }

  private static void spawnEvent(
    MinecraftClient client, ClientPlayerEntity player, Arm arm, Map<String, ModelPart> parts, ModelPartsParticleSystem.PendingParticleEvent pending
  ) {
    ModelPartsParticleSystem.ParticleScriptSpec spec = pending.spec;
    if (spec != null) {
      float eased = applyEase(spec.ease, spec.t) * MathHelper.clamp(pending.scale, 0.0F, 1.0F);
      int count = MathHelper.clamp(Math.round(spec.count * eased), 0, 120);
      if (count > 0) {
        if (!(spec.chance < 1.0F) || !(client.world.random.nextFloat() > spec.chance)) {
          ParticleEffect options = resolveParticle(spec.typeId);
          Vec3d base = resolveBoneBase(player, arm, parts, spec.boneName);
          Vec3d orientedOffset = applyBasis(player, arm, effectiveParticleOffset(spec, arm, "bone"));
          Vec3d velocityBase = applyBasis(player, arm, new Vector3f(spec.velocity).mul(eased));
          Vec3d spread = new Vec3d(spec.spread.x, spec.spread.y, spec.spread.z);

          for (int i = 0; i < count; i++) {
            double px = base.x + orientedOffset.x + randomSpread(client, spread.x);
            double py = base.y + orientedOffset.y + randomSpread(client, spread.y);
            double pz = base.z + orientedOffset.z + randomSpread(client, spread.z);
            double vx = velocityBase.x + randomSpread(client, spread.x * 0.25);
            double vy = velocityBase.y + randomSpread(client, spread.y * 0.25);
            double vz = velocityBase.z + randomSpread(client, spread.z * 0.25);
            client.world.addParticle(options, px, py, pz, vx, vy, vz);
          }
        }
      }
    }
  }

  private static void spawnEventFromRender(
    MinecraftClient client,
    ClientPlayerEntity player,
    Arm arm,
    Map<String, Matrix4f> renderBoneTransforms,
    ModelPartsParticleSystem.PendingParticleEvent pending
  ) {
    ModelPartsParticleSystem.ParticleScriptSpec spec = pending.spec;
    if (spec != null) {
      float eased = applyEase(spec.ease, spec.t) * MathHelper.clamp(pending.scale, 0.0F, 1.0F);
      int count = MathHelper.clamp(Math.round(spec.count * eased), 0, 120);
      if (count > 0) {
        if (spec.chance < 1.0F) {
          float roll = client.world.random.nextFloat();
          if (roll > spec.chance) {
            return;
          }
        }

        if (isWorldBlockFaceTarget(spec)) {
          spawnEventFromBlockFace(client, player, arm, pending, eased, count);
        } else {
          String bone = resolveRenderBoneName(renderBoneTransforms, spec.boneName, arm);
          Matrix4f boneTransform = bone == null ? null : renderBoneTransforms.get(bone);
          Matrix4f rootInv = RENDER_ROOT_INV.get(arm);
          Matrix4f localBoneTransform = toLocalBoneTransform(boneTransform, rootInv);
          Vec3d handFallback = resolveHandFallback(client, player, arm);
          Vec3d base = resolveRenderBoneBase(client, player, handFallback, boneTransform, localBoneTransform, arm, spec.projectionMode);
          if (base != null) {
            if (!isFinite(base)) {
              base = handFallback;
            } else if (handFallback != null && base.distanceTo(handFallback) > 8.0) {
              base = handFallback;
            }

            Vector3f renderBoneOffset = effectiveParticleOffset(spec, arm, spec.offsetSpace);
            Vec3d orientedOffset = applyRenderBasis(
              client,
              boneTransform,
              localBoneTransform,
              renderBoneOffset,
              player,
              arm,
              spec.offsetSpace,
              false,
              handFallback,
              spec.projectionMode,
              spec.ignoreModelRotationForEmissionPoint
            );
            Vec3d velocityBase = applyRenderBasis(
              client,
              boneTransform,
              localBoneTransform,
              new Vector3f(spec.velocity).mul(eased),
              player,
              arm,
              spec.velocitySpace,
              true,
              handFallback,
              spec.projectionMode,
              false
            );
            if (orientedOffset == null || !isFinite(orientedOffset)) {
              orientedOffset = Vec3d.ZERO;
            }

            if (velocityBase == null || !isFinite(velocityBase)) {
              velocityBase = Vec3d.ZERO;
            }

            Vec3d spread = new Vec3d(spec.spread.x, spec.spread.y, spec.spread.z);
            ParticleEffect options = resolveParticle(spec.typeId);
            Identifier texture = resolveCustomParticleTexture(spec);
            Vector3f tint = resolveCustomParticleTint(spec);
            int totalTicks = spec.lockInModel ? 2147483647 : Math.max(1, Math.round(spec.lifetimeSeconds * 20.0F));
            float sizeEnd = spec.lockInModel ? spec.sizeStart : spec.sizeEnd;
            float alphaEnd = spec.lockInModel ? spec.alphaStart : spec.alphaEnd;
            float drag = spec.lockInModel ? 1.0F : spec.drag;
            float gravity = spec.lockInModel ? 0.0F : spec.gravity;
            String motionMode = spec.lockInModel ? "linear" : parseMotionMode(spec.motionMode, "linear");
            boolean orbit = !spec.lockInModel && "orbit".equals(motionMode);
            float orbitRadiusWorld = Math.max(0.0F, spec.orbitRadius);
            float orbitRadiusPixels = orbitRadiusWorld * 16.0F;
            float orbitAngularVelocity = spec.orbitSpeed * 6.2831855F / 20.0F;
            float orbitPhaseBase = (float)Math.toRadians(spec.orbitPhaseDegrees);
            List<ModelPartsParticleSystem.RenderParticle> active = ACTIVE_RENDER_PARTICLES.computeIfAbsent(arm, key -> new ArrayList());
            boolean localSimulation = localBoneTransform != null;
            if (!spec.lockInModel || localSimulation) {
              Vector3f localBasePixels = localSimulation ? localBoneTransform.getTranslation(new Vector3f()) : null;
              Vector3f localOffsetPixels = null;
              Vector3f localVelocityPixels = null;
              Vector3f localSpreadPixels = null;
              Vector3f localCenterOffsetPixels = null;
              Vector3f localOrbitAxis = null;
              Vec3d worldCenterOffset = null;
              Vec3d worldOrbitAxis = null;
              if (localSimulation) {
                localOffsetPixels = applyRenderBasisLocal(
                  localBoneTransform, new Vector3f(renderBoneOffset).mul(16.0F), spec.offsetSpace, false, spec.ignoreModelRotationForEmissionPoint
                );
                localVelocityPixels = applyRenderBasisLocal(localBoneTransform, new Vector3f(spec.velocity).mul(eased * 16.0F), spec.velocitySpace, true, false);
                localSpreadPixels = new Vector3f(spec.spread).mul(16.0F);
                localCenterOffsetPixels = applyRenderBasisLocal(
                  localBoneTransform, new Vector3f(spec.orbitCenterOffset).mul(16.0F), spec.motionSpace, false, spec.ignoreModelRotationForEmissionPoint
                );
                localOrbitAxis = applyRenderBasisLocal(localBoneTransform, new Vector3f(spec.orbitAxis), spec.motionSpace, false, false);
              } else {
                worldCenterOffset = applyRenderBasis(
                  client,
                  boneTransform,
                  localBoneTransform,
                  spec.orbitCenterOffset,
                  player,
                  arm,
                  spec.motionSpace,
                  false,
                  handFallback,
                  spec.projectionMode,
                  spec.ignoreModelRotationForEmissionPoint
                );
                worldOrbitAxis = applyRenderBasis(
                  client, boneTransform, localBoneTransform, spec.orbitAxis, player, arm, spec.motionSpace, false, handFallback, spec.projectionMode, false
                );
              }

              if (worldCenterOffset == null || !isFinite(worldCenterOffset)) {
                worldCenterOffset = Vec3d.ZERO;
              }

              if (worldOrbitAxis == null || !isFinite(worldOrbitAxis)) {
                worldOrbitAxis = new Vec3d(0.0, 1.0, 0.0);
              }

              Vec3d normalizedWorldOrbitAxis = normalizeAxis(worldOrbitAxis);
              Vec3d normalizedLocalOrbitAxis = localOrbitAxis == null
                ? new Vec3d(0.0, 1.0, 0.0)
                : normalizeAxis(new Vec3d(localOrbitAxis.x, localOrbitAxis.y, localOrbitAxis.z));
              String lockKeyBase = spec.lockInModel ? spec.lockStableKey : null;

              for (int i = 0; i < count; i++) {
                String lockKey = lockKeyBase == null ? null : lockKeyBase + ":" + i;
                float particleOrbitPhase = orbitPhaseBase + (count > 1 ? 6.2831855F * ((float)i / count) : 0.0F);
                if (localSimulation) {
                  double cx = localBasePixels.x + localOffsetPixels.x + localCenterOffsetPixels.x + randomSpread(client, localSpreadPixels.x);
                  double cy = localBasePixels.y + localOffsetPixels.y + localCenterOffsetPixels.y + randomSpread(client, localSpreadPixels.y);
                  double cz = localBasePixels.z + localOffsetPixels.z + localCenterOffsetPixels.z + randomSpread(client, localSpreadPixels.z);
                  Vec3d center = new Vec3d(cx, cy, cz);
                  Vec3d orbitOffset = orbit ? orbitOffset(normalizedLocalOrbitAxis, orbitRadiusPixels, particleOrbitPhase) : Vec3d.ZERO;
                  Vec3d spawn = center.add(orbitOffset);
                  double vx = spec.lockInModel ? 0.0 : localVelocityPixels.x + randomSpread(client, localSpreadPixels.x * 0.25);
                  double vy = spec.lockInModel ? 0.0 : localVelocityPixels.y + randomSpread(client, localSpreadPixels.y * 0.25);
                  double vz = spec.lockInModel ? 0.0 : localVelocityPixels.z + randomSpread(client, localSpreadPixels.z * 0.25);
                  ModelPartsParticleSystem.RenderParticle particle = new ModelPartsParticleSystem.RenderParticle(
                    spawn,
                    new Vec3d(vx, vy, vz),
                    totalTicks,
                    spec.ease,
                    spec.sizeStart,
                    sizeEnd,
                    spec.alphaStart,
                    alphaEnd,
                    drag,
                    gravity,
                    spec.fullBright,
                    spec.fullDayLight,
                    spec.brightAtDark,
                    spec.glowTargetMenu,
                    spec.lightPercent,
                    spec.emissiveStrength,
                    spec.emissiveBlur,
                    spec.emissiveClamp,
                    texture,
                    tint.x,
                    tint.y,
                    tint.z,
                    spec.debug,
                    spec.lockInModel,
                    lockKey,
                    true,
                    motionMode,
                    center,
                    normalizedLocalOrbitAxis,
                    orbitRadiusPixels,
                    particleOrbitPhase,
                    orbitAngularVelocity
                  );
                  addInHandPipelineParticle(
                    active,
                    particle,
                    false,
                    0L,
                    spec.worldPreviewBehindLocal,
                    spec.worldPreviewBehindLocalBias,
                    spec.ignoreModelRotationForEmissionPoint,
                    spec.syntheticWorldLocal
                  );
                } else {
                  double cx = base.x + orientedOffset.x + worldCenterOffset.x + randomSpread(client, spread.x);
                  double cy = base.y + orientedOffset.y + worldCenterOffset.y + randomSpread(client, spread.y);
                  double cz = base.z + orientedOffset.z + worldCenterOffset.z + randomSpread(client, spread.z);
                  Vec3d center = new Vec3d(cx, cy, cz);
                  Vec3d orbitOffset = orbit ? orbitOffset(normalizedWorldOrbitAxis, orbitRadiusWorld, particleOrbitPhase) : Vec3d.ZERO;
                  Vec3d spawn = center.add(orbitOffset);
                  double vx = spec.lockInModel ? 0.0 : velocityBase.x + randomSpread(client, spread.x * 0.25);
                  double vy = spec.lockInModel ? 0.0 : velocityBase.y + randomSpread(client, spread.y * 0.25);
                  double vz = spec.lockInModel ? 0.0 : velocityBase.z + randomSpread(client, spread.z * 0.25);
                  ModelPartsParticleSystem.RenderParticle particle = new ModelPartsParticleSystem.RenderParticle(
                    spawn,
                    new Vec3d(vx, vy, vz),
                    totalTicks,
                    spec.ease,
                    spec.sizeStart,
                    sizeEnd,
                    spec.alphaStart,
                    alphaEnd,
                    drag,
                    gravity,
                    spec.fullBright,
                    spec.fullDayLight,
                    spec.brightAtDark,
                    spec.glowTargetMenu,
                    spec.lightPercent,
                    spec.emissiveStrength,
                    spec.emissiveBlur,
                    spec.emissiveClamp,
                    texture,
                    tint.x,
                    tint.y,
                    tint.z,
                    false,
                    spec.lockInModel,
                    lockKey,
                    false,
                    motionMode,
                    center,
                    normalizedWorldOrbitAxis,
                    orbitRadiusWorld,
                    particleOrbitPhase,
                    orbitAngularVelocity
                  );
                  addInHandPipelineParticle(
                    active,
                    particle,
                    false,
                    0L,
                    spec.worldPreviewBehindLocal,
                    spec.worldPreviewBehindLocalBias,
                    spec.ignoreModelRotationForEmissionPoint,
                    spec.syntheticWorldLocal
                  );
                }
              }
            }
          }
        }
      }
    }
  }

  private static void spawnEventForItemRender(
    MinecraftClient client, ClientPlayerEntity player, Arm arm, Matrix4f itemRenderMatrix, ModelPartsParticleSystem.PendingParticleEvent pending
  ) {
    ModelPartsParticleSystem.ParticleScriptSpec spec = pending.spec;
    if (spec != null && client != null && arm != null && itemRenderMatrix != null) {
      float eased = applyEase(spec.ease, spec.t) * MathHelper.clamp(pending.scale, 0.0F, 1.0F);
      int count = MathHelper.clamp(Math.round(spec.count * eased), 0, 120);
      if (count > 0) {
        if (!(spec.chance < 1.0F) || client.world == null || !(client.world.random.nextFloat() > spec.chance)) {
          if (isWorldBlockFaceTarget(spec)) {
            spawnEventFromBlockFace(client, player, arm, pending, eased, count);
          } else if (isHeldBlockFaceTarget(spec)) {
            spawnEventForHeldItemBlockFace(client, player, arm, itemRenderMatrix, pending, eased, count);
          } else {
            Vec3d localBase = resolveItemTargetLocalBase(spec);
            if (localBase == null) {
              localBase = Vec3d.ZERO;
            }

            Vector3f localOffset = resolveItemLocalVector(
              effectiveParticleOffset(spec, arm, spec.offsetSpace),
              spec.offsetSpace,
              itemRenderMatrix,
              player,
              arm,
              false,
              spec.ignoreModelRotationForEmissionPoint
            );
            Vector3f localVelocity = resolveItemLocalVector(
              new Vector3f(spec.velocity).mul(eased), spec.velocitySpace, itemRenderMatrix, player, arm, true, false
            );
            Vector3f localSpread = new Vector3f(spec.spread);
            Identifier texture = resolveCustomParticleTexture(spec);
            Vector3f tint = resolveCustomParticleTint(spec);
            int totalTicks = spec.lockInModel ? 2147483647 : Math.max(1, Math.round(spec.lifetimeSeconds * 20.0F));
            float sizeEnd = spec.lockInModel ? spec.sizeStart : spec.sizeEnd;
            float alphaEnd = spec.lockInModel ? spec.alphaStart : spec.alphaEnd;
            float drag = spec.lockInModel ? 1.0F : spec.drag;
            float gravity = spec.lockInModel ? 0.0F : spec.gravity;
            String motionMode = spec.lockInModel ? "linear" : parseMotionMode(spec.motionMode, "linear");
            boolean orbit = !spec.lockInModel && "orbit".equals(motionMode);
            float orbitRadius = Math.max(0.0F, spec.orbitRadius);
            float orbitAngularVelocity = spec.orbitSpeed * 6.2831855F / 20.0F;
            float orbitPhaseBase = (float)Math.toRadians(spec.orbitPhaseDegrees);
            Vector3f localCenterOffset = resolveItemLocalVector(
              spec.orbitCenterOffset, spec.motionSpace, itemRenderMatrix, player, arm, false, spec.ignoreModelRotationForEmissionPoint
            );
            Vector3f localOrbitAxisVec = resolveItemLocalVector(spec.orbitAxis, spec.motionSpace, itemRenderMatrix, player, arm, false, false);
            Vec3d localOrbitAxis = normalizeAxis(new Vec3d(localOrbitAxisVec.x, localOrbitAxisVec.y, localOrbitAxisVec.z));
            List<ModelPartsParticleSystem.RenderParticle> active = ACTIVE_RENDER_PARTICLES.computeIfAbsent(arm, key -> new ArrayList());
            String lockKeyBase = spec.lockInModel ? spec.lockStableKey : null;

            for (int i = 0; i < count; i++) {
              String lockKey = lockKeyBase == null ? null : lockKeyBase + ":" + i;
              float particleOrbitPhase = orbitPhaseBase + (count > 1 ? 6.2831855F * ((float)i / count) : 0.0F);
              double cx = localBase.x + localOffset.x + localCenterOffset.x + randomSpread(client, localSpread.x);
              double cy = localBase.y + localOffset.y + localCenterOffset.y + randomSpread(client, localSpread.y);
              double cz = localBase.z + localOffset.z + localCenterOffset.z + randomSpread(client, localSpread.z);
              Vec3d center = new Vec3d(cx, cy, cz);
              Vec3d orbitOffset = orbit ? orbitOffset(localOrbitAxis, orbitRadius, particleOrbitPhase) : Vec3d.ZERO;
              Vec3d spawn = center.add(orbitOffset);
              double vx = spec.lockInModel ? 0.0 : localVelocity.x + randomSpread(client, localSpread.x * 0.25);
              double vy = spec.lockInModel ? 0.0 : localVelocity.y + randomSpread(client, localSpread.y * 0.25);
              double vz = spec.lockInModel ? 0.0 : localVelocity.z + randomSpread(client, localSpread.z * 0.25);
              ModelPartsParticleSystem.RenderParticle particle = new ModelPartsParticleSystem.RenderParticle(
                spawn,
                new Vec3d(vx, vy, vz),
                totalTicks,
                spec.ease,
                spec.sizeStart,
                sizeEnd,
                spec.alphaStart,
                alphaEnd,
                drag,
                gravity,
                spec.fullBright,
                spec.fullDayLight,
                spec.brightAtDark,
                spec.glowTargetMenu,
                spec.lightPercent,
                spec.emissiveStrength,
                spec.emissiveBlur,
                spec.emissiveClamp,
                texture,
                tint.x,
                tint.y,
                tint.z,
                spec.debug,
                spec.lockInModel,
                lockKey,
                true,
                motionMode,
                center,
                localOrbitAxis,
                orbitRadius,
                particleOrbitPhase,
                orbitAngularVelocity
              );
              addInHandPipelineParticle(
                active,
                particle,
                false,
                0L,
                spec.worldPreviewBehindLocal,
                spec.worldPreviewBehindLocalBias,
                spec.ignoreModelRotationForEmissionPoint,
                spec.syntheticWorldLocal
              );
            }
          }
        }
      }
    }
  }

  private static void spawnEventFromBlockFace(
    MinecraftClient client, ClientPlayerEntity player, Arm arm, ModelPartsParticleSystem.PendingParticleEvent pending, float eased, int count
  ) {
    ModelPartsParticleSystem.ParticleScriptSpec spec = pending.spec;
    if (spec != null && client != null && client.world != null && arm != null) {
      MiningActionTracker.Target target = resolveMiningTarget(client, spec);
      if (matchesMiningTarget(spec, target) && target != null && target.pos() != null) {
        Direction face = resolveBlockFaceSelector(spec.blockFaceSelector, target.face());
        ModelPartsParticleSystem.FaceFrame frame = createFaceFrame(target.pos(), face);
        if (frame != null) {
          Vec3d baseOffset = resolveBlockFaceVector(effectiveParticleOffset(spec, arm, spec.offsetSpace), spec.offsetSpace, frame, player, arm);
          Vec3d velocityBase = resolveBlockFaceVector(new Vector3f(spec.velocity).mul(eased), spec.velocitySpace, frame, player, arm);
          Vec3d centerOffset = resolveBlockFaceVector(spec.orbitCenterOffset, spec.motionSpace, frame, player, arm);
          Vec3d orbitAxis = resolveBlockFaceVector(spec.orbitAxis, spec.motionSpace, frame, player, arm);
          if (baseOffset == null || !isFinite(baseOffset)) {
            baseOffset = Vec3d.ZERO;
          }

          if (velocityBase == null || !isFinite(velocityBase)) {
            velocityBase = Vec3d.ZERO;
          }

          if (centerOffset == null || !isFinite(centerOffset)) {
            centerOffset = Vec3d.ZERO;
          }

          if (orbitAxis == null || !isFinite(orbitAxis)) {
            orbitAxis = new Vec3d(0.0, 1.0, 0.0);
          }

          Identifier texture = resolveCustomParticleTexture(spec);
          Vector3f tint = resolveCustomParticleTint(spec);
          int totalTicks = Math.max(1, Math.round(spec.lifetimeSeconds * 20.0F));
          float sizeEnd = spec.sizeEnd;
          float alphaEnd = spec.alphaEnd;
          float drag = spec.drag;
          float gravity = spec.gravity;
          String motionMode = parseMotionMode(spec.motionMode, "linear");
          boolean orbit = "orbit".equals(motionMode);
          float orbitRadiusWorld = Math.max(0.0F, spec.orbitRadius);
          float orbitAngularVelocity = spec.orbitSpeed * 6.2831855F / 20.0F;
          float orbitPhaseBase = (float)Math.toRadians(spec.orbitPhaseDegrees);
          Vec3d normalizedOrbitAxis = normalizeAxis(orbitAxis);
          List<ModelPartsParticleSystem.RenderParticle> active = ACTIVE_RENDER_PARTICLES.computeIfAbsent(arm, key -> new ArrayList());
          ModelPartsParticleSystem.FaceUv impactUv = resolveMiningImpactFaceUv(target);

          for (int i = 0; i < count; i++) {
            double u = impactUv != null && shouldUseImpactFacePoint(spec)
              ? impactUv.u()
              : MathHelper.lerp(client.world.random.nextDouble(), spec.faceMinU, spec.faceMaxU);
            double v = impactUv != null && shouldUseImpactFacePoint(spec)
              ? impactUv.v()
              : MathHelper.lerp(client.world.random.nextDouble(), spec.faceMinV, spec.faceMaxV);
            Vec3d facePoint = frame.corner()
              .add(frame.axisU().multiply(u))
              .add(frame.axisV().multiply(v))
              .add(frame.normal().multiply(0.0015));
            Vec3d positionJitter = randomBlockFaceJitter(client, spec.spread, frame, 1.0);
            Vec3d center = facePoint.add(baseOffset).add(centerOffset).add(positionJitter);
            float particleOrbitPhase = orbitPhaseBase + (count > 1 ? 6.2831855F * ((float)i / count) : 0.0F);
            Vec3d orbitOffset = orbit ? orbitOffset(normalizedOrbitAxis, orbitRadiusWorld, particleOrbitPhase) : Vec3d.ZERO;
            Vec3d spawn = center.add(orbitOffset);
            Vec3d velocityJitter = randomBlockFaceJitter(client, spec.spread, frame, 0.25);
            ModelPartsParticleSystem.RenderParticle particle = new ModelPartsParticleSystem.RenderParticle(
              spawn,
              new Vec3d(
                velocityBase.x + velocityJitter.x,
                velocityBase.y + velocityJitter.y,
                velocityBase.z + velocityJitter.z
              ),
              totalTicks,
              spec.ease,
              spec.sizeStart,
              sizeEnd,
              spec.alphaStart,
              alphaEnd,
              drag,
              gravity,
              spec.fullBright,
              spec.fullDayLight,
              spec.brightAtDark,
              spec.glowTargetMenu,
              spec.lightPercent,
              spec.emissiveStrength,
              spec.emissiveBlur,
              spec.emissiveClamp,
              texture,
              tint.x,
              tint.y,
              tint.z,
              false,
              false,
              null,
              false,
              motionMode,
              center,
              normalizedOrbitAxis,
              orbitRadiusWorld,
              particleOrbitPhase,
              orbitAngularVelocity
            );
            addInHandPipelineParticle(active, particle, false, 0L, spec.worldPreviewBehindLocal, spec.worldPreviewBehindLocalBias, false, false);
          }
        }
      }
    }
  }

  private static void spawnEventForHeldItemBlockFace(
    MinecraftClient client,
    ClientPlayerEntity player,
    Arm arm,
    Matrix4f itemRenderMatrix,
    ModelPartsParticleSystem.PendingParticleEvent pending,
    float eased,
    int count
  ) {
    ModelPartsParticleSystem.ParticleScriptSpec spec = pending.spec;
    if (spec != null && client != null && arm != null && itemRenderMatrix != null) {
      MiningActionTracker.Target target = resolveMiningTarget(client, spec);
      if (matchesMiningTarget(spec, target)) {
        Direction face = resolveBlockFaceSelector(spec.blockFaceSelector, target == null ? null : target.face());
        ModelPartsParticleSystem.FaceFrame frame = createUnitCubeFaceFrame(face);
        if (frame != null) {
          Vector3f localOffset = resolveHeldItemBlockFaceVector(
            effectiveParticleOffset(spec, arm, spec.offsetSpace), spec.offsetSpace, frame, itemRenderMatrix, player, arm, false
          );
          Vector3f localVelocity = resolveHeldItemBlockFaceVector(
            new Vector3f(spec.velocity).mul(eased), spec.velocitySpace, frame, itemRenderMatrix, player, arm, true
          );
          Vector3f localCenterOffset = resolveHeldItemBlockFaceVector(spec.orbitCenterOffset, spec.motionSpace, frame, itemRenderMatrix, player, arm, false);
          Vector3f localOrbitAxisVec = resolveHeldItemBlockFaceVector(spec.orbitAxis, spec.motionSpace, frame, itemRenderMatrix, player, arm, false);
          if (localOffset == null) {
            localOffset = new Vector3f();
          }

          if (localVelocity == null) {
            localVelocity = new Vector3f();
          }

          if (localCenterOffset == null) {
            localCenterOffset = new Vector3f();
          }

          if (localOrbitAxisVec == null) {
            localOrbitAxisVec = new Vector3f(0.0F, 1.0F, 0.0F);
          }

          Identifier texture = resolveCustomParticleTexture(spec);
          Vector3f tint = resolveCustomParticleTint(spec);
          int totalTicks = spec.lockInModel ? 2147483647 : Math.max(1, Math.round(spec.lifetimeSeconds * 20.0F));
          float sizeEnd = spec.lockInModel ? spec.sizeStart : spec.sizeEnd;
          float alphaEnd = spec.lockInModel ? spec.alphaStart : spec.alphaEnd;
          float drag = spec.lockInModel ? 1.0F : spec.drag;
          float gravity = spec.lockInModel ? 0.0F : spec.gravity;
          String motionMode = spec.lockInModel ? "linear" : parseMotionMode(spec.motionMode, "linear");
          boolean orbit = !spec.lockInModel && "orbit".equals(motionMode);
          float orbitRadius = Math.max(0.0F, spec.orbitRadius);
          float orbitAngularVelocity = spec.orbitSpeed * 6.2831855F / 20.0F;
          float orbitPhaseBase = (float)Math.toRadians(spec.orbitPhaseDegrees);
          Vec3d localOrbitAxis = normalizeAxis(new Vec3d(localOrbitAxisVec.x, localOrbitAxisVec.y, localOrbitAxisVec.z));
          List<ModelPartsParticleSystem.RenderParticle> active = ACTIVE_RENDER_PARTICLES.computeIfAbsent(arm, key -> new ArrayList());
          String lockKeyBase = spec.lockInModel ? spec.lockStableKey : null;
          ModelPartsParticleSystem.FaceUv impactUv = resolveMiningImpactFaceUv(target);

          for (int i = 0; i < count; i++) {
            String lockKey = lockKeyBase == null ? null : lockKeyBase + ":" + i;
            double u = impactUv != null && shouldUseImpactFacePoint(spec)
              ? impactUv.u()
              : MathHelper.lerp(client.world.random.nextDouble(), spec.faceMinU, spec.faceMaxU);
            double v = impactUv != null && shouldUseImpactFacePoint(spec)
              ? impactUv.v()
              : MathHelper.lerp(client.world.random.nextDouble(), spec.faceMinV, spec.faceMaxV);
            Vec3d facePoint = frame.corner()
              .add(frame.axisU().multiply(u))
              .add(frame.axisV().multiply(v))
              .add(frame.normal().multiply(0.0015));
            Vector3f spreadJitter = randomHeldItemBlockFaceJitter(client, spec.spread, frame, 1.0F);
            double cx = facePoint.x + localOffset.x + localCenterOffset.x + spreadJitter.x;
            double cy = facePoint.y + localOffset.y + localCenterOffset.y + spreadJitter.y;
            double cz = facePoint.z + localOffset.z + localCenterOffset.z + spreadJitter.z;
            Vec3d center = new Vec3d(cx, cy, cz);
            float particleOrbitPhase = orbitPhaseBase + (count > 1 ? 6.2831855F * ((float)i / count) : 0.0F);
            Vec3d orbitOffset = orbit ? orbitOffset(localOrbitAxis, orbitRadius, particleOrbitPhase) : Vec3d.ZERO;
            Vec3d spawn = center.add(orbitOffset);
            Vector3f velocityJitter = randomHeldItemBlockFaceJitter(client, spec.spread, frame, 0.25F);
            ModelPartsParticleSystem.RenderParticle particle = new ModelPartsParticleSystem.RenderParticle(
              spawn,
              new Vec3d(
                spec.lockInModel ? 0.0 : localVelocity.x + velocityJitter.x,
                spec.lockInModel ? 0.0 : localVelocity.y + velocityJitter.y,
                spec.lockInModel ? 0.0 : localVelocity.z + velocityJitter.z
              ),
              totalTicks,
              spec.ease,
              spec.sizeStart,
              sizeEnd,
              spec.alphaStart,
              alphaEnd,
              drag,
              gravity,
              spec.fullBright,
              spec.fullDayLight,
              spec.brightAtDark,
              spec.glowTargetMenu,
              spec.lightPercent,
              spec.emissiveStrength,
              spec.emissiveBlur,
              spec.emissiveClamp,
              texture,
              tint.x,
              tint.y,
              tint.z,
              spec.debug,
              spec.lockInModel,
              lockKey,
              true,
              motionMode,
              center,
              localOrbitAxis,
              orbitRadius,
              particleOrbitPhase,
              orbitAngularVelocity
            );
            addInHandPipelineParticle(
              active,
              particle,
              false,
              0L,
              spec.worldPreviewBehindLocal,
              spec.worldPreviewBehindLocalBias,
              spec.ignoreModelRotationForEmissionPoint,
              spec.syntheticWorldLocal
            );
          }
        }
      }
    }
  }

  private static void addInHandPipelineParticle(
    List<ModelPartsParticleSystem.RenderParticle> active,
    ModelPartsParticleSystem.RenderParticle particle,
    boolean delayedWorldRelease,
    long releaseDelayNanos,
    boolean worldPreviewBehindLocal,
    float worldPreviewBehindLocalBias,
    boolean ignoreItemRotationForLayer,
    boolean syntheticWorldLocal
  ) {
    if (active != null && particle != null) {
      particle.renderInWorldPass = !particle.localSpace;
      if (particle.localSpace && syntheticWorldLocal) {
        particle.enableSyntheticWorldLocal();
      }

      if (particle.lockInModel) {
        particle.localSpace = true;
        particle.renderInWorldPass = false;
        particle.pendingWorldRelease = false;
        particle.pendingReleaseSnapshotReady = false;
        particle.worldPreviewBehindLocal = false;
      }

      if (particle.lockInModel && particle.lockKey != null && !particle.lockKey.isBlank()) {
        active.removeIf(existing -> existing != null && existing.lockInModel && particle.lockKey.equals(existing.lockKey));
      }

      active.add(particle);
    }
  }

  private static Vec3d resolveItemTargetLocalBase(ModelPartsParticleSystem.ParticleScriptSpec spec) {
    if (spec == null) {
      return Vec3d.ZERO;
    } else {
      String targetType = normalizeTargetType(spec.targetType, "item_center");
      if ("item_center".equals(targetType)) {
        return new Vec3d(0.5, 0.5, 0.5);
      } else {
        return "bone".equals(targetType) ? new Vec3d(0.5, 0.5, 0.5) : new Vec3d(0.5, 0.5, 0.5);
      }
    }
  }

  private static Vector3f resolveHeldItemBlockFaceVector(
    Vector3f source,
    String space,
    ModelPartsParticleSystem.FaceFrame frame,
    Matrix4f itemRenderMatrix,
    ClientPlayerEntity player,
    Arm arm,
    boolean directionOnly
  ) {
    Vector3f value = source == null ? new Vector3f() : new Vector3f(source);
    String resolved = normalizeSpace(space, directionOnly);
    if ("block_face".equals(resolved)) {
      Vec3d transformed = frame.axisU().multiply(value.x).add(frame.axisV().multiply(value.y)).add(frame.normal().multiply(value.z));
      return new Vector3f((float)transformed.x, (float)transformed.y, (float)transformed.z);
    } else {
      return !"block".equals(resolved) && !"bone".equals(resolved)
        ? resolveItemLocalVector(value, resolved, itemRenderMatrix, player, arm, directionOnly, false)
        : value;
    }
  }

  private static Vector3f randomHeldItemBlockFaceJitter(MinecraftClient client, Vector3f spread, ModelPartsParticleSystem.FaceFrame frame, float scale) {
    return client != null && spread != null && frame != null && !(scale <= 0.0F)
      ? resolveHeldItemBlockFaceVector(
        new Vector3f(
          (float)randomSpread(client, spread.x * scale), (float)randomSpread(client, spread.y * scale), (float)randomSpread(client, spread.z * scale)
        ),
        "block_face",
        frame,
        null,
        null,
        null,
        false
      )
      : new Vector3f();
  }

  private static Vector3f resolveItemLocalVector(
    Vector3f source, String space, Matrix4f itemRenderMatrix, ClientPlayerEntity player, Arm arm, boolean directionOnly, boolean ignoreBoneRotation
  ) {
    Vector3f value = source == null ? new Vector3f() : new Vector3f(source);
    String normalized = normalizeSpace(space, directionOnly);
    if (arm == Arm.LEFT && !"world".equals(normalized) && !"camera".equals(normalized)) {
      value.x = -value.x;
    }

    if (!"bone".equals(normalized) && !ignoreBoneRotation) {
      Vec3d worldOrCamera = applyBasis(player, arm, value);
      Matrix4f inv = new Matrix4f(itemRenderMatrix).invert();
      Vector4f v4 = new Vector4f((float)worldOrCamera.x, (float)worldOrCamera.y, (float)worldOrCamera.z, 0.0F);
      inv.transform(v4);
      return new Vector3f(v4.x, v4.y, v4.z);
    } else {
      return value;
    }
  }

  private static boolean isHeldBlockFaceTarget(ModelPartsParticleSystem.ParticleScriptSpec spec) {
    return spec != null && "block_face".equals(normalizeTargetType(spec.targetType, spec.targetType));
  }

  private static boolean isWorldBlockFaceTarget(ModelPartsParticleSystem.ParticleScriptSpec spec) {
    return spec != null && "world_block_face".equals(normalizeTargetType(spec.targetType, spec.targetType));
  }

  private static boolean isAnyBlockFaceTarget(ModelPartsParticleSystem.ParticleScriptSpec spec) {
    return isHeldBlockFaceTarget(spec) || isWorldBlockFaceTarget(spec);
  }

  private static boolean shouldUseImpactFacePoint(ModelPartsParticleSystem.ParticleScriptSpec spec) {
    if (spec == null) {
      return false;
    } else {
      return spec.useImpactFacePoint ? true : spec.faceMinU <= 1.0E-4F && spec.faceMinV <= 1.0E-4F && spec.faceMaxU >= 0.9999F && spec.faceMaxV >= 0.9999F;
    }
  }

  private static Vec3d resolveBlockFaceVector(Vector3f value, String space, ModelPartsParticleSystem.FaceFrame frame, ClientPlayerEntity player, Arm arm) {
    if (value == null) {
      return Vec3d.ZERO;
    } else {
      String resolved = normalizeSpace(space, false);
      if ("world".equals(resolved)) {
        return new Vec3d(value.x, value.y, value.z);
      } else if ("camera".equals(resolved)) {
        Vec3d viaCamera = applyBasis(player, arm, value);
        return viaCamera == null ? Vec3d.ZERO : viaCamera;
      } else if ("block".equals(resolved)) {
        return new Vec3d(value.x, value.y, value.z);
      } else {
        return frame == null
          ? Vec3d.ZERO
          : frame.axisU().multiply(value.x).add(frame.axisV().multiply(value.y)).add(frame.normal().multiply(value.z));
      }
    }
  }

  private static Vec3d randomBlockFaceJitter(MinecraftClient client, Vector3f spread, ModelPartsParticleSystem.FaceFrame frame, double scale) {
    if (client != null && spread != null && frame != null && !(scale <= 0.0)) {
      Vector3f local = new Vector3f(
        (float)randomSpread(client, spread.x * scale), (float)randomSpread(client, spread.y * scale), (float)randomSpread(client, spread.z * scale)
      );
      return resolveBlockFaceVector(local, "block_face", frame, null, null);
    } else {
      return Vec3d.ZERO;
    }
  }

  private static ModelPartsParticleSystem.FaceUv resolveMiningImpactFaceUv(MiningActionTracker.Target target) {
    if (target != null && target.pos() != null && target.face() != null && target.hitLocation() != null) {
      ModelPartsParticleSystem.FaceFrame hitFrame = createFaceFrame(target.pos(), target.face());
      if (hitFrame == null) {
        return null;
      } else {
        Vec3d relative = target.hitLocation().subtract(hitFrame.corner());
        double u = MathHelper.clamp(relative.dotProduct(hitFrame.axisU()), 0.0, 1.0);
        double v = MathHelper.clamp(relative.dotProduct(hitFrame.axisV()), 0.0, 1.0);
        return new ModelPartsParticleSystem.FaceUv(u, v);
      }
    } else {
      return null;
    }
  }

  private static Direction resolveBlockFaceSelector(String selector, Direction hitFace) {
    String normalized = normalizeBlockFaceSelector(selector, "hit");

    return switch (normalized) {
      case "down" -> Direction.DOWN;
      case "up" -> Direction.UP;
      case "north" -> Direction.NORTH;
      case "south" -> Direction.SOUTH;
      case "west" -> Direction.WEST;
      case "east" -> Direction.EAST;
      case "opposite" -> hitFace == null ? null : hitFace.getOpposite();
      case "random" -> Direction.random(Random.create());
      case "hit" -> hitFace;
      default -> hitFace;
    };
  }

  private static ModelPartsParticleSystem.FaceFrame createFaceFrame(BlockPos pos, Direction face) {
    if (pos != null && face != null) {
      Vec3d origin = new Vec3d(pos.getX(), pos.getY(), pos.getZ());

      return switch (face) {
        case NORTH -> new ModelPartsParticleSystem.FaceFrame(origin, new Vec3d(1.0, 0.0, 0.0), new Vec3d(0.0, 1.0, 0.0), new Vec3d(0.0, 0.0, -1.0));
        case SOUTH -> new ModelPartsParticleSystem.FaceFrame(
          origin.add(1.0, 0.0, 1.0), new Vec3d(-1.0, 0.0, 0.0), new Vec3d(0.0, 1.0, 0.0), new Vec3d(0.0, 0.0, 1.0)
        );
        case WEST -> new ModelPartsParticleSystem.FaceFrame(
          origin.add(0.0, 0.0, 1.0), new Vec3d(0.0, 0.0, -1.0), new Vec3d(0.0, 1.0, 0.0), new Vec3d(-1.0, 0.0, 0.0)
        );
        case EAST -> new ModelPartsParticleSystem.FaceFrame(
          origin.add(1.0, 0.0, 0.0), new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 1.0, 0.0), new Vec3d(1.0, 0.0, 0.0)
        );
        case DOWN -> new ModelPartsParticleSystem.FaceFrame(
          origin.add(0.0, 0.0, 1.0), new Vec3d(1.0, 0.0, 0.0), new Vec3d(0.0, 0.0, -1.0), new Vec3d(0.0, -1.0, 0.0)
        );
        case UP -> new ModelPartsParticleSystem.FaceFrame(
          origin.add(0.0, 1.0, 0.0), new Vec3d(1.0, 0.0, 0.0), new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 1.0, 0.0)
        );
        default -> throw new MatchException(null, null);
      };
    } else {
      return null;
    }
  }

  private static ModelPartsParticleSystem.FaceFrame createUnitCubeFaceFrame(Direction face) {
    if (face == null) {
      return null;
    } else {
      return switch (face) {
        case NORTH -> new ModelPartsParticleSystem.FaceFrame(
          new Vec3d(0.0, 0.0, 0.0), new Vec3d(1.0, 0.0, 0.0), new Vec3d(0.0, 1.0, 0.0), new Vec3d(0.0, 0.0, -1.0)
        );
        case SOUTH -> new ModelPartsParticleSystem.FaceFrame(
          new Vec3d(1.0, 0.0, 1.0), new Vec3d(-1.0, 0.0, 0.0), new Vec3d(0.0, 1.0, 0.0), new Vec3d(0.0, 0.0, 1.0)
        );
        case WEST -> new ModelPartsParticleSystem.FaceFrame(
          new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 0.0, -1.0), new Vec3d(0.0, 1.0, 0.0), new Vec3d(-1.0, 0.0, 0.0)
        );
        case EAST -> new ModelPartsParticleSystem.FaceFrame(
          new Vec3d(1.0, 0.0, 0.0), new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 1.0, 0.0), new Vec3d(1.0, 0.0, 0.0)
        );
        case DOWN -> new ModelPartsParticleSystem.FaceFrame(
          new Vec3d(0.0, 0.0, 1.0), new Vec3d(1.0, 0.0, 0.0), new Vec3d(0.0, 0.0, -1.0), new Vec3d(0.0, -1.0, 0.0)
        );
        case UP -> new ModelPartsParticleSystem.FaceFrame(
          new Vec3d(0.0, 1.0, 0.0), new Vec3d(1.0, 0.0, 0.0), new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 1.0, 0.0)
        );
        default -> throw new MatchException(null, null);
      };
    }
  }

  private static void tickRenderParticles(MinecraftClient client, Arm arm) {
    if (client != null && client.world != null && arm != null) {
      long nowNanos = System.nanoTime();
      long lastNanos = LAST_SIM_NANOS.getOrDefault(arm, 0L);
      LAST_SIM_NANOS.put(arm, nowNanos);
      float dtSeconds = lastNanos <= 0L ? 0.016666668F : (float)((nowNanos - lastNanos) / 1.0E9);
      dtSeconds = MathHelper.clamp(dtSeconds, 0.0F, 0.1F);
      float tickScale = dtSeconds * 20.0F;
      Matrix4f currentRoot = RENDER_ROOT.get(arm);
      Matrix4f lastRoot = LAST_SIM_ROOT.get(arm);
      Matrix4f localDelta = null;
      if (currentRoot != null && lastRoot != null) {
        localDelta = new Matrix4f(currentRoot).invert().mul(lastRoot);
      }

      if (currentRoot != null) {
        LAST_SIM_ROOT.put(arm, new Matrix4f(currentRoot));
      }

      Vec3d cameraMotionPixels = resolveCameraMotionPixels(client, arm);
      Vec3d cameraTurnPixels = resolveCameraTurnPixels(client, arm, tickScale);
      boolean shaderPackInUse = isShaderPackInUse();
      Matrix4f syntheticCameraTurnLocalDelta = null;
      if (shaderPackInUse && currentRoot != null) {
        Matrix4f currentRootInv = RENDER_ROOT_INV.get(arm);
        Quaternionf cameraTurnDeltaCameraLocal = LAST_CAMERA_TURN_DELTA_CAMERA_LOCAL.get(arm);
        if (currentRootInv != null && cameraTurnDeltaCameraLocal != null) {
          Matrix4f cameraDelta = new Matrix4f().rotation(new Quaternionf(cameraTurnDeltaCameraLocal));
          syntheticCameraTurnLocalDelta = new Matrix4f(currentRootInv).mul(cameraDelta).mul(currentRoot);
        }
      }

      List<ModelPartsParticleSystem.RenderParticle> particles = ACTIVE_RENDER_PARTICLES.get(arm);
      if (particles != null && !particles.isEmpty()) {
        for (int i = particles.size() - 1; i >= 0; i--) {
          ModelPartsParticleSystem.RenderParticle particle = particles.get(i);
          if (particle == null) {
            particles.remove(i);
          } else {
            particle.ageTicks += tickScale;
            if (particle.ageTicks > particle.totalTicks) {
              particles.remove(i);
            } else if ((
                !particle.localSpace || !particle.pendingWorldRelease || !particle.pendingReleaseSnapshotReady || !applyPendingWorldReleaseSnapshot(particle)
              )
              && (!particle.localSpace || !particle.pendingWorldRelease)
              && !particle.lockInModel) {
              if (particle.localSpace && localDelta != null) {
                if (particle.ignoreItemRotationForLayer) {
                  Vector3f deltaT = localDelta.getTranslation(new Vector3f());
                  particle.position = particle.position.add(deltaT.x, deltaT.y, deltaT.z);
                } else {
                  Vector4f p4 = new Vector4f(
                    (float)particle.position.x, (float)particle.position.y, (float)particle.position.z, 1.0F
                  );
                  localDelta.transform(p4);
                  particle.position = new Vec3d(p4.x, p4.y, p4.z);
                  Vector4f v4 = new Vector4f(
                    (float)particle.velocity.x, (float)particle.velocity.y, (float)particle.velocity.z, 0.0F
                  );
                  localDelta.transform(v4);
                  particle.velocity = new Vec3d(v4.x, v4.y, v4.z);
                }

                if (particle.orbit()) {
                  if (particle.ignoreItemRotationForLayer) {
                    Vector3f deltaT = localDelta.getTranslation(new Vector3f());
                    particle.orbitCenter = particle.orbitCenter.add(deltaT.x, deltaT.y, deltaT.z);
                  } else {
                    Vector4f c4 = new Vector4f(
                      (float)particle.orbitCenter.x, (float)particle.orbitCenter.y, (float)particle.orbitCenter.z, 1.0F
                    );
                    localDelta.transform(c4);
                    particle.orbitCenter = new Vec3d(c4.x, c4.y, c4.z);
                    Vector4f a4 = new Vector4f(
                      (float)particle.orbitAxis.x, (float)particle.orbitAxis.y, (float)particle.orbitAxis.z, 0.0F
                    );
                    localDelta.transform(a4);
                    particle.orbitAxis = normalizeAxis(new Vec3d(a4.x, a4.y, a4.z));
                  }
                }
              }

              if (particle.localSpace && cameraMotionPixels != null && !particle.ignoreItemRotationForLayer) {
                particle.position = particle.position.subtract(cameraMotionPixels);
                if (particle.orbit()) {
                  particle.orbitCenter = particle.orbitCenter.subtract(cameraMotionPixels);
                }
              }

              if (particle.localSpace && particle.syntheticWorldLocal && syntheticCameraTurnLocalDelta != null && !particle.ignoreItemRotationForLayer) {
                Vector4f pTurn = new Vector4f(
                  (float)particle.position.x, (float)particle.position.y, (float)particle.position.z, 1.0F
                );
                syntheticCameraTurnLocalDelta.transform(pTurn);
                particle.position = new Vec3d(pTurn.x, pTurn.y, pTurn.z);
                Vector4f vTurn = new Vector4f(
                  (float)particle.velocity.x, (float)particle.velocity.y, (float)particle.velocity.z, 0.0F
                );
                syntheticCameraTurnLocalDelta.transform(vTurn);
                particle.velocity = new Vec3d(vTurn.x, vTurn.y, vTurn.z);
                if (particle.orbit()) {
                  Vector4f cTurn = new Vector4f(
                    (float)particle.orbitCenter.x, (float)particle.orbitCenter.y, (float)particle.orbitCenter.z, 1.0F
                  );
                  syntheticCameraTurnLocalDelta.transform(cTurn);
                  particle.orbitCenter = new Vec3d(cTurn.x, cTurn.y, cTurn.z);
                  Vector4f aTurn = new Vector4f(
                    (float)particle.orbitAxis.x, (float)particle.orbitAxis.y, (float)particle.orbitAxis.z, 0.0F
                  );
                  syntheticCameraTurnLocalDelta.transform(aTurn);
                  particle.orbitAxis = normalizeAxis(new Vec3d(aTurn.x, aTurn.y, aTurn.z));
                }
              }

              if (particle.localSpace && cameraTurnPixels != null && !particle.syntheticWorldLocal && !particle.ignoreItemRotationForLayer) {
                particle.position = particle.position.add(cameraTurnPixels);
                if (particle.orbit()) {
                  particle.orbitCenter = particle.orbitCenter.add(cameraTurnPixels);
                }
              }

              if (particle.orbit()) {
                particle.orbitAngle = particle.orbitAngle + particle.orbitAngularVelocity * tickScale;
                Vec3d target = particle.orbitCenter.add(orbitOffset(particle.orbitAxis, particle.orbitRadius, particle.orbitAngle));
                double inv = 1.0 / Math.max(0.001F, tickScale);
                particle.velocity = target.subtract(particle.position).multiply(inv);
                particle.position = target;
              } else {
                float dragTick = MathHelper.clamp(particle.drag, 0.0F, 1.2F);
                double dragScale = Math.pow(dragTick, tickScale);
                particle.velocity = particle.velocity.multiply(dragScale);
                particle.velocity = particle.velocity.add(0.0, particle.gravity / 20.0F * tickScale, 0.0);
                Vec3d motion = particle.velocity.multiply(tickScale);
                if (particle.localSpace) {
                  particle.position = particle.position.add(motion);
                } else {
                  applyWorldCollisionStep(client, particle, motion);
                }
              }
            }
          }
        }
      }
    }
  }

  private static void applyWorldCollisionStep(MinecraftClient client, ModelPartsParticleSystem.RenderParticle particle, Vec3d motion) {
    if (particle != null && motion != null) {
      Vec3d start = particle.position;
      Vec3d end = start.add(motion);
      if (client != null && client.world != null && isFinite(start) && isFinite(end) && !(motion.lengthSquared() <= 1.0E-8)) {
        HitResult hit = client.world.raycast(new RaycastContext(start, end, ShapeType.COLLIDER, FluidHandling.NONE, client.player));
        if (hit instanceof BlockHitResult blockHit && blockHit.getType() == Type.BLOCK && blockHit.getPos() != null) {
          Direction face = blockHit.getSide();
          Vec3d normal = new Vec3d(face.getOffsetX(), face.getOffsetY(), face.getOffsetZ());
          particle.position = blockHit.getPos().add(normal.multiply(0.0025));
          double normalVelocity = particle.velocity.dotProduct(normal);
          Vec3d adjustedVelocity = particle.velocity;
          if (normalVelocity < 0.0) {
            adjustedVelocity = adjustedVelocity.subtract(normal.multiply(normalVelocity));
          }

          double friction = face.getAxis().isVertical() ? 0.68 : 0.55;
          adjustedVelocity = adjustedVelocity.multiply(friction);
          if (face == Direction.UP && adjustedVelocity.y < 0.0035) {
            adjustedVelocity = new Vec3d(adjustedVelocity.x, 0.0, adjustedVelocity.z);
          } else if (face == Direction.DOWN && adjustedVelocity.y > -0.0035) {
            adjustedVelocity = new Vec3d(adjustedVelocity.x, 0.0, adjustedVelocity.z);
          } else if (face.getAxis().isHorizontal()) {
            adjustedVelocity = new Vec3d(
              Math.abs(adjustedVelocity.x) < 0.0035 ? 0.0 : adjustedVelocity.x,
              adjustedVelocity.y,
              Math.abs(adjustedVelocity.z) < 0.0035 ? 0.0 : adjustedVelocity.z
            );
          }

          particle.velocity = adjustedVelocity;
        } else {
          particle.position = end;
        }
      } else {
        particle.position = end;
      }
    }
  }

  private static boolean tryReleaseParticleFromRenderedPose(
    MinecraftClient client,
    Arm arm,
    ModelPartsParticleSystem.RenderParticle particle,
    Matrix4f pose,
    Vec3d cameraPos,
    Quaternionf cameraRot,
    Vector3f currentRenderPos,
    boolean shaderPackInUse
  ) {
    if (particle != null && particle.localSpace && particle.pendingWorldRelease && pose != null && cameraPos != null) {
      long requiredDelay = shaderPackInUse ? 0L : particle.worldReleaseDelayNanos;
      if (System.nanoTime() - particle.spawnNanos < requiredDelay) {
        return false;
      } else if (currentRenderPos != null && isFinite(currentRenderPos)) {
        Vec3d handFallback = client != null && client.player != null && arm != null ? resolveHandFallback(client, client.player, arm) : null;
        Vector3f ghostReleaseOffset = particle.ignoreItemRotationForLayer ? ghostReleaseOffsetForRenderPos(arm, cameraRot, shaderPackInUse) : new Vector3f();
        Vector3f adjustedRenderPos = new Vector3f(currentRenderPos).add(ghostReleaseOffset);
        Vec3d worldPos;
        if (particle.ignoreItemRotationForLayer) {
          Vec3d ghostRootWorld = resolveRenderRootBase(client, arm, handFallback);
          Vector3f ghostRootRender = resolveRenderRootRenderDelta(arm);
          if (ghostRootWorld != null && ghostRootRender != null) {
            Vector3f rel = new Vector3f(adjustedRenderPos).sub(ghostRootRender);
            Vec3d relWorld = shaderPackInUse
              ? releaseVectorFromRenderSpace(new Vector4f(rel.x, rel.y, rel.z, 0.0F), cameraRot, true)
              : new Vec3d(rel.x, rel.y, rel.z);
            worldPos = ghostRootWorld.add(relWorld);
          } else if (shaderPackInUse) {
            worldPos = cameraSpaceToWorld(client, adjustedRenderPos, arm, handFallback);
            if (worldPos == null || !isFinite(worldPos)) {
              worldPos = releasePointFromRenderSpace(cameraPos, adjustedRenderPos, cameraRot, true);
            }
          } else {
            worldPos = releasePointFromRenderSpace(cameraPos, adjustedRenderPos, cameraRot, false);
          }
        } else {
          worldPos = releasePointFromRenderSpace(cameraPos, currentRenderPos, cameraRot, shaderPackInUse);
        }

        Vector4f v4 = new Vector4f((float)particle.velocity.x, (float)particle.velocity.y, (float)particle.velocity.z, 0.0F);
        if (!particle.ignoreItemRotationForLayer) {
          pose.transform(v4);
        } else {
          Vector3f scaled = transformVectorIgnoringPoseRotation(pose, new Vector3f(v4.x, v4.y, v4.z));
          v4.set(scaled.x, scaled.y, scaled.z, 0.0F);
        }

        Vec3d worldVel;
        if (particle.ignoreItemRotationForLayer) {
          Vec3d converted = cameraSpaceDirectionToWorld(client, new Vector3f(v4.x, v4.y, v4.z), arm, handFallback);
          worldVel = converted != null ? converted : releaseVectorFromRenderSpace(v4, cameraRot, true);
        } else {
          worldVel = releaseVectorFromRenderSpace(v4, cameraRot, shaderPackInUse);
        }

        Vec3d worldCenter = worldPos;
        if (particle.orbitCenter != null) {
          Vector4f centerDelta4 = new Vector4f(
            (float)(particle.orbitCenter.x - particle.position.x),
            (float)(particle.orbitCenter.y - particle.position.y),
            (float)(particle.orbitCenter.z - particle.position.z),
            0.0F
          );
          if (!particle.ignoreItemRotationForLayer) {
            pose.transform(centerDelta4);
          } else {
            Vector3f scaled = transformVectorIgnoringPoseRotation(pose, new Vector3f(centerDelta4.x, centerDelta4.y, centerDelta4.z));
            centerDelta4.set(scaled.x, scaled.y, scaled.z, 0.0F);
          }

          Vec3d centerDeltaWorld;
          if (particle.ignoreItemRotationForLayer) {
            Vec3d converted = cameraSpaceDirectionToWorld(client, new Vector3f(centerDelta4.x, centerDelta4.y, centerDelta4.z), arm, handFallback);
            centerDeltaWorld = converted != null ? converted : releaseVectorFromRenderSpace(centerDelta4, cameraRot, true);
          } else {
            centerDeltaWorld = releaseVectorFromRenderSpace(centerDelta4, cameraRot, shaderPackInUse);
          }

          worldCenter = worldPos.add(centerDeltaWorld);
        }

        Vec3d worldAxis = particle.orbitAxis == null ? new Vec3d(0.0, 1.0, 0.0) : particle.orbitAxis;
        Vector4f a4 = new Vector4f((float)worldAxis.x, (float)worldAxis.y, (float)worldAxis.z, 0.0F);
        if (!particle.ignoreItemRotationForLayer) {
          pose.transform(a4);
        } else {
          Vector3f scaled = transformVectorIgnoringPoseRotation(pose, new Vector3f(a4.x, a4.y, a4.z));
          a4.set(scaled.x, scaled.y, scaled.z, 0.0F);
        }

        if (particle.ignoreItemRotationForLayer) {
          Vec3d converted = cameraSpaceDirectionToWorld(client, new Vector3f(a4.x, a4.y, a4.z), arm, handFallback);
          worldAxis = normalizeAxis(converted != null ? converted : releaseVectorFromRenderSpace(a4, cameraRot, true));
        } else {
          worldAxis = normalizeAxis(releaseVectorFromRenderSpace(a4, cameraRot, shaderPackInUse));
        }

        if (isFinite(worldPos) && isFinite(worldVel) && isFinite(worldCenter) && isFinite(worldAxis)) {
          Vec3d localPosBeforeRelease = particle.position;
          new Vector3f(currentRenderPos);
          particle.pendingReleaseWorldPos = worldPos;
          particle.pendingReleaseWorldVel = worldVel;
          particle.pendingReleaseWorldCenter = worldCenter;
          particle.pendingReleaseWorldAxis = worldAxis;
          particle.pendingReleaseSnapshotReady = true;
          return false;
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

  private static boolean applyPendingWorldReleaseSnapshot(ModelPartsParticleSystem.RenderParticle particle) {
    if (particle == null || !particle.localSpace || !particle.pendingWorldRelease || !particle.pendingReleaseSnapshotReady) {
      return false;
    } else if (isFinite(particle.pendingReleaseWorldPos)
      && isFinite(particle.pendingReleaseWorldVel)
      && isFinite(particle.pendingReleaseWorldCenter)
      && isFinite(particle.pendingReleaseWorldAxis)) {
      particle.position = particle.pendingReleaseWorldPos;
      particle.velocity = particle.pendingReleaseWorldVel;
      particle.orbitCenter = particle.pendingReleaseWorldCenter;
      particle.orbitAxis = particle.pendingReleaseWorldAxis;
      particle.localSpace = false;
      particle.pendingWorldRelease = false;
      particle.pendingReleaseSnapshotReady = false;
      return true;
    } else {
      particle.pendingReleaseSnapshotReady = false;
      return false;
    }
  }

  private static Vec3d releasePointFromRenderSpace(Vec3d cameraPos, Vector3f renderPos, Quaternionf cameraRot, boolean shaderPackInUse) {
    if (cameraPos == null || renderPos == null) {
      return cameraPos == null ? Vec3d.ZERO : cameraPos;
    } else if (shaderPackInUse && cameraRot != null) {
      Vector3f rotated = new Vector3f(renderPos).rotate(cameraRot);
      return cameraPos.add(rotated.x, rotated.y, rotated.z);
    } else {
      return cameraPos.add(renderPos.x, renderPos.y, renderPos.z);
    }
  }

  private static Vector3f transformRenderPoint(Matrix4f pose, Vec3d localPos) {
    if (localPos == null) {
      return new Vector3f();
    } else {
      Vector4f view4 = new Vector4f((float)localPos.x, (float)localPos.y, (float)localPos.z, 1.0F);
      if (pose != null) {
        pose.transform(view4);
      }

      return new Vector3f(view4.x, view4.y, view4.z);
    }
  }

  private static Vector3f renderPointIgnoringPoseRotation(Matrix4f pose, Vec3d localPos, Quaternionf cameraRot, boolean shaderPackInUse) {
    if (localPos == null) {
      return new Vector3f();
    } else if (pose == null) {
      return new Vector3f((float)localPos.x, (float)localPos.y, (float)localPos.z);
    } else {
      Vector3f translation = pose.getTranslation(new Vector3f());
      float sx = (float)Math.sqrt(pose.m00() * pose.m00() + pose.m10() * pose.m10() + pose.m20() * pose.m20());
      float sy = (float)Math.sqrt(pose.m01() * pose.m01() + pose.m11() * pose.m11() + pose.m21() * pose.m21());
      float sz = (float)Math.sqrt(pose.m02() * pose.m02() + pose.m12() * pose.m12() + pose.m22() * pose.m22());
      if (!Float.isFinite(sx) || sx <= 0.0F) {
        sx = 1.0F;
      }

      if (!Float.isFinite(sy) || sy <= 0.0F) {
        sy = 1.0F;
      }

      if (!Float.isFinite(sz) || sz <= 0.0F) {
        sz = 1.0F;
      }

      Vector3f localScaled = new Vector3f((float)localPos.x * sx, (float)localPos.y * sy, (float)localPos.z * sz);
      if (!shaderPackInUse && cameraRot != null) {
        localScaled.rotate(cameraRot);
      }

      return new Vector3f(translation.x + localScaled.x, translation.y + localScaled.y, translation.z + localScaled.z);
    }
  }

  private static Vector3f transformVectorIgnoringPoseRotation(Matrix4f pose, Vector3f localVec) {
    if (localVec == null) {
      return new Vector3f();
    } else if (pose == null) {
      return new Vector3f(localVec);
    } else {
      float sx = (float)Math.sqrt(pose.m00() * pose.m00() + pose.m10() * pose.m10() + pose.m20() * pose.m20());
      float sy = (float)Math.sqrt(pose.m01() * pose.m01() + pose.m11() * pose.m11() + pose.m21() * pose.m21());
      float sz = (float)Math.sqrt(pose.m02() * pose.m02() + pose.m12() * pose.m12() + pose.m22() * pose.m22());
      if (!Float.isFinite(sx) || sx <= 0.0F) {
        sx = 1.0F;
      }

      if (!Float.isFinite(sy) || sy <= 0.0F) {
        sy = 1.0F;
      }

      if (!Float.isFinite(sz) || sz <= 0.0F) {
        sz = 1.0F;
      }

      return new Vector3f(localVec.x * sx, localVec.y * sy, localVec.z * sz);
    }
  }

  private static Vec3d releaseVectorFromRenderSpace(Vector4f renderVec, Quaternionf cameraRot, boolean shaderPackInUse) {
    if (renderVec == null) {
      return Vec3d.ZERO;
    } else {
      Vector3f v = new Vector3f(renderVec.x, renderVec.y, renderVec.z);
      if (shaderPackInUse && cameraRot != null) {
        v.rotate(cameraRot);
      }

      return new Vec3d(v.x, v.y, v.z);
    }
  }

  private static Vec3d pushBehindLocalLayer(Vec3d cameraPos, Vec3d worldPos, float bias, Quaternionf cameraRot) {
    if (worldPos != null && isFinite(worldPos)) {
      double distSq = cameraPos == null ? 0.0 : worldPos.squaredDistanceTo(cameraPos);
      double amount = Math.max(1.0E-4, (double)bias);
      if (cameraPos != null && distSq > 1.0E-10) {
        Vec3d dir = worldPos.subtract(cameraPos).normalize();
        return worldPos.add(dir.multiply(amount));
      } else if (cameraRot != null) {
        Vector3f forward = new Vector3f(0.0F, 0.0F, 1.0F).rotate(cameraRot);
        return worldPos.add(forward.x * amount, forward.y * amount, forward.z * amount);
      } else {
        return worldPos.add(0.0, 0.0, amount);
      }
    } else {
      return worldPos;
    }
  }

  private static boolean isParticleOccludedByWorld(MinecraftClient client, Vec3d cameraPos, Vec3d worldPos) {
    if (client == null || client.world == null || cameraPos == null || worldPos == null) {
      return false;
    } else if (isFinite(cameraPos) && isFinite(worldPos)) {
      HitResult hit = client.world
        .raycast(new RaycastContext(cameraPos, worldPos, ShapeType.COLLIDER, FluidHandling.NONE, client.player));
      if (hit != null && hit.getType() == Type.BLOCK && hit.getPos() != null) {
        double hitDist = Math.sqrt(hit.getPos().squaredDistanceTo(cameraPos));
        double particleDist = Math.sqrt(worldPos.squaredDistanceTo(cameraPos));
        return Double.isFinite(hitDist) && Double.isFinite(particleDist) ? hitDist + 0.22 < particleDist - 0.01 : false;
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private static Vec3d resolveCameraMotionPixels(MinecraftClient client, Arm arm) {
    if (client != null && client.gameRenderer != null && arm != null) {
      Camera camera = client.gameRenderer.getCamera();
      if (camera != null && camera.getPos() != null && camera.getRotation() != null) {
        Vec3d pos = camera.getPos();
        Vec3d last = LAST_CAMERA_POS.put(arm, pos);
        if (last == null) {
          return Vec3d.ZERO;
        } else {
          Vec3d delta = pos.subtract(last);
          if (isFinite(delta) && !(delta.lengthSquared() > 4.0)) {
            Quaternionf inv = new Quaternionf(camera.getRotation()).invert();
            Vector3f cameraLocalDelta = new Vector3f((float)delta.x, (float)delta.y, (float)delta.z).rotate(inv);
            Matrix4f invRoot = RENDER_ROOT_INV.get(arm);
            if (invRoot != null) {
              boolean shaderPackInUse = isShaderPackInUse();
              Vector3f source = shaderPackInUse ? cameraLocalDelta : new Vector3f((float)delta.x, (float)delta.y, (float)delta.z);
              Vector4f local = new Vector4f(source.x, source.y, source.z, 0.0F);
              invRoot.transform(local);
              if (Float.isFinite(local.x) && Float.isFinite(local.y) && Float.isFinite(local.z)) {
                return new Vec3d(local.x, local.y, local.z);
              }
            }

            Vector3f localDelta = cameraLocalDelta.mul(16.0F);
            float lx = localDelta.x;
            float lz = localDelta.z;
            localDelta.x = lz;
            localDelta.z = -lx;
            return new Vec3d(localDelta.x, localDelta.y, localDelta.z);
          } else {
            return Vec3d.ZERO;
          }
        }
      } else {
        return Vec3d.ZERO;
      }
    } else {
      return Vec3d.ZERO;
    }
  }

  private static Vec3d resolveCameraTurnPixels(MinecraftClient client, Arm arm, float tickScale) {
    if (client != null && client.gameRenderer != null && arm != null) {
      Camera camera = client.gameRenderer.getCamera();
      if (camera != null && camera.getRotation() != null) {
        Quaternionf current = new Quaternionf(camera.getRotation());
        Quaternionf previous = LAST_CAMERA_ROT.put(arm, new Quaternionf(current));
        if (previous == null) {
          LAST_CAMERA_TURN_DELTA_CAMERA_LOCAL.remove(arm);
          return Vec3d.ZERO;
        } else {
          Vector3f prevForward = new Vector3f(0.0F, 0.0F, 1.0F).rotate(previous);
          Vector3f currForward = new Vector3f(0.0F, 0.0F, 1.0F).rotate(current);
          Vector3f deltaWorld = currForward.sub(prevForward);
          Quaternionf invCurrent = new Quaternionf(current).invert();
          Vector3f deltaCameraLocal = deltaWorld.rotate(invCurrent);
          Quaternionf cameraTurnDeltaCameraLocal = new Quaternionf(invCurrent).mul(previous).normalize();
          LAST_CAMERA_TURN_DELTA_CAMERA_LOCAL.put(arm, cameraTurnDeltaCameraLocal);
          Matrix4f invRoot = RENDER_ROOT_INV.get(arm);
          float simX;
          float simY;
          float simZ;
          if (invRoot != null) {
            boolean shaderPackInUse = isShaderPackInUse();
            Vector3f source = shaderPackInUse ? deltaCameraLocal : deltaWorld;
            Vector4f local = new Vector4f(source.x, source.y, source.z, 0.0F);
            invRoot.transform(local);
            if (Float.isFinite(local.x) && Float.isFinite(local.y) && Float.isFinite(local.z)) {
              simX = local.x;
              simY = local.y;
              simZ = local.z;
            } else {
              float lx = deltaCameraLocal.x;
              float ly = deltaCameraLocal.y;
              float lz = deltaCameraLocal.z;
              simX = lz;
              simY = ly;
              simZ = -lx;
            }
          } else {
            float lx = deltaCameraLocal.x;
            float ly = deltaCameraLocal.y;
            float lz = deltaCameraLocal.z;
            simX = lz;
            simY = ly;
            simZ = -lx;
          }

          float strength = 12.8F * MathHelper.clamp(tickScale, 0.0F, 3.0F);
          return new Vec3d(simX * strength, simY * strength, simZ * strength);
        }
      } else {
        return Vec3d.ZERO;
      }
    } else {
      return Vec3d.ZERO;
    }
  }

  private static Vec3d orbitOffset(Vec3d axis, float radius, float angleRad) {
    if (radius <= 1.0E-4F) {
      return Vec3d.ZERO;
    } else {
      Vec3d normalizedAxis = normalizeAxis(axis);
      Vec3d perpendicular = perpendicularUnit(normalizedAxis);
      Quaternionf rotation = new Quaternionf()
        .fromAxisAngleRad((float)normalizedAxis.x, (float)normalizedAxis.y, (float)normalizedAxis.z, angleRad);
      Vector3f rotated = new Vector3f((float)perpendicular.x, (float)perpendicular.y, (float)perpendicular.z)
        .rotate(rotation)
        .mul(radius);
      return new Vec3d(rotated.x, rotated.y, rotated.z);
    }
  }

  private static Vec3d normalizeAxis(Vec3d axis) {
    return isFinite(axis) && !(axis.lengthSquared() <= 1.0E-8) ? axis.normalize() : new Vec3d(0.0, 1.0, 0.0);
  }

  private static Vec3d perpendicularUnit(Vec3d axis) {
    Vec3d normalized = normalizeAxis(axis);
    Vec3d reference = Math.abs(normalized.y) > 0.98 ? new Vec3d(1.0, 0.0, 0.0) : new Vec3d(0.0, 1.0, 0.0);
    Vec3d perpendicular = normalized.crossProduct(reference);
    if (perpendicular.lengthSquared() <= 1.0E-8) {
      perpendicular = normalized.crossProduct(new Vec3d(0.0, 0.0, 1.0));
    }

    return perpendicular.lengthSquared() <= 1.0E-8 ? new Vec3d(1.0, 0.0, 0.0) : perpendicular.normalize();
  }

  private static int resolveParticleLight(MinecraftClient client, ModelPartsParticleSystem.RenderParticle particle, int packedLight) {
    if (particle == null) {
      return packedLight;
    } else if (PunchyConfig.enableModelPartsGlow() && particle.fullBright && particle.lightPercent < 0.0F) {
      return 15728880;
    } else {
      float mix = particle.lightPercent < 0.0F
        ? (PunchyConfig.enableModelPartsGlow() && particle.fullBright ? 1.0F : 0.0F)
        : MathHelper.clamp(particle.lightPercent / 100.0F, 0.0F, 1.0F);
      int current = packedLight;
      if (mix > 0.0F) {
        if (mix >= 1.0F) {
          current = 15728880;
        } else {
          current = lerpPackedLight(packedLight, 15728880, mix);
        }
      }

      if (PunchyConfig.enableModelPartsGlow() && isFullDayLightActive(client, particle)) {
        current = 15728880;
      }

      return current;
    }
  }

  private static boolean isParticleEmissiveActive(MinecraftClient client, ModelPartsParticleSystem.RenderParticle particle) {
    return particle != null && PunchyConfig.enableModelPartsGlow() ? particle.fullBright || isFullDayLightActive(client, particle) : false;
  }

  private static boolean isFullDayLightActive(MinecraftClient client, ModelPartsParticleSystem.RenderParticle particle) {
    if (particle == null || !particle.fullDayLight || client == null || client.world == null) {
      return false;
    } else if (!client.world.getDimension().hasSkyLight()) {
      return false;
    } else {
      long dayTime = client.world.getTimeOfDay() % 24000L;
      return dayTime >= 0L && dayTime < 12000L;
    }
  }

  private static float resolvePackedLightBrightness(MinecraftClient client, int packedLight) {
    int block = MathHelper.clamp(packedLight >> 4 & 65535, 0, 15);
    int sky = MathHelper.clamp(packedLight >> 20 & 65535, 0, 15);
    float blockBrightness = block / 15.0F;
    float skyBrightness = sky / 15.0F;
    if (client != null && client.world != null && client.world.getDimension().hasSkyLight()) {
      float skyDarken = MathHelper.clamp(client.world.getAmbientDarkness() / 15.0F, 0.0F, 1.0F);
      skyBrightness *= 1.0F - skyDarken;
    }

    return MathHelper.clamp(Math.max(blockBrightness, skyBrightness), 0.0F, 1.0F);
  }

  private static float smoothBrightAtDark(float current, float target) {
    if (!Float.isFinite(current)) {
      return target;
    } else {
      float rate = target > current ? 0.18F : 0.05F;
      return MathHelper.lerp(rate, current, target);
    }
  }

  private static float resolveParticleRenderAlpha(MinecraftClient client, ModelPartsParticleSystem.RenderParticle particle, int sampledLight, float alpha) {
    return particle != null && particle.brightAtDark ? resolveBrightAtDarkVisibilityAlpha(client, particle, sampledLight, alpha) : alpha;
  }

  private static float resolveBrightAtDarkVisibilityAlpha(
    MinecraftClient client, ModelPartsParticleSystem.RenderParticle particle, int packedLight, float maxAlpha
  ) {
    if (particle != null && particle.brightAtDark) {
      float brightness = resolvePackedLightBrightness(client, packedLight);
      float darkness = 1.0F - brightness;
      float clampedMaxAlpha = MathHelper.clamp(maxAlpha, 0.1F, 1.0F);
      float target = MathHelper.lerp(darkness, 0.1F, clampedMaxAlpha);
      particle.brightAtDarkVisibilityFactor = smoothBrightAtDark(particle.brightAtDarkVisibilityFactor, target);
      return particle.brightAtDarkVisibilityFactor;
    } else {
      return maxAlpha;
    }
  }

  private static float resolveBrightAtDarkGlowFactor(MinecraftClient client, ModelPartsParticleSystem.RenderParticle particle, int packedLight) {
    if (particle != null && particle.brightAtDark) {
      float brightness = resolvePackedLightBrightness(client, packedLight);
      float darkness = 1.0F - brightness;
      float target = MathHelper.lerp(darkness, 0.2F, 1.0F);
      particle.brightAtDarkGlowFactor = smoothBrightAtDark(particle.brightAtDarkGlowFactor, target);
      return particle.brightAtDarkGlowFactor;
    } else {
      return 0.0F;
    }
  }

  private static int lerpPackedLight(int from, int to, float mix) {
    float t = MathHelper.clamp(mix, 0.0F, 1.0F);
    int fromBlock = from >> 4 & 65535;
    int fromSky = from >> 20 & 65535;
    int toBlock = to >> 4 & 65535;
    int toSky = to >> 20 & 65535;
    int outBlock = MathHelper.clamp(Math.round(MathHelper.lerp(t, fromBlock, toBlock)), 0, 65535);
    int outSky = MathHelper.clamp(Math.round(MathHelper.lerp(t, fromSky, toSky)), 0, 65535);
    return outBlock << 4 | outSky << 20;
  }

  private static Identifier resolveAnimatedParticleTexture(MinecraftClient client, ModelPartsParticleSystem.RenderParticle particle, Identifier baseTexture) {
    if (client == null || particle == null || baseTexture == null) {
      return baseTexture;
    } else if (particle.lockInModel) {
      return baseTexture;
    } else {
      String path = baseTexture.getPath();
      if (path != null && path.endsWith(".png")) {
        int dot = path.length() - 4;
        int underscore = path.lastIndexOf(95, dot - 1);
        if (underscore >= 0 && underscore < dot - 1) {
          String suffix = path.substring(underscore + 1, dot);
          if (!"0".equals(suffix)) {
            return baseTexture;
          } else {
            int frameCount = getParticleAnimationFrameCount(client, baseTexture);
            if (frameCount <= 1) {
              return baseTexture;
            } else {
              float animFps = Math.max(1.0F, 12.0F);
              int frame = (int)Math.floor(Math.max(0.0F, particle.ageTicks) * (animFps / 20.0F)) % frameCount;
              if (frame <= 0) {
                return baseTexture;
              } else {
                String animatedPath = path.substring(0, underscore + 1) + frame + ".png";
                return Identifier.of(baseTexture.getNamespace(), animatedPath);
              }
            }
          }
        } else {
          return baseTexture;
        }
      } else {
        return baseTexture;
      }
    }
  }

  private static int getParticleAnimationFrameCount(MinecraftClient client, Identifier baseTexture) {
    Integer cached = PARTICLE_ANIM_FRAME_COUNT_CACHE.get(baseTexture);
    if (cached != null) {
      return cached;
    } else {
      int detected = detectParticleAnimationFrameCount(client, baseTexture);
      PARTICLE_ANIM_FRAME_COUNT_CACHE.put(baseTexture, detected);
      return detected;
    }
  }

  private static int detectParticleAnimationFrameCount(MinecraftClient client, Identifier baseTexture) {
    try {
      if (client != null && client.getResourceManager() != null && baseTexture != null) {
        String path = baseTexture.getPath();
        if (path != null && path.endsWith(".png")) {
          int dot = path.length() - 4;
          int underscore = path.lastIndexOf(95, dot - 1);
          if (underscore >= 0 && underscore < dot - 1) {
            if (!"0".equals(path.substring(underscore + 1, dot))) {
              return 1;
            } else {
              int count = 1;

              for (int frame = 1; frame < 64; frame++) {
                Identifier candidate = Identifier.of(baseTexture.getNamespace(), path.substring(0, underscore + 1) + frame + ".png");
                Optional<Resource> resource = client.getResourceManager().getResource(candidate);
                if (!resource.isPresent()) {
                  break;
                }

                count++;
              }

              return count;
            }
          } else {
            return 1;
          }
        } else {
          return 1;
        }
      } else {
        return 1;
      }
    } catch (Exception var9) {
      return 1;
    }
  }

  private static int resolveParticleWorldLight(
    MinecraftClient client, ModelPartsParticleSystem.RenderParticle particle, Arm arm, Vec3d cameraPos, Vector3f renderPos, int fallbackPackedLight
  ) {
    if (client != null && client.world != null && particle != null) {
      try {
        Vec3d worldPos;
        if (particle.localSpace) {
          if (client.player == null) {
            return fallbackPackedLight;
          }

          worldPos = resolveParticleLightSampleWorld(client, client.player, arm, null, true);
          if (worldPos == null && cameraPos != null) {
            worldPos = cameraPos;
          }
        } else {
          worldPos = particle.position;
        }

        if (worldPos != null && isFinite(worldPos)) {
          BlockPos pos = BlockPos.ofFloored(worldPos.x, worldPos.y, worldPos.z);
          return WorldRenderer.getLightmapCoordinates(client.world, pos);
        } else {
          return fallbackPackedLight;
        }
      } catch (Throwable var8) {
        return fallbackPackedLight;
      }
    } else {
      return fallbackPackedLight;
    }
  }

  private static Vec3d resolveParticleLightSampleWorld(
    MinecraftClient client, ClientPlayerEntity player, Arm arm, MiningActionTracker.Target target, boolean preferHand
  ) {
    if (target != null) {
      if (target.hitLocation() != null && isFinite(target.hitLocation())) {
        return target.hitLocation();
      }

      if (target.pos() != null) {
        return Vec3d.ofCenter(target.pos());
      }
    }

    if (player != null) {
      Vec3d handFallback = resolveHandFallback(client, player, arm);
      if (handFallback != null && isFinite(handFallback)) {
        return handFallback;
      }

      Vec3d eye = player.getCameraPosVec(1.0F);
      if (eye != null && isFinite(eye)) {
        return eye;
      }
    }

    return !preferHand && client != null && client.crosshairTarget != null && client.crosshairTarget.getPos() != null && isFinite(client.crosshairTarget.getPos())
      ? client.crosshairTarget.getPos()
      : null;
  }

  private static void addBillboardQuad(
    net.minecraft.client.util.math.MatrixStack.Entry pose,
    VertexConsumer consumer,
    Vector3f center,
    float size,
    float alpha,
    int packedLight,
    float red,
    float green,
    float blue
  ) {
    if (pose != null && consumer != null && center != null) {
      int r = scaleToByte(red);
      int g = scaleToByte(green);
      int b = scaleToByte(blue);
      int a = scaleToByte(alpha);
      if (a > 0) {
        float x0 = center.x - size;
        float x1 = center.x + size;
        float y0 = center.y - size;
        float y1 = center.y + size;
        float z = center.z;
        consumer.vertex(pose.getPositionMatrix(), x0, y0, z)
          .color(r, g, b, a)
          .texture(0.0F, 1.0F)
          .overlay(OverlayTexture.DEFAULT_UV)
          .light(packedLight)
          .normal(pose, 0.0F, 0.0F, 1.0F);
        consumer.vertex(pose.getPositionMatrix(), x1, y0, z)
          .color(r, g, b, a)
          .texture(1.0F, 1.0F)
          .overlay(OverlayTexture.DEFAULT_UV)
          .light(packedLight)
          .normal(pose, 0.0F, 0.0F, 1.0F);
        consumer.vertex(pose.getPositionMatrix(), x1, y1, z)
          .color(r, g, b, a)
          .texture(1.0F, 0.0F)
          .overlay(OverlayTexture.DEFAULT_UV)
          .light(packedLight)
          .normal(pose, 0.0F, 0.0F, 1.0F);
        consumer.vertex(pose.getPositionMatrix(), x0, y1, z)
          .color(r, g, b, a)
          .texture(0.0F, 0.0F)
          .overlay(OverlayTexture.DEFAULT_UV)
          .light(packedLight)
          .normal(pose, 0.0F, 0.0F, 1.0F);
      }
    }
  }

  private static void addEmissiveBlurHalo(
    net.minecraft.client.util.math.MatrixStack.Entry sourcePose,
    VertexConsumerProvider buffer,
    Identifier texture,
    boolean shaderPackInUse,
    boolean clamp,
    float size,
    float baseScale,
    float baseAlpha,
    float red,
    float green,
    float blue
  ) {
    if (sourcePose != null && buffer != null && !(baseAlpha <= 0.0F)) {
      RenderLayer blurRenderType = emissiveOverlayRenderType(texture, shaderPackInUse, true, clamp);
      VertexConsumer blurConsumer = buffer.getBuffer(blurRenderType);
      float[] alphaWeights = new float[]{0.52F, 0.31F, 0.17F};
      float[] scaleOffsets = new float[]{0.0F, 0.08F, 0.18F};

      for (int i = 0; i < alphaWeights.length; i++) {
        float layerAlpha = Math.min(1.0F, baseAlpha * alphaWeights[i]);
        if (!(layerAlpha <= 0.0F)) {
          MatrixStack blurStack = new MatrixStack();
          blurStack.peek().getPositionMatrix().set(sourcePose.getPositionMatrix());
          blurStack.peek().getNormalMatrix().set(sourcePose.getNormalMatrix());
          float layerScale = baseScale + scaleOffsets[i];
          blurStack.scale(layerScale, layerScale, layerScale);
          float layerColorScale = 1.0F - i * 0.08F;
          addBillboardQuad(
            blurStack.peek(),
            blurConsumer,
            new Vector3f(0.0F, 0.0F, 0.0F),
            size,
            layerAlpha,
            15728880,
            MathHelper.clamp(red * layerColorScale, 0.0F, 1.0F),
            MathHelper.clamp(green * layerColorScale, 0.0F, 1.0F),
            MathHelper.clamp(blue * layerColorScale, 0.0F, 1.0F)
          );
        }
      }
    }
  }

  private static Identifier resolveCustomParticleTexture(ModelPartsParticleSystem.ParticleScriptSpec spec) {
    if (spec != null && spec.textureId != null && !spec.textureId.isBlank()) {
      Identifier parsed = Identifier.tryParse(spec.textureId.trim());
      if (parsed != null) {
        Identifier resolved = resolveExplicitParticleTexture(parsed);
        if (resolved != null) {
          return resolved;
        }

        String fallbackPath = parsed.getPath().endsWith(".png") ? parsed.getPath() : parsed.getPath() + ".png";
        return Identifier.of(parsed.getNamespace(), fallbackPath);
      }
    }

    if (spec != null && spec.typeId != null && !spec.typeId.isBlank()) {
      Identifier fromDefinition = resolveTextureFromParticleDefinition(spec.typeId);
      if (fromDefinition != null) {
        return fromDefinition;
      } else {
        Identifier fromType = resolveTextureFromType(spec.typeId);
        if (fromType != null) {
          return fromType;
        } else {
          String lowered = spec.typeId.toLowerCase(Locale.ROOT);
          if (lowered.contains("soul")) {
            return Identifier.of("minecraft", "textures/particle/soul_0.png");
          } else if (lowered.contains("smoke")) {
            return Identifier.of("minecraft", "textures/particle/generic_0.png");
          } else {
            return !lowered.contains("campfire") && !lowered.contains("ash")
              ? DEFAULT_PARTICLE_TEXTURE
              : Identifier.of("minecraft", "textures/particle/ash.png");
          }
        }
      }
    } else {
      return DEFAULT_PARTICLE_TEXTURE;
    }
  }

  private static Identifier resolveExplicitParticleTexture(Identifier parsed) {
    if (parsed == null) {
      return null;
    } else {
      String path = parsed.getPath();
      if (path != null && !path.isBlank()) {
        LinkedHashSet<String> candidates = new LinkedHashSet<>();
        String direct = path.endsWith(".png") ? path : path + ".png";
        candidates.add(direct);
        if (!path.startsWith("textures/")) {
          String texturesPath = "textures/" + path;
          candidates.add(texturesPath.endsWith(".png") ? texturesPath : texturesPath + ".png");
          String particlePath = "textures/particle/" + path;
          candidates.add(particlePath.endsWith(".png") ? particlePath : particlePath + ".png");
        }

        if (path.startsWith("particle/")) {
          String fromParticle = "textures/" + path;
          candidates.add(fromParticle.endsWith(".png") ? fromParticle : fromParticle + ".png");
        }

        for (String candidate : candidates) {
          Identifier id = Identifier.of(parsed.getNamespace(), candidate);
          if (textureExists(id)) {
            return id;
          }
        }

        return null;
      } else {
        return null;
      }
    }
  }

  private static Identifier resolveTextureFromParticleDefinition(String typeId) {
    if (typeId != null && !typeId.isBlank()) {
      String key = typeId.trim().toLowerCase(Locale.ROOT);
      if (PARTICLE_TEXTURE_CACHE.containsKey(key)) {
        return PARTICLE_TEXTURE_CACHE.get(key);
      } else {
        Identifier type = Identifier.tryParse(key);
        if (type == null) {
          PARTICLE_TEXTURE_CACHE.put(key, null);
          return null;
        } else {
          Identifier particleDef = Identifier.of(type.getNamespace(), "particles/" + type.getPath() + ".json");
          MinecraftClient mc = MinecraftClient.getInstance();
          if (mc != null && mc.getResourceManager() != null) {
            Optional<Resource> res = mc.getResourceManager().getResource(particleDef);
            if (res.isEmpty()) {
              PARTICLE_TEXTURE_CACHE.put(key, null);
              return null;
            } else {
              try {
                label143: {
                  Object first;
                  try (Reader reader = res.get().getReader()) {
                    JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
                    JsonArray textures = root.getAsJsonArray("textures");
                    if (textures != null && !textures.isEmpty()) {
                      JsonElement firstx = textures.get(0);
                      if (firstx != null && firstx.isJsonPrimitive()) {
                        Identifier texRef = Identifier.tryParse(firstx.getAsString());
                        if (texRef == null) {
                          PARTICLE_TEXTURE_CACHE.put(key, null);
                          return null;
                        }

                        String path = texRef.getPath();
                        if (path.startsWith("particle/")) {
                          path = path.substring("particle/".length());
                        }

                        Identifier texture = Identifier.of(texRef.getNamespace(), "textures/particle/" + path + ".png");
                        if (!textureExists(texture)) {
                          break label143;
                        }

                        PARTICLE_TEXTURE_CACHE.put(key, texture);
                        return texture;
                      }

                      PARTICLE_TEXTURE_CACHE.put(key, null);
                      return null;
                    }

                    PARTICLE_TEXTURE_CACHE.put(key, null);
                    first = null;
                  }

                  return (Identifier)first;
                }
              } catch (Exception var16) {
              }

              PARTICLE_TEXTURE_CACHE.put(key, null);
              return null;
            }
          } else {
            PARTICLE_TEXTURE_CACHE.put(key, null);
            return null;
          }
        }
      }
    } else {
      return null;
    }
  }

  private static Identifier resolveTextureFromType(String typeId) {
    Identifier type = Identifier.tryParse(typeId.trim());
    if (type == null) {
      return null;
    } else {
      String ns = type.getNamespace();
      String path = type.getPath();
      List<String> bases = new ArrayList<>();
      bases.add(path);
      if (path.endsWith("_particle")) {
        bases.add(path.substring(0, path.length() - "_particle".length()));
      }

      if (path.startsWith("particle/")) {
        bases.add(path.substring("particle/".length()));
      }

      for (String base : bases) {
        if (base != null && !base.isBlank()) {
          Identifier direct = Identifier.of(ns, "textures/particle/" + base + ".png");
          if (textureExists(direct)) {
            return direct;
          }

          Identifier frame0 = Identifier.of(ns, "textures/particle/" + base + "_0.png");
          if (textureExists(frame0)) {
            return frame0;
          }
        }
      }

      return null;
    }
  }

  private static boolean textureExists(Identifier texture) {
    if (texture == null) {
      return false;
    } else {
      MinecraftClient mc = MinecraftClient.getInstance();
      return mc != null && mc.getResourceManager() != null ? mc.getResourceManager().getResource(texture).isPresent() : false;
    }
  }

  private static Vector3f resolveCustomParticleTint(ModelPartsParticleSystem.ParticleScriptSpec spec) {
    if (spec != null && spec.tint != null) {
      return new Vector3f(
        MathHelper.clamp(spec.tint.x, 0.0F, 1.0F), MathHelper.clamp(spec.tint.y, 0.0F, 1.0F), MathHelper.clamp(spec.tint.z, 0.0F, 1.0F)
      );
    } else {
      String typeId = spec == null ? null : spec.typeId;
      if (typeId != null && !typeId.isBlank()) {
        String id = typeId.trim().toLowerCase(Locale.ROOT);
        return !id.contains("falling_lava") && !id.contains("landing_lava") && !id.contains("dripping_lava") && !id.contains("dripstone_lava")
          ? new Vector3f(1.0F, 1.0F, 1.0F)
          : new Vector3f(1.0F, 0.2857143F, 0.083333336F);
      } else {
        return new Vector3f(1.0F, 1.0F, 1.0F);
      }
    }
  }

  private static int scaleToByte(float value) {
    float clamped = MathHelper.clamp(value, 0.0F, 1.0F);
    return Math.max(0, Math.min(255, Math.round(clamped * 255.0F)));
  }

  private static double randomSpread(MinecraftClient client, double amount) {
    return amount <= 0.0 ? 0.0 : (client.world.random.nextDouble() * 2.0 - 1.0) * amount;
  }

  private static Vec3d resolveBoneBase(ClientPlayerEntity player, Arm arm, Map<String, ModelPart> parts, String requestedBone) {
    Vec3d eye = player.getCameraPosVec(1.0F);
    Vec3d forward = player.getRotationVec(1.0F).normalize();
    Vec3d upWorld = new Vec3d(0.0, 1.0, 0.0);
    Vec3d right = upWorld.crossProduct(forward);
    if (right.lengthSquared() < 1.0E-6) {
      right = new Vec3d(arm == Arm.RIGHT ? 1.0 : -1.0, 0.0, 0.0);
    } else {
      right = right.normalize();
    }

    Vec3d up = forward.crossProduct(right).normalize();
    Vec3d handBase = eye.add(forward.multiply(0.45))
      .add(up.multiply(-0.25))
      .add(right.multiply(arm == Arm.RIGHT ? 0.22 : -0.22));
    String bone = resolveBoneName(parts, requestedBone, arm);
    if (bone == null) {
      return handBase;
    } else {
      Matrix4f world = computeBoneWorld(parts, bone);
      if (world == null) {
        return handBase;
      } else {
        Vector3f translationPixels = world.getTranslation(new Vector3f());
        Vec3d local = new Vec3d(translationPixels.x / 16.0, translationPixels.y / 16.0, translationPixels.z / 16.0);
        return handBase.add(right.multiply(local.x))
          .add(up.multiply(local.y))
          .add(forward.multiply(local.z));
      }
    }
  }

  private static Vec3d applyBasis(ClientPlayerEntity player, Arm arm, Vector3f local) {
    Vec3d forward = player.getRotationVec(1.0F).normalize();
    Vec3d upWorld = new Vec3d(0.0, 1.0, 0.0);
    Vec3d right = upWorld.crossProduct(forward);
    if (right.lengthSquared() < 1.0E-6) {
      right = new Vec3d(arm == Arm.RIGHT ? 1.0 : -1.0, 0.0, 0.0);
    } else {
      right = right.normalize();
    }

    Vec3d up = forward.crossProduct(right).normalize();
    return right.multiply(local.x).add(up.multiply(local.y)).add(forward.multiply(local.z));
  }

  private static Vec3d resolveRenderBoneBase(
    MinecraftClient client, ClientPlayerEntity player, Vec3d fallback, Matrix4f boneTransform, Matrix4f localBoneTransform, Arm arm, String projectionMode
  ) {
    if (fallback == null) {
      return Vec3d.ZERO;
    } else if (boneTransform == null) {
      return fallback;
    } else {
      Vector3f renderPos = boneTransform.getTranslation(new Vector3f());
      Vec3d exact = cameraSpaceToWorld(client, renderPos, arm, fallback);
      if (exact != null && isFinite(exact)) {
        return exact;
      } else if ("raw".equals(projectionMode)) {
        if (localBoneTransform == null) {
          return fallback;
        } else {
          Vector3f localPos = localBoneTransform.getTranslation(new Vector3f()).mul(0.0625F);
          Vec3d localOffset = applyCameraBasis(client, localPos);
          if (localOffset == null) {
            localOffset = applyBasis(player, arm, localPos);
          }

          return fallback.add(localOffset);
        }
      } else {
        return fallback;
      }
    }
  }

  private static Vec3d applyRenderBasis(
    MinecraftClient client,
    Matrix4f boneTransform,
    Matrix4f localBoneTransform,
    Vector3f local,
    ClientPlayerEntity player,
    Arm arm,
    String space,
    boolean worldDefault,
    Vec3d fallback,
    String projectionMode,
    boolean ignoreBoneRotation
  ) {
    String resolved = normalizeSpace(space, worldDefault);
    if ("world".equals(resolved)) {
      return new Vec3d(local.x, local.y, local.z);
    } else if ("raw".equals(projectionMode)) {
      if ("camera".equals(resolved)) {
        Vec3d viaCamera = applyCameraBasis(client, local);
        return viaCamera != null ? viaCamera : applyBasis(player, arm, local);
      } else {
        Vector3f oriented = new Vector3f(local);
        Matrix4f basis = ignoreBoneRotation ? null : (localBoneTransform != null ? localBoneTransform : boneTransform);
        if (basis != null) {
          transformVectorByMatrixBasis(basis, oriented);
        }

        Vec3d viaCamera = applyCameraBasis(client, oriented);
        return viaCamera != null ? viaCamera : applyBasis(player, arm, oriented);
      }
    } else if ("camera".equals(resolved)) {
      Vec3d transformed = cameraSpaceDirectionToWorld(client, local, arm, fallback);
      return transformed != null ? transformed : applyBasis(player, arm, local);
    } else {
      Vector3f orientedLocal = new Vector3f(local);
      Matrix4f basis = ignoreBoneRotation ? null : (localBoneTransform != null ? localBoneTransform : boneTransform);
      if (basis != null) {
        transformVectorByMatrixBasis(basis, orientedLocal);
      }

      Vec3d transformed = cameraSpaceDirectionToWorld(client, orientedLocal, arm, fallback);
      return transformed != null ? transformed : applyBasis(player, arm, orientedLocal);
    }
  }

  private static Vector3f applyRenderBasisLocal(Matrix4f boneTransform, Vector3f local, String space, boolean worldDefault, boolean ignoreBoneRotation) {
    String resolved = normalizeSpace(space, worldDefault);
    Vector3f out = new Vector3f(local);
    if (!ignoreBoneRotation && "bone".equals(resolved) && boneTransform != null) {
      transformVectorByMatrixBasis(boneTransform, out);
    }

    return out;
  }

  private static void transformVectorByMatrixBasis(Matrix4f matrix, Vector3f vector) {
    if (matrix != null && vector != null) {
      Vector3f bxRaw = new Vector3f(matrix.m00(), matrix.m10(), matrix.m20());
      Vector3f byRaw = new Vector3f(matrix.m01(), matrix.m11(), matrix.m21());
      Vector3f bzRaw = new Vector3f(matrix.m02(), matrix.m12(), matrix.m22());
      Vector3f bx = normalizeOrFallback(bxRaw, new Vector3f(1.0F, 0.0F, 0.0F));
      Vector3f by = new Vector3f(byRaw);
      by.sub(new Vector3f(bx).mul(by.dot(bx)));
      by = normalizeOrFallback(by, pickPerpendicular(bx));
      Vector3f bz = new Vector3f(bx).cross(by);
      bz = normalizeOrFallback(bz, normalizeOrFallback(bzRaw, new Vector3f(0.0F, 0.0F, 1.0F)));
      float handedness = bxRaw.cross(new Vector3f(byRaw)).dot(bzRaw);
      if (Float.isFinite(handedness) && handedness < 0.0F) {
        bz.negate();
      }

      float x = vector.x;
      float y = vector.y;
      float z = vector.z;
      vector.set(bx.x * x + by.x * y + bz.x * z, bx.y * x + by.y * y + bz.y * z, bx.z * x + by.z * y + bz.z * z);
    }
  }

  private static Vector3f normalizeOrFallback(Vector3f value, Vector3f fallback) {
    Vector3f out = value == null ? new Vector3f() : new Vector3f(value);
    if (out.lengthSquared() > 1.0E-12F && Float.isFinite(out.x) && Float.isFinite(out.y) && Float.isFinite(out.z)) {
      out.normalize();
      return out;
    } else {
      return fallback != null && fallback.lengthSquared() > 1.0E-12F ? new Vector3f(fallback).normalize() : new Vector3f(1.0F, 0.0F, 0.0F);
    }
  }

  private static Vector3f pickPerpendicular(Vector3f axis) {
    if (axis == null) {
      return new Vector3f(0.0F, 1.0F, 0.0F);
    } else {
      Vector3f base = Math.abs(axis.y) < 0.9F ? new Vector3f(0.0F, 1.0F, 0.0F) : new Vector3f(1.0F, 0.0F, 0.0F);
      Vector3f perp = new Vector3f(base).sub(new Vector3f(axis).mul(base.dot(axis)));
      return perp.lengthSquared() <= 1.0E-12F ? new Vector3f(0.0F, 0.0F, 1.0F) : perp.normalize();
    }
  }

  private static Matrix4f toLocalBoneTransform(Matrix4f boneTransform, Matrix4f invRoot) {
    if (boneTransform == null) {
      return null;
    } else {
      return invRoot == null ? new Matrix4f(boneTransform) : new Matrix4f(invRoot).mul(boneTransform);
    }
  }

  private static String normalizeSpace(String value, boolean worldDefault) {
    if (value != null && !value.isBlank()) {
      String normalized = value.trim().toLowerCase(Locale.ROOT);
      if (!"world".equals(normalized) && !"camera".equals(normalized) && !"bone".equals(normalized)) {
        return worldDefault ? "world" : "bone";
      } else {
        return normalized;
      }
    } else {
      return worldDefault ? "world" : "bone";
    }
  }

  private static Vec3d resolveHandFallback(MinecraftClient client, ClientPlayerEntity player, Arm arm) {
    Vec3d cameraBased = resolveCameraHandFallback(client, arm);
    return cameraBased != null ? cameraBased : resolvePlayerHandFallback(player, arm);
  }

  private static Vec3d resolvePlayerHandFallback(ClientPlayerEntity player, Arm arm) {
    Vec3d eye = player.getCameraPosVec(1.0F);
    Vec3d forward = player.getRotationVec(1.0F).normalize();
    Vec3d upWorld = new Vec3d(0.0, 1.0, 0.0);
    Vec3d right = upWorld.crossProduct(forward);
    if (right.lengthSquared() < 1.0E-6) {
      right = new Vec3d(arm == Arm.RIGHT ? 1.0 : -1.0, 0.0, 0.0);
    } else {
      right = right.normalize();
    }

    Vec3d up = forward.crossProduct(right).normalize();
    return eye.add(forward.multiply(0.45)).add(up.multiply(-0.25)).add(right.multiply(arm == Arm.RIGHT ? 0.22 : -0.22));
  }

  private static Vec3d resolveCameraHandFallback(MinecraftClient client, Arm arm) {
    if (client != null && client.gameRenderer != null && arm != null) {
      Camera camera = client.gameRenderer.getCamera();
      if (camera != null && camera.getPos() != null && camera.getRotation() != null) {
        Vec3d cameraPos = camera.getPos();
        Quaternionf rot = camera.getRotation();
        Vector3f rightV = new Vector3f(1.0F, 0.0F, 0.0F).rotate(rot);
        Vector3f upV = new Vector3f(0.0F, 1.0F, 0.0F).rotate(rot);
        Vector3f fwdV = new Vector3f(0.0F, 0.0F, 1.0F).rotate(rot);
        Vec3d right = new Vec3d(rightV.x, rightV.y, rightV.z);
        Vec3d up = new Vec3d(upV.x, upV.y, upV.z);
        Vec3d forward = new Vec3d(fwdV.x, fwdV.y, fwdV.z);
        return cameraPos.add(forward.multiply(0.45))
          .add(up.multiply(-0.25))
          .add(right.multiply(arm == Arm.RIGHT ? 0.22 : -0.22));
      } else {
        return null;
      }
    } else {
      return null;
    }
  }

  private static Vec3d applyCameraBasis(MinecraftClient client, Vector3f local) {
    if (client != null && client.gameRenderer != null && local != null) {
      Camera camera = client.gameRenderer.getCamera();
      if (camera != null && camera.getRotation() != null) {
        Quaternionf rot = camera.getRotation();
        Vector3f rightV = new Vector3f(1.0F, 0.0F, 0.0F).rotate(rot);
        Vector3f upV = new Vector3f(0.0F, 1.0F, 0.0F).rotate(rot);
        Vector3f fwdV = new Vector3f(0.0F, 0.0F, 1.0F).rotate(rot);
        Vec3d right = new Vec3d(rightV.x, rightV.y, rightV.z);
        Vec3d up = new Vec3d(upV.x, upV.y, upV.z);
        Vec3d forward = new Vec3d(fwdV.x, fwdV.y, fwdV.z);
        return right.multiply(local.x).add(up.multiply(local.y)).add(forward.multiply(local.z));
      } else {
        return null;
      }
    } else {
      return null;
    }
  }

  private static Vec3d cameraSpaceToWorld(MinecraftClient client, Vector3f cameraSpacePos, Arm arm, Vec3d fallback) {
    if (client != null && client.gameRenderer != null && cameraSpacePos != null) {
      Camera camera = client.gameRenderer.getCamera();
      if (camera == null) {
        return null;
      } else {
        Vec3d cameraPos = camera.getPos();
        Quaternionf rotation = camera.getRotation();
        if (cameraPos != null && rotation != null) {
          Vector3f worldOffset = transformByCalibration(cameraSpacePos, camera, arm, fallback);
          return cameraPos.add(worldOffset.x, worldOffset.y, worldOffset.z);
        } else {
          return null;
        }
      }
    } else {
      return null;
    }
  }

  private static Vec3d resolveRenderRootBase(MinecraftClient client, Arm arm, Vec3d fallback) {
    if (arm == null) {
      return fallback == null ? Vec3d.ZERO : fallback;
    } else {
      Matrix4f root = EXACT_INHAND_GHOST_ROOT.get(arm);
      if (root == null) {
        root = RENDER_ROOT.get(arm);
      }

      if (root == null) {
        return fallback == null ? Vec3d.ZERO : fallback;
      } else {
        Vector3f rootPos = root.getTranslation(new Vector3f());
        Camera camera = client != null && client.gameRenderer != null ? client.gameRenderer.getCamera() : null;
        Vec3d cameraPos = camera == null ? null : camera.getPos();
        Quaternionf cameraRot = camera == null ? null : camera.getRotation();
        boolean shaderPackInUse = isShaderPackInUse();
        Vec3d resolved = releasePointFromRenderSpace(cameraPos, rootPos, cameraRot, shaderPackInUse);
        if (resolved == null || !isFinite(resolved)) {
          resolved = cameraSpaceToWorld(client, rootPos, arm, fallback);
        }

        if (resolved != null && isFinite(resolved)) {
          return resolved;
        } else {
          return fallback == null ? Vec3d.ZERO : fallback;
        }
      }
    }
  }

  private static Vector3f ghostAnchorRenderOffsetForArm(Arm arm) {
    if (GHOST_ANCHOR_RENDER_OFFSET == null) {
      return new Vector3f();
    } else {
      Vector3f out = new Vector3f(GHOST_ANCHOR_RENDER_OFFSET);
      if (arm == Arm.LEFT) {
        out.x = -out.x;
      }

      return out;
    }
  }

  private static Vector3f ghostReleaseOffsetForRenderPos(Arm arm, Quaternionf cameraRot, boolean shaderPackInUse) {
    Vector3f raw = ghostAnchorRenderOffsetForArm(arm);
    if (raw == null) {
      return new Vector3f();
    } else {
      Vector3f out = new Vector3f(raw);
      if (!shaderPackInUse && cameraRot != null) {
        out.rotate(cameraRot);
      }

      return out;
    }
  }

  private static Vector3f resolveRenderRootRenderDelta(Arm arm) {
    if (arm == null) {
      return null;
    } else {
      Matrix4f root = EXACT_INHAND_GHOST_ROOT.get(arm);
      if (root == null) {
        root = RENDER_ROOT.get(arm);
      }

      if (root == null) {
        return null;
      } else {
        Vector3f t = root.getTranslation(new Vector3f());
        return Float.isFinite(t.x) && Float.isFinite(t.y) && Float.isFinite(t.z) ? t : null;
      }
    }
  }

  private static Vec3d cameraSpaceDirectionToWorld(MinecraftClient client, Vector3f cameraSpaceDir, Arm arm, Vec3d fallback) {
    if (client != null && client.gameRenderer != null && cameraSpaceDir != null) {
      Camera camera = client.gameRenderer.getCamera();
      if (camera == null) {
        return null;
      } else {
        Quaternionf rotation = camera.getRotation();
        if (rotation == null) {
          return null;
        } else {
          Vector3f worldOffset = transformByCalibration(cameraSpaceDir, camera, arm, fallback);
          return new Vec3d(worldOffset.x, worldOffset.y, worldOffset.z);
        }
      }
    } else {
      return null;
    }
  }

  private static Vector3f transformByCalibration(Vector3f source, Camera camera, Arm arm, Vec3d fallback) {
    if (source == null) {
      return new Vector3f();
    } else {
      Quaternionf rotation = camera == null ? null : camera.getRotation();
      return camera != null && rotation != null ? new Vector3f(source).rotate(rotation) : new Vector3f(source);
    }
  }

  private static boolean isFinite(Vec3d vec) {
    return vec == null ? false : Double.isFinite(vec.x) && Double.isFinite(vec.y) && Double.isFinite(vec.z);
  }

  private static boolean isFinite(Vector3f vec) {
    return vec == null ? false : Float.isFinite(vec.x) && Float.isFinite(vec.y) && Float.isFinite(vec.z);
  }

  private static boolean isShaderPackInUse() {
    try {
      Class<?> irisApi = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
      Object instance = irisApi.getMethod("getInstance").invoke(null);
      return irisApi.getMethod("isShaderPackInUse").invoke(instance) instanceof Boolean b && b;
    } catch (Throwable var5) {
      try {
        Class<?> irisApix = Class.forName("net.coderbot.iris.api.v0.IrisApi");
        Object instancex = irisApix.getMethod("getInstance").invoke(null);
        return irisApix.getMethod("isShaderPackInUse").invoke(instancex) instanceof Boolean bx && bx;
      } catch (Throwable var4) {
        return false;
      }
    }
  }

  private static RenderLayer emissiveOverlayRenderType(Identifier texture, boolean shaderPackInUse, boolean blur, boolean clamp) {
    return shaderPackInUse ? RenderLayer.getEntityTranslucentEmissive(texture) : particleEmissiveOverlay(texture, blur, clamp);
  }

  private static RenderLayer particleEmissiveOverlay(Identifier texture, boolean blur, boolean clamp) {
    ModelPartsParticleSystem.ParticleEmissiveKey key = new ModelPartsParticleSystem.ParticleEmissiveKey(texture, blur, clamp);
    RenderLayer cached = PARTICLE_EMISSIVE_OVERLAY_TYPES.get(key);
    if (cached != null) {
      return cached;
    } else {
      RenderLayer created = tryCreateParticleEmissiveOverlay(texture, blur, clamp);
      if (created == null) {
        created = RenderLayer.getEntityTranslucentEmissive(texture);
      }

      PARTICLE_EMISSIVE_OVERLAY_TYPES.put(key, created);
      return created;
    }
  }

  /**
   * ПОРТ 1.21.5→1.21.4: кастомный RenderPipeline (API 1.21.5) заменён ванильными эмиссив-слоями —
   * additive-«блюр» → eyes, обычный → entityTranslucentEmissive (родной фолбэк оригинала).
   */
  private static RenderLayer tryCreateParticleEmissiveOverlay(Identifier texture, boolean blur, boolean clamp) {
    MinecraftClient client = MinecraftClient.getInstance();
    if (client != null) {
      AbstractTexture boundTexture = client.getTextureManager().getTexture(texture);
      if (boundTexture != null) {
        boundTexture.setFilter(blur ? TriState.TRUE : TriState.FALSE, blur);
        boundTexture.setClamp(clamp);
      }
    }
    return blur ? RenderLayer.getEyes(texture) : RenderLayer.getEntityTranslucentEmissive(texture);
  }

  private static float emissionToBaseIntensity(int emission) {
    if (emission <= 0) {
      return 0.0F;
    } else {
      return emission <= 15 ? emission / 15.0F : 1.0F;
    }
  }

  private static float emissionToExtraGlow(int emission) {
    return emission <= 15 ? 0.0F : Math.min(1.0F, (emission - 15) / 85.0F);
  }

  private static float estimateUniformScale(Matrix4f matrix) {
    if (matrix == null) {
      return 1.0F;
    } else {
      Vector3f x = new Vector3f(matrix.m00(), matrix.m01(), matrix.m02());
      Vector3f y = new Vector3f(matrix.m10(), matrix.m11(), matrix.m12());
      Vector3f z = new Vector3f(matrix.m20(), matrix.m21(), matrix.m22());
      float sx = x.length();
      float sy = y.length();
      float sz = z.length();
      return Math.max(1.0E-4F, (sx + sy + sz) / 3.0F);
    }
  }

  private static String resolveRenderBoneName(Map<String, Matrix4f> renderBoneTransforms, String requested, Arm arm) {
    if (renderBoneTransforms != null && !renderBoneTransforms.isEmpty()) {
      if (requested != null && !requested.isBlank()) {
        if (renderBoneTransforms.containsKey(requested)) {
          return requested;
        }

        String lowered = requested.toLowerCase(Locale.ROOT);

        for (String key : renderBoneTransforms.keySet()) {
          if (key != null && key.toLowerCase(Locale.ROOT).equals(lowered)) {
            return key;
          }
        }

        if (lowered.contains("grip")) {
          String side = arm == Arm.RIGHT ? "right" : "left";

          for (String keyx : renderBoneTransforms.keySet()) {
            String n = keyx == null ? "" : keyx.toLowerCase(Locale.ROOT);
            if (n.contains("grip") && n.contains(side)) {
              return keyx;
            }
          }
        }

        if (lowered.contains("item")) {
          String side = arm == Arm.RIGHT ? "right" : "left";

          for (String keyxx : renderBoneTransforms.keySet()) {
            String n = keyxx == null ? "" : keyxx.toLowerCase(Locale.ROOT);
            if (n.contains("item") && n.contains(side)) {
              return keyxx;
            }
          }
        }
      }

      return null;
    } else {
      return null;
    }
  }

  private static String resolveBoneName(Map<String, ModelPart> parts, String requested, Arm arm) {
    if (requested != null && !requested.isBlank()) {
      if (parts.containsKey(requested)) {
        return requested;
      }

      String lowered = requested.toLowerCase(Locale.ROOT);

      for (String key : parts.keySet()) {
        if (key != null && key.toLowerCase(Locale.ROOT).equals(lowered)) {
          return key;
        }
      }

      if (lowered.contains("grip")) {
        String side = arm == Arm.RIGHT ? "right" : "left";

        for (String keyx : parts.keySet()) {
          String n = keyx == null ? "" : keyx.toLowerCase(Locale.ROOT);
          if (n.contains("grip") && n.contains(side)) {
            return keyx;
          }
        }
      }

      if (lowered.contains("item")) {
        String side = arm == Arm.RIGHT ? "right" : "left";

        for (String keyxx : parts.keySet()) {
          String n = keyxx == null ? "" : keyxx.toLowerCase(Locale.ROOT);
          if (n.contains("item") && n.contains(side)) {
            return keyxx;
          }
        }
      }
    }

    return null;
  }

  private static Matrix4f computeBoneWorld(Map<String, ModelPart> parts, String boneName) {
    if (parts != null && boneName != null) {
      Map<ModelPart, String> reverse = new IdentityHashMap<>();

      for (Entry<String, ModelPart> entry : parts.entrySet()) {
        if (entry.getValue() != null) {
          reverse.put(entry.getValue(), entry.getKey());
        }
      }

      Map<String, String> parentByChild = new HashMap<>();

      for (Entry<String, ModelPart> entryx : parts.entrySet()) {
        String parentName = entryx.getKey();
        ModelPart parentPart = entryx.getValue();
        if (parentPart != null && ((Object)parentPart) instanceof ModelPartAccessor accessor) {
          for (Entry<String, ModelPart> child : accessor.punchy$getChildren().entrySet()) {
            String childName = child.getKey();
            if (!parts.containsKey(childName)) {
              String byIdentity = reverse.get(child.getValue());
              if (byIdentity != null) {
                childName = byIdentity;
              }
            }

            if (parts.containsKey(childName)) {
              parentByChild.put(childName, parentName);
            }
          }
        }
      }

      Map<String, Matrix4f> cache = new HashMap<>();
      return computeBoneWorldRecursive(parts, parentByChild, boneName, cache);
    } else {
      return null;
    }
  }

  private static Matrix4f computeBoneWorldRecursive(
    Map<String, ModelPart> parts, Map<String, String> parentByChild, String boneName, Map<String, Matrix4f> cache
  ) {
    Matrix4f cached = cache.get(boneName);
    if (cached != null) {
      return new Matrix4f(cached);
    } else {
      ModelPart part = parts.get(boneName);
      if (part == null) {
        return null;
      } else {
        Matrix4f local = ModelPartMath.getLocalMatrix(part);
        String parent = parentByChild.get(boneName);
        Matrix4f world;
        if (parent != null && !parent.equals(boneName)) {
          Matrix4f parentWorld = computeBoneWorldRecursive(parts, parentByChild, parent, cache);
          if (parentWorld != null) {
            world = new Matrix4f(parentWorld).mul(local);
          } else {
            world = local;
          }
        } else {
          world = local;
        }

        cache.put(boneName, new Matrix4f(world));
        return world;
      }
    }
  }

  private static float resolveEmitDurationSeconds(ModelPartsParticleSystem.ParticleScriptSpec spec, AnimationClip clip, float timelineTime) {
    if (spec != null && !(spec.ratePerSecond <= 0.0F)) {
      if (spec.emitFullAnimation && clip != null && clip.getLength() > 1.0E-4F) {
        return clip.getLength();
      } else if (spec.emitForSeconds > 0.0F) {
        return spec.emitForSeconds;
      } else if (clip == null) {
        return 0.0F;
      } else {
        float length = clip.getLength();
        if (length <= 1.0E-4F) {
          return 0.0F;
        } else {
          float keyTime = MathHelper.clamp(timelineTime, 0.0F, length);
          float remaining = length - keyTime;
          if (remaining <= 1.0E-4F && clip.isLoop()) {
            remaining = length;
          }

          return Math.max(0.0F, remaining);
        }
      }
    } else {
      return 0.0F;
    }
  }

  private static ParticleEffect resolveParticle(String typeId) {
    if (typeId != null && !typeId.isBlank()) {
      Identifier id = Identifier.tryParse(typeId.trim());
      if (id != null) {
        ParticleType<?> type = (ParticleType<?>)Registries.PARTICLE_TYPE.getOptionalValue(id).orElse(null);
        if (type instanceof ParticleEffect options) {
          return options;
        }
      }
    }

    return ParticleTypes.CRIT;
  }

  private static ModelPartsParticleSystem.ParticleScriptSpec parseParticleSpec(String effect) {
    if (effect != null && !effect.isBlank()) {
      String normalized = effect.trim();
      if (normalized.startsWith("particle(") && normalized.endsWith(")")) {
        String body = normalized.substring("particle(".length(), normalized.length() - 1).trim();
        if (body.isEmpty()) {
          return null;
        } else {
          ModelPartsParticleSystem.ParticleScriptSpec spec = new ModelPartsParticleSystem.ParticleScriptSpec();
          String[] tokens = body.split(",");

          for (String token : tokens) {
            String kv = token.trim();
            if (!kv.isEmpty()) {
              int eq = kv.indexOf(61);
              if (eq > 0 && eq < kv.length() - 1) {
                String key = kv.substring(0, eq).trim().toLowerCase(Locale.ROOT);
                String value = kv.substring(eq + 1).trim();
                switch (key) {
                  case "type":
                    spec.typeId = value;
                    break;
                  case "bone":
                    spec.boneName = value;
                    break;
                  case "target":
                  case "emit_target":
                    applyTargetToken(spec, value);
                    break;
                  case "target_type":
                  case "emit_target_type":
                    spec.targetType = normalizeTargetType(value, spec.targetType);
                    break;
                  case "count":
                  case "burst":
                    spec.count = clampInt(parseInt(value, spec.count), 0, 120);
                    break;
                  case "chance":
                    spec.chance = MathHelper.clamp(parseFloat(value, spec.chance), 0.0F, 1.0F);
                    break;
                  case "offset":
                    spec.offset = parseVec3(value, spec.offset);
                    break;
                  case "spread":
                    spec.spread = parseVec3(value, spec.spread);
                    break;
                  case "velocity":
                    spec.velocity = parseVec3(value, spec.velocity);
                    break;
                  case "ease":
                    spec.ease = value.toLowerCase(Locale.ROOT);
                    break;
                  case "t":
                    spec.t = MathHelper.clamp(parseFloat(value, spec.t), 0.0F, 1.0F);
                    break;
                  case "emit_for":
                  case "duration":
                    spec.emitForSeconds = MathHelper.clamp(parseFloat(value, spec.emitForSeconds), 0.0F, 30.0F);
                    break;
                  case "rate":
                  case "rate_per_sec":
                  case "pps":
                    spec.ratePerSecond = MathHelper.clamp(parseFloat(value, spec.ratePerSecond), 0.0F, 120.0F);
                    break;
                  case "emit_interval":
                  case "emit_every_seconds":
                  case "interval_seconds":
                  case "spawn_every_seconds":
                    spec.emitIntervalSeconds = MathHelper.clamp(parseFloat(value, spec.emitIntervalSeconds), 0.0F, 60.0F);
                    break;
                  case "emit_ease":
                    spec.emitEase = value.toLowerCase(Locale.ROOT);
                    break;
                  case "emit_full_anim":
                  case "emit_full_animation":
                  case "full_anim":
                  case "full_animation":
                    spec.emitFullAnimation = parseBoolean(value, spec.emitFullAnimation);
                    break;
                  case "life":
                  case "lifetime":
                    spec.lifetimeSeconds = MathHelper.clamp(parseFloat(value, spec.lifetimeSeconds), 0.05F, 60.0F);
                    break;
                  case "size":
                    spec.sizeStart = MathHelper.clamp(parseFloat(value, spec.sizeStart), 0.001F, 2.0F);
                    break;
                  case "size_end":
                    spec.sizeEnd = MathHelper.clamp(parseFloat(value, spec.sizeEnd), 0.0F, 2.0F);
                    break;
                  case "alpha":
                    spec.alphaStart = parseNormalizedAlpha(value, spec.alphaStart);
                    break;
                  case "alpha_end":
                    spec.alphaEnd = parseNormalizedAlpha(value, spec.alphaEnd);
                    break;
                  case "drag":
                    spec.drag = MathHelper.clamp(parseFloat(value, spec.drag), 0.0F, 1.2F);
                    break;
                  case "gravity":
                    spec.gravity = MathHelper.clamp(parseFloat(value, spec.gravity), -2.0F, 2.0F);
                    break;
                  case "fullbright":
                  case "full_bright":
                    spec.fullBright = parseBoolean(value, spec.fullBright);
                    spec.fullBrightExplicit = true;
                    break;
                  case "full_day_light":
                  case "fulldaylight":
                  case "day_fullbright":
                  case "daylight_fullbright":
                    spec.fullDayLight = parseBoolean(value, spec.fullDayLight);
                    break;
                  case "blur_glow_at_dark":
                  case "bright_at_dark":
                  case "dark_bright":
                  case "bright_in_dark":
                  case "bright_at_night":
                  case "night_bright":
                  case "full_night_light":
                  case "night_fullbright":
                    spec.brightAtDark = parseBoolean(value, spec.brightAtDark);
                    if (spec.brightAtDark && !spec.fullBrightExplicit) {
                      spec.fullBright = false;
                    }
                    break;
                  case "glow_target_menu":
                    spec.glowTargetMenu = parseBoolean(value, spec.glowTargetMenu);
                    break;
                  case "light_percent":
                  case "light_pct":
                  case "light":
                  case "brightness_percent":
                    spec.lightPercent = MathHelper.clamp(parseFloat(value, spec.lightPercent), 0.0F, 100.0F);
                    spec.lightPercentExplicit = true;
                    break;
                  case "emissive_strength":
                  case "emission_strength":
                  case "emissive":
                  case "strength":
                    spec.emissiveStrength = clampInt(parseInt(value, spec.emissiveStrength), 0, 100);
                    spec.emissiveStrengthExplicit = true;
                    break;
                  case "emissive_blur":
                  case "emission_blur":
                  case "blur":
                    spec.emissiveBlur = parseBoolean(value, spec.emissiveBlur);
                    break;
                  case "emissive_clamp":
                  case "emission_clamp":
                  case "clamp":
                    spec.emissiveClamp = parseBoolean(value, spec.emissiveClamp);
                    break;
                  case "tint":
                  case "color":
                  case "rgb":
                    spec.tint = parseColorVec3(value, spec.tint);
                    break;
                  case "texture":
                    spec.textureId = value;
                    break;
                  case "offset_space":
                  case "space_offset":
                    spec.offsetSpace = value;
                    break;
                  case "velocity_space":
                  case "space_velocity":
                  case "vel_space":
                    spec.velocitySpace = value;
                    break;
                  case "ignore_model_rotation_for_emit":
                  case "ignore_model_rotation":
                  case "emit_ignore_model_rotation":
                  case "no_model_rot_emit":
                    spec.ignoreModelRotationForEmissionPoint = parseBoolean(value, spec.ignoreModelRotationForEmissionPoint);
                    break;
                  case "synthetic_world_local":
                  case "fake_world_local":
                  case "pseudo_world_local":
                    spec.syntheticWorldLocal = parseBoolean(value, spec.syntheticWorldLocal);
                    break;
                  case "world_preview_behind_local":
                  case "world_layer_behind_local":
                  case "world_behind_local":
                  case "release_preview_layer":
                    spec.worldPreviewBehindLocal = parseBoolean(value, spec.worldPreviewBehindLocal);
                    break;
                  case "world_preview_bias":
                  case "world_layer_bias":
                  case "behind_local_bias":
                  case "release_preview_bias":
                    spec.worldPreviewBehindLocalBias = MathHelper.clamp(parseFloat(value, spec.worldPreviewBehindLocalBias), 0.0F, 0.05F);
                    break;
                  case "lock_in_model":
                  case "lock_model":
                  case "locked_in_model":
                  case "pin_in_model":
                  case "pinned_in_model":
                    spec.lockInModel = parseBoolean(value, spec.lockInModel);
                    break;
                  case "motion":
                  case "movement":
                  case "motion_mode":
                    spec.motionMode = parseMotionMode(value, spec.motionMode);
                    break;
                  case "motion_space":
                  case "orbit_space":
                    spec.motionSpace = normalizeSpace(value, false);
                    break;
                  case "orbit_radius":
                  case "radius":
                    spec.orbitRadius = MathHelper.clamp(parseFloat(value, spec.orbitRadius), 0.0F, 4.0F);
                    break;
                  case "orbit_speed":
                  case "angular_speed":
                    spec.orbitSpeed = MathHelper.clamp(parseFloat(value, spec.orbitSpeed), -20.0F, 20.0F);
                    break;
                  case "orbit_axis":
                  case "axis":
                    spec.orbitAxis = parseVec3(value, spec.orbitAxis);
                    break;
                  case "orbit_phase":
                  case "phase":
                    spec.orbitPhaseDegrees = parseFloat(value, spec.orbitPhaseDegrees);
                    break;
                  case "orbit_center":
                  case "center_offset":
                  case "motion_center":
                    spec.orbitCenterOffset = parseVec3(value, spec.orbitCenterOffset);
                    break;
                  case "block_face":
                  case "emit_face":
                  case "mining_face":
                  case "face":
                    spec.blockFaceSelector = normalizeBlockFaceSelector(value, spec.blockFaceSelector);
                    break;
                  case "trigger_block":
                  case "trigger_blocks":
                  case "block":
                  case "blocks":
                  case "mining_block":
                  case "mining_blocks":
                    spec.triggerBlockIds = parseNameSet(value);
                    break;
                  case "trigger_block_state":
                  case "block_state":
                  case "mining_block_state":
                    spec.triggerBlockState = parseBlockStateRequirements(value);
                    break;
                  case "face_region":
                  case "face_bounds":
                  case "surface":
                  case "surface_region":
                  case "surface_bounds":
                    applyFaceRegion(spec, value);
                    break;
                  case "trigger_jump":
                  case "jump":
                    spec.triggerJump = parseBoolean(value, spec.triggerJump);
                    break;
                  case "trigger_landing":
                  case "landing":
                    spec.triggerLanding = parseBoolean(value, spec.triggerLanding);
                    break;
                  case "trigger_walking":
                  case "walking":
                  case "walkgin":
                    spec.triggerWalking = parseBoolean(value, spec.triggerWalking);
                    break;
                  case "trigger_sprinting":
                  case "sprinting":
                    spec.triggerSprinting = parseBoolean(value, spec.triggerSprinting);
                    break;
                  case "trigger_swimming":
                  case "swimming":
                  case "swiming":
                    spec.triggerSwimming = parseBoolean(value, spec.triggerSwimming);
                    break;
                  case "trigger_falling":
                  case "falling":
                    spec.triggerFalling = parseBoolean(value, spec.triggerFalling);
                    break;
                  case "trigger_falling_min_blocks":
                  case "falling_min_blocks":
                  case "min_fall_blocks":
                  case "min_blocks":
                    spec.triggerFallingMinBlocks = MathHelper.clamp(parseFloat(value, spec.triggerFallingMinBlocks), 0.0F, 512.0F);
                    break;
                  case "trigger_attacking":
                  case "attacking":
                  case "attack":
                    spec.triggerAttacking = parseBoolean(value, spec.triggerAttacking);
                    break;
                  case "trigger_use_item":
                  case "trigger_useitem":
                  case "use_item":
                  case "useitem":
                    spec.triggerUseItem = parseBoolean(value, spec.triggerUseItem);
                    break;
                  case "trigger_mining":
                  case "mining":
                    spec.triggerMining = parseBoolean(value, spec.triggerMining);
                    break;
                  case "on_animation_name":
                  case "trigger_animation_name":
                  case "animation_name":
                    spec.triggerAnimationName = value;
                    break;
                  case "on_animation_timecode":
                  case "trigger_animation_timecode":
                  case "animation_timecode":
                  case "timecode":
                    spec.triggerAnimationTimecode = Math.max(0.0F, parseFloat(value, spec.triggerAnimationTimecode));
                    break;
                  case "on_animation":
                  case "trigger_on_animation":
                    applyOnAnimationToken(spec, value);
                    break;
                  case "trigger_biomes":
                  case "biome_names":
                  case "biomes":
                  case "trigger_biome":
                  case "biome":
                    spec.triggerBiomeNames = parseNameSet(value);
                    break;
                  case "trigger_mode":
                  case "trigger_logic":
                  case "triggers_mode":
                  case "triggers_logic":
                    spec.triggerModeAny = "any".equalsIgnoreCase(value) || "or".equalsIgnoreCase(value);
                }
              }
            }
          }

          spec.projectionMode = "raw";
          spec.renderMode = "custom";
          spec.debug = false;
          applyParticleVisualDefaults(spec);
          spec.lockStableKey = buildLockStableKey(spec);
          return spec;
        }
      } else {
        return null;
      }
    } else {
      return null;
    }
  }

  private static String buildLockStableKey(ModelPartsParticleSystem.ParticleScriptSpec spec) {
    if (spec == null) {
      return "lock";
    } else {
      StringBuilder sb = new StringBuilder(128);
      sb.append("type=").append(spec.typeId == null ? "" : spec.typeId.trim().toLowerCase(Locale.ROOT));
      sb.append("|bone=").append(spec.boneName == null ? "" : spec.boneName.trim().toLowerCase(Locale.ROOT));
      sb.append("|target=").append(spec.targetType == null ? "" : spec.targetType.trim().toLowerCase(Locale.ROOT));
      sb.append("|texture=").append(spec.textureId == null ? "" : spec.textureId.trim().toLowerCase(Locale.ROOT));
      sb.append("|count=").append(spec.count);
      sb.append("|lock=").append(spec.lockInModel);
      return Integer.toHexString(sb.toString().hashCode());
    }
  }

  private static float applyEase(String name, float t) {
    float clamped = MathHelper.clamp(t, 0.0F, 1.0F);
    if (name != null && !name.isBlank() && !"linear".equals(name)) {
      return switch (name) {
        case "ease_in_quad" -> clamped * clamped;
        case "ease_out_quad" -> 1.0F - (1.0F - clamped) * (1.0F - clamped);
        case "ease_in_out_cubic" -> clamped < 0.5F ? 4.0F * clamped * clamped * clamped : 1.0F - (float)Math.pow(-2.0F * clamped + 2.0F, 3.0) * 0.5F;
        default -> clamped;
      };
    } else {
      return clamped;
    }
  }

  private static Vector3f effectiveParticleOffset(ModelPartsParticleSystem.ParticleScriptSpec spec, Arm arm, String offsetSpace) {
    return spec != null && spec.offset != null ? new Vector3f(spec.offset) : new Vector3f();
  }

  private static int parseInt(String value, int fallback) {
    try {
      return Integer.parseInt(value);
    } catch (Exception var3) {
      return fallback;
    }
  }

  private static float parseNormalizedAlpha(String value, float fallback) {
    float parsed = parseFloat(value, fallback);
    if (!Float.isFinite(parsed)) {
      return MathHelper.clamp(fallback, 0.0F, 1.0F);
    } else {
      if (parsed > 1.0F) {
        parsed /= 255.0F;
      }

      return MathHelper.clamp(parsed, 0.0F, 1.0F);
    }
  }

  private static int clampInt(int value, int min, int max) {
    return Math.max(min, Math.min(max, value));
  }

  private static float parseFloat(String value, float fallback) {
    try {
      return Float.parseFloat(value);
    } catch (Exception var3) {
      return fallback;
    }
  }

  private static boolean parseBoolean(String value, boolean fallback) {
    if (value != null && !value.isBlank()) {
      String normalized = value.trim().toLowerCase(Locale.ROOT);
      if ("true".equals(normalized) || "1".equals(normalized) || "yes".equals(normalized)) {
        return true;
      } else {
        return !"false".equals(normalized) && !"0".equals(normalized) && !"no".equals(normalized) ? fallback : false;
      }
    } else {
      return fallback;
    }
  }

  private static String parseProjectionMode(String value, String fallback) {
    if (value != null && !value.isBlank()) {
      String normalized = value.trim().toLowerCase(Locale.ROOT);
      if ("rotation".equals(normalized) || "rotate".equals(normalized)) {
        normalized = "rotated";
      }

      return !"raw".equals(normalized) && !"rotated".equals(normalized) ? fallback : normalized;
    } else {
      return fallback;
    }
  }

  private static String parseRenderMode(String value, String fallback) {
    if (value != null && !value.isBlank()) {
      String normalized = value.trim().toLowerCase(Locale.ROOT);
      if ("vanilla".equals(normalized)) {
        return "world";
      } else {
        return !"world".equals(normalized) && !"custom".equals(normalized) && !"hand".equals(normalized) ? fallback : normalized;
      }
    } else {
      return fallback;
    }
  }

  private static String parseMotionMode(String value, String fallback) {
    if (value != null && !value.isBlank()) {
      String normalized = value.trim().toLowerCase(Locale.ROOT);
      if ("linear".equals(normalized) || "default".equals(normalized) || "drag".equals(normalized)) {
        return "linear";
      } else {
        return !"orbit".equals(normalized) && !"orbital".equals(normalized) && !"circle".equals(normalized) ? fallback : "orbit";
      }
    } else {
      return fallback;
    }
  }

  private static Vector3f parseVec3(String text, Vector3f fallback) {
    if (text != null && !text.isBlank()) {
      String[] parts = text.trim().split(":");
      return parts.length != 3
        ? new Vector3f(fallback)
        : new Vector3f(parseFloat(parts[0], fallback.x), parseFloat(parts[1], fallback.y), parseFloat(parts[2], fallback.z));
    } else {
      return new Vector3f(fallback);
    }
  }

  private static Vector3f parseColorVec3(String text, Vector3f fallback) {
    Vector3f base = fallback == null ? new Vector3f(1.0F, 1.0F, 1.0F) : new Vector3f(fallback);
    Vector3f parsed = parseVec3(text, base);
    if (parsed.x > 1.0F || parsed.y > 1.0F || parsed.z > 1.0F) {
      parsed.x /= 255.0F;
      parsed.y /= 255.0F;
      parsed.z /= 255.0F;
    }

    parsed.x = MathHelper.clamp(parsed.x, 0.0F, 1.0F);
    parsed.y = MathHelper.clamp(parsed.y, 0.0F, 1.0F);
    parsed.z = MathHelper.clamp(parsed.z, 0.0F, 1.0F);
    return parsed;
  }

  private static void applyParticleVisualDefaults(ModelPartsParticleSystem.ParticleScriptSpec spec) {
    if (spec != null) {
      if (spec.brightAtDark && !spec.fullBrightExplicit) {
        spec.fullBright = false;
      }

      if (isLeafLikeParticleType(spec.typeId)) {
        if (!spec.fullBrightExplicit) {
          spec.fullBright = false;
        }

        if (!spec.emissiveStrengthExplicit) {
          spec.emissiveStrength = 0;
        }
      }
    }
  }

  private static boolean isLeafLikeParticleType(String typeId) {
    if (typeId != null && !typeId.isBlank()) {
      String normalized = typeId.trim().toLowerCase(Locale.ROOT);
      return normalized.contains("leaves") || normalized.contains("leaf");
    } else {
      return false;
    }
  }

  private static Set<String> parseNameSet(String text) {
    if (text != null && !text.isBlank()) {
      String[] parts = text.split("[|;]");
      Set<String> out = new HashSet<>();

      for (String part : parts) {
        if (part != null) {
          String normalized = part.trim().toLowerCase(Locale.ROOT);
          if (!normalized.isBlank()) {
            out.add(normalized);
          }
        }
      }

      return out.isEmpty() ? Set.of() : out;
    } else {
      return Set.of();
    }
  }

  private static Map<String, String> parseBlockStateRequirements(String text) {
    if (text != null && !text.isBlank()) {
      String[] parts = text.split("[|;]");
      Map<String, String> out = new HashMap<>();

      for (String part : parts) {
        if (part != null && !part.isBlank()) {
          int sep = part.indexOf(58);
          if (sep <= 0 || sep >= part.length() - 1) {
            sep = part.indexOf(61);
          }

          if (sep > 0 && sep < part.length() - 1) {
            String key = part.substring(0, sep).trim();
            String value = part.substring(sep + 1).trim();
            if (!key.isBlank() && !value.isBlank()) {
              out.put(key, value);
            }
          }
        }
      }

      return out.isEmpty() ? Map.of() : out;
    } else {
      return Map.of();
    }
  }

  private static void applyFaceRegion(ModelPartsParticleSystem.ParticleScriptSpec spec, String value) {
    if (spec != null && value != null && !value.isBlank()) {
      String normalized = value.trim().toLowerCase(Locale.ROOT);
      if (!"hit".equals(normalized) && !"impact".equals(normalized) && !"exact".equals(normalized)) {
        String[] parts = value.trim().split(":");
        if (parts.length == 4) {
          spec.useImpactFacePoint = false;
          float minU = MathHelper.clamp(parseFloat(parts[0], spec.faceMinU), 0.0F, 1.0F);
          float minV = MathHelper.clamp(parseFloat(parts[1], spec.faceMinV), 0.0F, 1.0F);
          float maxU = MathHelper.clamp(parseFloat(parts[2], spec.faceMaxU), 0.0F, 1.0F);
          float maxV = MathHelper.clamp(parseFloat(parts[3], spec.faceMaxV), 0.0F, 1.0F);
          spec.faceMinU = Math.min(minU, maxU);
          spec.faceMinV = Math.min(minV, maxV);
          spec.faceMaxU = Math.max(minU, maxU);
          spec.faceMaxV = Math.max(minV, maxV);
        }
      } else {
        spec.useImpactFacePoint = true;
        spec.faceMinU = 0.0F;
        spec.faceMinV = 0.0F;
        spec.faceMaxU = 1.0F;
        spec.faceMaxV = 1.0F;
      }
    }
  }

  private static String normalizeBlockFaceSelector(String value, String fallback) {
    if (value != null && !value.isBlank()) {
      String normalized = value.trim().toLowerCase(Locale.ROOT);

      return switch (normalized) {
        case "hit", "impact", "clicked" -> "hit";
        case "random", "rand" -> "random";
        case "opposite", "back", "reverse" -> "opposite";
        case "up", "down", "north", "south", "west", "east" -> normalized;
        default -> fallback;
      };
    } else {
      return fallback;
    }
  }

  private static void applyTargetToken(ModelPartsParticleSystem.ParticleScriptSpec spec, String value) {
    if (spec != null && value != null && !value.isBlank()) {
      String normalized = value.trim().toLowerCase(Locale.ROOT);
      spec.targetType = normalizeTargetType(normalized, spec.targetType);
    }
  }

  private static void applyOnAnimationToken(ModelPartsParticleSystem.ParticleScriptSpec spec, String value) {
    if (spec != null && value != null && !value.isBlank()) {
      String token = value.trim();
      int at = token.lastIndexOf(64);
      if (at > 0 && at < token.length() - 1) {
        spec.triggerAnimationName = token.substring(0, at).trim();
        spec.triggerAnimationTimecode = Math.max(0.0F, parseFloat(token.substring(at + 1).trim(), spec.triggerAnimationTimecode));
      } else {
        spec.triggerAnimationName = token;
      }
    }
  }

  private static String normalizeTargetType(String value, String fallback) {
    if (value != null && !value.isBlank()) {
      String normalized = value.trim().toLowerCase(Locale.ROOT);

      return switch (normalized) {
        case "bone", "model_part", "modelpart" -> "bone";
        case "item_center", "center_item", "center", "item" -> "item_center";
        case "block_face", "blockface", "face", "mining_face", "hit_face" -> "block_face";
        case "world_block_face", "worldblockface", "world_face", "world_hit_face", "target_block_face" -> "world_block_face";
        default -> fallback;
      };
    } else {
      return fallback;
    }
  }

  private static final class ActiveEmitter {
    private final ModelPartsParticleSystem.ParticleScriptSpec spec;
    private final int totalTicks;
    private float ageSeconds;
    private double accumulator;
    private long lastEmitNanos;

    private ActiveEmitter(ModelPartsParticleSystem.ParticleScriptSpec spec, int totalTicks) {
      this.spec = spec;
      this.totalTicks = Math.max(1, totalTicks);
      this.ageSeconds = 0.0F;
      this.accumulator = 0.0;
      this.lastEmitNanos = 0L;
    }
  }

  private static final class AnimationTriggerWindow {
    private long serial;
    private boolean active;
    private boolean clipChanged;
    private boolean looping;
    private String currentClipName = "";
    private float previousTimeSeconds;
    private float currentTimeSeconds;
    private float clipLengthSeconds;

    private AnimationTriggerWindow() {
    }
  }

  private record FaceFrame(Vec3d corner, Vec3d axisU, Vec3d axisV, Vec3d normal) {
  }

  private record FaceUv(double u, double v) {
  }

  private record ParticleEmissiveKey(Identifier texture, boolean blur, boolean clamp) {
  }

  private static final class ParticleScriptSpec {
    private String typeId = "minecraft:crit";
    private String boneName = "";
    private String targetType = "bone";
    private int count = 1;
    private float chance = 1.0F;
    private Vector3f offset = new Vector3f();
    private Vector3f spread = new Vector3f();
    private Vector3f velocity = new Vector3f();
    private String ease = "linear";
    private float t = 1.0F;
    private float emitForSeconds = 0.0F;
    private float ratePerSecond = 0.0F;
    private String emitEase = "linear";
    private boolean emitFullAnimation = false;
    private float emitIntervalSeconds = 0.0F;
    private float lifetimeSeconds = 1.1F;
    private float sizeStart = 0.028F;
    private float sizeEnd = 0.006F;
    private float alphaStart = 0.95F;
    private float alphaEnd = 0.0F;
    private float drag = 0.93F;
    private float gravity = 0.0F;
    private boolean fullBright = true;
    private boolean fullDayLight = false;
    private boolean brightAtDark = false;
    private boolean glowTargetMenu = false;
    private float lightPercent = -1.0F;
    private int emissiveStrength = 100;
    private boolean emissiveBlur = false;
    private boolean emissiveClamp = true;
    private boolean fullBrightExplicit = false;
    private boolean lightPercentExplicit = false;
    private boolean emissiveStrengthExplicit = false;
    private Vector3f tint = null;
    private String textureId = "";
    private String offsetSpace = "bone";
    private String velocitySpace = "world";
    private boolean ignoreModelRotationForEmissionPoint = true;
    private boolean syntheticWorldLocal = true;
    private boolean worldPreviewBehindLocal = true;
    private float worldPreviewBehindLocalBias = 0.0015F;
    private boolean lockInModel = false;
    private String motionMode = "linear";
    private String motionSpace = "bone";
    private float orbitRadius = 0.0F;
    private float orbitSpeed = 0.0F;
    private Vector3f orbitAxis = new Vector3f(0.0F, 1.0F, 0.0F);
    private float orbitPhaseDegrees = 0.0F;
    private Vector3f orbitCenterOffset = new Vector3f();
    private String blockFaceSelector = "hit";
    private float faceMinU = 0.0F;
    private float faceMinV = 0.0F;
    private float faceMaxU = 1.0F;
    private float faceMaxV = 1.0F;
    private boolean useImpactFacePoint = false;
    private boolean triggerJump = false;
    private boolean triggerLanding = false;
    private boolean triggerWalking = false;
    private boolean triggerSprinting = false;
    private boolean triggerSwimming = false;
    private boolean triggerFalling = false;
    private float triggerFallingMinBlocks = 0.0F;
    private boolean triggerAttacking = false;
    private boolean triggerUseItem = false;
    private boolean triggerMining = false;
    private Set<String> triggerBlockIds = Set.of();
    private Map<String, String> triggerBlockState = Map.of();
    private String triggerAnimationName = "";
    private float triggerAnimationTimecode = -1.0F;
    private Set<String> triggerBiomeNames = Set.of();
    private boolean triggerModeAny = false;
    private String projectionMode = "raw";
    private boolean debug = false;
    private String renderMode = "custom";
    private String lockStableKey = "lock";

    private ParticleScriptSpec() {
    }

    private boolean hasAnimationTrigger() {
      return this.triggerAnimationName != null && !this.triggerAnimationName.isBlank() && this.triggerAnimationTimecode >= 0.0F;
    }
  }

  private static final class PassiveEmitter {
    private final ModelPartsParticleSystem.ParticleScriptSpec spec;
    private float ageSeconds;
    private double accumulator;
    private long lastTick;
    private long lastJumpEventId;
    private long lastLandingEventId;
    private long lastAttackEventId;
    private long lastMiningEventId;
    private long lastUseItemEventId;
    private long lastAnimationWindowSerial;
    private long lastEmitNanos;

    private PassiveEmitter(ModelPartsParticleSystem.ParticleScriptSpec spec) {
      this.spec = spec;
      this.ageSeconds = 0.0F;
      this.accumulator = 0.0;
      this.lastTick = -9223372036854775808L;
      this.lastJumpEventId = 0L;
      this.lastLandingEventId = 0L;
      this.lastAttackEventId = 0L;
      this.lastMiningEventId = 0L;
      this.lastUseItemEventId = 0L;
      this.lastAnimationWindowSerial = -9223372036854775808L;
      this.lastEmitNanos = 0L;
    }
  }

  private record PendingParticleEvent(ModelPartsParticleSystem.ParticleScriptSpec spec, float timelineTime, float scale) {
  }

  private static final class PlaybackState {
    private AnimationClip lastClip;
    private float lastTime;
    private long lastProcessedTick = -9223372036854775808L;

    private PlaybackState() {
    }
  }

  private static final class RenderParticle {
    private Vec3d position;
    private Vec3d velocity;
    private final int totalTicks;
    private float ageTicks;
    private final String ease;
    private final float sizeStart;
    private final float sizeEnd;
    private final float alphaStart;
    private final float alphaEnd;
    private final float drag;
    private final float gravity;
    private final boolean fullBright;
    private final boolean fullDayLight;
    private final boolean brightAtDark;
    private final boolean glowTargetMenu;
    private final float lightPercent;
    private final int emissiveStrength;
    private final boolean emissiveBlur;
    private final boolean emissiveClamp;
    private final Identifier texture;
    private final float red;
    private final float green;
    private final float blue;
    private final boolean debug;
    private final boolean lockInModel;
    private final String lockKey;
    private boolean localSpace;
    private boolean pendingWorldRelease;
    private long spawnNanos;
    private long worldReleaseDelayNanos;
    private boolean renderInWorldPass;
    private boolean worldPreviewBehindLocal;
    private float worldPreviewBehindLocalBias;
    private boolean ignoreItemRotationForLayer;
    private boolean syntheticWorldLocal;
    private boolean pendingReleaseSnapshotReady;
    private Vec3d pendingReleaseWorldPos;
    private Vec3d pendingReleaseWorldVel;
    private Vec3d pendingReleaseWorldCenter;
    private Vec3d pendingReleaseWorldAxis;
    private float brightAtDarkVisibilityFactor;
    private float brightAtDarkGlowFactor;
    private final String motionMode;
    private Vec3d orbitCenter;
    private Vec3d orbitAxis;
    private final float orbitRadius;
    private float orbitAngle;
    private final float orbitAngularVelocity;

    private RenderParticle(
      Vec3d position,
      Vec3d velocity,
      int totalTicks,
      String ease,
      float sizeStart,
      float sizeEnd,
      float alphaStart,
      float alphaEnd,
      float drag,
      float gravity,
      boolean fullBright,
      boolean fullDayLight,
      boolean brightAtDark,
      boolean glowTargetMenu,
      float lightPercent,
      int emissiveStrength,
      boolean emissiveBlur,
      boolean emissiveClamp,
      Identifier texture,
      float red,
      float green,
      float blue,
      boolean debug,
      boolean lockInModel,
      String lockKey,
      boolean localSpace,
      String motionMode,
      Vec3d orbitCenter,
      Vec3d orbitAxis,
      float orbitRadius,
      float orbitAngle,
      float orbitAngularVelocity
    ) {
      this.position = position;
      this.velocity = velocity;
      this.totalTicks = Math.max(1, totalTicks);
      this.ageTicks = 0.0F;
      this.ease = ease != null && !ease.isBlank() ? ease : "linear";
      this.sizeStart = sizeStart;
      this.sizeEnd = sizeEnd;
      this.alphaStart = alphaStart;
      this.alphaEnd = alphaEnd;
      this.drag = drag;
      this.gravity = gravity;
      this.fullBright = fullBright;
      this.fullDayLight = fullDayLight;
      this.brightAtDark = brightAtDark;
      this.glowTargetMenu = glowTargetMenu;
      this.lightPercent = Float.isFinite(lightPercent) ? lightPercent : -1.0F;
      this.emissiveStrength = MathHelper.clamp(emissiveStrength, 0, 100);
      this.emissiveBlur = emissiveBlur;
      this.emissiveClamp = emissiveClamp;
      this.texture = texture;
      this.red = red;
      this.green = green;
      this.blue = blue;
      this.debug = debug;
      this.lockInModel = lockInModel;
      this.lockKey = lockKey;
      this.localSpace = localSpace;
      this.pendingWorldRelease = false;
      this.spawnNanos = System.nanoTime();
      this.worldReleaseDelayNanos = 0L;
      this.renderInWorldPass = false;
      this.worldPreviewBehindLocal = false;
      this.worldPreviewBehindLocalBias = 0.0015F;
      this.ignoreItemRotationForLayer = false;
      this.syntheticWorldLocal = false;
      this.pendingReleaseSnapshotReady = false;
      this.pendingReleaseWorldPos = null;
      this.pendingReleaseWorldVel = null;
      this.pendingReleaseWorldCenter = null;
      this.pendingReleaseWorldAxis = null;
      this.brightAtDarkVisibilityFactor = 0.0F / 0.0F;
      this.brightAtDarkGlowFactor = 0.0F / 0.0F;
      this.motionMode = ModelPartsParticleSystem.parseMotionMode(motionMode, "linear");
      this.orbitCenter = orbitCenter == null ? position : orbitCenter;
      this.orbitAxis = ModelPartsParticleSystem.normalizeAxis(orbitAxis);
      this.orbitRadius = Math.max(0.0F, orbitRadius);
      this.orbitAngle = orbitAngle;
      this.orbitAngularVelocity = orbitAngularVelocity;
    }

    private boolean orbit() {
      return "orbit".equals(this.motionMode) && this.orbitRadius > 1.0E-4F;
    }

    private void enableDelayedWorldRelease(long delayNanos) {
      if (this.localSpace) {
        this.pendingWorldRelease = true;
        this.spawnNanos = System.nanoTime();
        this.worldReleaseDelayNanos = Math.max(0L, delayNanos);
        this.pendingReleaseSnapshotReady = false;
        this.pendingReleaseWorldPos = null;
        this.pendingReleaseWorldVel = null;
        this.pendingReleaseWorldCenter = null;
        this.pendingReleaseWorldAxis = null;
      }
    }

    private void enableWorldPreviewBehindLocal(float bias) {
      this.worldPreviewBehindLocal = true;
      this.worldPreviewBehindLocalBias = MathHelper.clamp(bias, 0.0F, 0.05F);
    }

    private void enableIgnoreItemRotationForLayer() {
      this.ignoreItemRotationForLayer = true;
    }

    private void enableSyntheticWorldLocal() {
      this.syntheticWorldLocal = true;
    }
  }

  private record TriggerContext(
    boolean jump,
    boolean landing,
    boolean walking,
    boolean sprinting,
    boolean swimming,
    boolean falling,
    float fallDistance,
    boolean attacking,
    boolean useItem,
    boolean mining,
    long jumpEventId,
    long landingEventId,
    long attackEventId,
    long miningEventId,
    long useItemEventId
  ) {
    private static final ModelPartsParticleSystem.TriggerContext EMPTY = new ModelPartsParticleSystem.TriggerContext(
      false, false, false, false, false, false, 0.0F, false, false, false, 0L, 0L, 0L, 0L, 0L
    );
  }

  private static final class TriggerRuntimeState {
    private boolean initialized = false;
    private boolean lastOnGround = true;
    private boolean lastAttackKeyDown = false;
    private boolean lastSwinging = false;
    private int jumpGraceTicks = 0;
    private int landingGraceTicks = 0;
    private int attackGraceTicks = 0;
    private int miningGraceTicks = 0;
    private long jumpEventId = 0L;
    private long landingEventId = 0L;
    private long attackEventId = 0L;
    private long miningEventId = 0L;

    private TriggerRuntimeState() {
    }
  }
}
