package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.item.property.numeric.UseDurationProperty;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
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
import ru.method.linkenvisuals.punchy.mixin.client.accessor.UseDurationAccessor;

@Mixin(UseDurationProperty.class)
public abstract class UseDurationPropertyMixin {
  public UseDurationPropertyMixin() {
  }

  @Inject(method = "getValue(Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/world/ClientWorld;Lnet/minecraft/entity/LivingEntity;I)F", at = @At("HEAD"), cancellable = true)
  private void punchy$gateUseDuration(ItemStack stack, ClientWorld world, LivingEntity owner, int seed, CallbackInfoReturnable<Float> cir) {
    if (!isUsingBlacklistedItem(owner)) {
      if (!shouldSkipBlacklist(stack, owner)) {
        if (owner instanceof LivingEntity) {
          if (owner instanceof PlayerEntity player) {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc != null && mc.options != null && mc.options.getPerspective() == Perspective.FIRST_PERSON && mc.player == player) {
              if (!player.isUsingItem()) {
                UseAnimationSuppressor.clearReleaseStart();
                UseAnimationSuppressor.clearMeshStart();
              } else {
                ItemStack useStack = player.getActiveItem();
                if (!useStack.isEmpty() && !stack.isEmpty() && useStack == stack) {
                  Hand hand = resolveHand(player, stack);
                  if (hand != null) {
                    if ((UseAnimationSuppressor.isSuppressed(hand) || UseAnimationSuppressor.isForced()) && !shouldPreserveUseProperties(useStack)) {
                      cir.setReturnValue(0.0F);
                    } else {
                      boolean remaining = ((UseDurationAccessor)this).punchy$isRemaining();
                      long start = UseAnimationSuppressor.getReleaseStartTick(hand);
                      int startRemaining = UseAnimationSuppressor.getReleaseStartRemainingTicks(hand);
                      int remainingTicks;
                      if (start >= 0L && world != null && startRemaining >= 0) {
                        long elapsed = Math.max(0L, world.getTime() - start);
                        remainingTicks = Math.max(0, startRemaining - (int)elapsed);
                      } else {
                        remainingTicks = player.getItemUseTimeLeft();
                      }

                      int totalUse = useStack.getMaxUseTime(player);
                      float outRemaining = remainingTicks;
                      float outElapsed = totalUse - remainingTicks;
                      if (!remaining && start >= 0L && startRemaining >= 0) {
                        if (useStack.getItem() instanceof BowItem) {
                          outElapsed = Math.max(0, startRemaining - remainingTicks);
                        } else if (useStack.getItem() instanceof CrossbowItem crossbow && !CrossbowItem.isCharged(useStack)) {
                          int chargeDuration = CrossbowItem.getPullTime(useStack, player);
                          if (chargeDuration > 0) {
                            int endRemaining = Math.max(0, totalUse - chargeDuration);
                            int anchorRemaining = UseAnimationSuppressor.getMeshStartRemainingTicks(hand);
                            if (anchorRemaining < 0) {
                              anchorRemaining = startRemaining;
                            }

                            if (anchorRemaining >= endRemaining && anchorRemaining <= totalUse) {
                              int window = Math.max(1, anchorRemaining - endRemaining);
                              int shownElapsed = Math.max(0, anchorRemaining - remainingTicks);
                              float progress = (float)shownElapsed / window;
                              if (progress < 0.0F) {
                                progress = 0.0F;
                              }

                              if (progress > 1.0F) {
                                progress = 1.0F;
                              }

                              outElapsed = progress * chargeDuration;
                            } else {
                              outElapsed = Math.max(0, startRemaining - remainingTicks);
                            }
                          } else {
                            outElapsed = Math.max(0, startRemaining - remainingTicks);
                          }
                        }
                      }

                      cir.setReturnValue(remaining ? outRemaining : outElapsed);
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

  private static boolean shouldSkipBlacklist(ItemStack stack, LivingEntity owner) {
    if (stack == null || stack.isEmpty()) {
      return false;
    } else if (owner instanceof PlayerEntity player) {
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

  private static boolean isUsingBlacklistedItem(LivingEntity owner) {
    if (owner instanceof PlayerEntity player) {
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
    if (player != null && stack != null) {
      ItemStack main = player.getMainHandStack();
      ItemStack off = player.getOffHandStack();
      if (ItemStack.areItemsAndComponentsEqual(main, stack)) {
        return Hand.MAIN_HAND;
      } else {
        return ItemStack.areItemsAndComponentsEqual(off, stack) ? Hand.OFF_HAND : null;
      }
    } else {
      return null;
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
