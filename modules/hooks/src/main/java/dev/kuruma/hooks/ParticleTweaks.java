package dev.kuruma.hooks;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.ParticleLooks;
import dev.kuruma.api.runtime.KurumaRuntime;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.core.particles.ParticleOptions;

/**
 * Changes how chosen vanilla particles look as the particle engine creates them: how many of them
 * there are, and each one's tint, size and speed (ADR-0311). Only the look: positions and the
 * game's own events stay vanilla's.
 */
public final class ParticleTweaks {

    /** True while the copies of one particle are made, so a copy is not thinned or copied again. */
    private static boolean copying;

    private ParticleTweaks() {
    }

    private static ParticleLooks.Look look(ParticleOptions options) {
        if (!KurumaRuntime.isReady()) {
            return null;
        }
        ParticleLooks looks = KurumaRuntime.services().require(dev.kuruma.api.client.Overrides.class)
            .get(OverrideSlots.PARTICLE_LOOKS);
        return looks == null ? null : looks.byType().get(options.getType());
    }

    /** Whether the particle is left out; otherwise makes its extra copies when the amount is raised. */
    public static boolean thin(ParticleEngine engine, ParticleOptions options, double x, double y, double z,
                               double vx, double vy, double vz) {
        if (copying) {
            return false;
        }
        ParticleLooks.Look look = look(options);
        if (look == null || look.count() == 1.0f) {
            return false;
        }
        ThreadLocalRandom random = ThreadLocalRandom.current();
        if (ParticleLooks.dropped(look.count(), random.nextFloat())) {
            return true;
        }
        int copies = ParticleLooks.copies(look.count(), random.nextFloat());
        if (copies > 0) {
            copying = true;
            try {
                for (int i = 0; i < copies; i++) {
                    engine.createParticle(options, x + jitter(random), y + jitter(random), z + jitter(random),
                        vx * (0.8 + random.nextDouble() * 0.4), vy * (0.8 + random.nextDouble() * 0.4),
                        vz * (0.8 + random.nextDouble() * 0.4));
                }
            } finally {
                copying = false;
            }
        }
        return false;
    }

    private static double jitter(ThreadLocalRandom random) {
        return (random.nextDouble() - 0.5) * 0.2;
    }

    /** Paints, scales and speeds up the particle that was just created. */
    public static void tune(ParticleOptions options, Particle particle) {
        if (particle == null) {
            return;
        }
        ParticleLooks.Look look = look(options);
        if (look == null) {
            return;
        }
        if (look.tinted() && particle instanceof SingleQuadParticle quad) {
            quad.setColor((look.tint() >> 16 & 0xFF) / 255.0f, (look.tint() >> 8 & 0xFF) / 255.0f,
                (look.tint() & 0xFF) / 255.0f);
        }
        if (look.size() != 1.0f) {
            particle.scale(look.size());
        }
        if (look.speed() != 1.0f) {
            particle.setPower(look.speed());
            // Portal particles glide along a fixed path in a fixed time, not by velocity: they are sped up
            // by living for a shorter or longer time.
            if (options.getType() == net.minecraft.core.particles.ParticleTypes.PORTAL
                || options.getType() == net.minecraft.core.particles.ParticleTypes.REVERSE_PORTAL) {
                int lifetime = particle.getLifetime();
                particle.setLifetime(Math.max(1, Math.round(lifetime / look.speed())));
            }
        }
    }
}
