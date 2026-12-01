package dev.kuruma.api.client;

import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.item.ItemStack;

/**
 * The colour a worn piece of humanoid armor is drawn in (Armor Color, ADR-0241), read by the hooks module as the
 * armor model is submitted. Render thread.
 */
@FunctionalInterface
public interface ArmorTint {

    /**
     * The colour multiplied into the armor's base texture.
     *
     * @param state the wearer's render snapshot
     * @param piece the worn armor
     * @param argb  the colour vanilla (and HitColor) chose
     * @return the colour to use, ARGB; {@code argb} to leave it
     */
    int tint(HumanoidRenderState state, ItemStack piece, int argb);
}
