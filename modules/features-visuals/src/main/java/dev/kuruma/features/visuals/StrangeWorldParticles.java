package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.StrangeShaderTheme;
import dev.kuruma.api.client.WorldRender;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;

/**
 * Strange Visuals' World Particles: each tick six of its particles (four with world effects
 * limited) appear around the player - over the ground within 12 blocks, from the player's height up
 * to 12 above - drifting with the player and sideways. They live 4 s, in over 1.5 s, out after 2.2 s,
 * at a fifth of the usual speed.
 */
final class StrangeWorldParticles {

    /** The values the feature's settings give. */
    record Look(StrangeShaderTheme theme, int color, StrangeParticles.Type type, float size, float multiplier, boolean limited) {
    }

    private static final long LIFE = 4000L;

    private final List<StrangeParticles.Particle> particles = new ArrayList<>();
    private long lastUpdate = System.nanoTime();

    void clear() {
        particles.clear();
        lastUpdate = System.nanoTime();
    }

    boolean isEmpty() {
        return particles.isEmpty();
    }

    void tick(Look look) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        ClientLevel level = minecraft.level;
        if (level == null || player == null || look.multiplier() <= 0) {
            clear();
            return;
        }
        long now = System.nanoTime();
        double seconds = (now - lastUpdate) / 1_000_000_000.0;
        lastUpdate = now;
        StrangeParticles.update(particles, 1500, 2200, seconds);
        int radius = 12;
        int attempts = Math.max(1, Math.round((look.limited() ? 4 : 6) * look.multiplier()));
        for (int i = 0; i < attempts; i++) {
            Vec3 around = player.position().add(random(-radius, radius), 0.0, random(-radius, radius));
            BlockPos top = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, BlockPos.containing(around));
            double x = top.getX() + random(0, 1);
            double z = top.getZ() + random(0, 1);
            double y = player.getY() + random(player.getBbHeight(), radius);
            Vec3 at = new Vec3(x, y, z);
            while (!level.isEmptyBlock(BlockPos.containing(at)) && at.y < level.getMaxY()) {
                at = at.add(0.0, 1.0, 0.0);
            }
            Vec3 motion = player.getDeltaMovement();
            spawn(at, new Vec3(motion.x + random(-1.2f, 1.2f), random(-0.12f, 0.12f), motion.z + random(-1.2f, 1.2f)), look);
        }
        long millis = System.currentTimeMillis();
        particles.removeIf(particle -> particle.older(millis, LIFE));
    }

    void render(WorldRender.Context context) {
        StrangeParticles.render(context, particles);
    }

    private void spawn(Vec3 at, Vec3 velocity, Look look) {
        float size = 0.05f + look.size() * 0.2f;
        double phase = particles.size() * 0.23 + at.x * 0.17 + at.y * 0.31 + at.z * 0.11;
        boolean themed = look.theme() != null;
        int color = themed ? look.theme().color(System.currentTimeMillis(), phase) : look.color();
        StrangeParticles.Type type = themed ? StrangeParticles.typeOf(look.theme()) : look.type();
        particles.add(new StrangeParticles.Particle(type, at.add(0.0, size, 0.0), velocity, color, size, 0.2f));
    }

    private static float random(float min, float max) {
        return min + ThreadLocalRandom.current().nextFloat() * (max - min);
    }
}
