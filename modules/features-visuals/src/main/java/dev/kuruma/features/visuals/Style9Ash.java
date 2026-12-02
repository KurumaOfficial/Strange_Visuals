package dev.kuruma.features.visuals;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.phys.Vec3;

/**
 * The ninth style's kill effect (ADR-0313): where something the player hit dies, a burst of the
 * game's own ash and white ash particles flies out of its middle, with or without the harmless
 * lightning bolt. The particles are vanilla's, so the particle tweaks apply to them.
 */
final class Style9Ash {

    enum Mode { ASH, LIGHTNING, BOTH }

    static final int MIN_AMOUNT = 10;
    static final int MAX_AMOUNT = 80;

    private Style9Ash() {
    }

    /** Whether a particle is white ash rather than ash: half of them, by a random roll in [0, 1). */
    static boolean white(double roll) {
        return roll < 0.5;
    }

    /** How fast a particle leaves the middle: a ball of outward speeds, rising a little. */
    static double[] velocity(double theta, double height, double speed) {
        double ring = Math.sqrt(Math.max(0.0, 1.0 - height * height));
        return new double[] {Math.cos(theta) * ring * speed, height * speed * 0.8 + 0.04, Math.sin(theta) * ring * speed};
    }

    static void burst(ClientLevel level, Vec3 at, int amount, float spread) {
        if (level == null) {
            return;
        }
        ThreadLocalRandom random = ThreadLocalRandom.current();
        int count = Math.max(MIN_AMOUNT, Math.min(MAX_AMOUNT, amount));
        for (int i = 0; i < count; i++) {
            ParticleOptions type = white(random.nextDouble()) ? ParticleTypes.WHITE_ASH : ParticleTypes.ASH;
            double speed = (0.05 + random.nextDouble() * 0.12) * spread;
            double[] v = velocity(random.nextDouble() * Math.PI * 2.0, random.nextDouble() * 2.0 - 1.0, speed);
            level.addParticle(type, at.x + v[0] * 2.0, at.y + v[1] * 2.0, at.z + v[2] * 2.0, v[0], v[1], v[2]);
        }
    }
}
