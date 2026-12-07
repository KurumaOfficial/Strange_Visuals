package dev.kuruma.features.visuals;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ParticleStatus;
import net.minecraft.world.phys.Vec3;

/**
 * The ninth style's kill effect: a cloud of vanilla ash drifts down from above the target.
 * The cloud uses one particle type at a time and still receives the particle tweaks.
 */
final class Style9Ash {

    enum Mode { ASH, LIGHTNING, BOTH }

    static final int MIN_AMOUNT = 10;
    static final int MAX_AMOUNT = 80;
    private static final int EXTRA_LIFETIME = 15;
    private static final double HORIZONTAL_DEVIATION = 0.2;
    private static final double VERTICAL_DEVIATION = 0.04649187229747165;

    private Style9Ash() {
    }

    record Drift(double x, double y, double z, double down) {}

    static Drift drift(Vec3 feet, float spread, double x, double y, double z, double speed) {
        return new Drift(
            feet.x + x * HORIZONTAL_DEVIATION * spread,
            feet.y + 2.0 - y * VERTICAL_DEVIATION * spread,
            feet.z + z * HORIZONTAL_DEVIATION * spread,
            -0.1 - speed * VERTICAL_DEVIATION * spread);
    }

    static void burst(Minecraft minecraft, Vec3 feet, int amount, float spread) {
        ParticleStatus status = minecraft.options.particles().get();
        if (minecraft.level == null || status == ParticleStatus.MINIMAL) {
            return;
        }
        ThreadLocalRandom random = ThreadLocalRandom.current();
        ParticleOptions type = random.nextBoolean() ? ParticleTypes.ASH : ParticleTypes.WHITE_ASH;
        Vec3 eye = minecraft.gameRenderer.getMainCamera().position();
        int count = Math.max(MIN_AMOUNT, Math.min(MAX_AMOUNT, amount));
        for (int i = 0; i < count; i++) {
            Drift particle = drift(feet, spread, random.nextGaussian(), random.nextGaussian(), random.nextGaussian(),
                random.nextGaussian());
            if (eye.distanceToSqr(particle.x(), particle.y(), particle.z()) > 32.0 * 32.0
                || status == ParticleStatus.DECREASED && random.nextInt(3) == 0) {
                continue;
            }
            var spawned = minecraft.particleEngine.createParticle(type, particle.x(), particle.y(), particle.z(),
                0.0, particle.down(), 0.0);
            if (spawned != null) {
                spawned.setLifetime(spawned.getLifetime() + EXTRA_LIFETIME);
            }
        }
    }
}
