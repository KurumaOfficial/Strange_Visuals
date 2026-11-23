package ru.method.linkenvisuals.api.mixins;

import ru.method.linkenvisuals.api.accessors.IHeldItemRenderer;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererAccessor implements IHeldItemRenderer {

    @Shadow private ItemStack mainHand;
    @Shadow private ItemStack offHand;
    @Shadow private float equipProgressMainHand;
    @Shadow private float equipProgressOffHand;

    @Override
    public float getEquippedProgressMainHand() {
        return equipProgressMainHand;
    }

    @Override
    public void setEquippedProgressMainHand(float progress) {
        this.equipProgressMainHand = progress;
    }

    @Override
    public float getEquippedProgressOffHand() {
        return equipProgressOffHand;
    }

    @Override
    public void setEquippedProgressOffHand(float progress) {
        this.equipProgressOffHand = progress;
    }

    @Override
    public void setItemStackMainHand(ItemStack stack) {
        this.mainHand = stack;
    }

    @Override
    public void setItemStackOffHand(ItemStack stack) {
        this.offHand = stack;
    }
}
