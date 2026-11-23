package ru.method.linkenvisuals.punchy.client.render;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import net.minecraft.client.render.model.json.Transformation;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.FilledMapItem;
import net.minecraft.item.Item;
import net.minecraft.item.ModelTransformationMode;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.SpyglassItem;
import net.minecraft.item.TridentItem;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import ru.method.linkenvisuals.punchy.client.PunchyClient;
import ru.method.linkenvisuals.punchy.client.access.TransformablePart;
import ru.method.linkenvisuals.punchy.client.animation.Easing;
import ru.method.linkenvisuals.punchy.client.animation.ItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.bedrockitems.BedrockItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.bedrockitems.BedrockItemSystem;
import ru.method.linkenvisuals.punchy.client.debug.PunchyDebug;
import ru.method.linkenvisuals.punchy.client.model.SimpleBedrockGeo;
import ru.method.linkenvisuals.punchy.client.modelparts.ModelPartsParticleSystem;
import ru.method.linkenvisuals.punchy.client.modelparts.ModelPartsSystem;
import ru.method.linkenvisuals.punchy.client.renderer.layer.ArmMeshTuning;
import ru.method.linkenvisuals.punchy.client.renderer.layer.ArmToolTuning;
import ru.method.linkenvisuals.punchy.client.renderer.layer.PlayerArmModelLayer;
import ru.method.linkenvisuals.punchy.client.renderer.layer.VanillaFirstPersonItemLayer;
import ru.method.linkenvisuals.punchy.client.state.ClimbStateMachine;
import ru.method.linkenvisuals.punchy.client.state.CrawlStateMachine;
import ru.method.linkenvisuals.punchy.client.state.HandEquipStateMachine;
import ru.method.linkenvisuals.punchy.client.state.MovementStateMachine;
import ru.method.linkenvisuals.punchy.client.state.MudStateMachine;
import ru.method.linkenvisuals.punchy.client.state.SweatStateMachine;
import ru.method.linkenvisuals.punchy.compat.EmfFirstPersonHandCompat;
import ru.method.linkenvisuals.punchy.compat.FirstPersonModelCompat;
import ru.method.linkenvisuals.punchy.compat.SkinLayersCompat;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.mixin.client.accessor.ItemInHandRendererInvoker;
import ru.method.linkenvisuals.punchy.mixin.client.accessor.ItemStackRenderStateAccessor;
import ru.method.linkenvisuals.punchy.mixin.client.accessor.ItemStackRenderStateLayerAccessor;

public class PunchyArmRenderer {
  private static PlayerEntityModel fpModelDefault;
  private static PlayerEntityModel fpModelSlim;
  private static final ItemStack DEBUG_PIVOT_STACK = new ItemStack(Items.RED_CONCRETE);
  private static final ItemStack DEBUG_GRIP_STACK = new ItemStack(Items.BLUE_CONCRETE);
  private static final Vector3f DEBUG_PIVOT_NUDGE = new Vector3f(0.0F, 0.0F, 0.13F);
  private static final float PIVOT_BASE_OFFSET_Y = -0.14F;
  private static final float PIVOT_BASE_OFFSET_Z = 0.11F;
  private static final float PIVOT_ITEM_COMP_Y = 0.14F;
  private static final float ITEM_BASE_OFFSET_Y = -0.17F;
  private static final float ITEM_BASE_OFFSET_Z = -0.02F;
  private static final float PIVOT_BASE_OFFSET_X_RIGHT = -0.04F;
  private static final float PIVOT_BASE_OFFSET_X_LEFT = 0.04F;
  private static final float ITEM_BASE_OFFSET_X_RIGHT = -0.04F;
  private static final float ITEM_BASE_OFFSET_X_LEFT = 0.04F;
  private static final Identifier FREEZE_ARM_STAGE_1 = Identifier.of("punchy", "textures/misc/arm_freeze_tip_1.png");
  private static final Identifier FREEZE_ARM_STAGE_2 = Identifier.of("punchy", "textures/misc/arm_freeze_tip_2.png");
  private static final Identifier FREEZE_ARM_STAGE_3 = Identifier.of("punchy", "textures/misc/arm_freeze_tip_3.png");
  private static final Identifier MUD_ARM_STAGE_1 = Identifier.of("punchy", "textures/misc/arm_mud_tip_1.png");
  private static final Identifier MUD_ARM_STAGE_2 = Identifier.of("punchy", "textures/misc/arm_mud_tip_2.png");
  private static final Identifier MUD_ARM_STAGE_3 = Identifier.of("punchy", "textures/misc/arm_mud_tip_3.png");
  private static final Identifier SWEAT_ARM_STAGE_1 = Identifier.of("punchy", "textures/misc/arm_sweat_tip_1.png");
  private static final Identifier SWEAT_ARM_STAGE_2 = Identifier.of("punchy", "textures/misc/arm_sweat_tip_2.png");
  private static final Identifier SWEAT_ARM_STAGE_3 = Identifier.of("punchy", "textures/misc/arm_sweat_tip_3.png");
  private static final Identifier SWEAT_ARM_STAGE_4 = Identifier.of("punchy", "textures/misc/arm_sweat_tip_4.png");
  private static final Identifier BURN_ARM_HAND_OVERLAY = Identifier.of("punchy", "textures/misc/arm_burn_hand_overlay.png");
  private static final Identifier FIRE_ATLAS_ID = SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE;
  private static final Identifier FIRE_ATLAS_TEXTURE = SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE;
  private static final Identifier FIRE_SPRITE_ID = Identifier.of("minecraft", "block/fire_1");
  private static final Identifier BURN_ARM_HAND_OVERLAY_LEGACY = Identifier.of("punchy", "textures/misc/arm_burn_hand_overlay_legacy.png");
  private static final int FREEZE_TIP_RIGHT_U0 = 40;
  private static final int FREEZE_TIP_RIGHT_V0 = 28;
  private static final int FREEZE_TIP_LEFT_U0 = 32;
  private static final int FREEZE_TIP_LEFT_V0 = 60;
  private static final int FREEZE_TIP_W = 16;
  private static final int FREEZE_TIP_H = 4;
  private static final int SWEAT_TIP_RIGHT_U0 = 40;
  private static final int SWEAT_TIP_LEFT_U0 = 40;
  private static final int SWEAT_TIP_V0 = 28;
  private static final int SWEAT_TIP_W = 16;
  private static final int SWEAT_TIP_H = 16;
  private static final float FREEZE_VOXEL_THICKNESS = 0.45F;
  private static final float SWEAT_VOXEL_THICKNESS = 0.09F;
  private static final float SWEAT_PIXEL_SCALE_X = 0.65F;
  private static final float SWEAT_PIXEL_SCALE_Y = 0.15F;
  private static final float BURN_FADE_IN_TICKS = 30.0F;
  private static final float BURN_FADE_OUT_TICKS = 60.0F;
  private static final Map<String, PunchyArmRenderer.FreezeVoxelMask> FREEZE_MASK_CACHE = new HashMap<>();
  private static final float FREEZE_SHAKE_TRANSLATION = 7.65E-4F;
  private static final float FREEZE_SHAKE_ROTATION_DEG = 0.1275F;
  private static final Map<Identifier, Integer> SKIN_HEIGHT_CACHE = new HashMap<>();
  private static final float OFFHAND_LOWER_Y = 0.0F;
  private static final float OFFHAND_LOWER_Z = 0.0F;
  private static final float OFFHAND_LOWER_X = 0.0F;
  private static final float OFFHAND_LOWER_ROT_X = 90.0F;
  private static final int OFFHAND_HIDE_AFTER_LOWER_FRAMES = 6;
  private static int offhandLowerExitDelayFrames = 0;
  private static int offhandHideAfterLowerFrames = 0;
  private static boolean lastOffhandEmptyForLower = true;
  private static int offhandAwaitHandInFrames = 0;
  private static boolean lastOffhandHasItemForLower = false;
  private static int offhandAwaitHandOutFrames = 0;
  private static boolean lastDualHandedForHide = false;
  private static boolean hideOffhandAfterDualExit = false;
  private static int hideOffhandAfterDualFrames = 0;
  private static boolean keepEmptyOffhandVisibleForFlight = false;
  private static boolean flightOffhandLandingHideRequested = false;
  private static final float ELYTRA_OFFHAND_SHOW_SPEED_MIN = 0.55F;
  private static final EnumMap<Arm, Matrix4f> ARM_WORLD_CACHE = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Float> DRY_OUT_ARM_TUNING_BLEND = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Float> ARM_ROTATION_RESET_PROGRESS = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, PunchyArmRenderer.BurnFadeState> BURN_FADE_STATE = new EnumMap<>(Arm.class);
  private static long lastArmCacheTick = -1L;
  private static final ThreadLocal<Boolean> FORCE_VANILLA_DISPLAY = ThreadLocal.withInitial(() -> false);
  private static final ThreadLocal<Boolean> NEUTRALIZE_USE_TRANSFORMS = ThreadLocal.withInitial(() -> false);
  private static volatile boolean FIRSTPERSON_HIDE;
  private static final float CRAWL_PITCH_START = 0.0F;
  private static final float CRAWL_PITCH_END = 0.0F;
  private static final float CLIMB_PITCH_START = 0.0F;
  private static final float CLIMB_PITCH_END = 0.0F;
  private static final float ARM_ROTATION_RESET_ENTER_STEP_MIN = 0.1F;
  private static final float ARM_ROTATION_RESET_ENTER_STEP_MAX = 0.16F;
  private static final float ARM_ROTATION_RESET_EXIT_STEP_MIN = 0.08F;
  private static final float ARM_ROTATION_RESET_EXIT_STEP_MAX = 0.13F;
  private static final float ARM_ROTATION_RESET_BACK_MIX = 0.45F;
  private static final TagKey<Item> SPEAR_TAG = TagKey.of(RegistryKeys.ITEM, Identifier.of("minecraft", "spears"));
  private static final Map<Item, EnumMap<ModelTransformationMode, Transformation>> VANILLA_THIRD_PERSON_CACHE = new HashMap<>();
  private static final Map<Item, EnumMap<ModelTransformationMode, Transformation>> IDLE_USE_TRANSFORM_CACHE = new HashMap<>();
  private static final ThreadLocal<Transformation> BASELINE_USE_TRANSFORM = new ThreadLocal<>();

  public PunchyArmRenderer() {
  }

  public static boolean shouldForceVanillaDisplay() {
    return FORCE_VANILLA_DISPLAY.get();
  }

  private static void setForceVanillaDisplay(boolean value) {
    FORCE_VANILLA_DISPLAY.set(value);
  }

  public static boolean shouldNeutralizeUseTransforms() {
    return NEUTRALIZE_USE_TRANSFORMS.get();
  }

  private static void setNeutralizeUseTransforms(boolean value) {
    NEUTRALIZE_USE_TRANSFORMS.set(value);
  }

  private static float updateWaterArmTuningBlend(Arm arm, float partialTicks) {
    float blend = DRY_OUT_ARM_TUNING_BLEND.getOrDefault(arm, 1.0F);
    float dt = MathHelper.clamp(partialTicks, 0.0F, 1.0F);
    float target = 1.0F;
    float lerpAlpha = 0.35F + 0.25F * dt;
    boolean waterAnimationActive = false;
    if (PunchyAnimationManager.SWIM_HANDLER.isPlaying()) {
      AnimationClip swimClip = PunchyAnimationManager.SWIM_HANDLER.getCurrentClip();
      waterAnimationActive = swimClip == PunchyAnimationManager.SWIMING_CLIP;
      if (waterAnimationActive && arm != null && swimClip != null) {
        boolean suppressWaterTuningFade = ItemAnimationManager.isSwimSuppressed(arm) || BedrockItemAnimationManager.isSwimSuppressed(arm);
        if (suppressWaterTuningFade) {
          waterAnimationActive = false;
        }
      }
    }

    if (waterAnimationActive) {
      target = 0.0F;
      lerpAlpha = 0.5F + 0.3F * dt;
    }

    blend = MathHelper.lerp(MathHelper.clamp(lerpAlpha, 0.0F, 1.0F), blend, target);
    if (Math.abs(blend - target) < 0.001F) {
      blend = target;
    }

    DRY_OUT_ARM_TUNING_BLEND.put(arm, blend);
    return blend;
  }

  private static float updateArmRotationResetBlend(Arm arm, float partialTicks) {
    float progress = ARM_ROTATION_RESET_PROGRESS.getOrDefault(arm, 0.0F);
    float clampedPartial = MathHelper.clamp(partialTicks, 0.0F, 1.0F);
    if (shouldZeroArmRotationForActiveAnimation()) {
      float frameStep = MathHelper.lerp(clampedPartial, 0.1F, 0.16F);
      progress = MathHelper.clamp(progress + frameStep, 0.0F, 1.0F);
    } else {
      float frameStep = MathHelper.lerp(clampedPartial, 0.08F, 0.13F);
      progress = MathHelper.clamp(progress - frameStep, 0.0F, 1.0F);
    }

    ARM_ROTATION_RESET_PROGRESS.put(arm, progress);
    float smooth = progress * progress * (3.0F - 2.0F * progress);
    float back = MathHelper.clamp(Easing.easeOutBack(progress), 0.0F, 1.0F);
    float eased = MathHelper.lerp(0.45F, smooth, back);
    return 1.0F - eased;
  }

  private static boolean shouldZeroArmRotationForActiveAnimation() {
    return shouldZeroArmRotationForClip(PunchyAnimationManager.POSE_HANDLER.getCurrentClip(), PunchyAnimationManager.POSE_HANDLER.isPlaying())
      || shouldZeroArmRotationForClip(PunchyAnimationManager.SWIM_HANDLER.getCurrentClip(), PunchyAnimationManager.SWIM_HANDLER.isPlaying());
  }

  private static float resolveGlobalHandFactorForFlightPose() {
    MovementStateMachine movement = MovementStateMachine.get();
    if (movement != null && movement.isFlightPoseActive()) {
      float easedProgress = MathHelper.clamp(movement.getFlightPoseBlend() * 1.12F, 0.0F, 1.0F);
      float eased = MathHelper.clamp(Easing.easeOutBack(easedProgress), 0.0F, 1.0F);
      return 1.0F - eased;
    } else {
      return 1.0F;
    }
  }

  private static float resolveFlightPoseTuningFactor(float partialTicks, Arm arm) {
    float tuningFactor = PunchyAnimationManager.POSE_HANDLER.getArmTuningFactor(partialTicks, arm);
    float globalHandFactor = resolveGlobalHandFactorForFlightPose();
    if (globalHandFactor < 0.999F) {
      tuningFactor *= globalHandFactor;
    }

    return tuningFactor;
  }

  private static boolean isActualFlightActive(ClientPlayerEntity player) {
    if (player == null) {
      return false;
    } else if (!PunchyConfig.enableElytraFlightAnimation()) {
      return false;
    } else if (!player.isOnGround() && !player.isSwimming() && !player.isTouchingWater() && player.isGliding()) {
      Vec3d velocity = player.getVelocity();
      float speed = velocity == null ? 0.0F : (float)velocity.length();
      return speed >= 0.55F;
    } else {
      return false;
    }
  }

  private static boolean hasEquippedElytra(ClientPlayerEntity player) {
    if (player == null) {
      return false;
    } else {
      ItemStack chest = player.getEquippedStack(EquipmentSlot.CHEST);
      return chest != null && chest.isOf(Items.ELYTRA);
    }
  }

  private static void resetFlightOffhandState() {
    keepEmptyOffhandVisibleForFlight = false;
    flightOffhandLandingHideRequested = false;
  }

  private static boolean shouldZeroArmRotationForClip(AnimationClip clip, boolean playing) {
    return playing && clip != null
      ? clip == PunchyAnimationManager.FALLING_IN_WATER_CLIP
        || clip == PunchyAnimationManager.PUT_OUT_FIRE_CLIP
        || PunchyAnimationManager.isClipNamed(clip, "crawl")
        || PunchyAnimationManager.isClipNamed(clip, "climb")
      : false;
  }

  public static Transformation getCachedVanillaThirdPersonTransform(ItemStack stack, ModelTransformationMode context) {
    if (stack != null && !stack.isEmpty() && context != null) {
      Item item = stack.getItem();
      if (item == null) {
        return null;
      } else {
        EnumMap<ModelTransformationMode, Transformation> perContext = VANILLA_THIRD_PERSON_CACHE.get(item);
        if (perContext == null) {
          return null;
        } else {
          Transformation cached = perContext.get(context);
          return cached == null ? null : cloneTransform(cached);
        }
      }
    } else {
      return null;
    }
  }

  public static void cacheVanillaThirdPersonTransform(ItemStack stack, ModelTransformationMode context, Transformation transform) {
    if (stack != null && !stack.isEmpty() && context != null && transform != null) {
      Item item = stack.getItem();
      if (item != null) {
        EnumMap<ModelTransformationMode, Transformation> perContext = VANILLA_THIRD_PERSON_CACHE.computeIfAbsent(
          item, key -> new EnumMap<>(ModelTransformationMode.class)
        );
        perContext.put(context, cloneTransform(transform));
      }
    }
  }

  private static Transformation cloneTransform(Transformation transform) {
    return transform;
  }

  public static Transformation getBaselineUseTransform() {
    return BASELINE_USE_TRANSFORM.get();
  }

  public static void setBaselineUseTransform(Transformation transform) {
    BASELINE_USE_TRANSFORM.set(transform);
  }

  public static void cacheIdleUseTransform(ItemStack stack, ModelTransformationMode context, Transformation transform) {
    if (stack != null && !stack.isEmpty() && context != null && transform != null) {
      Item item = stack.getItem();
      if (item != null) {
        EnumMap<ModelTransformationMode, Transformation> perContext = IDLE_USE_TRANSFORM_CACHE.computeIfAbsent(item, key -> new EnumMap<>(ModelTransformationMode.class));
        perContext.put(context, cloneTransform(transform));
      }
    }
  }

  public static Transformation getCachedIdleTransform(ItemStack stack, ModelTransformationMode context) {
    if (stack != null && !stack.isEmpty() && context != null) {
      Item item = stack.getItem();
      if (item == null) {
        return null;
      } else {
        EnumMap<ModelTransformationMode, Transformation> perContext = IDLE_USE_TRANSFORM_CACHE.get(item);
        if (perContext == null) {
          return null;
        } else {
          Transformation cached = perContext.get(context);
          return cached == null ? null : cloneTransform(cached);
        }
      }
    } else {
      return null;
    }
  }

  public static Transformation resolveBaselineUseTransform(ItemStack stack, ModelTransformationMode context, LivingEntity entity) {
    if (stack != null && !stack.isEmpty() && context != null) {
      Transformation resourcePackTransform = ResourcePackItemTransformResolver.resolve(stack, context);
      if (resourcePackTransform != null) {
        return resourcePackTransform;
      } else {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null) {
          return null;
        } else {
          ItemModelManager resolver = mc.getItemModelManager();
          if (resolver != null && entity != null) {
            ItemRenderState baseline = new ItemRenderState();
            boolean prevForced = UseAnimationSuppressor.isForced();
            UseAnimationSuppressor.force(true);

            try {
              resolver.updateForLivingEntity(baseline, stack, context,
                  context == ModelTransformationMode.FIRST_PERSON_LEFT_HAND || context == ModelTransformationMode.THIRD_PERSON_LEFT_HAND,
                  entity);
            } finally {
              UseAnimationSuppressor.force(prevForced);
            }

            ItemStackRenderStateAccessor accessor = (ItemStackRenderStateAccessor)baseline;
            LayerRenderState[] layers = accessor.punchy$getLayers();
            int count = accessor.punchy$getActiveLayerCount();
            if (layers != null && count > 0) {
              for (int i = 0; i < count && i < layers.length; i++) {
                LayerRenderState layer = layers[i];
                if (layer != null) {
                  Transformation transform = ((ItemStackRenderStateLayerAccessor)layer).punchy$getTransform();
                  if (transform != null) {
                    return transform;
                  }
                }
              }

              return null;
            } else {
              return null;
            }
          } else {
            return null;
          }
        }
      }
    } else {
      return null;
    }
  }

  public static Matrix4f getCachedArmWorld(ClientPlayerEntity player, Arm arm) {
    if (player != null && arm != null && player.getWorld() != null) {
      if (lastArmCacheTick != player.getWorld().getTime()) {
        return null;
      } else {
        Matrix4f cached = ARM_WORLD_CACHE.get(arm);
        return cached == null ? null : new Matrix4f(cached);
      }
    } else {
      return null;
    }
  }

  public static void renderFirstPerson(
    HeldItemRenderer handRenderer, ClientPlayerEntity player, float partialTicks, MatrixStack poseStack, VertexConsumerProvider buffer, int combinedLight
  ) {
    try (EmfFirstPersonHandCompat.Scope ignored = EmfFirstPersonHandCompat.enter(player)) {
      renderFirstPersonInternal(handRenderer, player, partialTicks, poseStack, buffer, combinedLight);
    }
  }

  private static void renderFirstPersonInternal(
    HeldItemRenderer handRenderer, ClientPlayerEntity player, float partialTicks, MatrixStack poseStack, VertexConsumerProvider buffer, int combinedLight
  ) {
    if (player != null && handRenderer != null) {
      if (PunchyConfig.isModEnabled()) {
        MovementStateMachine.get().updateFrame(player, partialTicks);
        if (!PunchyConfig.disableNativeItemPhysics()) {
          PendulumPhysics.get().updateFrame(player, partialTicks);
          SlimeInHandPhysics.get().updateFrame(player);
        }

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options.getPerspective().isFirstPerson()) {
          if (!FIRSTPERSON_HIDE && !FirstPersonModelCompat.shouldHideHands()) {
            PlayerEntityModel playerModel = getFirstPersonModel(isSlim(player));
            if (SimpleBedrockGeo.loadedParts.isEmpty()
              || !SimpleBedrockGeo.loadedParts.containsKey("camera_animation") && !SimpleBedrockGeo.loadedParts.containsKey("camera")) {
              Identifier playerGeoId = Identifier.of("punchy", "geo/player.geo.json");
              SimpleBedrockGeo.load(playerGeoId);
            }

            poseStack.push();
            poseStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(180.0F));
            applyCameraAnimationCompensation(poseStack);
            resetPlayerModelPose(playerModel);
            playerModel.body.visible = false;
            playerModel.head.visible = false;
            playerModel.hat.visible = false;
            playerModel.leftLeg.visible = false;
            playerModel.rightLeg.visible = false;
            playerModel.jacket.visible = false;
            playerModel.leftPants.visible = false;
            playerModel.rightPants.visible = false;
            boolean mainRight = player.getMainArm() == Arm.RIGHT;
            Arm offArm = mainRight ? Arm.LEFT : Arm.RIGHT;
            boolean hasOffhandItem = !player.getOffHandStack().isEmpty();
            boolean offhandOverrideActive = PunchyAnimationManager.isEquipOverrideActive(offArm);
            boolean offhandOverrideRenderable = PunchyAnimationManager.hasRenderableEquipOverride(offArm);
            boolean offhandEquipTransitionActive = HandEquipStateMachine.isOffhandEquipTransitionActive();
            boolean effectiveOffhandVisualActive = hasOffhandItem || offhandOverrideActive || offhandEquipTransitionActive;
            boolean currentOffhandEmpty = !effectiveOffhandVisualActive;
            boolean flightPoseActive = MovementStateMachine.get().isFlightPoseActive();
            boolean actualFlightActive = isActualFlightActive(player);
            boolean elytraEquipped = hasEquippedElytra(player);
            if (!elytraEquipped && !actualFlightActive) {
              resetFlightOffhandState();
            }

            if (!currentOffhandEmpty) {
              resetFlightOffhandState();
            } else if (actualFlightActive) {
              keepEmptyOffhandVisibleForFlight = true;
              flightOffhandLandingHideRequested = false;
            } else if (keepEmptyOffhandVisibleForFlight && player.isOnGround() && !flightOffhandLandingHideRequested) {
              HandEquipStateMachine.requestFlightOffhandLandingHide(player);
              keepEmptyOffhandVisibleForFlight = false;
              flightOffhandLandingHideRequested = true;
            } else if (!keepEmptyOffhandVisibleForFlight) {
              flightOffhandLandingHideRequested = false;
            }

            AnimationClip activeClip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
            boolean exactHandOutActive = PunchyAnimationManager.POSE_HANDLER.isPlaying()
              && activeClip != null
              && (PunchyAnimationManager.isClipNamed(activeClip, "hand_out") || activeClip.getName() != null && activeClip.getName().startsWith("hand_out_"));
            boolean handInStateActive = "hand_in".equals(HandEquipStateMachine.getActiveType());
            boolean handOutActive = HandEquipStateMachine.shouldTreatHandOutActive();
            boolean offhandRemovalHandOutActive = HandEquipStateMachine.shouldKeepOffhandVisibleUntilHandOutEnds();
            boolean hideIncomingOffhandBeforeHandIn = HandEquipStateMachine.shouldHideIncomingOffhandUntilHandInStarts(player);
            boolean dualEffectActive = PunchyAnimationManager.POSE_HANDLER.isCurrentDualHandedActive()
              || ItemAnimationManager.isAnyDualHandedActive()
              || BedrockItemAnimationManager.isAnyDualHandedActive();
            boolean dualHanded = dualEffectActive || PunchyAnimationManager.isSwimDualHandedActive();
            boolean hideOffhandIfEmpty = PunchyAnimationManager.isOffhandHiddenIfEmptyActive(partialTicks);
            boolean suppressOffhand = PunchyClient.shouldSuppressOffhandRender(player);
            if (dualHanded) {
              suppressOffhand = false;
            }

            boolean keepEmptyOffhandVisibleAfterFlight = flightOffhandLandingHideRequested
              && (HandEquipStateMachine.shouldKeepOffhandVisibleUntilHandOutEnds() || HandEquipStateMachine.isOffhandEquipTransitionActive());
            boolean hideEmptyOffhandForFlightLanding = flightOffhandLandingHideRequested && !actualFlightActive && player.isOnGround() && currentOffhandEmpty;
            boolean keepFlightPoseOffhandVisible = (actualFlightActive || keepEmptyOffhandVisibleForFlight && !player.isOnGround())
              && !hideEmptyOffhandForFlightLanding;
            if (keepEmptyOffhandVisibleForFlight && !actualFlightActive && player.isOnGround() && !keepEmptyOffhandVisibleAfterFlight) {
              resetFlightOffhandState();
            }

            boolean renderOffhandArm = (effectiveOffhandVisualActive || keepFlightPoseOffhandVisible || keepEmptyOffhandVisibleAfterFlight) && !suppressOffhand;
            boolean renderOffhandItem = (hasOffhandItem || offhandOverrideRenderable) && !suppressOffhand;
            boolean renderSuppressedOffhand = suppressOffhand && currentOffhandEmpty && !offhandOverrideRenderable;
            if (hideEmptyOffhandForFlightLanding) {
              renderOffhandArm = false;
              renderOffhandItem = false;
            }

            boolean offhandInUse = player.isUsingItem() && player.getActiveHand() == resolveHand(player, offArm);
            boolean usingSpyglass = isUsingSpyglass(player);
            boolean anyAnimationPlaying = PunchyAnimationManager.POSE_HANDLER.isPlaying() || PunchyAnimationManager.SWIM_HANDLER.isPlaying();
            boolean keepEmptyOffhandVisibleForSprint = currentOffhandEmpty
              && MovementStateMachine.get().isSprintSwingActive()
              && !dualHanded
              && !offhandInUse
              && !handOutActive
              && !handInStateActive
              && !keepFlightPoseOffhandVisible
              && !keepEmptyOffhandVisibleAfterFlight
              && !hideEmptyOffhandForFlightLanding;
            if (lastDualHandedForHide && !dualHanded && currentOffhandEmpty) {
              hideOffhandAfterDualExit = true;
              hideOffhandAfterDualFrames = 3;
            }

            if (dualHanded) {
              hideOffhandAfterDualExit = false;
              hideOffhandAfterDualFrames = 0;
            } else if (hideOffhandAfterDualFrames > 0) {
              hideOffhandAfterDualFrames--;
            } else {
              hideOffhandAfterDualExit = false;
            }

            boolean hideOffhandOnDualExit = !dualHanded && (hideOffhandAfterDualExit || hideOffhandAfterDualFrames > 0);
            if (lastOffhandEmptyForLower && !currentOffhandEmpty) {
              offhandAwaitHandInFrames = 5;
            }

            lastOffhandEmptyForLower = currentOffhandEmpty;
            if (lastOffhandHasItemForLower && currentOffhandEmpty) {
              offhandAwaitHandOutFrames = 5;
            }

            lastOffhandHasItemForLower = !currentOffhandEmpty;
            if (anyAnimationPlaying) {
              offhandAwaitHandInFrames = 0;
              offhandAwaitHandOutFrames = 0;
            } else if (offhandAwaitHandInFrames > 0) {
              offhandAwaitHandInFrames--;
            } else if (offhandAwaitHandOutFrames > 0) {
              offhandAwaitHandOutFrames--;
            }

            boolean baseLowerOffhand = currentOffhandEmpty && !dualHanded && !offhandInUse && !anyAnimationPlaying;
            if (!currentOffhandEmpty) {
              offhandLowerExitDelayFrames = 0;
            } else if (baseLowerOffhand) {
              offhandLowerExitDelayFrames = 3;
            } else if (!anyAnimationPlaying && offhandLowerExitDelayFrames > 0) {
              offhandLowerExitDelayFrames--;
            }

            boolean awaitingHandIn = !currentOffhandEmpty && offhandAwaitHandInFrames > 0 && !anyAnimationPlaying;
            boolean awaitingHandOut = currentOffhandEmpty && offhandAwaitHandOutFrames > 0 && !anyAnimationPlaying;
            boolean keepEmptyOffhandVisibleForHandOut = currentOffhandEmpty && !dualHanded && (exactHandOutActive || offhandRemovalHandOutActive);
            boolean effectiveRenderSuppressedOffhand = renderSuppressedOffhand && !keepEmptyOffhandVisibleForHandOut;
            boolean lowerOffhand = !hideEmptyOffhandForFlightLanding
              && !keepFlightPoseOffhandVisible
              && !keepEmptyOffhandVisibleAfterFlight
              && !keepEmptyOffhandVisibleForSprint
              && !handOutActive
              && !handInStateActive
              && !dualHanded
              && !anyAnimationPlaying
              && (baseLowerOffhand || offhandLowerExitDelayFrames > 0 || awaitingHandIn || awaitingHandOut);
            boolean loweredOffhandActive = currentOffhandEmpty && (effectiveRenderSuppressedOffhand || lowerOffhand);
            boolean hideLoweredOffhandTransiently = currentOffhandEmpty
              && !keepEmptyOffhandVisibleForHandOut
              && (effectiveRenderSuppressedOffhand || awaitingHandIn || awaitingHandOut || hideOffhandOnDualExit);
            if (!currentOffhandEmpty) {
              offhandHideAfterLowerFrames = 0;
            } else if (hideLoweredOffhandTransiently) {
              offhandHideAfterLowerFrames = 6;
            } else if (loweredOffhandActive) {
              offhandHideAfterLowerFrames = Math.min(6, offhandHideAfterLowerFrames + 1);
            }

            boolean hideLoweredOffhandArm = loweredOffhandActive && (hideLoweredOffhandTransiently || offhandHideAfterLowerFrames >= 6);
            if (effectiveRenderSuppressedOffhand || lowerOffhand) {
              renderOffhandArm = keepEmptyOffhandVisibleForHandOut || !hideLoweredOffhandArm;
              renderOffhandItem = false;
            }

            if (keepEmptyOffhandVisibleForSprint) {
              renderOffhandArm = true;
              renderOffhandItem = false;
            }

            if (hideEmptyOffhandForFlightLanding) {
              renderOffhandArm = false;
              renderOffhandItem = false;
            }

            boolean renderRightArm = mainRight || offArm == Arm.RIGHT && renderOffhandArm;
            boolean renderLeftArm = !mainRight || offArm == Arm.LEFT && renderOffhandArm;
            boolean renderRightItem = mainRight || offArm == Arm.RIGHT && renderOffhandItem;
            boolean renderLeftItem = !mainRight || offArm == Arm.LEFT && renderOffhandItem;
            boolean vanillaMainWindow = HandEquipStateMachine.shouldAllowVanillaHandOut(Hand.MAIN_HAND);
            boolean vanillaOffWindow = HandEquipStateMachine.shouldAllowVanillaHandOut(Hand.OFF_HAND);
            if (vanillaMainWindow) {
              if (mainRight) {
                renderRightArm = false;
                renderRightItem = false;
              } else {
                renderLeftArm = false;
                renderLeftItem = false;
              }
            }

            if (vanillaOffWindow) {
              if (offArm == Arm.RIGHT) {
                renderRightArm = false;
                renderRightItem = false;
              } else {
                renderLeftArm = false;
                renderLeftItem = false;
              }
            }

            boolean disableRightHand = isBlacklistedForArm(player, Arm.RIGHT);
            boolean disableLeftHand = isBlacklistedForArm(player, Arm.LEFT);
            if (disableRightHand) {
              renderRightArm = false;
              renderRightItem = false;
            }

            if (disableLeftHand) {
              renderLeftArm = false;
              renderLeftItem = false;
            }

            if (hideOffhandOnDualExit) {
              if (offArm == Arm.RIGHT) {
                renderRightArm = mainRight;
                renderRightItem = mainRight;
              } else {
                renderLeftArm = !mainRight;
                renderLeftItem = !mainRight;
              }
            }

            boolean keepOffhandVisibleForSwim = false;
            if (currentOffhandEmpty
              && !hideEmptyOffhandForFlightLanding
              && !keepFlightPoseOffhandVisible
              && !keepEmptyOffhandVisibleAfterFlight
              && !dualHanded
              && !keepEmptyOffhandVisibleForHandOut) {
              if (offArm == Arm.RIGHT) {
                renderRightArm = mainRight;
                renderRightItem = mainRight;
              } else {
                renderLeftArm = !mainRight;
                renderLeftItem = !mainRight;
              }
            }

            if (!hideEmptyOffhandForFlightLanding && !keepFlightPoseOffhandVisible && !dualHanded && hideIncomingOffhandBeforeHandIn) {
              if (offArm == Arm.RIGHT) {
                renderRightArm = mainRight;
                renderRightItem = mainRight;
              } else {
                renderLeftArm = !mainRight;
                renderLeftItem = !mainRight;
              }
            }

            lastDualHandedForHide = dualHanded;
            if (usingSpyglass) {
              renderRightArm = false;
              renderLeftArm = false;
              renderRightItem = false;
              renderLeftItem = false;
            }

            if (!suppressOffhand && PunchyAnimationManager.SWIM_HANDLER.isPlaying()) {
              Arm swimArm = PunchyAnimationManager.SWIM_HANDLER.getActiveArm();
              if (swimArm == offArm) {
                keepOffhandVisibleForSwim = true;
                renderOffhandArm = true;
                renderOffhandItem = true;
                renderRightArm = mainRight || offArm == Arm.RIGHT && renderOffhandArm;
                renderLeftArm = !mainRight || offArm == Arm.LEFT && renderOffhandArm;
                renderRightItem = mainRight || offArm == Arm.RIGHT && renderOffhandItem;
                renderLeftItem = !mainRight || offArm == Arm.LEFT && renderOffhandItem;
              }
            }

            if (dualHanded) {
              renderRightArm = true;
              renderLeftArm = true;
              if (!suppressOffhand) {
                renderRightItem = true;
                renderLeftItem = true;
              }
            }

            if (hideOffhandIfEmpty) {
              if (offArm == Arm.RIGHT) {
                renderRightArm = mainRight;
                renderRightItem = mainRight;
              } else {
                renderLeftArm = !mainRight;
                renderLeftItem = !mainRight;
              }
            }

            boolean keepRightArmForDualHanded = PunchyAnimationManager.shouldKeepBlacklistedOppositeHandForDualHanded(mc, resolveHand(player, Arm.RIGHT));
            boolean keepLeftArmForDualHanded = PunchyAnimationManager.shouldKeepBlacklistedOppositeHandForDualHanded(mc, resolveHand(player, Arm.LEFT));
            boolean forceShowRightItem = PunchyAnimationManager.isItemForceShown(Arm.RIGHT);
            boolean forceShowLeftItem = PunchyAnimationManager.isItemForceShown(Arm.LEFT);
            if (disableRightHand) {
              renderRightArm = keepRightArmForDualHanded;
              renderRightItem = keepRightArmForDualHanded && forceShowRightItem;
            }

            if (disableLeftHand) {
              renderLeftArm = keepLeftArmForDualHanded;
              renderLeftItem = keepLeftArmForDualHanded && forceShowLeftItem;
            }

            if (hideEmptyOffhandForFlightLanding) {
              if (offArm == Arm.RIGHT) {
                renderRightArm = mainRight;
                renderRightItem = mainRight;
              } else {
                renderLeftArm = !mainRight;
                renderLeftItem = !mainRight;
              }
            }

            if (currentOffhandEmpty && keepOffhandVisibleForSwim) {
              renderOffhandArm = true;
              renderOffhandItem = true;
              renderRightArm = mainRight || offArm == Arm.RIGHT && renderOffhandArm;
              renderLeftArm = !mainRight || offArm == Arm.LEFT && renderOffhandArm;
              renderRightItem = mainRight || offArm == Arm.RIGHT && renderOffhandItem;
              renderLeftItem = !mainRight || offArm == Arm.LEFT && renderOffhandItem;
            }

            disableRightHand = isBlacklistedForArm(player, Arm.RIGHT);
            disableLeftHand = isBlacklistedForArm(player, Arm.LEFT);
            if (disableRightHand) {
              renderRightArm = false;
              renderRightItem = false;
            }

            if (disableLeftHand) {
              renderLeftArm = false;
              renderLeftItem = false;
            }

            playerModel.rightArm.visible = renderRightArm;
            playerModel.leftArm.visible = renderLeftArm;
            playerModel.rightSleeve.visible = false;
            playerModel.leftSleeve.visible = false;
            ModelPart cameraAnimPart = SimpleBedrockGeo.loadedParts.get("camera_animation");
            ModelPart cameraPart = SimpleBedrockGeo.loadedParts.get("camera");
            if (cameraAnimPart == null) {
              cameraAnimPart = cameraPart;
            }

            ModelPart bodyPart = SimpleBedrockGeo.loadedParts.get("body");
            ModelPart geoRightArm = SimpleBedrockGeo.loadedParts.get("right_arm");
            ModelPart geoLeftArm = SimpleBedrockGeo.loadedParts.get("left_arm");
            ModelPart geoRightItem = SimpleBedrockGeo.loadedParts.get("item_right");
            ModelPart geoLeftItem = SimpleBedrockGeo.loadedParts.get("item_left");
            ModelPart geoRightGrip = SimpleBedrockGeo.loadedParts.get("itemgrip_right");
            ModelPart geoLeftGrip = SimpleBedrockGeo.loadedParts.get("itemgrip_left");
            if (cameraAnimPart != null) {
              cameraAnimPart.resetTransform();
            }

            if (cameraPart != null) {
              cameraPart.resetTransform();
            }

            if (bodyPart != null) {
              bodyPart.resetTransform();
            }

            if (geoRightArm != null) {
              geoRightArm.resetTransform();
            }

            if (geoLeftArm != null) {
              geoLeftArm.resetTransform();
            }

            if (geoRightItem != null) {
              geoRightItem.resetTransform();
            }

            if (geoLeftItem != null) {
              geoLeftItem.resetTransform();
            }

            if (geoRightGrip != null) {
              geoRightGrip.resetTransform();
            }

            if (geoLeftGrip != null) {
              geoLeftGrip.resetTransform();
            }

            Map<String, ModelPart> geoMap = new HashMap<>();
            if (cameraAnimPart != null) {
              geoMap.put("camera_animation", cameraAnimPart);
            }

            if (cameraPart != null) {
              geoMap.put("camera", cameraPart);
            }

            if (bodyPart != null) {
              geoMap.put("body", bodyPart);
            }

            if (geoRightArm != null) {
              geoMap.put("right_arm", geoRightArm);
            }

            if (geoLeftArm != null) {
              geoMap.put("left_arm", geoLeftArm);
            }

            if (geoRightItem != null) {
              geoMap.put("item_right", geoRightItem);
            }

            if (geoLeftItem != null) {
              geoMap.put("item_left", geoLeftItem);
            }

            if (geoRightGrip != null) {
              geoMap.put("itemgrip_right", geoRightGrip);
            }

            if (geoLeftGrip != null) {
              geoMap.put("itemgrip_left", geoLeftGrip);
            }

            PunchyAnimationManager.POSE_HANDLER.applyTransformations(geoMap, partialTicks);
            if (shouldApplySwimTransforms()) {
              PunchyAnimationManager.SWIM_HANDLER.applyTransformations(geoMap, partialTicks, false);
            }

            CameraAnimationState.update(cameraPart);
            Matrix4f cameraLocal = getLocalMatrix(cameraPart);
            Matrix4f bodyLocal = getLocalMatrix(bodyPart);
            Matrix4f rootWorld = new Matrix4f();
            if (cameraLocal != null) {
              rootWorld.set(cameraLocal);
            }

            if (bodyLocal != null) {
              rootWorld.mul(bodyLocal);
            }

            applyCrawlCameraDecouple(rootWorld, player);
            applyCameraLookOffset(rootWorld);
            applyGeoArmToPlayer(playerModel.rightArm, geoRightArm, rootWorld, player, Arm.RIGHT, partialTicks);
            applyGeoArmToPlayer(playerModel.leftArm, geoLeftArm, rootWorld, player, Arm.LEFT, partialTicks);
            if ((effectiveRenderSuppressedOffhand || lowerOffhand) && !hideLoweredOffhandArm) {
              applyLoweredOffhandPose(player, playerModel, offArm);
            }

            clearExplicitTransform(playerModel.rightSleeve);
            clearExplicitTransform(playerModel.leftSleeve);
            playerModel.rightSleeve.visible = renderRightArm;
            playerModel.leftSleeve.visible = renderLeftArm;
            if (PunchyDebug.DEBUG_POSITION_ENABLED) {
              poseStack.translate(PunchyDebug.POS_X * 0.0625F, PunchyDebug.POS_Y * 0.0625F, PunchyDebug.POS_Z * 0.0625F);
              poseStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(PunchyDebug.ROT_X));
              poseStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(PunchyDebug.ROT_Y));
              poseStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(PunchyDebug.ROT_Z));
            }

            Identifier texture = getPlayerTexture(player);
            boolean slim = isSlim(player);
            SkinLayersCompat.applyFirstPersonSleeves(player, playerModel, slim, renderLeftArm, renderRightArm);
            if (renderLeftArm) {
              renderArm(playerModel, player, Arm.LEFT, poseStack, buffer, combinedLight, texture, slim, partialTicks);
            }

            if (renderRightArm) {
              renderArm(playerModel, player, Arm.RIGHT, poseStack, buffer, combinedLight, texture, slim, partialTicks);
            }

            if (renderLeftItem) {
              renderItemInHand(
                handRenderer,
                playerModel,
                player,
                Arm.LEFT,
                poseStack,
                buffer,
                combinedLight,
                rootWorld,
                geoLeftArm,
                geoLeftItem,
                geoLeftGrip,
                partialTicks
              );
            }

            if (renderRightItem) {
              renderItemInHand(
                handRenderer,
                playerModel,
                player,
                Arm.RIGHT,
                poseStack,
                buffer,
                combinedLight,
                rootWorld,
                geoRightArm,
                geoRightItem,
                geoRightGrip,
                partialTicks
              );
            }

            poseStack.pop();
          }
        }
      }
    }
  }

  public static void render(
    AbstractClientPlayerEntity player, float partialTicks, MatrixStack poseStack, VertexConsumerProvider buffer, int combinedLight, Arm arm
  ) {
  }

  public static void renderPlayerArm(
    AbstractClientPlayerEntity player, float partialTicks, MatrixStack poseStack, VertexConsumerProvider buffer, int combinedLight, Arm arm
  ) {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc.getEntityRenderDispatcher().getRenderer(player) instanceof LivingEntityRenderer<?, ?, ?> livingRenderer) {
      if (livingRenderer.getModel() instanceof PlayerEntityModel playerModel) {
        poseStack.push();
        if (PunchyDebug.DEBUG_POSITION_ENABLED) {
          poseStack.translate(PunchyDebug.POS_X * 0.0625F, PunchyDebug.POS_Y * 0.0625F, PunchyDebug.POS_Z * 0.0625F);
        }

        playerModel.rightArm.resetTransform();
        playerModel.leftArm.resetTransform();
        playerModel.rightSleeve.resetTransform();
        playerModel.leftSleeve.resetTransform();
        playerModel.rightArm.visible = arm == Arm.RIGHT;
        playerModel.leftArm.visible = arm == Arm.LEFT;
        playerModel.rightSleeve.visible = arm == Arm.RIGHT;
        playerModel.leftSleeve.visible = arm == Arm.LEFT;
        Map<String, ModelPart> partsMap = new HashMap<>();
        partsMap.put("right_arm", playerModel.rightArm);
        partsMap.put("left_arm", playerModel.leftArm);
        PunchyAnimationManager.POSE_HANDLER.applyTransformations(partsMap, partialTicks);
        if (shouldApplySwimTransforms()) {
          PunchyAnimationManager.SWIM_HANDLER.applyTransformations(partsMap, partialTicks, false);
        }

        copyMatrixToSleeve(playerModel.rightArm, playerModel.rightSleeve);
        copyMatrixToSleeve(playerModel.leftArm, playerModel.leftSleeve);
        boolean slim = isSlim(player);
        SkinLayersCompat.applyFirstPersonSleeves(player, playerModel, slim, arm == Arm.LEFT, arm == Arm.RIGHT);
        Identifier texture = getPlayerTexture(player);
        if (arm == Arm.RIGHT) {
          VertexConsumer consumer = buffer.getBuffer(RenderLayer.getEntityTranslucent(texture));
          playerModel.rightArm.render(poseStack, consumer, combinedLight, OverlayTexture.DEFAULT_UV);
          playerModel.rightSleeve.render(poseStack, consumer, combinedLight, OverlayTexture.DEFAULT_UV);
        } else {
          VertexConsumer consumer = buffer.getBuffer(RenderLayer.getEntityTranslucent(texture));
          playerModel.leftArm.render(poseStack, consumer, combinedLight, OverlayTexture.DEFAULT_UV);
          playerModel.leftSleeve.render(poseStack, consumer, combinedLight, OverlayTexture.DEFAULT_UV);
        }

        poseStack.pop();
      }
    }
  }

  private static void copyMatrixToSleeve(ModelPart arm, ModelPart sleeve) {
    if (((Object)arm) instanceof TransformablePart tArm && ((Object)sleeve) instanceof TransformablePart tSleeve) {
      Matrix4f armMatrix = tArm.punchy$getExplicitTransform();
      if (armMatrix == null) {
        tSleeve.punchy$setExplicitTransform(null);
      } else {
        tSleeve.punchy$setExplicitTransform(new Matrix4f(armMatrix));
      }
    }
  }

  private static boolean shouldApplySwimTransforms() {
    if (!CrawlStateMachine.shouldSuppressSwimForSwap() && !ClimbStateMachine.shouldSuppressSwimForSwap()) {
      if (PunchyAnimationManager.SWIM_HANDLER.isPlaying() && PunchyAnimationManager.SWIM_HANDLER.getCurrentClip() != null) {
        AnimationClip overlay = PunchyAnimationManager.SWIM_HANDLER.getCurrentClip();
        if (PunchyAnimationManager.isClipNamed(overlay, "swiming")
          || PunchyAnimationManager.isClipNamed(overlay, "crawl")
          || PunchyAnimationManager.isClipNamed(overlay, "climb")) {
          return true;
        }
      }

      AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      if (clip == null || !PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
        return true;
      } else if (isDualHandedEquipPoseActive(clip)) {
        return false;
      } else {
        String name = clip.getName();
        if (name != null && !name.isBlank()) {
          String key = name.toLowerCase(Locale.ROOT);
          return !key.startsWith("use_") && !key.startsWith("set_fire") && !key.startsWith("put_out_fire");
        } else {
          return true;
        }
      }
    } else {
      return false;
    }
  }

  private static boolean isDualHandedEquipPoseActive(AnimationClip clip) {
    if (!PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
      return false;
    } else {
      String name = clip.getName();
      if (name != null && !name.isBlank()) {
        String key = name.toLowerCase(Locale.ROOT);
        if (!key.equals("hand_in") && !key.equals("hand_out") && !key.startsWith("hand_in_") && !key.startsWith("hand_out_")) {
          return false;
        } else {
          return PunchyAnimationManager.POSE_HANDLER.getActiveArm() != null
            ? false
            : PunchyAnimationManager.isDualHandedActive(clip, PunchyAnimationManager.POSE_HANDLER.getCurrentTime());
        }
      } else {
        return false;
      }
    }
  }

  private static void applyGeoArmToPlayer(ModelPart playerArm, ModelPart geoArm, Matrix4f rootWorld, ClientPlayerEntity player, Arm arm, float partialTicks) {
    if (playerArm != null && ((Object)playerArm) instanceof TransformablePart tPlayer) {
      if (geoArm == null) {
        tPlayer.punchy$setExplicitTransform(null);
      } else {
        Matrix4f armLocal = getLocalMatrix(geoArm);
        if (armLocal == null) {
          tPlayer.punchy$setExplicitTransform(null);
        } else if (isBlacklistedForArm(player, arm)) {
          tPlayer.punchy$setExplicitTransform(null);
        } else {
          Matrix4f world = new Matrix4f(rootWorld);
          if (!PunchyConfig.disableArmPhysics()) {
            MovementStateMachine.get().applyRootSpaceMotion(world, partialTicks, arm);
            MovementStateMachine.get().applyShieldImpactToRoot(world, partialTicks, arm);
          }

          world.mul(armLocal);
          applyArmOffsets(world, player, arm, partialTicks);
          MovementStateMachine.get().applyCameraYawLagToArm(world);
          if (MovementStateMachine.APPLY_TO_ARMS) {
            MovementStateMachine.get().applyToMatrix(world, partialTicks, arm);
          }

          cacheArmWorld(player, arm, world);
          tPlayer.punchy$setExplicitTransform(world);
        }
      }
    }
  }

  private static void cacheArmWorld(ClientPlayerEntity player, Arm arm, Matrix4f world) {
    if (player != null && arm != null && world != null && player.getWorld() != null) {
      long tick = player.getWorld().getTime();
      if (tick != lastArmCacheTick) {
        ARM_WORLD_CACHE.clear();
        lastArmCacheTick = tick;
      }

      ARM_WORLD_CACHE.put(arm, new Matrix4f(world));
    }
  }

  private static void applyArmOffsets(Matrix4f world, ClientPlayerEntity player, Arm arm, float partialTicks) {
    if (player != null && arm != null) {
      boolean leftArm = arm == Arm.LEFT;
      Hand hand = resolveHand(player, arm);
      ItemStack baseStack = player.getStackInHand(hand);
      ItemStack stack = PunchyAnimationManager.resolveRenderStack(player, arm, baseStack);
      PlayerArmModelLayer.ToolKind armKind = ToolKindResolver.resolveArmKind(stack, PlayerArmModelLayer.ToolKind.AXE);
      boolean hasSpecificArmOverride = !stack.isEmpty() && ArmToolTuning.hasSpecificProfile(stack, leftArm);
      ArmToolTuning.Profile profile = ArmToolTuning.resolveProfile(stack, armKind, leftArm);
      if (shouldResetBurningEmptyMainHandTuning(player, arm, baseStack)) {
        profile = zeroArmRotations(profile);
      }

      if (!PunchyConfig.disableNativeItemPhysics()) {
        MacePhysics.get().applyTo(world, player, arm, partialTicks);
      }

      ArmToolTuning.Profile globalProfile = ArmToolTuning.getGlobal(leftArm);
      if (globalProfile == null) {
        globalProfile = new ArmToolTuning.Profile(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      }

      if (profile == null) {
        profile = globalProfile;
      }

      float globalHandFactor = resolveGlobalHandFactorForFlightPose();
      if (globalHandFactor < 0.999F) {
        globalProfile = new ArmToolTuning.Profile(
          globalProfile.scale,
          globalProfile.offX * globalHandFactor,
          globalProfile.offY * globalHandFactor,
          globalProfile.offZ * globalHandFactor,
          globalProfile.rotX * globalHandFactor,
          globalProfile.rotY * globalHandFactor,
          globalProfile.rotZ * globalHandFactor
        );
      }

      if (globalHandFactor < 0.999F && armKind == PlayerArmModelLayer.ToolKind.EMPTY_HAND && profile != null) {
        profile = new ArmToolTuning.Profile(
          profile.scale,
          profile.offX * globalHandFactor,
          profile.offY * globalHandFactor,
          profile.offZ * globalHandFactor,
          profile.rotX * globalHandFactor,
          profile.rotY * globalHandFactor,
          profile.rotZ * globalHandFactor
        );
      }

      float tuningFactor = resolveFlightPoseTuningFactor(partialTicks, arm);
      if (armKind == PlayerArmModelLayer.ToolKind.EMPTY_HAND) {
        MovementStateMachine movement = MovementStateMachine.get();
        if (movement != null) {
          tuningFactor *= 1.0F - MathHelper.clamp(movement.getSprintBlendAlpha(), 0.0F, 1.0F);
        }
      }

      tuningFactor *= updateWaterArmTuningBlend(arm, partialTicks);
      float factor = MathHelper.clamp(tuningFactor, 0.0F, 1.0F);
      if (hasSpecificArmOverride) {
        factor = 1.0F;
      }

      float profileRotationFactor = MathHelper.clamp(updateArmRotationResetBlend(arm, partialTicks), 0.0F, 1.0F);
      profile = blendArmRotations(profile, profileRotationFactor);
      float posX = (globalProfile.offX + (profile.offX - globalProfile.offX) * factor) * 16.0F;
      float posY = (globalProfile.offY + (profile.offY - globalProfile.offY) * factor) * 16.0F;
      float posZ = (globalProfile.offZ + (profile.offZ - globalProfile.offZ) * factor) * 16.0F;
      float rotX = globalProfile.rotX + (profile.rotX - globalProfile.rotX) * factor;
      float rotY = globalProfile.rotY + (profile.rotY - globalProfile.rotY) * factor;
      float rotZ = globalProfile.rotZ + (profile.rotZ - globalProfile.rotZ) * factor;
      float scale = globalProfile.scale + (profile.scale - globalProfile.scale) * factor;
      world.translateLocal(posX, posY, posZ);
      Matrix4f debug = new Matrix4f()
        .rotateX((float)Math.toRadians(rotX))
        .rotateY((float)Math.toRadians(rotY))
        .rotateZ((float)Math.toRadians(rotZ))
        .scale(scale, scale, scale);
      world.mul(debug);
    }
  }

  private static boolean shouldResetBurningEmptyMainHandTuning(ClientPlayerEntity player, Arm arm, ItemStack actualStack) {
    return player != null && arm != null && actualStack != null && actualStack.isEmpty() && player.isOnFire()
      ? resolveHand(player, arm) == Hand.MAIN_HAND
      : false;
  }

  private static ArmToolTuning.Profile zeroArmRotations(ArmToolTuning.Profile profile) {
    return profile == null ? null : new ArmToolTuning.Profile(profile.scale, profile.offX, profile.offY, profile.offZ, 0.0F, 0.0F, 0.0F);
  }

  private static ArmToolTuning.Profile blendArmRotations(ArmToolTuning.Profile profile, float factor) {
    if (profile == null) {
      return null;
    } else {
      float clamped = MathHelper.clamp(factor, 0.0F, 1.0F);
      return new ArmToolTuning.Profile(
        profile.scale, profile.offX, profile.offY, profile.offZ, profile.rotX * clamped, profile.rotY * clamped, profile.rotZ * clamped
      );
    }
  }

  private static ToolTuning.Profile zeroItemRotations(ToolTuning.Profile profile) {
    if (profile == null) {
      return null;
    } else {
      ToolTuning.Profile adjusted = new ToolTuning.Profile(
        profile.scale, profile.offX, profile.offY, profile.offZ, 0.0F, 0.0F, 0.0F, profile.pivotX, profile.pivotY, profile.pivotZ, profile.physicsMode
      );
      adjusted.disableSprintLateralTilt = profile.disableSprintLateralTilt;
      adjusted.keepArmTuning = profile.keepArmTuning;
      adjusted.keepTriggerArmTuning = profile.keepTriggerArmTuning;
      if (profile.physicsSettings != null) {
        adjusted.physicsSettings = profile.physicsSettings.copy();
      }

      return adjusted;
    }
  }

  private static void applyCrawlCameraDecouple(Matrix4f world, ClientPlayerEntity player) {
    if (world != null && player != null) {
      if (PunchyAnimationManager.SWIM_HANDLER.isPlaying()) {
        AnimationClip clip = PunchyAnimationManager.SWIM_HANDLER.getCurrentClip();
        if (clip != null) {
          String clipName = clip.getName();
          boolean crawl = "crawl".equals(clipName);
          boolean climb = "climb".equals(clipName);
          if (crawl || climb) {
            float pitch = player.getPitch();
            float absPitch = Math.abs(pitch);
            float start = crawl ? 0.0F : 0.0F;
            float end = crawl ? 0.0F : 0.0F;
            if (!(absPitch <= start)) {
              float t;
              if (end <= start) {
                t = 1.0F;
              } else {
                t = (absPitch - start) / (end - start);
              }

              t = MathHelper.clamp(t, 0.0F, 1.0F);
              float rotLimit = 75.0F;
              float rotPitch = Math.min(absPitch, rotLimit) * Math.signum(pitch);
              float counter = -rotPitch * t;
              MovementStateMachine movement = MovementStateMachine.get();
              if (movement == null) {
                world.rotateX((float)Math.toRadians(counter));
              } else {
                world.rotate((float)Math.toRadians(counter), 1.0F, 0.0F, 0.0F);
                if (crawl && pitch > 0.0F) {
                  float extra = MathHelper.clamp(pitch / 90.0F, 0.0F, 1.0F);
                  world.translate(0.0F, 20.0F * extra, 0.0F);
                }
              }
            }
          }
        }
      }
    }
  }

  private static void applyCameraLookOffset(Matrix4f world) {
    if (world != null && !PunchyConfig.disableArmPhysics()) {
      MovementStateMachine movement = MovementStateMachine.get();
      if (movement != null) {
        movement.applyCameraLookToRoot(world);
      }
    }
  }

  static Matrix4f getLocalMatrix(ModelPart part) {
    if (part == null) {
      return null;
    } else {
      if (((Object)part) instanceof TransformablePart transformable) {
        Matrix4f explicit = transformable.punchy$getExplicitTransform();
        if (explicit != null) {
          return new Matrix4f(explicit);
        }
      }

      return new Matrix4f()
        .translate(part.pivotX, part.pivotY, part.pivotZ)
        .rotateZ(part.roll)
        .rotateY(part.yaw)
        .rotateX(part.pitch)
        .scale(part.xScale, part.yScale, part.zScale);
    }
  }

  private static Vector3f getAnimatedTranslation(ModelPart part) {
    if (part != null && ((Object)part) instanceof TransformablePart transformable) {
      Matrix4f explicit = transformable.punchy$getExplicitTransform();
      if (explicit != null) {
        Matrix4f base = new Matrix4f()
          .translate(part.pivotX, part.pivotY, part.pivotZ)
          .rotateZ(part.roll)
          .rotateY(part.yaw)
          .rotateX(part.pitch)
          .scale(part.xScale, part.yScale, part.zScale);
        Matrix4f baseInv = new Matrix4f(base).invert();
        Matrix4f anim = baseInv.mul(explicit, new Matrix4f());
        return anim.getTranslation(new Vector3f());
      } else {
        return transformable.punchy$hasDirectPoseBase()
          ? new Vector3f(
            part.pivotX - transformable.punchy$getDirectPoseBaseX(),
            part.pivotY - transformable.punchy$getDirectPoseBaseY(),
            part.pivotZ - transformable.punchy$getDirectPoseBaseZ()
          )
          : new Vector3f();
      }
    } else {
      return new Vector3f();
    }
  }

  private static Vector3f getAnimatedGripTranslation(ModelPart part) {
    if (part != null && ((Object)part) instanceof TransformablePart transformable) {
      Matrix4f explicit = transformable.punchy$getExplicitTransform();
      if (explicit == null && transformable.punchy$hasDirectPoseBase()) {
        Vector3f directDelta = new Vector3f(
          part.pivotX - transformable.punchy$getDirectPoseBaseX(),
          part.pivotY - transformable.punchy$getDirectPoseBaseY(),
          part.pivotZ - transformable.punchy$getDirectPoseBaseZ()
        );
        return new Vector3f(-directDelta.x, -directDelta.z, -directDelta.y);
      } else {
        return getAnimatedTranslation(part);
      }
    } else {
      return new Vector3f();
    }
  }

  private static void applyGripLocalTransform(MatrixStack poseStack, ModelPart geoGrip, Vector3f pivotOffset) {
    if (geoGrip != null) {
      if (((Object)geoGrip) instanceof TransformablePart transformable && transformable.punchy$getExplicitTransform() == null && transformable.punchy$hasDirectPoseBase()
        )
       {
        float deltaX = geoGrip.pitch - transformable.punchy$getDirectPoseBaseXRot();
        float deltaY = geoGrip.yaw - transformable.punchy$getDirectPoseBaseYRot();
        float deltaZ = geoGrip.roll - transformable.punchy$getDirectPoseBaseZRot();
        float pivotX = pivotOffset != null ? pivotOffset.x : 0.0F;
        float pivotY = pivotOffset != null ? pivotOffset.y : 0.0F;
        float pivotZ = pivotOffset != null ? pivotOffset.z : 0.0F;
        if (pivotX != 0.0F || pivotY != 0.0F || pivotZ != 0.0F) {
          poseStack.translate(pivotX, pivotY, pivotZ);
        }

        poseStack.multiply(RotationAxis.POSITIVE_X.rotation(-deltaX));
        poseStack.multiply(RotationAxis.POSITIVE_Y.rotation(-deltaZ));
        poseStack.multiply(RotationAxis.POSITIVE_Z.rotation(-deltaY));
        if (pivotX != 0.0F || pivotY != 0.0F || pivotZ != 0.0F) {
          poseStack.translate(-pivotX, -pivotY, -pivotZ);
        }
      } else {
        Matrix4f gripLocal = getLocalMatrix(geoGrip);
        if (gripLocal != null) {
          Quaternionf rot = new Quaternionf();
          gripLocal.getUnnormalizedRotation(rot);
          rot.invert();
          float pivotXx = pivotOffset != null ? pivotOffset.x : 0.0F;
          float pivotYx = pivotOffset != null ? pivotOffset.y : 0.0F;
          float pivotZx = pivotOffset != null ? pivotOffset.z : 0.0F;
          if (pivotXx != 0.0F || pivotYx != 0.0F || pivotZx != 0.0F) {
            poseStack.translate(pivotXx, pivotYx, pivotZx);
          }

          poseStack.multiply(rot);
          if (pivotXx != 0.0F || pivotYx != 0.0F || pivotZx != 0.0F) {
            poseStack.translate(-pivotXx, -pivotYx, -pivotZx);
          }
        }
      }
    }
  }

  private static void applyGripTranslation(MatrixStack poseStack, Vector3f gripPos) {
    if (gripPos != null) {
      poseStack.translate(gripPos.x, gripPos.y, gripPos.z);
    }
  }

  private static void applyItemPreTransform(MatrixStack poseStack, Vector3f pivot, ToolTuning.Profile tuning, boolean legacyOrder) {
    if (tuning != null) {
      float rotX = tuning.rotX;
      float rotY = tuning.rotY;
      float rotZ = tuning.rotZ;
      float pivotX = pivot != null ? pivot.x : 0.0F;
      float pivotY = pivot != null ? pivot.y : 0.0F;
      float pivotZ = pivot != null ? pivot.z : 0.0F;
      if (pivotX != 0.0F || pivotY != 0.0F || pivotZ != 0.0F) {
        poseStack.translate(pivotX, pivotY, pivotZ);
      }

      if (legacyOrder) {
        poseStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(rotZ));
        poseStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(rotX));
        poseStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(rotY));
      } else {
        poseStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(rotX));
        poseStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(rotY));
        poseStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(rotZ));
      }

      if (pivotX != 0.0F || pivotY != 0.0F || pivotZ != 0.0F) {
        poseStack.translate(-pivotX, -pivotY, -pivotZ);
      }
    }
  }

  private static void applyItemTranslation(MatrixStack poseStack, ToolTuning.Profile tuning, boolean isLeft) {
    if (tuning != null) {
      float itemBaseX = isLeft ? 0.04F : -0.04F;
      poseStack.translate(tuning.offX + itemBaseX, tuning.offY + 0.14F + -0.17F, tuning.offZ + -0.02F);
    }
  }

  private static Vector3f getGeoItemScale(ModelPart geoGrip, ModelPart geoItem) {
    ModelPart source = geoGrip != null ? geoGrip : geoItem;
    if (source == null) {
      return new Vector3f(1.0F, 1.0F, 1.0F);
    } else {
      Matrix4f local = getLocalMatrix(source);
      return local == null ? new Vector3f(1.0F, 1.0F, 1.0F) : getScaleFromMatrix(local);
    }
  }

  private static void applyGeoItemScale(MatrixStack poseStack, ModelPart geoGrip, ModelPart geoItem) {
    Vector3f scale = getGeoItemScale(geoGrip, geoItem);
    poseStack.scale(scale.x, scale.y, scale.z);
  }

  private static Vector3f getScaleFromMatrix(Matrix4f matrix) {
    Vector3f x = new Vector3f(matrix.m00(), matrix.m01(), matrix.m02());
    Vector3f y = new Vector3f(matrix.m10(), matrix.m11(), matrix.m12());
    Vector3f z = new Vector3f(matrix.m20(), matrix.m21(), matrix.m22());
    return new Vector3f(x.length(), y.length(), z.length());
  }

  private static float getFreezeProgress(AbstractClientPlayerEntity player, float partialTicks) {
    if (player == null) {
      return 0.0F;
    } else {
      int ticksFrozen = player.getFrozenTicks();
      if (ticksFrozen <= 0) {
        return 0.0F;
      } else {
        int required = player.getMinFreezeDamageTicks();
        if (required <= 0) {
          return 0.0F;
        } else {
          float progress = (ticksFrozen + partialTicks) / required;
          return MathHelper.clamp(progress, 0.0F, 1.0F);
        }
      }
    }
  }

  private static float smoothStep(float edge0, float edge1, float x) {
    float t = MathHelper.clamp((x - edge0) / (edge1 - edge0), 0.0F, 1.0F);
    return t * t * (3.0F - 2.0F * t);
  }

  private static void renderFreezeOverlay(
    ModelPart armPart,
    boolean isLeft,
    boolean slim,
    MatrixStack poseStack,
    VertexConsumerProvider buffer,
    int combinedLight,
    AbstractClientPlayerEntity player,
    float partialTicks
  ) {
    if (PunchyConfig.enableFreezeArmOverlay()) {
      float progress = getFreezeProgress(player, partialTicks);
      if (player != null) {
        float delayTicks = 24.0F;
        if (player.getFrozenTicks() + partialTicks < delayTicks) {
          return;
        }

        int required = player.getMinFreezeDamageTicks();
        if (required > 0) {
          float delayed = (player.getFrozenTicks() + partialTicks - delayTicks) / required;
          progress = MathHelper.clamp(delayed, 0.0F, 1.0F);
        }
      }

      if (!(progress <= 0.0F)) {
        float a2;
        float a3;
        if (progress < 0.33F) {
          float a1 = 1.0F;
          a2 = 0.0F;
          a3 = 0.0F;
        } else if (progress < 0.66F) {
          float a1 = 0.0F;
          a2 = 1.0F;
          a3 = 0.0F;
        } else {
          float a1 = 0.0F;
          a2 = 0.0F;
          a3 = 1.0F;
        }

        Identifier tex = a3 > 0.0F ? FREEZE_ARM_STAGE_3 : (a2 > 0.0F ? FREEZE_ARM_STAGE_2 : FREEZE_ARM_STAGE_1);
        submitFreezeLayer3d(armPart, poseStack, buffer, combinedLight, tex, isLeft, slim);
      }
    }
  }

  private static void renderMudOverlay(ModelPart armPart, boolean isLeft, boolean slim, MatrixStack poseStack, VertexConsumerProvider buffer, int combinedLight) {
    if (PunchyConfig.enableMud()) {
      int stage = MudStateMachine.getStageForArm(isLeft ? Arm.LEFT : Arm.RIGHT);
      if (stage > 0) {
        Identifier tex = stage == 1 ? MUD_ARM_STAGE_1 : (stage == 2 ? MUD_ARM_STAGE_2 : MUD_ARM_STAGE_3);
        submitFreezeLayer3d(armPart, poseStack, buffer, combinedLight, tex, isLeft, slim);
      }
    }
  }

  private static void renderSweatOverlay(
    ModelPart armPart, boolean isLeft, boolean slim, MatrixStack poseStack, VertexConsumerProvider buffer, int combinedLight
  ) {
    if (PunchyConfig.enableSweat()) {
      int stage = SweatStateMachine.getStage();
      if (stage > 0) {
        Identifier tex = switch (stage) {
          case 1 -> SWEAT_ARM_STAGE_1;
          case 2 -> SWEAT_ARM_STAGE_2;
          case 3 -> SWEAT_ARM_STAGE_3;
          default -> SWEAT_ARM_STAGE_4;
        };
        float alpha = SweatStateMachine.getFadeAlpha();
        if (!(alpha <= 0.0F)) {
          PunchyArmRenderer.FreezeVoxelMask mask = getSweatMask(tex, isLeft);
          submitFreezeLayer3dWithMask(armPart, poseStack, buffer, combinedLight, tex, mask, isLeft, slim, 0.09F, 0.65F, 0.15F, true, alpha);
        }
      }
    }
  }

  private static void renderLavaHandOverlay(
    ModelPart armPart, MatrixStack poseStack, VertexConsumerProvider buffer, int combinedLight, AbstractClientPlayerEntity player, Arm arm, float partialTicks
  ) {
    if (player != null && arm != null) {
      if (PunchyConfig.enableBurn()) {
        ItemStack stack = getStackForArm(player, arm);
        float burnAmount = updateBurnFade(player, arm, stack, partialTicks);
        if (!(burnAmount <= 0.001F)) {
          int alpha = MathHelper.clamp((int)(burnAmount * 255.0F), 0, 255);
          int color = alpha << 24 | 16777215;
          Identifier burnTex = resolveBurnOverlayTexture(player);
          VertexConsumer consumer = buffer.getBuffer(RenderLayer.getEntityTranslucent(burnTex));
          armPart.render(poseStack, consumer, combinedLight, OverlayTexture.DEFAULT_UV, color);
        }
      }
    }
  }

  private static Identifier resolveBurnOverlayTexture(AbstractClientPlayerEntity player) {
    if (player == null) {
      return BURN_ARM_HAND_OVERLAY;
    } else {
      Identifier skinId = getPlayerTexture(player);
      if (skinId == null) {
        return BURN_ARM_HAND_OVERLAY;
      } else {
        Integer cachedHeight = SKIN_HEIGHT_CACHE.get(skinId);
        if (cachedHeight == null) {
          cachedHeight = readTextureHeight(skinId);
          SKIN_HEIGHT_CACHE.put(skinId, cachedHeight);
        }

        return cachedHeight != null && cachedHeight <= 32 ? BURN_ARM_HAND_OVERLAY_LEGACY : BURN_ARM_HAND_OVERLAY;
      }
    }
  }

  private static Integer readTextureHeight(Identifier texture) {
    ResourceManager manager = MinecraftClient.getInstance().getResourceManager();
    Optional<Resource> res = manager.getResource(texture);
    if (res.isEmpty()) {
      return null;
    } else {
      try {
        Integer var5;
        try (InputStream stream = res.get().getInputStream()) {
          NativeImage image = NativeImage.read(stream);
          var5 = image.getHeight();
        }

        return var5;
      } catch (IOException var8) {
        return null;
      }
    }
  }

  private static void submitFreezeLayer3d(
    ModelPart armPart, MatrixStack poseStack, VertexConsumerProvider buffer, int combinedLight, Identifier texture, boolean isLeft, boolean slim
  ) {
    PunchyArmRenderer.FreezeVoxelMask mask = getFreezeMask(texture, isLeft);
    submitFreezeLayer3dWithMask(armPart, poseStack, buffer, combinedLight, texture, mask, isLeft, slim, 0.45F, 1.0F, 1.0F, false, 1.0F);
  }

  private static void submitFreezeLayer3dWithMask(
    ModelPart armPart,
    MatrixStack poseStack,
    VertexConsumerProvider buffer,
    int combinedLight,
    Identifier texture,
    PunchyArmRenderer.FreezeVoxelMask mask,
    boolean isLeft,
    boolean slim,
    float thickness,
    float pixelScaleX,
    float pixelScaleY,
    boolean translucent,
    float alpha
  ) {
    submitFreezeLayer3dWithMask(
      armPart, poseStack, buffer, combinedLight, texture, mask, isLeft, slim, thickness, pixelScaleX, pixelScaleY, translucent, alpha, 6.0F
    );
  }

  private static void submitFreezeLayer3dWithMask(
    ModelPart armPart,
    MatrixStack poseStack,
    VertexConsumerProvider buffer,
    int combinedLight,
    Identifier texture,
    PunchyArmRenderer.FreezeVoxelMask mask,
    boolean isLeft,
    boolean slim,
    float thickness,
    float pixelScaleX,
    float pixelScaleY,
    boolean translucent,
    float alpha,
    float yBandMin
  ) {
    if (mask != null && !mask.pixels.isEmpty()) {
      float width = slim ? 3.0F : 4.0F;
      float xMin = isLeft ? -1.0F : (slim ? -2.0F : -3.0F);
      float xMax = xMin + width;
      float fxMin = xMin;
      float fxMax = xMax;
      float zMin = -2.0F;
      float zMax = 2.0F;
      boolean fSlim = slim;
      float yBandMinLocal = yBandMin;
      float pxH = 1.0F;
      poseStack.push();
      armPart.rotate(poseStack);
      poseStack.scale(0.0625F, 0.0625F, 0.0625F);
      VertexConsumer consumer = buffer.getBuffer(translucent ? RenderLayer.getEntityTranslucent(texture) : RenderLayer.getEntityCutoutNoCull(texture));
      Entry pose = poseStack.peek();

      for (PunchyArmRenderer.FreezeVoxelMask.Pixel p : mask.pixels) {
        int seg = p.x / 4;
        int segX = p.x % 4;
        if (!fSlim || seg != 1 && seg != 3 || p.y != 0 && p.y != 3 && p.y != 1) {
          float y0 = yBandMinLocal + p.y * 1.0F;
          float y1 = y0 + 1.0F;
          float x0;
          float x1;
          float z0;
          float z1;
          if (seg == 0) {
            z0 = -2.0F + segX;
            z1 = z0 + 1.0F;
            x0 = fxMax;
            x1 = fxMax + thickness;
            if (segX == 0) {
              z0 -= thickness;
            }

            if (segX == 3) {
              z1 += thickness;
            }
          } else if (seg == 1) {
            x0 = fxMin + segX;
            x1 = x0 + 1.0F;
            z0 = -2.0F - thickness;
            z1 = -2.0F;
            if (segX == 0) {
              x0 -= thickness;
            }

            if (segX == 3) {
              x1 += thickness;
            }
          } else if (seg == 2) {
            z0 = -2.0F + segX;
            z1 = z0 + 1.0F;
            x0 = fxMin - thickness;
            x1 = fxMin;
            if (segX == 0) {
              z0 -= thickness;
            }

            if (segX == 3) {
              z1 += thickness;
            }
          } else {
            x0 = fxMin + segX;
            x1 = x0 + 1.0F;
            z0 = 2.0F;
            z1 = 2.0F + thickness;
            if (segX == 0) {
              x0 -= thickness;
            }

            if (segX == 3) {
              x1 += thickness;
            }
          }

          if (pixelScaleX < 1.0F || pixelScaleY < 1.0F) {
            float insetX = (1.0F - pixelScaleX) * 0.5F;
            float insetY = (1.0F - pixelScaleY) * 0.5F;
            if (seg != 0 && seg != 2) {
              x0 += insetX;
              x1 -= insetX;
              y0 += insetY;
              y1 -= insetY;
            } else {
              z0 += insetX;
              z1 -= insetX;
              y0 += insetY;
              y1 -= insetY;
            }
          }

          renderVoxel(pose, consumer, x0, x1, y0, y1, z0, z1, p.u0, p.v0, p.u1, p.v1, combinedLight, alpha);
        }
      }

      poseStack.pop();
    }
  }

  private static void renderVoxel(
    Entry pose, VertexConsumer consumer, float x0, float x1, float y0, float y1, float z0, float z1, float u0, float v0, float u1, float v1, int packedLight
  ) {
    addVertex(pose, consumer, x0, y1, z0, u0, v0, packedLight, 0.0F, 1.0F, 0.0F);
    addVertex(pose, consumer, x1, y1, z0, u1, v0, packedLight, 0.0F, 1.0F, 0.0F);
    addVertex(pose, consumer, x1, y1, z1, u1, v1, packedLight, 0.0F, 1.0F, 0.0F);
    addVertex(pose, consumer, x0, y1, z1, u0, v1, packedLight, 0.0F, 1.0F, 0.0F);
    addVertex(pose, consumer, x0, y0, z1, u0, v1, packedLight, 0.0F, -1.0F, 0.0F);
    addVertex(pose, consumer, x1, y0, z1, u1, v1, packedLight, 0.0F, -1.0F, 0.0F);
    addVertex(pose, consumer, x1, y0, z0, u1, v0, packedLight, 0.0F, -1.0F, 0.0F);
    addVertex(pose, consumer, x0, y0, z0, u0, v0, packedLight, 0.0F, -1.0F, 0.0F);
    addVertex(pose, consumer, x0, y0, z0, u0, v0, packedLight, 0.0F, 0.0F, -1.0F);
    addVertex(pose, consumer, x1, y0, z0, u1, v0, packedLight, 0.0F, 0.0F, -1.0F);
    addVertex(pose, consumer, x1, y1, z0, u1, v1, packedLight, 0.0F, 0.0F, -1.0F);
    addVertex(pose, consumer, x0, y1, z0, u0, v1, packedLight, 0.0F, 0.0F, -1.0F);
    addVertex(pose, consumer, x0, y1, z1, u0, v1, packedLight, 0.0F, 0.0F, 1.0F);
    addVertex(pose, consumer, x1, y1, z1, u1, v1, packedLight, 0.0F, 0.0F, 1.0F);
    addVertex(pose, consumer, x1, y0, z1, u1, v0, packedLight, 0.0F, 0.0F, 1.0F);
    addVertex(pose, consumer, x0, y0, z1, u0, v0, packedLight, 0.0F, 0.0F, 1.0F);
    addVertex(pose, consumer, x0, y0, z1, u0, v1, packedLight, -1.0F, 0.0F, 0.0F);
    addVertex(pose, consumer, x0, y1, z1, u1, v1, packedLight, -1.0F, 0.0F, 0.0F);
    addVertex(pose, consumer, x0, y1, z0, u1, v0, packedLight, -1.0F, 0.0F, 0.0F);
    addVertex(pose, consumer, x0, y0, z0, u0, v0, packedLight, -1.0F, 0.0F, 0.0F);
    addVertex(pose, consumer, x1, y0, z0, u0, v0, packedLight, 1.0F, 0.0F, 0.0F);
    addVertex(pose, consumer, x1, y1, z0, u1, v0, packedLight, 1.0F, 0.0F, 0.0F);
    addVertex(pose, consumer, x1, y1, z1, u1, v1, packedLight, 1.0F, 0.0F, 0.0F);
    addVertex(pose, consumer, x1, y0, z1, u0, v1, packedLight, 1.0F, 0.0F, 0.0F);
  }

  private static void renderVoxel(
    Entry pose,
    VertexConsumer consumer,
    float x0,
    float x1,
    float y0,
    float y1,
    float z0,
    float z1,
    float u0,
    float v0,
    float u1,
    float v1,
    int packedLight,
    float alpha
  ) {
    addVertexAlpha(pose, consumer, x0, y1, z0, u0, v0, packedLight, 0.0F, 1.0F, 0.0F, alpha);
    addVertexAlpha(pose, consumer, x1, y1, z0, u1, v0, packedLight, 0.0F, 1.0F, 0.0F, alpha);
    addVertexAlpha(pose, consumer, x1, y1, z1, u1, v1, packedLight, 0.0F, 1.0F, 0.0F, alpha);
    addVertexAlpha(pose, consumer, x0, y1, z1, u0, v1, packedLight, 0.0F, 1.0F, 0.0F, alpha);
    addVertexAlpha(pose, consumer, x0, y0, z1, u0, v1, packedLight, 0.0F, -1.0F, 0.0F, alpha);
    addVertexAlpha(pose, consumer, x1, y0, z1, u1, v1, packedLight, 0.0F, -1.0F, 0.0F, alpha);
    addVertexAlpha(pose, consumer, x1, y0, z0, u1, v0, packedLight, 0.0F, -1.0F, 0.0F, alpha);
    addVertexAlpha(pose, consumer, x0, y0, z0, u0, v0, packedLight, 0.0F, -1.0F, 0.0F, alpha);
    addVertexAlpha(pose, consumer, x0, y0, z0, u0, v0, packedLight, 0.0F, 0.0F, -1.0F, alpha);
    addVertexAlpha(pose, consumer, x1, y0, z0, u1, v0, packedLight, 0.0F, 0.0F, -1.0F, alpha);
    addVertexAlpha(pose, consumer, x1, y1, z0, u1, v1, packedLight, 0.0F, 0.0F, -1.0F, alpha);
    addVertexAlpha(pose, consumer, x0, y1, z0, u0, v1, packedLight, 0.0F, 0.0F, -1.0F, alpha);
    addVertexAlpha(pose, consumer, x0, y1, z1, u0, v1, packedLight, 0.0F, 0.0F, 1.0F, alpha);
    addVertexAlpha(pose, consumer, x1, y1, z1, u1, v1, packedLight, 0.0F, 0.0F, 1.0F, alpha);
    addVertexAlpha(pose, consumer, x1, y0, z1, u1, v0, packedLight, 0.0F, 0.0F, 1.0F, alpha);
    addVertexAlpha(pose, consumer, x0, y0, z1, u0, v0, packedLight, 0.0F, 0.0F, 1.0F, alpha);
    addVertexAlpha(pose, consumer, x0, y0, z1, u0, v1, packedLight, -1.0F, 0.0F, 0.0F, alpha);
    addVertexAlpha(pose, consumer, x0, y1, z1, u1, v1, packedLight, -1.0F, 0.0F, 0.0F, alpha);
    addVertexAlpha(pose, consumer, x0, y1, z0, u1, v0, packedLight, -1.0F, 0.0F, 0.0F, alpha);
    addVertexAlpha(pose, consumer, x0, y0, z0, u0, v0, packedLight, -1.0F, 0.0F, 0.0F, alpha);
    addVertexAlpha(pose, consumer, x1, y0, z0, u0, v0, packedLight, 1.0F, 0.0F, 0.0F, alpha);
    addVertexAlpha(pose, consumer, x1, y1, z0, u1, v0, packedLight, 1.0F, 0.0F, 0.0F, alpha);
    addVertexAlpha(pose, consumer, x1, y1, z1, u1, v1, packedLight, 1.0F, 0.0F, 0.0F, alpha);
    addVertexAlpha(pose, consumer, x1, y0, z1, u0, v1, packedLight, 1.0F, 0.0F, 0.0F, alpha);
  }

  private static void addVertex(Entry pose, VertexConsumer consumer, float x, float y, float z, float u, float v, int packedLight, float nx, float ny, float nz) {
    consumer.vertex(pose.getPositionMatrix(), x, y, z)
      .color(255, 255, 255, 255)
      .texture(u, v)
      .overlay(OverlayTexture.DEFAULT_UV)
      .light(packedLight)
      .normal(pose, nx, ny, nz);
  }

  private static void addVertexAlpha(
    Entry pose, VertexConsumer consumer, float x, float y, float z, float u, float v, int packedLight, float nx, float ny, float nz, float alpha
  ) {
    int a = MathHelper.clamp((int)(alpha * 255.0F), 0, 255);
    consumer.vertex(pose.getPositionMatrix(), x, y, z)
      .color(255, 255, 255, a)
      .texture(u, v)
      .overlay(OverlayTexture.DEFAULT_UV)
      .light(packedLight)
      .normal(pose, nx, ny, nz);
  }

  private static PunchyArmRenderer.FreezeVoxelMask getFreezeMask(Identifier texture, boolean isLeft) {
    return getOverlayMask(texture, isLeft, "freeze", 40, 28, 32, 60, 16, 4);
  }

  private static PunchyArmRenderer.FreezeVoxelMask getSweatMask(Identifier texture, boolean isLeft) {
    return getOverlayMask(texture, isLeft, "sweat", 40, 28, 40, 28, 16, 16);
  }

  private static PunchyArmRenderer.FreezeVoxelMask getOverlayMask(
    Identifier texture, boolean isLeft, String prefix, int rightU0, int rightV0, int leftU0, int leftV0, int width, int height
  ) {
    String key = prefix + ":" + texture + ":" + (isLeft ? "L" : "R");
    PunchyArmRenderer.FreezeVoxelMask cached = FREEZE_MASK_CACHE.get(key);
    if (cached != null) {
      return cached;
    } else {
      ResourceManager manager = MinecraftClient.getInstance().getResourceManager();
      Optional<Resource> res = manager.getResource(texture);
      if (res.isEmpty()) {
        return null;
      } else {
        try {
          PunchyArmRenderer.FreezeVoxelMask var32;
          try (InputStream stream = res.get().getInputStream()) {
            NativeImage image = NativeImage.read(stream);
            int w = image.getWidth();
            int h = image.getHeight();
            List<PunchyArmRenderer.FreezeVoxelMask.Pixel> pixels = new ArrayList<>();
            int u0 = isLeft ? leftU0 : rightU0;
            int v0 = isLeft ? leftV0 : rightV0;

            for (int y = 0; y < height; y++) {
              for (int x = 0; x < width; x++) {
                int argb = image.getColorArgb(u0 + x, v0 + y);
                int a = argb >> 24 & 0xFF;
                if (a > 0) {
                  float uA = (float)(u0 + x) / w;
                  float vA = (float)(v0 + y) / h;
                  float uB = (float)(u0 + x + 1) / w;
                  float vB = (float)(v0 + y + 1) / h;
                  pixels.add(new PunchyArmRenderer.FreezeVoxelMask.Pixel(x, y, uA, vA, uB, vB));
                }
              }
            }

            PunchyArmRenderer.FreezeVoxelMask mask = new PunchyArmRenderer.FreezeVoxelMask(pixels);
            FREEZE_MASK_CACHE.put(key, mask);
            var32 = mask;
          }

          return var32;
        } catch (IOException var30) {
          return null;
        }
      }
    }
  }

  private static boolean isHotItem(ItemStack stack) {
    if (stack == null || stack.isEmpty()) {
      return false;
    } else if (stack.isOf(Items.LAVA_BUCKET)) {
      return true;
    } else if (stack.isOf(Items.MAGMA_BLOCK)) {
      return true;
    } else if (stack.isOf(Items.MAGMA_CREAM)) {
      return true;
    } else if (stack.isOf(Items.BLAZE_ROD)) {
      return true;
    } else if (stack.isOf(Items.BLAZE_POWDER)) {
      return true;
    } else if (stack.isOf(Items.FIRE_CHARGE)) {
      return true;
    } else {
      return stack.isOf(Items.CAMPFIRE) ? true : stack.isOf(Items.SOUL_CAMPFIRE);
    }
  }

  private static float updateBurnFade(AbstractClientPlayerEntity player, Arm arm, ItemStack stack, float partialTicks) {
    if (player != null && arm != null && player.getWorld() != null) {
      boolean target = isHotItem(stack);
      String equipType = HandEquipStateMachine.getActiveType();
      Arm equipArm = PunchyAnimationManager.POSE_HANDLER.getActiveArm();
      boolean equipMatchesArm = equipArm != null && equipArm == arm;
      PunchyArmRenderer.BurnFadeState state = BURN_FADE_STATE.computeIfAbsent(arm, key -> new PunchyArmRenderer.BurnFadeState());
      float time = (float)player.getWorld().getTime() + partialTicks;
      if (state.lastTime < 0.0F) {
        state.lastTime = time;
        state.value = 0.0F;
        return 0.0F;
      } else if (equipMatchesArm && target && "hand_in".equals(equipType)) {
        state.value = 0.0F;
        state.lastTime = time;
        return 0.0F;
      } else if (equipMatchesArm && !target && "hand_out".equals(equipType)) {
        state.lastTime = time;
        return state.value;
      } else {
        float dt = time - state.lastTime;
        state.lastTime = time;
        float desired = target ? 1.0F : 0.0F;
        float fadeTicks = target ? 30.0F : 60.0F;
        float step = fadeTicks <= 0.0F ? 1.0F : MathHelper.clamp(dt / fadeTicks, 0.0F, 1.0F);
        state.value = MathHelper.clamp(state.value + (desired - state.value) * step, 0.0F, 1.0F);
        return state.value;
      }
    } else {
      return 0.0F;
    }
  }

  private static void applyFreezeShake(MatrixStack poseStack, AbstractClientPlayerEntity player, float partialTicks) {
    if (PunchyConfig.enableFreezeShake()) {
      float progress = getFreezeProgress(player, partialTicks);
      if (!(progress <= 0.0F)) {
        float time = player.age + partialTicks;
        float translateAmp = 7.65E-4F * progress;
        float rotAmp = 0.1275F * progress;
        float offsetX = MathHelper.sin(time * 3.2F) * translateAmp;
        float offsetY = MathHelper.sin(time * 4.6F + 1.7F) * translateAmp * 0.6F;
        float offsetZ = MathHelper.sin(time * 2.4F + 2.1F) * translateAmp;
        poseStack.translate(offsetX, offsetY, offsetZ);
        poseStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(MathHelper.sin(time * 5.1F) * rotAmp));
        poseStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(MathHelper.sin(time * 4.3F + 0.5F) * rotAmp));
      }
    }
  }

  private static void renderArm(
    PlayerEntityModel playerModel,
    AbstractClientPlayerEntity player,
    Arm arm,
    MatrixStack poseStack,
    VertexConsumerProvider buffer,
    int combinedLight,
    Identifier texture,
    boolean slim,
    float partialTicks
  ) {
    ModelPart armPart = arm == Arm.LEFT ? playerModel.leftArm : playerModel.rightArm;
    boolean isLeft = arm == Arm.LEFT;
    poseStack.push();
    if (slim) {
      poseStack.translate((isLeft ? 1.0F : -1.0F) * 0.5F / 16.0F, 0.0F, 0.0F);
    }

    applyArmMeshOffsets(poseStack, isLeft);
    applyFreezeShake(poseStack, player, partialTicks);
    VertexConsumer consumer = buffer.getBuffer(RenderLayer.getEntityTranslucent(texture));
    armPart.render(poseStack, consumer, combinedLight, OverlayTexture.DEFAULT_UV);
    renderLavaHandOverlay(armPart, poseStack, buffer, combinedLight, player, isLeft ? Arm.LEFT : Arm.RIGHT, partialTicks);
    renderFreezeOverlay(armPart, isLeft, slim, poseStack, buffer, combinedLight, player, partialTicks);
    renderMudOverlay(armPart, isLeft, slim, poseStack, buffer, combinedLight);
    renderSweatOverlay(armPart, isLeft, slim, poseStack, buffer, combinedLight);
    if (player.isOnFire()) {
      poseStack.push();
      armPart.rotate(poseStack);
      if (!PunchyConfig.disableEnhancedFireArmEffects()) {
        renderFlameOnArm(poseStack, buffer);
      }

      poseStack.pop();
    }

    poseStack.pop();
  }

  private static void clearExplicitTransform(ModelPart part) {
    if (part != null && ((Object)part) instanceof TransformablePart transformable) {
      transformable.punchy$setExplicitTransform(null);
    }
  }

  private static void renderItemInHand(
    HeldItemRenderer handRenderer,
    PlayerEntityModel playerModel,
    ClientPlayerEntity player,
    Arm arm,
    MatrixStack poseStack,
    VertexConsumerProvider buffer,
    int combinedLight,
    Matrix4f rootWorld,
    ModelPart geoArm,
    ModelPart geoItem,
    ModelPart geoGrip,
    float partialTicks
  ) {
    boolean mainRight = player.getMainArm() == Arm.RIGHT;
    ItemStack baseStack;
    if (arm == Arm.RIGHT) {
      if (mainRight) {
        baseStack = player.getMainHandStack();
      } else if (player.isUsingItem() && player.getActiveHand() == Hand.OFF_HAND) {
        baseStack = player.getOffHandStack();
      } else {
        baseStack = HandEquipStateMachine.getVisualOffhandStack(player);
      }
    } else if (!mainRight) {
      baseStack = player.getMainHandStack();
    } else if (player.isUsingItem() && player.getActiveHand() == Hand.OFF_HAND) {
      baseStack = player.getOffHandStack();
    } else {
      baseStack = HandEquipStateMachine.getVisualOffhandStack(player);
    }

    ItemStack stack = PunchyAnimationManager.resolveRenderStack(player, arm, baseStack);
    boolean isLeft = arm == Arm.LEFT;
    Hand interactionHand = resolveHand(player, arm);
    boolean isSlimeBlock = stack.isOf(Items.SLIME_BLOCK);
    boolean isSlimeBall = stack.isOf(Items.SLIME_BALL);
    boolean forceBlockTuning = shouldForceBlockTuning(stack);
    VanillaFirstPersonItemLayer.ToolKind kind = forceBlockTuning
      ? VanillaFirstPersonItemLayer.ToolKind.BLOCK
      : ToolKindResolver.resolveItemKind(stack, VanillaFirstPersonItemLayer.ToolKind.INGREDIENT);
    ToolTuning.Profile tuning = forceBlockTuning
      ? ToolTuning.get(VanillaFirstPersonItemLayer.ToolKind.BLOCK, isLeft)
      : ToolTuning.resolveProfile(stack, kind, isLeft);
    if (shouldResetBurningEmptyMainHandTuning(player, arm, baseStack)) {
      tuning = zeroItemRotations(tuning);
    }

    poseStack.push();
    playerModel.setArmAngle(arm, poseStack);
    applyFreezeShake(poseStack, player, partialTicks);
    if (!PunchyConfig.disableNativeItemPhysics()) {
      ShieldImpactPhysics.get().applyTo(poseStack, arm, partialTicks);
    }

    poseStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90.0F));
    poseStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F));
    boolean hasSlimeBonePhysics = BedrockItemSystem.get().hasSlimeBonePhysics(stack);
    if (!isSlimeBall && !isSlimeBlock && !hasSlimeBonePhysics && !PunchyConfig.disableNativeItemPhysics()) {
      SlimeInHandPhysics.get().resetHand(interactionHand);
    }

    float side = isLeft ? -1.0F : 1.0F;
    poseStack.translate(side / 16.0F, 0.125F, -0.625F);
    if (!PunchyConfig.disableBoatFirstPersonAnimations()) {
    }

    if (stack.isEmpty()) {
      poseStack.pop();
    } else {
      Vector3f gripPos = geoGrip != null ? getGripPos(geoGrip, geoItem, isLeft) : null;
      if (geoGrip != null && gripPos != null) {
        Vector3f animPos = getAnimatedGripTranslation(geoGrip).mul(0.0625F);
        gripPos = new Vector3f(gripPos).add(animPos);
      }

      applyGripTranslation(poseStack, gripPos);
      Vector3f tuningPivot = new Vector3f();
      Vector3f pivotFull = new Vector3f();
      if (tuning != null) {
        tuningPivot.set(tuning.pivotX, tuning.pivotY, tuning.pivotZ);
        pivotFull = getTuningPivot(tuning, isLeft);
      }

      applyGripLocalTransform(poseStack, geoGrip, pivotFull);
      Vector3f geoScale = getGeoItemScale(geoGrip, geoItem);
      poseStack.scale(geoScale.x, geoScale.y, geoScale.z);
      if (tuning != null && tuning.scale != 1.0F) {
        poseStack.scale(tuning.scale, tuning.scale, tuning.scale);
      }

      if (tuningPivot.x != 0.0F || tuningPivot.y != 0.0F || tuningPivot.z != 0.0F) {
        poseStack.translate(tuningPivot.x, tuningPivot.y, tuningPivot.z);
      }

      Vector3f markerPivot = new Vector3f(pivotFull).sub(tuningPivot);
      if (geoGrip != null && tuning != null) {
        poseStack.push();
        poseStack.translate(markerPivot.x, markerPivot.y, markerPivot.z);
        InHandBlockEntityRenderer.updateHeldPivot(player, arm, poseStack);
        if (PunchyDebug.DEBUG_POSITION_ENABLED) {
          poseStack.scale(geoScale.x * 0.1F, geoScale.y * 0.1F, geoScale.z * 0.1F);
          handRenderer.renderItem(player, DEBUG_PIVOT_STACK, ModelTransformationMode.FIXED, false, poseStack, buffer, combinedLight);
        }

        poseStack.pop();
      }

      boolean legacyRotationOrder = ChestInHandRenderer.isChestStack(stack) || stack.isOf(Items.PISTON) || stack.isOf(Items.STICKY_PISTON);
      boolean pendulumHandSpace = tuning != null
        && tuning.physicsMode != null
        && tuning.physicsMode != ToolTuning.PhysicsMode.NONE
        && (tuning.physicsSettings == null || !Boolean.FALSE.equals(tuning.physicsSettings.handSpace));
      boolean disablePendulumByAnimation = PunchyAnimationManager.POSE_HANDLER.isPendulumDisabled(partialTicks, arm);
      Matrix4f baseBeforeItem = new Matrix4f(poseStack.peek().getPositionMatrix());
      Matrix4f finalPose = null;
      if (pendulumHandSpace) {
        if (!PunchyConfig.disableNativeItemPhysics() && !disablePendulumByAnimation) {
          PendulumPhysics.get().applyTo(poseStack, tuning.physicsMode, markerPivot, tuning.physicsSettings, arm, partialTicks);
        }

        applyItemPreTransform(poseStack, markerPivot, tuning, legacyRotationOrder);
      } else {
        applyItemPreTransform(poseStack, markerPivot, tuning, legacyRotationOrder);
        if (!PunchyConfig.disableNativeItemPhysics() && !disablePendulumByAnimation) {
          PendulumPhysics.get().applyTo(poseStack, tuning.physicsMode, markerPivot, tuning.physicsSettings, arm, partialTicks);
        }
      }

      applyItemTranslation(poseStack, tuning, isLeft);
      if (isSlimeBall) {
        if (!PunchyConfig.disableNativeItemPhysics()) {
          SlimeInHandPhysics.get().applySlimeBall(poseStack, interactionHand, partialTicks);
          finalPose = new Matrix4f(poseStack.peek().getPositionMatrix());
        }
      } else if (isSlimeBlock && !PunchyConfig.disableNativeItemPhysics()) {
        SlimeInHandPhysics.get().applySlimeBlock(poseStack, interactionHand, partialTicks);
        finalPose = new Matrix4f(poseStack.peek().getPositionMatrix());
      }

      if (finalPose == null) {
        finalPose = new Matrix4f(poseStack.peek().getPositionMatrix());
      }

      ModelTransformationMode context = arm == Arm.RIGHT ? ModelTransformationMode.THIRD_PERSON_RIGHT_HAND : ModelTransformationMode.THIRD_PERSON_LEFT_HAND;
      if (!PunchyConfig.disableBoatMinecartRaftModels()) {
        if (BoatInHandRenderer.isBoatStack(stack) && BoatInHandRenderer.tryRender(stack, interactionHand, poseStack, buffer, combinedLight)) {
          poseStack.pop();
          return;
        }

        if (MinecartInHandRenderer.isMinecartStack(stack) && MinecartInHandRenderer.tryRender(stack, interactionHand, poseStack, buffer, combinedLight)) {
          poseStack.pop();
          return;
        }
      }

      if (!PunchyConfig.disableChestModels()
        && ChestInHandRenderer.isChestStack(stack)
        && ChestInHandRenderer.tryRender(stack, interactionHand, poseStack, buffer, combinedLight)) {
        poseStack.pop();
      } else if (InHandBlockEntityRenderer.renderIfSupported(stack, player, arm, poseStack, buffer, combinedLight, partialTicks)) {
        poseStack.pop();
      } else {
        Matrix4f noPhysicsPose = new Matrix4f(baseBeforeItem);
        MatrixStack tmp = new MatrixStack();
        tmp.peek().getPositionMatrix().set(noPhysicsPose);
        applyItemPreTransform(tmp, markerPivot, tuning, legacyRotationOrder);
        applyItemTranslation(tmp, tuning, isLeft);
        noPhysicsPose = new Matrix4f(tmp.peek().getPositionMatrix());
        Matrix4f physicsRemoval = new Matrix4f(finalPose).invert().mul(noPhysicsPose);
        boolean usingItem = player.isUsingItem() && player.getActiveHand() == interactionHand;
        boolean bypassPackModelRenderers = false;
        BedrockItemSystem.setCurrentPhysicsDelta(arm, physicsRemoval);

        try {
          if (!bypassPackModelRenderers && BedrockItemSystem.get().tryRenderItem(stack, player, arm, poseStack, buffer, combinedLight, partialTicks, true)) {
            poseStack.pop();
            return;
          }
        } finally {
          BedrockItemSystem.clearCurrentPhysicsDelta(arm);
        }

        if (!bypassPackModelRenderers && ModelPartsSystem.get().tryRenderItem(stack, player, arm, poseStack, buffer, combinedLight, partialTicks, true)) {
          poseStack.pop();
        } else {
          boolean prevNeutralize = shouldNeutralizeUseTransforms();
          if (isFunctionalMap(player, stack)) {
            ((ItemInHandRendererInvoker)handRenderer).punchy$renderMap(poseStack, buffer, combinedLight, stack);
            Matrix4f particleRoot = new Matrix4f(poseStack.peek().getPositionMatrix());
            ModelPartsParticleSystem.setRenderRoot(arm, particleRoot);
            ModelPartsParticleSystem.setExactInHandGhostRoot(arm, particleRoot);
            ModelPartsParticleSystem.emitDefinitionForItemRender(MinecraftClient.getInstance(), arm, particleRoot, ToolTuning.getParticleEmitters(stack));
            ModelPartsParticleSystem.renderForArm(MinecraftClient.getInstance(), arm, buffer, poseStack, combinedLight);
            poseStack.pop();
          } else {
            setForceVanillaDisplay(!isSpearStack(stack));
            setNeutralizeUseTransforms(usingItem);
            Matrix4f particleBaseRoot = new Matrix4f(poseStack.peek().getPositionMatrix());

            try {
              handRenderer.renderItem(player, stack, context,
            context == ModelTransformationMode.FIRST_PERSON_LEFT_HAND || context == ModelTransformationMode.THIRD_PERSON_LEFT_HAND,
            poseStack, buffer, combinedLight);
            } finally {
              setForceVanillaDisplay(false);
              setNeutralizeUseTransforms(prevNeutralize);
            }

            Matrix4f particleRoot = resolveVanillaItemParticleRoot(player, stack, context, particleBaseRoot, isLeft);
            ModelPartsParticleSystem.setRenderRoot(arm, particleRoot);
            ModelPartsParticleSystem.setExactInHandGhostRoot(arm, particleRoot);
            ModelPartsParticleSystem.emitDefinitionForItemRender(MinecraftClient.getInstance(), arm, particleRoot, ToolTuning.getParticleEmitters(stack));
            ModelPartsParticleSystem.renderForArm(MinecraftClient.getInstance(), arm, buffer, poseStack, combinedLight);
            poseStack.pop();
          }
        }
      }
    }
  }

  private static boolean isSpearStack(ItemStack stack) {
    if (stack == null || stack.isEmpty()) {
      return false;
    } else {
      return stack.getItem() instanceof TridentItem ? true : stack.isIn(SPEAR_TAG);
    }
  }

  private static Matrix4f resolveVanillaItemParticleRoot(
    ClientPlayerEntity player, ItemStack stack, ModelTransformationMode context, Matrix4f baseRoot, boolean isLeft
  ) {
    Matrix4f resolved = baseRoot == null ? new Matrix4f() : new Matrix4f(baseRoot);
    Transformation displayTransform = resolveVanillaDisplayTransform(player, stack, context);
    if (displayTransform == null) {
      return resolved;
    } else {
      MatrixStack tmp = new MatrixStack();
      tmp.peek().getPositionMatrix().set(resolved);
      displayTransform.apply(isLeft, tmp);
      return new Matrix4f(tmp.peek().getPositionMatrix());
    }
  }

  private static Transformation resolveVanillaDisplayTransform(ClientPlayerEntity player, ItemStack stack, ModelTransformationMode context) {
    if (player != null && stack != null && !stack.isEmpty() && context != null) {
      ItemModelManager resolver = MinecraftClient.getInstance() == null ? null : MinecraftClient.getInstance().getItemModelManager();
      if (resolver == null) {
        return null;
      } else {
        ItemRenderState baseline = new ItemRenderState();
        boolean prevForced = UseAnimationSuppressor.isForced();
        UseAnimationSuppressor.force(true);

        try {
          boolean leftHanded = context == ModelTransformationMode.FIRST_PERSON_LEFT_HAND
            || context == ModelTransformationMode.THIRD_PERSON_LEFT_HAND;
          resolver.updateForLivingEntity(baseline, stack, context, leftHanded, player);
        } finally {
          UseAnimationSuppressor.force(prevForced);
        }

        return resolveItemTransform(baseline);
      }
    } else {
      return null;
    }
  }

  private static Transformation resolveItemTransform(ItemRenderState state) {
    if (state == null) {
      return null;
    } else {
      ItemStackRenderStateAccessor accessor = (ItemStackRenderStateAccessor)state;
      LayerRenderState[] layers = accessor.punchy$getLayers();
      int count = accessor.punchy$getActiveLayerCount();
      if (layers != null && count > 0) {
        for (int i = 0; i < count && i < layers.length; i++) {
          LayerRenderState layer = layers[i];
          if (layer != null) {
            Transformation transform = ((ItemStackRenderStateLayerAccessor)layer).punchy$getTransform();
            if (transform != null) {
              return transform;
            }
          }
        }

        return null;
      } else {
        return null;
      }
    }
  }

  private static boolean isFunctionalMap(ClientPlayerEntity player, ItemStack stack) {
    return player != null && stack != null && !stack.isEmpty() ? FilledMapItem.getMapState(stack, player.getWorld()) != null : false;
  }

  private static boolean isBlacklistedForArm(ClientPlayerEntity player, Arm arm) {
    if (player != null && arm != null) {
      boolean mainRight = player.getMainArm() == Arm.RIGHT;
      Hand hand;
      if (arm == Arm.RIGHT) {
        hand = mainRight ? Hand.MAIN_HAND : Hand.OFF_HAND;
      } else {
        hand = mainRight ? Hand.OFF_HAND : Hand.MAIN_HAND;
      }

      return PunchyConfig.isHandBlacklisted(player, hand);
    } else {
      return false;
    }
  }

  public static void setFirstPersonHidden(boolean hidden) {
    FIRSTPERSON_HIDE = hidden;
  }

  private static boolean isUsingSpyglass(AbstractClientPlayerEntity player) {
    if (player == null) {
      return false;
    } else {
      if (player.isUsingItem()) {
        ItemStack useStack = player.getActiveItem();
        if (useStack != null && useStack.getItem() instanceof SpyglassItem) {
          return true;
        }
      }

      return player.isUsingSpyglass();
    }
  }

  private static boolean shouldForceBlockTuning(ItemStack stack) {
    if (stack != null && !stack.isEmpty()) {
      if (!PunchyConfig.disableBoatMinecartRaftModels() || !BoatInHandRenderer.isBoatStack(stack) && !MinecartInHandRenderer.isMinecartStack(stack)) {
        if (PunchyConfig.disableChestModels() && ChestInHandRenderer.isChestStack(stack)) {
          return true;
        } else {
          return !PunchyConfig.disablePistonModels() || !stack.isOf(Items.PISTON) && !stack.isOf(Items.STICKY_PISTON)
            ? PunchyConfig.disableEnchantingTableModels() && stack.isOf(Items.ENCHANTING_TABLE)
            : true;
        }
      } else {
        return true;
      }
    } else {
      return false;
    }
  }

  private static void renderFlameOnArm(MatrixStack poseStack, VertexConsumerProvider buffer) {
    if (poseStack != null && buffer != null) {
      Sprite sprite = MinecraftClient.getInstance().getBakedModelManager().getAtlas(FIRE_ATLAS_ID).getSprite(FIRE_SPRITE_ID);
      VertexConsumer consumer = buffer.getBuffer(RenderLayer.getEntityTranslucent(FIRE_ATLAS_TEXTURE));
      float[] segments = new float[]{-0.02F, -0.22F, -0.42F, -0.62F};
      float outerRadius = 0.06F;
      float innerRadius = 0.02F;
      float forwardBias = 0.56F;
      float heightBias = -0.04F;
      float lateralBias = 0.004F;
      float[] angles = new float[]{0.0F, 1.5707964F, 3.1415927F, 4.712389F};
      poseStack.push();
      poseStack.translate(lateralBias, forwardBias, heightBias);
      Quaternionf baseRotation = new Quaternionf().rotateX(-1.5707964F);

      for (float y : segments) {
        for (float angle : angles) {
          float x = (float)Math.cos(angle) * outerRadius;
          float z = (float)Math.sin(angle) * outerRadius;
          Quaternionf rotation = new Quaternionf(baseRotation).rotateY(angle);
          poseStack.push();
          poseStack.translate(x, y, z);
          poseStack.multiply(rotation);
          renderArmFlameQuad(poseStack, consumer, sprite, 0.24F, 0.32F, 0.95F);
          poseStack.pop();
        }

        poseStack.push();
        poseStack.translate(0.0F, y, -innerRadius);
        poseStack.multiply(baseRotation);
        renderArmFlameQuad(poseStack, consumer, sprite, 0.18F, 0.28F, 0.7F);
        poseStack.pop();
      }

      poseStack.pop();
    }
  }

  private static void renderArmFlameQuad(MatrixStack poseStack, VertexConsumer consumer, Sprite sprite, float width, float height, float alpha) {
    Entry pose = poseStack.peek();
    float halfW = width * 0.5F;
    float top = height * 0.5F;
    float bottom = -height * 0.5F;
    int packedLight = 15728880;
    float u0 = sprite.getMinU();
    float u1 = sprite.getMaxU();
    float v0 = sprite.getMinV();
    float v1 = sprite.getMaxV();
    addVertexAlpha(pose, consumer, -halfW, top, 0.0F, u0, v0, packedLight, 0.0F, 0.0F, 1.0F, alpha);
    addVertexAlpha(pose, consumer, halfW, top, 0.0F, u1, v0, packedLight, 0.0F, 0.0F, 1.0F, alpha);
    addVertexAlpha(pose, consumer, halfW, bottom, 0.0F, u1, v1, packedLight, 0.0F, 0.0F, 1.0F, alpha);
    addVertexAlpha(pose, consumer, -halfW, bottom, 0.0F, u0, v1, packedLight, 0.0F, 0.0F, 1.0F, alpha);
  }

  private static Vector3f getGripPos(ModelPart geoGrip, ModelPart geoItem, boolean leftArm) {
    String gripName = leftArm ? "itemgrip_left" : "itemgrip_right";
    Vector3f bbLocal = SimpleBedrockGeo.bedrockLocalPivots.get(gripName);
    return bbLocal != null ? convertPivot(bbLocal).mul(0.0625F) : new Vector3f(-geoGrip.pivotX, -geoGrip.pivotY, geoGrip.pivotZ).mul(0.0625F);
  }

  private static Vector3f convertPivot(Vector3f bb) {
    return new Vector3f(-bb.x, bb.z, bb.y);
  }

  private static Vector3f getTuningPivot(ToolTuning.Profile tuning, boolean isLeft) {
    if (tuning == null) {
      return new Vector3f();
    } else {
      float pivotBaseX = isLeft ? 0.04F : -0.04F;
      return new Vector3f(tuning.pivotX + pivotBaseX, tuning.pivotY + -0.14F, tuning.pivotZ + 0.11F);
    }
  }

  private static void applyPivotMarkerTransform(MatrixStack poseStack, ToolTuning.Profile tuning, boolean isLeft) {
    if (tuning != null) {
      poseStack.scale(tuning.scale, tuning.scale, tuning.scale);
      Vector3f pivot = getTuningPivot(tuning, isLeft);
      pivot.add(DEBUG_PIVOT_NUDGE);
      poseStack.translate(pivot.x, pivot.y, pivot.z);
    }
  }

  private static Hand resolveHand(ClientPlayerEntity player, Arm arm) {
    boolean mainRight = player.getMainArm() == Arm.RIGHT;
    if (arm == Arm.RIGHT) {
      return mainRight ? Hand.MAIN_HAND : Hand.OFF_HAND;
    } else {
      return mainRight ? Hand.OFF_HAND : Hand.MAIN_HAND;
    }
  }

  private static ItemStack getStackForArm(AbstractClientPlayerEntity player, Arm arm) {
    if (player != null && arm != null) {
      boolean mainRight = player.getMainArm() == Arm.RIGHT;
      if (arm == Arm.RIGHT) {
        return mainRight ? player.getMainHandStack() : player.getOffHandStack();
      } else {
        return mainRight ? player.getOffHandStack() : player.getMainHandStack();
      }
    } else {
      return ItemStack.EMPTY;
    }
  }

  private static void applyArmMeshOffsets(MatrixStack poseStack, boolean leftArm) {
    ArmMeshTuning.Profile profile = ArmMeshTuning.getGlobal(leftArm);
    if (profile != null) {
      poseStack.translate(profile.offX, profile.offY, profile.offZ);
      poseStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(profile.rotX));
      poseStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(profile.rotY));
      poseStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(profile.rotZ));
      poseStack.scale(profile.scale, profile.scale, profile.scale);
    }
  }

  private static void renderPivotMarker(VertexConsumerProvider buffer, MatrixStack poseStack) {
  }

  private static void renderFace(
    Matrix4f pose,
    VertexConsumer consumer,
    Direction direction,
    float x1,
    float y1,
    float z1,
    float x2,
    float y2,
    float z2,
    float red,
    float green,
    float blue,
    float alpha
  ) {
    switch (direction) {
      case DOWN:
        addVertex(consumer, pose, x1, y1, z1, red, green, blue, alpha);
        addVertex(consumer, pose, x2, y1, z1, red, green, blue, alpha);
        addVertex(consumer, pose, x2, y1, z2, red, green, blue, alpha);
        addVertex(consumer, pose, x1, y1, z2, red, green, blue, alpha);
        break;
      case UP:
        addVertex(consumer, pose, x1, y2, z1, red, green, blue, alpha);
        addVertex(consumer, pose, x1, y2, z2, red, green, blue, alpha);
        addVertex(consumer, pose, x2, y2, z2, red, green, blue, alpha);
        addVertex(consumer, pose, x2, y2, z1, red, green, blue, alpha);
        break;
      case NORTH:
        addVertex(consumer, pose, x1, y1, z1, red, green, blue, alpha);
        addVertex(consumer, pose, x1, y2, z1, red, green, blue, alpha);
        addVertex(consumer, pose, x2, y2, z1, red, green, blue, alpha);
        addVertex(consumer, pose, x2, y1, z1, red, green, blue, alpha);
        break;
      case SOUTH:
        addVertex(consumer, pose, x1, y1, z2, red, green, blue, alpha);
        addVertex(consumer, pose, x2, y1, z2, red, green, blue, alpha);
        addVertex(consumer, pose, x2, y2, z2, red, green, blue, alpha);
        addVertex(consumer, pose, x1, y2, z2, red, green, blue, alpha);
        break;
      case WEST:
        addVertex(consumer, pose, x1, y1, z1, red, green, blue, alpha);
        addVertex(consumer, pose, x1, y1, z2, red, green, blue, alpha);
        addVertex(consumer, pose, x1, y2, z2, red, green, blue, alpha);
        addVertex(consumer, pose, x1, y2, z1, red, green, blue, alpha);
        break;
      case EAST:
        addVertex(consumer, pose, x2, y1, z1, red, green, blue, alpha);
        addVertex(consumer, pose, x2, y2, z1, red, green, blue, alpha);
        addVertex(consumer, pose, x2, y2, z2, red, green, blue, alpha);
        addVertex(consumer, pose, x2, y1, z2, red, green, blue, alpha);
    }
  }

  private static void addVertex(VertexConsumer consumer, Matrix4f pose, float x, float y, float z, float red, float green, float blue, float alpha) {
    consumer.vertex(pose, x, y, z).color(red, green, blue, alpha);
  }

  private static void resetPlayerModelPose(PlayerEntityModel model) {
    if (model != null) {
      model.head.resetTransform();
      model.hat.resetTransform();
      model.body.resetTransform();
      model.rightArm.resetTransform();
      model.leftArm.resetTransform();
      model.rightLeg.resetTransform();
      model.leftLeg.resetTransform();
      model.jacket.resetTransform();
      model.rightSleeve.resetTransform();
      model.leftSleeve.resetTransform();
      model.rightPants.resetTransform();
      model.leftPants.resetTransform();
    }
  }

  private static Identifier getPlayerTexture(AbstractClientPlayerEntity player) {
    Identifier texture = DefaultSkinHelper.getTexture();

    try {
      if (player.getSkinTextures() != null && player.getSkinTextures().texture() != null) {
        texture = player.getSkinTextures().texture();
      }
    } catch (Exception var3) {
    }

    return texture;
  }

  private static PlayerEntityModel getFirstPersonModel(boolean slim) {
    if (slim) {
      if (fpModelSlim == null) {
        ModelPart root = MinecraftClient.getInstance().getLoadedEntityModels().getModelPart(EntityModelLayers.PLAYER_SLIM);
        fpModelSlim = new PlayerEntityModel(root, true);
      }

      return fpModelSlim;
    } else {
      if (fpModelDefault == null) {
        ModelPart root = MinecraftClient.getInstance().getLoadedEntityModels().getModelPart(EntityModelLayers.PLAYER);
        fpModelDefault = new PlayerEntityModel(root, false);
      }

      return fpModelDefault;
    }
  }

  private static boolean isSlim(AbstractClientPlayerEntity player) {
    if (player == null) {
      return false;
    } else {
      try {
        Object skin = player.getSkinTextures();
        if (skin == null) {
          return false;
        }

        Object model = skin.getClass().getMethod("model").invoke(skin);
        if (isSlimModelValue(model)) {
          return true;
        }
      } catch (Exception var4) {
      }

      try {
        Method getModelName = player.getClass().getMethod("getModelName");
        Object modelName = getModelName.invoke(player);
        return isSlimModelValue(modelName);
      } catch (Exception var3) {
        return false;
      }
    }
  }

  private static boolean isSlimModelValue(Object modelValue) {
    if (modelValue == null) {
      return false;
    } else if (modelValue instanceof CharSequence text) {
      return "slim".equalsIgnoreCase(text.toString());
    } else if (modelValue instanceof Enum<?> enumValue) {
      return "SLIM".equalsIgnoreCase(enumValue.name()) || "slim".equalsIgnoreCase(enumValue.toString());
    } else {
      String value = String.valueOf(modelValue);
      return "slim".equalsIgnoreCase(value) || value.endsWith(".SLIM");
    }
  }

  private static void applyCameraAnimationCompensation(MatrixStack poseStack) {
    if (poseStack != null && CameraAnimationState.isActive()) {
      Vector3f offset = CameraAnimationState.offset();
      Quaternionf rotation = CameraAnimationState.rotation();
      if (Math.abs(rotation.w - 1.0F) > 1.0E-4F || rotation.x != 0.0F || rotation.y != 0.0F || rotation.z != 0.0F) {
        Quaternionf inverse = new Quaternionf(rotation).invert();
        Vector3f euler = inverse.getEulerAnglesZYX(new Vector3f());
        euler.x = -euler.x;
        euler.y = -euler.y;
        inverse.rotationZYX(euler.z, euler.y, euler.x);
        poseStack.multiply(inverse);
      }

      if (offset.lengthSquared() > 0.0F) {
        poseStack.translate(offset.x, offset.y, -offset.z);
      }
    }
  }

  private static void applyLoweredOffhandPose(ClientPlayerEntity player, PlayerEntityModel model, Arm offArm) {
    if (player != null && model != null && offArm != null) {
      if (((Object)(offArm == Arm.LEFT ? model.leftArm : model.rightArm)) instanceof TransformablePart tArm) {
        Matrix4f world = tArm.punchy$getExplicitTransform();
        if (world != null) {
          float side = offArm == Arm.LEFT ? -1.0F : 1.0F;
          Matrix4f lowered = new Matrix4f().translate(side * 0.0F, 0.0F, 0.0F).rotateX((float)Math.toRadians(90.0));
          world.mul(lowered);
          tArm.punchy$setExplicitTransform(world);
        }
      }
    }
  }

  private static final class BurnFadeState {
    private float value = 0.0F;
    private float lastTime = -1.0F;

    private BurnFadeState() {
    }
  }

  private record FreezeVoxelMask(List<PunchyArmRenderer.FreezeVoxelMask.Pixel> pixels) {
    private record Pixel(int x, int y, float u0, float v0, float u1, float v1) {
    }
  }
}
