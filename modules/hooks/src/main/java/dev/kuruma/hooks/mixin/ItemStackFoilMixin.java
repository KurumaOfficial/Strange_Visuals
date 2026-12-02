package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Gear with durability glints without enchantments when the glint shader's look asks for it (ADR-0263). */
@Mixin(ItemStack.class)
abstract class ItemStackFoilMixin {

    @Inject(method = "hasFoil()Z", at = @At("RETURN"), cancellable = true)
    private void kuruma$glintWithoutEnchantments(CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() && RuntimeBridge.glintsWithoutEnchantments((ItemStack) (Object) this)) {
            cir.setReturnValue(true);
        }
    }
}
