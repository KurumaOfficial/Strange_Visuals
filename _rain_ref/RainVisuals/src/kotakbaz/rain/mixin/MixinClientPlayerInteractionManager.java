package kotakbaz.rain.mixin;

import kotakbaz.rain.event.EventBus;
import kotakbaz.rain.event.impl.AttackEvent;
import kotakbaz.rain.event.impl.ClickSlotEvent;
import kotakbaz.rain.event.impl.UseItemEvent;
import kotakbaz.rain.inventory.InventoryLayoutManager;
import kotakbaz.rain.inventory.InventorySorter;
import kotakbaz.rain.module.modules.player.FakePlayerModule;
import kotakbaz.rain.server.AnarchyNavigator;
import kotakbaz.rain.server.TeamSelector;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public class MixinClientPlayerInteractionManager {
    @Inject(method = "clickSlot", at = @At("HEAD"), cancellable = true)
    private void onClickSlot(
            int i,
            int j,
            int k,
            SlotActionType slotactiontype,
            PlayerEntity playerentity,
            CallbackInfo callbackinfo) {
        if (!InventoryLayoutManager.INSTANCE.shouldBlockInventoryClick()
                && !InventorySorter.INSTANCE.shouldBlockInventoryClick()
                && !TeamSelector.INSTANCE.shouldBlockInventoryClick()
                && !AnarchyNavigator.INSTANCE.shouldBlockInventoryClick()) {
            ClickSlotEvent clickSlotEvent = new ClickSlotEvent(slotactiontype, j, k, i);
            EventBus.INSTANCE.post(clickSlotEvent);
            if (clickSlotEvent.getCancel()) {
                callbackinfo.cancel();
            }
        } else {
            callbackinfo.cancel();
        }
    }

    @Inject(method = "interactBlock", at = @At("RETURN"))
    private void onInteractBlock(
            ClientPlayerEntity clientplayerentity,
            Hand hand,
            BlockHitResult blockhitresult,
            CallbackInfoReturnable<ActionResult> callbackinforeturnable) {
        EventBus.INSTANCE.post(
                new UseItemEvent(
                        clientplayerentity,
                        hand,
                        (ActionResult) callbackinforeturnable.getReturnValue()));
    }

    @Inject(method = "attackEntity", at = @At("HEAD"), cancellable = true)
    private void onAttackEntity(
            PlayerEntity playerentity, Entity entity, CallbackInfo callbackinfo) {
        if (FakePlayerModule.INSTANCE.handleAttack(entity)) {
            callbackinfo.cancel();
        } else {
            EventBus.INSTANCE.post(new AttackEvent(entity));
        }
    }

    @Inject(method = "interactItem", at = @At("RETURN"))
    private void onInteractItem(
            PlayerEntity playerentity,
            Hand hand,
            CallbackInfoReturnable<ActionResult> callbackinforeturnable) {
        EventBus.INSTANCE.post(
                new UseItemEvent(
                        playerentity,
                        hand,
                        (ActionResult) callbackinforeturnable.getReturnValue()));
    }
}
