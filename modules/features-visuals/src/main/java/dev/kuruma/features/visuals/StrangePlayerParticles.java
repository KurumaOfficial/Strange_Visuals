package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.StrangeShaderTheme;
import dev.kuruma.api.client.WorldRender;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Strange Visuals' Player Particles: a burst of 35 of its particles over a target when a hit lands,
 * and a trail of four a tick behind flying ender pearls, arrows and tridents. Hit particles live
 * 2 s, in over 0.4 s, out after 0.6 s; trail particles in over 0.7 s, out after 1.2 s. They move at a
 * fifth of the usual speed.
 */
final class StrangePlayerParticles {

    /** The values the feature's settings give. */
    record Look(boolean attack, boolean thrown, StrangeShaderTheme theme, int color, StrangeParticles.Type type, float size,
                float multiplier) {
    }

    private static final long LIFE = 2000L;

    private final List<StrangeParticles.Particle> hit = new ArrayList<>();
    private final List<StrangeParticles.Particle> trail = new ArrayList<>();
    private long lastUpdate = System.nanoTime();

    void clear() {
        hit.clear();
        trail.clear();
        lastUpdate = System.nanoTime();
    }

    void landed(Entity target, Look look) {
        if (!look.attack() || target == null || look.multiplier() <= 0) {
            return;
        }
        float motion = 6.0f;
        int count = Math.max(1, Math.round(35 * look.multiplier()));
        for (int i = 0; i < count; i++) {
            spawn(hit, new Vec3(target.getX(), target.getY() + random(0, target.getBbHeight()), target.getZ()),
                new Vec3(random(-motion, motion), random(-motion, motion), random(-motion, motion)), look);
        }
    }

    void tick(Look look) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (minecraft.level == null || player == null) {
            return;
        }
        long now = System.nanoTime();
        double seconds = (now - lastUpdate) / 1_000_000_000.0;
        lastUpdate = now;
        StrangeParticles.update(hit, 400, 600, seconds);
        StrangeParticles.update(trail, 700, 1200, seconds);
        if (look.thrown()) {
            double radius = Math.max(32.0, minecraft.options.renderDistance().get() * 16.0);
            AABB bounds = player.getBoundingBox().inflate(radius);
            ThreadLocalRandom random = ThreadLocalRandom.current();
            for (Entity entity : minecraft.level.getEntities(player, bounds)) {
                if (!(entity instanceof ThrownEnderpearl || entity instanceof AbstractArrow)) {
                    continue;
                }
                if (entity instanceof ThrownTrident trident && trident.onGround()) {
                    continue;
                }
                if (entity.xOld == entity.getX() && entity.yOld == entity.getY() && entity.zOld == entity.getZ()) {
                    continue;
                }
                Vec3 at = entity.position();
                int count = Math.max(1, Math.round(4 * look.multiplier()));
                for (int i = 0; i < count; i++) {
                    spawn(trail, new Vec3(at.x + random.nextDouble(-0.2, 0.2), at.y + random.nextDouble(-0.2, 0.2),
                        at.z + random.nextDouble(-0.2, 0.2)),
                        new Vec3(random.nextDouble(-1.0, 1.0), random.nextDouble(-0.3, 0.3), random.nextDouble(-1.0, 1.0)), look);
                }
            }
        }
        long millis = System.currentTimeMillis();
        hit.removeIf(particle -> particle.older(millis, LIFE));
        trail.removeIf(particle -> particle.older(millis, LIFE));
    }

    void render(WorldRender.Context context) {
        StrangeParticles.render(context, hit);
        StrangeParticles.render(context, trail);
    }

    boolean isEmpty() {
        return hit.isEmpty() && trail.isEmpty();
    }

    private static void spawn(List<StrangeParticles.Particle> list, Vec3 at, Vec3 velocity, Look look) {
        float size = 0.05f + look.size() * 0.2f;
        double phase = list.size() * 0.37 + at.x * 0.19 + at.y * 0.27 + at.z * 0.13;
        boolean themed = look.theme() != null;
        int color = themed ? look.theme().color(System.currentTimeMillis(), phase) : look.color();
        StrangeParticles.Type type = themed ? StrangeParticles.typeOf(look.theme()) : look.type();
        list.add(new StrangeParticles.Particle(type, at.add(0.0, size, 0.0), velocity, color, size, 0.2f));
    }

    private static float random(float min, float max) {
        return min + ThreadLocalRandom.current().nextFloat() * (max - min);
    }
}
