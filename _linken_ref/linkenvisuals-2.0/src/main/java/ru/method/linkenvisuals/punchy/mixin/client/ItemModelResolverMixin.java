package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import net.minecraft.client.render.model.json.Transformation;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ModelTransformationMode;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.punchy.client.render.CreatureBucketAnimator;
import ru.method.linkenvisuals.punchy.client.render.PunchyArmRenderer;
import ru.method.linkenvisuals.punchy.client.render.UseAnimationSuppressor;
import ru.method.linkenvisuals.punchy.compat.BetterCombatCompat;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.mixin.client.accessor.ItemStackRenderStateAccessor;
import ru.method.linkenvisuals.punchy.mixin.client.accessor.ItemStackRenderStateLayerAccessor;

@Mixin(ItemModelManager.class)
public class ItemModelResolverMixin {
  private static final ThreadLocal<Boolean> PUNCHY_REENTRANT = ThreadLocal.withInitial(() -> false);

  public ItemModelResolverMixin() {
  }

  @Inject(
    method = "updateForLivingEntity(Lnet/minecraft/client/render/item/ItemRenderState;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ModelTransformationMode;ZLnet/minecraft/entity/LivingEntity;)V",
    at = @At("RETURN")
  )
  private void punchy$neutralizeUseTransforms(ItemRenderState state, ItemStack stack, ModelTransformationMode displayContext, boolean leftHanded, LivingEntity entity, CallbackInfo ci) {
    if (!PUNCHY_REENTRANT.get()) {
      if (stack != null && !stack.isEmpty() && !PunchyConfig.isItemBlacklisted(stack)) {
        if (displayContext == ModelTransformationMode.FIRST_PERSON_RIGHT_HAND
          || displayContext == ModelTransformationMode.FIRST_PERSON_LEFT_HAND
          || displayContext == ModelTransformationMode.THIRD_PERSON_RIGHT_HAND
          || displayContext == ModelTransformationMode.THIRD_PERSON_LEFT_HAND) {
          if (entity != null && stack != null && !stack.isEmpty() && entity.isUsingItem()) {
            ItemStack useStack = entity.getActiveItem();
            if (useStack != null && !useStack.isEmpty() && ItemStack.areItemsAndComponentsEqual(stack, useStack)) {
              ItemRenderState baseline = new ItemRenderState();
              boolean prevForced = UseAnimationSuppressor.isForced();
              PUNCHY_REENTRANT.set(true);
              UseAnimationSuppressor.force(true);

              try {
                ((ItemModelManager)(Object)this).updateForLivingEntity(baseline, stack, displayContext,
                    displayContext == ModelTransformationMode.FIRST_PERSON_LEFT_HAND || displayContext == ModelTransformationMode.THIRD_PERSON_LEFT_HAND,
                    entity);
              } finally {
                UseAnimationSuppressor.force(prevForced);
                PUNCHY_REENTRANT.set(false);
              }

              ItemStackRenderStateAccessor stateAccessor = (ItemStackRenderStateAccessor)state;
              ItemStackRenderStateAccessor baselineAccessor = (ItemStackRenderStateAccessor)baseline;
              LayerRenderState[] layers = stateAccessor.punchy$getLayers();
              LayerRenderState[] baselineLayers = baselineAccessor.punchy$getLayers();
              int count = Math.min(stateAccessor.punchy$getActiveLayerCount(), baselineAccessor.punchy$getActiveLayerCount());
              if (layers != null && baselineLayers != null && count > 0) {
                for (int i = 0; i < count && i < layers.length && i < baselineLayers.length; i++) {
                  LayerRenderState layer = layers[i];
                  LayerRenderState baseLayer = baselineLayers[i];
                  if (layer != null && baseLayer != null) {
                    Transformation transform = ((ItemStackRenderStateLayerAccessor)layer).punchy$getTransform();
                    Transformation baseTransform = ((ItemStackRenderStateLayerAccessor)baseLayer).punchy$getTransform();
                    if (transform != null && baseTransform != null) {
                      Vector3fc rotation = baseTransform.rotation;
                      Vector3fc translation = baseTransform.translation;
                      Vector3fc scale = transform.scale;
                      if (rotation != null && translation != null && scale != null) {
                        // ПОРТ 1.21.4: у LayerRenderState нет сеттера трансформа (он берётся из модели) — скип.
                      }
                    }
                  }
                }

                if (displayContext == ModelTransformationMode.FIRST_PERSON_RIGHT_HAND
                  || displayContext == ModelTransformationMode.FIRST_PERSON_LEFT_HAND
                  || displayContext == ModelTransformationMode.THIRD_PERSON_RIGHT_HAND
                  || displayContext == ModelTransformationMode.THIRD_PERSON_LEFT_HAND) {
                  CreatureBucketAnimator.apply(stack, state, resolveHand(displayContext));
                  applyVanillaWeaponDisplay(state, stack, displayContext, entity);
                }
              }
            }
          }
        }
      }
    }
  }

  @Inject(
    method = "update(Lnet/minecraft/client/render/item/ItemRenderState;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ModelTransformationMode;Lnet/minecraft/world/World;Lnet/minecraft/entity/LivingEntity;I)V",
    at = @At("RETURN")
  )
  private void punchy$splitAxolotlLayers(
    ItemRenderState state, ItemStack stack, ModelTransformationMode displayContext, World level, LivingEntity entity, int seed, CallbackInfo ci
  ) {
    if (!PUNCHY_REENTRANT.get()) {
      if (stack != null && !stack.isEmpty() && !PunchyConfig.isItemBlacklisted(stack)) {
        if (displayContext == ModelTransformationMode.FIRST_PERSON_RIGHT_HAND
          || displayContext == ModelTransformationMode.FIRST_PERSON_LEFT_HAND
          || displayContext == ModelTransformationMode.THIRD_PERSON_RIGHT_HAND
          || displayContext == ModelTransformationMode.THIRD_PERSON_LEFT_HAND) {
          CreatureBucketAnimator.apply(stack, state, resolveHand(displayContext));
          applyVanillaWeaponDisplay(state, stack, displayContext, null);
        }
      }
    }
  }

  private static void applyVanillaWeaponDisplay(ItemRenderState state, ItemStack stack, ModelTransformationMode displayContext, LivingEntity entity) {
    if (state != null && stack != null && !stack.isEmpty()) {
      if (!PunchyConfig.isItemBlacklisted(stack)) {
        if (entity != null) {
          if (BetterCombatCompat.isAvailable() && PunchyConfig.isBetterCombatCompatEnabled() && BetterCombatCompat.isWeaponStack(stack)) {
            if (displayContext == ModelTransformationMode.THIRD_PERSON_RIGHT_HAND || displayContext == ModelTransformationMode.THIRD_PERSON_LEFT_HAND) {
              Transformation vanilla = PunchyArmRenderer.getCachedVanillaThirdPersonTransform(stack, displayContext);
              if (vanilla == null) {
                vanilla = resolveVanillaTransform(stack, displayContext, entity);
                if (vanilla != null) {
                  PunchyArmRenderer.cacheVanillaThirdPersonTransform(stack, displayContext, vanilla);
                }
              }

              if (vanilla != null) {
                ItemStackRenderStateAccessor accessor = (ItemStackRenderStateAccessor)state;
                LayerRenderState[] layers = accessor.punchy$getLayers();
                int count = accessor.punchy$getActiveLayerCount();
                if (layers != null && count > 0) {
                  for (int i = 0; i < count && i < layers.length; i++) {
                    LayerRenderState layer = layers[i];
                    if (layer != null) {
                      // ПОРТ 1.21.4: сеттера трансформа нет — ванильный трансформ и так у модели.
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

  private static Transformation resolveVanillaTransform(ItemStack stack, ModelTransformationMode displayContext, LivingEntity entity) {
    if (stack == null || stack.isEmpty() || displayContext == null) {
      return null;
    } else if (entity == null) {
      return null;
    } else {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc == null) {
        return null;
      } else {
        ItemModelManager resolver = mc.getItemModelManager();
        if (resolver == null) {
          return null;
        } else {
          ItemRenderState baseline = new ItemRenderState();
          boolean prevForced = UseAnimationSuppressor.isForced();
          PUNCHY_REENTRANT.set(true);
          UseAnimationSuppressor.force(true);

          try {
            resolver.updateForLivingEntity(baseline, stack, displayContext,
                displayContext == ModelTransformationMode.FIRST_PERSON_LEFT_HAND || displayContext == ModelTransformationMode.THIRD_PERSON_LEFT_HAND,
                entity);
          } finally {
            UseAnimationSuppressor.force(prevForced);
            PUNCHY_REENTRANT.set(false);
          }

          return resolveLayerTransform(baseline);
        }
      }
    }
  }

  private static Transformation resolveLayerTransform(ItemRenderState state) {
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

  private static Hand resolveHand(ModelTransformationMode displayContext) {
    return displayContext != ModelTransformationMode.FIRST_PERSON_LEFT_HAND && displayContext != ModelTransformationMode.THIRD_PERSON_LEFT_HAND ? Hand.MAIN_HAND : Hand.OFF_HAND;
  }
}
