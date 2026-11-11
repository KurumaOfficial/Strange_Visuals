package dev.kuruma.features.hud.trinket;

import dev.kuruma.features.hud.HudParticle;
import net.minecraft.resources.Identifier;

/**
 * One 2D trinket particle.
 *
 * <p>The shared {@link HudParticle} owns Soup's {@code Fly} motion, including the second vertical
 * damping and the small upward drift; this class only binds the Trinket mode enum.</p>
 */
final class TrinketParticle extends HudParticle<TrinketParticleMode> {
    TrinketParticle(
        float x,
        float y,
        float motionX,
        float motionY,
        float size,
        int color,
        TrinketParticleMode type,
        Identifier texture,
        float lifetime,
        float baseSpeed,
        float maxRadius
    ) {
        super(
            x,
            y,
            motionX,
            motionY,
            size,
            color,
            type,
            texture,
            lifetime,
            baseSpeed,
            maxRadius
        );
    }
}
