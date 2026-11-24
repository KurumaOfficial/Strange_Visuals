package dev.kuruma.hooks;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;

/** Which vanilla particles the client may leave out. */
public final class ParticleFilter {

    private ParticleFilter() {
    }

    /** Bubbles, bubble columns, their pops, currents and underwater motes. */
    public static boolean underwater(ParticleType<?> type) {
        return type == ParticleTypes.BUBBLE || type == ParticleTypes.BUBBLE_COLUMN_UP || type == ParticleTypes.BUBBLE_POP
            || type == ParticleTypes.CURRENT_DOWN || type == ParticleTypes.UNDERWATER;
    }
}
