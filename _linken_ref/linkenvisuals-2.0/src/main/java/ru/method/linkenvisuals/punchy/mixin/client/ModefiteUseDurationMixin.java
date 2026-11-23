package ru.method.linkenvisuals.punchy.mixin.client;

import java.lang.reflect.Method;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.render.UseAnimationSuppressor;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;

@Pseudo
@Mixin(targets = "timmychips/modefiteitemdefinitions/property/resolver/rangeentry/UseDurationFloat", remap = false)
public class ModefiteUseDurationMixin {
  public ModefiteUseDurationMixin() {
  }

  @Inject(method = "getValue", at = @At("HEAD"), cancellable = true)
  private void punchy$gateUseDuration(ItemStack stack, LivingEntity entity, @Coerce Object definition, CallbackInfoReturnable<Float> cir) {
    if (shouldGateUseDuration(stack, entity)) {
      cir.setReturnValue(0.0F);
    } else {
      Float adjusted = resolveMeshStartValue(stack, entity, definition);
      if (adjusted != null) {
        cir.setReturnValue(adjusted);
      }
    }
  }

  private static boolean shouldGateUseDuration(ItemStack stack, LivingEntity entity) {
    if (stack != null && PunchyConfig.isItemBlacklisted(stack)) {
      return false;
    } else {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc != null && mc.options != null && mc.options.getPerspective() == Perspective.FIRST_PERSON) {
        if (!(entity instanceof PlayerEntity player && mc.player == player)) {
          return false;
        } else if (!player.isUsingItem()) {
          return false;
        } else {
          ItemStack useStack = player.getActiveItem();
          if (stack == null || stack.isEmpty() || useStack == null || useStack.isEmpty()) {
            return false;
          } else if (!ItemStack.areItemsAndComponentsEqual(stack, useStack)) {
            return false;
          } else {
            AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
            if (clip == null || !PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
              return false;
            } else if (!PunchyAnimationManager.isClipNamed(clip, "use_bow")) {
              return false;
            } else {
              boolean hasTrigger = clip.hasEffectAny("start_mesh_animation") || clip.hasEffectAny("loadstart") || clip.hasEffectAny("load_start");
              if (!hasTrigger) {
                return false;
              } else {
                float time = PunchyAnimationManager.POSE_HANDLER.getCurrentTime();
                boolean started = clip.isEffectActive("start_mesh_animation", time)
                  || clip.isEffectActive("loadstart", time)
                  || clip.isEffectActive("load_start", time);
                return !started;
              }
            }
          }
        }
      } else {
        return false;
      }
    }
  }

  private static Float resolveMeshStartValue(ItemStack stack, LivingEntity entity, Object definition) {
    if (stack != null && PunchyConfig.isItemBlacklisted(stack)) {
      return null;
    } else {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc != null && mc.options != null && mc.options.getPerspective() == Perspective.FIRST_PERSON) {
        if (!(entity instanceof PlayerEntity player && mc.player == player)) {
          return null;
        } else if (!player.isUsingItem()) {
          return null;
        } else {
          ItemStack useStack = player.getActiveItem();
          if (stack == null || stack.isEmpty() || useStack == null || useStack.isEmpty()) {
            return null;
          } else if (!ItemStack.areItemsAndComponentsEqual(stack, useStack)) {
            return null;
          } else {
            AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
            if (clip == null || !PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
              return null;
            } else if (!PunchyAnimationManager.isClipNamed(clip, "use_bow")) {
              return null;
            } else {
              boolean hasTrigger = clip.hasEffectAny("start_mesh_animation") || clip.hasEffectAny("loadstart") || clip.hasEffectAny("load_start");
              if (!hasTrigger) {
                return null;
              } else {
                int startRemaining = UseAnimationSuppressor.getMeshStartRemainingTicks();
                if (startRemaining < 0) {
                  return null;
                } else {
                  int remaining = player.getItemUseTimeLeft();
                  int elapsed = Math.max(0, startRemaining - remaining);
                  boolean useRemaining = resolveUseRemaining(definition);
                  return (float)(useRemaining ? remaining : elapsed);
                }
              }
            }
          }
        }
      } else {
        return null;
      }
    }
  }

  private static boolean resolveUseRemaining(Object definition) {
    if (definition == null) {
      return false;
    } else {
      try {
        Method method = definition.getClass().getMethod("useRemaining");
        Object value = method.invoke(definition);
        return Boolean.TRUE.equals(value);
      } catch (Exception var3) {
        return false;
      }
    }
  }
}
