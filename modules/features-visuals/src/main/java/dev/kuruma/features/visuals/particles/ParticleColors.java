package dev.kuruma.features.visuals.particles;

import dev.kuruma.api.anim.ColorCycles;

/**
 * How particles are coloured this frame: the accent, or custom colours flowing as one colour per
 * particle (each a little out of step) or running round each particle's corners.
 *
 * @param palette the custom colours, or {@code null} for the accent
 * @param own each particle in its own colour (vanilla's colouring), over the accent and palette
 */
public record ParticleColors(int accent, int[] palette, boolean vertex, boolean own, long now) {

    public ParticleColors(int accent, int[] palette, boolean vertex, long now) {
        this(accent, palette, vertex, false, now);
    }

    boolean cornered() {
        return !own && palette != null && vertex;
    }

    /** One colour for a whole particle. */
    int solid(Particle particle, float alpha) {
        if (own) {
            return ColorCycles.fade(particle.base, alpha);
        }
        if (palette == null) {
            return ColorCycles.fade(accent | 0xFF000000, alpha);
        }
        return ColorCycles.fade(vertex ? ColorCycles.around(palette, particle.colorOffset, now)
            : ColorCycles.wave(palette, particle.colorOffset, now), alpha);
    }

    /** A corner's colour when the colours run round the corners, {@code offset} degrees on. */
    int corner(int offset, float alpha) {
        return ColorCycles.fade(ColorCycles.around(palette, offset, now), alpha);
    }
}
