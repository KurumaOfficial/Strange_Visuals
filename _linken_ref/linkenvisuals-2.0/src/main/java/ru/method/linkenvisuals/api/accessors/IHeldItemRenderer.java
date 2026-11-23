package ru.method.linkenvisuals.api.accessors;

import net.minecraft.item.ItemStack;

import java.util.concurrent.CompletableFuture;

public interface IHeldItemRenderer {
    float getEquippedProgressMainHand();
    void setEquippedProgressMainHand(float progress);

    float getEquippedProgressOffHand();
    void setEquippedProgressOffHand(float progress);
    void setItemStackMainHand(ItemStack stack);
    void setItemStackOffHand(ItemStack stack);
}
