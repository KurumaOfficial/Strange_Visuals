package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.ItemGroundState;
import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

/** Carries whether the item is on the ground from extraction to drawing, per item. */
@Mixin(ItemEntityRenderState.class)
abstract class ItemEntityRenderStateMixin implements ItemGroundState {

    @Unique
    private boolean kuruma$onGround;

    @Unique
    private net.minecraft.world.item.ItemStack kuruma$stack = net.minecraft.world.item.ItemStack.EMPTY;

    @Override
    public net.minecraft.world.item.ItemStack kuruma$stack() {
        return kuruma$stack;
    }

    @Override
    public void kuruma$stack(net.minecraft.world.item.ItemStack stack) {
        kuruma$stack = stack;
    }

    @Override
    public boolean kuruma$onGround() {
        return kuruma$onGround;
    }

    @Override
    public void kuruma$onGround(boolean onGround) {
        kuruma$onGround = onGround;
    }
}
