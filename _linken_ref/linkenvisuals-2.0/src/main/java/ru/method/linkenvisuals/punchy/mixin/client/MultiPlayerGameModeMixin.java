package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.method.linkenvisuals.punchy.client.state.UseActionTracker;
import ru.method.linkenvisuals.punchy.client.state.UseItemStateMachine;

@Mixin(ClientPlayerInteractionManager.class)
public class MultiPlayerGameModeMixin {
  public MultiPlayerGameModeMixin() {
  }

  @Inject(method = "interactItem(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/util/Hand;)Lnet/minecraft/util/ActionResult;", at = @At("HEAD"))
  private void punchy$onUseItemHead(PlayerEntity player, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
    ItemStack stack = player == null ? ItemStack.EMPTY : player.getStackInHand(hand);
    UseItemStateMachine.capturePendingThrowableSnapshot(hand, stack);
  }

  @Inject(method = "interactBlock(Lnet/minecraft/client/network/ClientPlayerEntity;Lnet/minecraft/util/Hand;Lnet/minecraft/util/hit/BlockHitResult;)Lnet/minecraft/util/ActionResult;", at = @At("HEAD"))
  private void punchy$onUseItemOnHead(ClientPlayerEntity player, Hand hand, BlockHitResult hit, CallbackInfoReturnable<ActionResult> cir) {
    ItemStack stack = player != null && hand != null ? player.getStackInHand(hand) : ItemStack.EMPTY;
    UseItemStateMachine.capturePendingBoneMealUseOnSnapshot(hand, stack);
    UseActionTracker.recordFallbackUse(hand, UseActionTracker.TriggerType.USE_ITEM_ON, hit);
  }

  @Inject(method = "interactBlock(Lnet/minecraft/client/network/ClientPlayerEntity;Lnet/minecraft/util/Hand;Lnet/minecraft/util/hit/BlockHitResult;)Lnet/minecraft/util/ActionResult;", at = @At("RETURN"))
  private void punchy$onUseItemOn(ClientPlayerEntity player, Hand hand, BlockHitResult hit, CallbackInfoReturnable<ActionResult> cir) {
    ActionResult result = (ActionResult)cir.getReturnValue();
    boolean tracked = this.shouldTrackUse(result);
    if (tracked) {
      UseActionTracker.recordUse(hand, UseActionTracker.TriggerType.USE_ITEM_ON, hit);
    } else if (!UseItemStateMachine.hasPendingBoneMealUseOnSnapshot(hand) && !this.isBoneMealUse(player, hand)) {
      UseActionTracker.discardFallbackForHand(hand);
    } else {
      UseActionTracker.recordUse(hand, UseActionTracker.TriggerType.USE_ITEM_ON, hit);
    }
  }

  @Inject(method = "interactItem(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/util/Hand;)Lnet/minecraft/util/ActionResult;", at = @At("RETURN"))
  private void punchy$onUseItem(PlayerEntity player, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
    ActionResult result = (ActionResult)cir.getReturnValue();
    boolean tracked = this.shouldTrackUse(result);
    if (tracked) {
      UseActionTracker.recordUse(hand, UseActionTracker.TriggerType.USE_ITEM);
    } else {
      UseActionTracker.discardFallbackForHand(hand);
    }
  }

  @Inject(method = "interactEntity(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/entity/Entity;Lnet/minecraft/util/Hand;)Lnet/minecraft/util/ActionResult;", at = @At("RETURN"))
  private void punchy$onInteract(PlayerEntity player, Entity entity, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
    ActionResult result = (ActionResult)cir.getReturnValue();
    boolean tracked = this.shouldTrackUse(result);
    if (tracked) {
      UseActionTracker.recordUse(hand, UseActionTracker.TriggerType.INTERACT);
    }
  }

  @Inject(
    method = "interactEntityAtLocation(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/entity/Entity;Lnet/minecraft/util/hit/EntityHitResult;Lnet/minecraft/util/Hand;)Lnet/minecraft/util/ActionResult;",
    at = @At("RETURN")
  )
  private void punchy$onInteractAt(PlayerEntity player, Entity entity, EntityHitResult hit, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
    ActionResult result = (ActionResult)cir.getReturnValue();
    boolean tracked = this.shouldTrackUse(result);
    if (tracked) {
      UseActionTracker.recordUse(hand, UseActionTracker.TriggerType.INTERACT_AT);
    }
  }

  private boolean shouldTrackUse(ActionResult result) {
    return result != null && result.isAccepted();
  }

  private boolean isBoneMealUse(PlayerEntity player, Hand hand) {
    if (player != null && hand != null) {
      ItemStack stack = player.getStackInHand(hand);
      return stack != null && stack.isOf(Items.BONE_MEAL);
    } else {
      return false;
    }
  }
}
