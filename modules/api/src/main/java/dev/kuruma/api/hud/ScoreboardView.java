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

    /** The score of line {@code index} in the objective's number format; empty when it shows none. */
    Component score(int index);

    /** The number behind {@link #score}, whatever its format shows; style 5's card hides scores that only order the lines. */
    int value(int index);

    @Override
    default boolean hasContent() {
        return size() > 0;
    }
}
