package dev.kuruma.api.hud;

import net.minecraft.network.chat.Component;

/** The sidebar objective: its title and the score holders' names, highest score first. */
public interface ScoreboardView extends HudView {

    boolean showHeader();

    boolean darkenHeader();

    Component title();

    int size();

    /** Name of line {@code index}, decorated with its team's prefix and colour. */
    Component line(int index);

    @Override
    default boolean hasContent() {
        return size() > 0;
    }
}
