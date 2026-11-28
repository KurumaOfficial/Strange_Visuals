package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Reports local player actions and lets a feature lengthen its swings. */
@Mixin(LivingEntity.class)
abstract class LivingEntityMixin {

    @Inject(method = "jumpFromGround", at = @At("HEAD"))
    private void kuruma$jump(CallbackInfo callbackInfo) {
        if ((Object) this == Minecraft.getInstance().player) {
            RuntimeBridge.jumped();
        }
    }

    @WrapOperation(method = "completeUsingItem", at = @At(value = "INVOKE", target =
        "Lnet/minecraft/world/item/ItemStack;finishUsingItem(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;"))
    private ItemStack kuruma$consumed(ItemStack stack, Level level, LivingEntity user, Operation<ItemStack> original) {
        Runnable announce = RuntimeBridge.prepareConsumption(user, stack);
        ItemStack result = original.call(stack, level, user);
        if (announce != null) {
            announce.run();
        }
        return result;
    }

    @ModifyReturnValue(method = "getCurrentSwingDuration", at = @At("RETURN"))
    private int kuruma$swingDuration(int duration) {
        if ((Object) this != Minecraft.getInstance().player) {
            return duration;
        }
        dev.kuruma.api.client.HandTransform transform = RuntimeBridge.override(dev.kuruma.api.client.OverrideSlots.HAND_TRANSFORM);
        if (transform == null) {
            return duration;
        }
        int itemTicks = ((LivingEntity) (Object) this).getMainHandItem().getSwingAnimation().duration();
        return transform.swingDuration(duration, itemTicks);
    }
}
