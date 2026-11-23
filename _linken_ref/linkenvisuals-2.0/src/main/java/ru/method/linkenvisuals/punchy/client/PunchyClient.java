package ru.method.linkenvisuals.punchy.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.PunchyThirdPersonAnimationManager;
import ru.method.linkenvisuals.punchy.client.bedrockitems.BedrockItemSystem;
import ru.method.linkenvisuals.punchy.client.input.AnimationKeybinds;
import ru.method.linkenvisuals.punchy.client.modelparts.ModelPartsParticleSystem;
import ru.method.linkenvisuals.punchy.client.modelparts.ModelPartsSystem;
import ru.method.linkenvisuals.punchy.client.render.MacePhysics;
import ru.method.linkenvisuals.punchy.client.state.AttackActionTracker;
import ru.method.linkenvisuals.punchy.client.state.AttackStateMachine;
import ru.method.linkenvisuals.punchy.client.state.BowStateMachine;
import ru.method.linkenvisuals.punchy.client.state.ClimbStateMachine;
import ru.method.linkenvisuals.punchy.client.state.ConsumeStateMachine;
import ru.method.linkenvisuals.punchy.client.state.CrawlStateMachine;
import ru.method.linkenvisuals.punchy.client.state.CrossbowStateMachine;
import ru.method.linkenvisuals.punchy.client.state.DryOutStateMachine;
import ru.method.linkenvisuals.punchy.client.state.FallingStateMachine;
import ru.method.linkenvisuals.punchy.client.state.FireStateMachine;
import ru.method.linkenvisuals.punchy.client.state.HandEquipStateMachine;
import ru.method.linkenvisuals.punchy.client.state.IdlePoseStateMachine;
import ru.method.linkenvisuals.punchy.client.state.InspectActionTracker;
import ru.method.linkenvisuals.punchy.client.state.InspectStateMachine;
import ru.method.linkenvisuals.punchy.client.state.InterfaceDelayState;
import ru.method.linkenvisuals.punchy.client.state.MiningStateMachine;
import ru.method.linkenvisuals.punchy.client.state.MovementStateMachine;
import ru.method.linkenvisuals.punchy.client.state.MudStateMachine;
import ru.method.linkenvisuals.punchy.client.state.ShieldStateMachine;
import ru.method.linkenvisuals.punchy.client.state.SpearStateMachine;
import ru.method.linkenvisuals.punchy.client.state.SweatStateMachine;
import ru.method.linkenvisuals.punchy.client.state.SwimmingStateMachine;
import ru.method.linkenvisuals.punchy.client.state.TridentStateMachine;
import ru.method.linkenvisuals.punchy.client.state.TriggerableActionTracker;
import ru.method.linkenvisuals.punchy.client.state.TriggerableStateMachine;
import ru.method.linkenvisuals.punchy.client.state.UseActionTracker;
import ru.method.linkenvisuals.punchy.client.state.UseItemStateMachine;
import ru.method.linkenvisuals.punchy.client.state.WakeUpStateMachine;
import ru.method.linkenvisuals.punchy.client.state.WalkOnWaterStateMachine;
import ru.method.linkenvisuals.punchy.client.tuning.MixPackKeybinds;
import ru.method.linkenvisuals.punchy.client.tuning.TuningEditorKeybinds;
import ru.method.linkenvisuals.punchy.client.tuning.TuningKeybinds;
import ru.method.linkenvisuals.punchy.compat.BetterCombatCompat;
import ru.method.linkenvisuals.punchy.compat.EmfEtfCemCompat;
import ru.method.linkenvisuals.punchy.compat.FirstPersonModelCompat;
import ru.method.linkenvisuals.punchy.compat.SpellEngineCompat;
import ru.method.linkenvisuals.punchy.compat.SwordBlockingMechanicsCompat;
import ru.method.linkenvisuals.punchy.compat.entityculling.EntityCullingCompat;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;
import ru.method.linkenvisuals.punchy.platform.Services;

public final class PunchyClient {
  private static final float ELYTRA_OFFHAND_SHOW_SPEED_MIN = 0.55F;
  private static final MiningStateMachine MINING_STATE = new MiningStateMachine();
  public static final MudStateMachine MUD_STATE = new MudStateMachine();
  private static final SweatStateMachine SWEAT_STATE = new SweatStateMachine();
  private static final UseItemStateMachine USE_STATE = new UseItemStateMachine();
  private static final AttackStateMachine ATTACK_STATE = new AttackStateMachine();
  private static final BowStateMachine BOW_STATE = new BowStateMachine();
  private static final CrossbowStateMachine CROSSBOW_STATE = new CrossbowStateMachine();
  private static final SpearStateMachine SPEAR_STATE = new SpearStateMachine();
  private static final ShieldStateMachine SHIELD_STATE = new ShieldStateMachine();
  private static final TridentStateMachine TRIDENT_STATE = new TridentStateMachine();
  private static final ConsumeStateMachine CONSUME_STATE = new ConsumeStateMachine();
  private static final SwimmingStateMachine SWIM_STATE = new SwimmingStateMachine();
  private static final WalkOnWaterStateMachine WALK_ON_WATER_STATE = new WalkOnWaterStateMachine();
  private static final DryOutStateMachine DRY_OUT_STATE = new DryOutStateMachine();
  private static final CrawlStateMachine CRAWL_STATE = new CrawlStateMachine();
  private static final ClimbStateMachine CLIMB_STATE = new ClimbStateMachine();
  private static final FireStateMachine FIRE_STATE = new FireStateMachine();
  private static final MovementStateMachine MOVEMENT_STATE = MovementStateMachine.get();
  private static final HandEquipStateMachine HAND_EQUIP_STATE = new HandEquipStateMachine();
  private static final FallingStateMachine FALLING_STATE = new FallingStateMachine();
  private static final InspectStateMachine INSPECT_STATE = new InspectStateMachine();
  private static final IdlePoseStateMachine IDLE_POSE_STATE = new IdlePoseStateMachine();
  private static final TriggerableStateMachine TRIGGERABLE_STATE = new TriggerableStateMachine();
  private static final WakeUpStateMachine WAKE_UP_STATE = new WakeUpStateMachine();
  private static boolean RESOURCES_READY = false;
  private static Object LAST_RESOURCE_REFRESH_LEVEL;

  private PunchyClient() {
  }

  public static WalkOnWaterStateMachine getWalkOnWaterStateMachine() {
    return WALK_ON_WATER_STATE;
  }

  public static boolean shouldSuppressOffhandRender(PlayerEntity player) {
    if (HAND_EQUIP_STATE == null || player == null) {
      return false;
    } else if (PunchyAnimationManager.shouldSuppressOffhandForAttack()) {
      return true;
    } else {
      boolean keepVisibleForFlightPose = shouldKeepOffhandVisibleForFastFlight(player);
      if (keepVisibleForFlightPose
        && player instanceof ClientPlayerEntity localPlayer
        && (HAND_EQUIP_STATE.isOffhandRenderSuppressed() || HAND_EQUIP_STATE.shouldLowerOffhand(localPlayer))) {
        keepVisibleForFlightPose = false;
      }

      if (keepVisibleForFlightPose) {
        return false;
      } else {
        Arm offArm = player.getMainArm() == Arm.RIGHT ? Arm.LEFT : Arm.RIGHT;
        if (PunchyAnimationManager.isItemForceShown(offArm)) {
          return false;
        } else {
          boolean suppressed = HAND_EQUIP_STATE.isOffhandRenderSuppressed();
          if (suppressed) {
            return true;
          } else if (PunchyAnimationManager.isSwimDualHandedActive()) {
            return false;
          } else {
            if (PunchyAnimationManager.SWIM_HANDLER.isPlaying()) {
              Arm swimArm = PunchyAnimationManager.SWIM_HANDLER.getActiveArm();
              if (swimArm == null) {
                return false;
              }

              if (swimArm == offArm) {
                return false;
              }
            }

            return false;
          }
        }
      }
    }
  }

  private static boolean shouldKeepOffhandVisibleForFastFlight(PlayerEntity player) {
    if (player instanceof ClientPlayerEntity localPlayer) {
      if (!PunchyConfig.enableElytraFlightAnimation()) {
        return false;
      } else if (!localPlayer.isOnGround() && !localPlayer.isSwimming() && !localPlayer.isTouchingWater() && localPlayer.isGliding()) {
        Vec3d velocity = localPlayer.getVelocity();
        float speed = velocity == null ? 0.0F : (float)velocity.length();
        return speed >= 0.55F;
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  public static boolean shouldLowerOffhand(ClientPlayerEntity player) {
    return HAND_EQUIP_STATE != null && player != null ? HAND_EQUIP_STATE.shouldLowerOffhand(player) : false;
  }

  public static void init() {
    TuningEditorKeybinds.register();
    TuningKeybinds.register();
    MixPackKeybinds.register();
    AnimationKeybinds.register();
    PunchyConfig.load();
    PunchyAnimationManager.setAnimationSpeed(PunchyConfig.getAnimationSpeed());
    BetterCombatCompat.initialize();
    SpellEngineCompat.initialize();
    SwordBlockingMechanicsCompat.initialize();
    Services.CLIENT.registerReloadListener(Identifier.of("punchy", "animation_loader"), PunchyClient::onResourceReload);
    Services.CLIENT.registerClientTickEnd(client -> {
      if (!RESOURCES_READY && client.getResourceManager() != null) {
        onResourceReload(client.getResourceManager());
      }

      if (client.player != null && client.world != null && client.getResourceManager() != null) {
        Object currentLevel = client.world;
        if (LAST_RESOURCE_REFRESH_LEVEL != currentLevel) {
          resetTransientWorldState();
          LAST_RESOURCE_REFRESH_LEVEL = currentLevel;
        }
      } else if (client.world == null) {
        resetTransientWorldState();
        LAST_RESOURCE_REFRESH_LEVEL = null;
      }

      if (client.player != null) {
        if (!client.isPaused()) {
          if (!PunchyConfig.isModEnabled()) {
            return;
          }

          PunchyAnimationManager.flushPendingMixReload(client);
          EntityCullingCompat.tick();
          ClientPlayerEntity player = client.player;
          if (BetterCombatCompat.isAvailable()) {
            boolean firstPerson = client.options.getPerspective().isFirstPerson();
            boolean hasBlacklistedHand = PunchyConfig.isHandBlacklisted(player, Hand.MAIN_HAND) || PunchyConfig.isHandBlacklisted(player, Hand.OFF_HAND);
            boolean firstPersonModelActive = FirstPersonModelCompat.isRenderingPlayer() || FirstPersonModelCompat.shouldApplyThirdPersonAnimations(client);
            boolean compatActive = PunchyConfig.isBetterCombatCompatEnabled() && firstPerson && !hasBlacklistedHand && !firstPersonModelActive;
            BetterCombatCompat.applyVanillaItemDisplay(compatActive);
            if (compatActive) {
              BetterCombatCompat.forceStopAttackAnimation(player);
              if (!PunchyAnimationManager.isAnyHandBlacklisted()) {
                BetterCombatCompat.suppressItemPoses(player);
              }
            }
          }

          if (SpellEngineCompat.isAvailable()) {
            boolean firstPerson = client.options.getPerspective().isFirstPerson();
            boolean hasBlacklistedHand = PunchyConfig.isHandBlacklisted(player, Hand.MAIN_HAND) || PunchyConfig.isHandBlacklisted(player, Hand.OFF_HAND);
            boolean compatActive = PunchyConfig.isBetterCombatCompatEnabled() && firstPerson && !hasBlacklistedHand;
            SpellEngineCompat.applyFirstPersonAnimations(compatActive);
          }

          FirstPersonModelCompat.tick(client);
          PunchyAnimationManager.enforceBlacklist(client);
          float speed = PunchyAnimationManager.ANIMATION_SPEED;
          PunchyAnimationManager.POSE_HANDLER.tick(0.05F, speed);
          PunchyAnimationManager.syncSourceHandToActiveClip();
          PunchyAnimationManager.SWIM_HANDLER.tick(0.05F, speed);
          PunchyThirdPersonAnimationManager.tick(client);
          MINING_STATE.tick(client);
          MUD_STATE.tick(client);
          SweatStateMachine.stopWet();
          CONSUME_STATE.tick(client);
          USE_STATE.tick(client);
          BOW_STATE.tick(client);
          CROSSBOW_STATE.tick(client);
          SPEAR_STATE.tick(client);
          SHIELD_STATE.tick(client);
          TRIDENT_STATE.tick(client);
          FIRE_STATE.tick(client);
          ATTACK_STATE.tick(client);
          FALLING_STATE.tick(client);
          INSPECT_STATE.tick(client);
          TRIGGERABLE_STATE.tick(client);
          BedrockItemSystem.get().tick(client);
          WALK_ON_WATER_STATE.tick(client);
          SWIM_STATE.tick(client);
          DRY_OUT_STATE.tick(client);
          CRAWL_STATE.tick(client);
          CLIMB_STATE.tick(client);
          WAKE_UP_STATE.tick(client);
          HAND_EQUIP_STATE.tick(client);
          ModelPartsSystem.get().tick(client);
          IDLE_POSE_STATE.tick(client);
          if (!PunchyConfig.disableNativeItemPhysics()) {
            MacePhysics.get().tick(player);
          }

          InterfaceDelayState.tick(client);
          PunchyAnimationManager.updateUseMeshSuppression(client);
          PunchyAnimationManager.updateItemOverrides(client);
          PunchyAnimationManager.updateSoundEffects(client);
        }
      }
    });
  }

  private static void onResourceReload(ResourceManager resourceManager) {
    if (resourceManager == null) {
      RESOURCES_READY = false;
    } else {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client != null && client.runDirectory != null) {
        PunchyConfig.load();
        PunchyAnimationManager.setAnimationSpeed(PunchyConfig.getAnimationSpeed());
        PunchyAnimationManager.loadAnimations(resourceManager);
        PunchyThirdPersonAnimationManager.loadAnimations(resourceManager);
        PunchyTuningConfig.loadAndApply(resourceManager);
        ModelPartsParticleSystem.resetAll();
        ModelPartsSystem.get().onResourceReload(resourceManager);
        BedrockItemSystem.get().onResourceReload(resourceManager);
        EmfEtfCemCompat.onResourceReload(resourceManager);
        RESOURCES_READY = true;
      } else {
        RESOURCES_READY = false;
      }
    }
  }

  private static void resetTransientWorldState() {
    ATTACK_STATE.resetSessionState();
    AttackActionTracker.clear();
    UseActionTracker.clear();
    InspectActionTracker.clear();
    TriggerableActionTracker.clear();
  }
}
