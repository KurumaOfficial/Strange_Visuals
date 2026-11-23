package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.item.property.bool.UsingItemProperty;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ModelTransformationMode;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShieldItem;
import net.minecraft.item.TridentItem;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.method.linkenvisuals.punchy.client.render.UseAnimationSuppressor;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;

@Mixin(UsingItemProperty.class)
public abstract class IsUsingItemPropertyMixin {
  public IsUsingItemPropertyMixin() {
  }

  @Inject(
    method = "getValue(Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/world/ClientWorld;Lnet/minecraft/entity/LivingEntity;ILnet/minecraft/item/ModelTransformationMode;)Z",
    at = @At("HEAD"),
    cancellable = true
  )
  private void punchy$suppressUseProperty(
    ItemStack stack, ClientWorld world, LivingEntity entity, int seed, ModelTransformationMode displayContext, CallbackInfoReturnable<Boolean> cir
  ) {
    if (!isUsingBlacklistedItem(entity)) {
      if (!shouldSkipBlacklist(stack, entity)) {
        if (entity instanceof PlayerEntity player) {
          MinecraftClient mc = MinecraftClient.getInstance();
          if (mc != null && mc.options != null && mc.options.getPerspective() == Perspective.FIRST_PERSON && player == mc.player) {
            if (player.isUsingItem()) {
              ItemStack useStack = player.getActiveItem();
              if (useStack != null && !useStack.isEmpty() && !stack.isEmpty() && useStack == stack) {
                Hand hand = resolveHand(player, stack);
                if (hand != null) {
                  if (UseAnimationSuppressor.isSuppressed(hand) || UseAnimationSuppressor.isForced()) {
                    if (!shouldPreserveUseProperties(useStack)) {
                      cir.setReturnValue(false);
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

  private static boolean shouldSkipBlacklist(ItemStack stack, LivingEntity entity) {
    if (stack == null || stack.isEmpty()) {
      return false;
    } else if (entity instanceof PlayerEntity player) {
      if (!PunchyConfig.isItemBlacklisted(stack)) {
        return false;
      } else {
        MinecraftClient mc = MinecraftClient.getInstance();
        return mc != null && mc.options != null && mc.options.getPerspective() == Perspective.FIRST_PERSON ? mc.player == player : false;
      }
    } else {
      return false;
    }
  }

  private static boolean isUsingBlacklistedItem(LivingEntity entity) {
    if (entity instanceof PlayerEntity player) {
      if (!player.isUsingItem()) {
        return false;
      } else {
        ItemStack useStack = player.getActiveItem();
        return PunchyConfig.isItemBlacklisted(useStack);
      }
    } else {
      return false;
    }
  }

  private static Hand resolveHand(PlayerEntity player, ItemStack stack) {
    if (stack == null) {
      return null;
    } else {
      ItemStack main = player.getMainHandStack();
      ItemStack off = player.getOffHandStack();
      if (!main.isEmpty() && main.getItem() == stack.getItem()) {
        return Hand.MAIN_HAND;
      } else {
        return !off.isEmpty() && off.getItem() == stack.getItem() ? Hand.OFF_HAND : null;
      }
    }
  }

  private static boolean shouldPreserveUseProperties(ItemStack stack) {
    if (stack == null || stack.isEmpty()) {
      return false;
    } else {
      return stack.getItem() instanceof ShieldItem
          || stack.getItem() instanceof TridentItem
          || stack.getItem() instanceof BowItem
          || stack.getItem() instanceof CrossbowItem
        ? false
        : !UseAnimationSuppressor.isForced();
    }
  }
}
