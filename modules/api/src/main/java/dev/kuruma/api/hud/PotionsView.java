package dev.kuruma.api.hud;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;

/**
 * The player's status effects. Entries are sampled on the tick and keep their place while they
 * fade out; read them through {@link #size()} and the indexed accessors on the render thread.
 */
public interface PotionsView extends HudView {

    /** How a style that offers both lays the effects out: Strange Legacy's columns or list. */
    enum Arrangement { COLUMNS, LIST }

    /** The chosen arrangement. */
    Arrangement arrangement();

    /** Ticks left of effect {@code index}; {@code -1} for an endless effect. */
    int ticksLeft(int index);


    boolean showHeader();

    boolean darkenHeader();

    /** Whether names are green for beneficial effects and red for harmful ones. */
    boolean coloredEffects();

    HudIconStyle icons();

    int size();

    Holder<MobEffect> effect(int index);

    /** Name with level, for example {@code Speed II}. */
    String label(int index);

    /** Remaining time as {@code m:ss}, or {@code **:**} for long and infinite effects. */
    String duration(int index);

    boolean beneficial(int index);

    /** Whether the effect is about to run out: six seconds or less. */
    boolean ending(int index);

    /** How far the entry has appeared, 0..1, at {@code nowMillis}; it shrinks again when it ends. */
    float appear(int index, long nowMillis);

    @Override
    default boolean hasContent() {
        return size() > 0;
    }
}
