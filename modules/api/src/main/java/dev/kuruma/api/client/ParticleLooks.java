package dev.kuruma.api.client;

import java.util.Map;
import net.minecraft.core.particles.ParticleType;

/**
 * How chosen kinds of vanilla particles are shown: a tint, a size, a speed and an amount per kind.
 * Only the looks change; where a particle appears and what it means stay vanilla's.
 *
 * @param byType the look of every kind that has one; a kind that is absent is left alone
 */
public record ParticleLooks(Map<ParticleType<?>, Look> byType) {

    /** Most extra particles a single one may be multiplied into. */
    public static final int MAX_COPIES = 3;

    public ParticleLooks {
        byType = Map.copyOf(byType);
    }

    /**
     * One kind's look.
     *
     * @param tint  RGB the particle is painted in, or {@code -1} for its own colour
     * @param size  multiplier of the size
     * @param speed multiplier of the speed
     * @param count multiplier of the amount: below one thins the particles out, above one adds copies
     */
    public record Look(int tint, float size, float speed, float count) {

        public boolean tinted() {
            return tint >= 0;
        }

        /** Whether this look changes nothing. */
        public boolean neutral() {
            return !tinted() && size == 1.0f && speed == 1.0f && count == 1.0f;
        }
    }

    /** Whether a particle is left out, {@code roll} being a random number in [0, 1). */
    public static boolean dropped(float count, float roll) {
        return count < 1.0f && roll >= count;
    }

    /** How many copies are added to a particle, {@code roll} being a random number in [0, 1). */
    public static int copies(float count, float roll) {
        if (count <= 1.0f) {
            return 0;
        }
        float extra = count - 1.0f;
        int whole = (int) extra;
        return Math.min(MAX_COPIES, whole + (roll < extra - whole ? 1 : 0));
    }
}
