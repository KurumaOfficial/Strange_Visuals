package dev.kuruma.api.hud;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

/** Items on cooldown with the time left; entries grow in and shrink out. */
public interface CooldownsView extends HudView {

    boolean showHeader();

    boolean darkenHeader();

    HudIconStyle icons();

    int size();

    ItemStack stack(int index);

    Component name(int index);

    /** Whole seconds left. */
    int secondsLeft(int index);

    float appear(int index, long nowMillis);

    @Override
    default boolean hasContent() {
        return size() > 0;
    }
}
