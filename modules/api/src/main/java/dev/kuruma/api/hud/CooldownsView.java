package dev.kuruma.api.hud;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

/** Items on cooldown with the time left; entries grow in and shrink out. */
public interface CooldownsView extends HudView, Style6Scalable, Style6Blurred {

    boolean showHeader();

    /** Whether each item's name is written; a card that has no room for one never writes it. */
    default boolean showNames() {
        return true;
    }

    /** The bar of the time left under each item. */
    default TimeBarMode timeBar() {
        return TimeBarMode.STYLE;
    }

    boolean darkenHeader();

    HudIconStyle icons();

    int size();

    ItemStack stack(int index);

    Component name(int index);

    /** Whole seconds left. */
    int secondsLeft(int index);

    /** Ticks left of cooldown {@code index}. */
    int ticksLeft(int index);

    /** How much of the cooldown has passed, from 0 when it starts to 1 when it ends. */
    float progress(int index);

    float appear(int index, long nowMillis);

    @Override
    default boolean hasContent() {
        return size() > 0;
    }
}
