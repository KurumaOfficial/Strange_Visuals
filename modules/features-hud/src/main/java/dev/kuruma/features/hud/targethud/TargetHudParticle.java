package dev.kuruma.features.hud.targethud;

import dev.kuruma.features.hud.HudParticle;
import net.minecraft.resources.Identifier;

/**
 * One TargetHud particle.
 *
 * <p>The shared {@link HudParticle} owns the Soup motion; this class only binds the TargetHud mode
 * enum and keeps the texture chosen at spawn.</p>
 */
final class TargetHudParticle extends HudParticle<TargetHudParticleMode> {
    TargetHudParticle(
        float x,
        float y,
        float motionX,
        float motionY,
        float size,
        int color,
        TargetHudParticleMode type,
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
