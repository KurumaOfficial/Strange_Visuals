package dev.kuruma.features.client.ambientparticles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Soup-compatible Firefly particle with a fading positional trail.
 */
public final class FireflyParticle {
    private final List<Trail> trails = new ArrayList<>();
    private float previousX;
    private float previousY;
    private float previousZ;
    private float x;
    private float y;
    private float z;
    private float motionX;
    private float motionY;
    private float motionZ;
    private int age;
    private final int maxAge;
    private final int color;
    private final int[] customColors;
    private final float size;
    private final int trailLength;

    public FireflyParticle(
        float x,
        float y,
        float z,
        int color,
        int[] customColors,
        float size,
        int trailLength
    ) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.previousX = x;
        this.previousY = y;
        this.previousZ = z;
        ThreadLocalRandom random = ThreadLocalRandom.current();
        this.motionX = (float) ((random.nextDouble() * 2.0 - 1.0) * 0.2);
        this.motionY = (float) ((random.nextDouble() * 2.0 - 1.0) * 0.1);
        this.motionZ = (float) ((random.nextDouble() * 2.0 - 1.0) * 0.2);
        this.age = random.nextInt(100, 301);
        this.maxAge = this.age;
        this.color = color;
        this.customColors = customColors;
        this.size = size;
        this.trailLength = trailLength;
    }

    /**
     * Advances the firefly and its trail by one client tick.
     *
     * @param level  client level
     * @param player local player
     * @return {@code true} when the firefly expired
     */
    public boolean tick(ClientLevel level, Player player) {
        if (level == null || player == null) {
            return true;
        }
        double distanceSq = player.distanceToSqr(x, y, z);
        if (distanceSq > 100.0) {
            age -= 4;
        } else if (!level.getBlockState(BlockPos.containing(x, y, z)).isAir()) {
            age -= 8;
        } else {
            age--;
        }
        if (age < 0) {
            return true;
        }
        trails.removeIf(Trail::update);
        previousX = x;
        previousY = y;
        previousZ = z;
        x += motionX;
        y += motionY;
        z += motionZ;
        Vec3 from = trails.isEmpty()
            ? new Vec3(previousX, previousY, previousZ)
            : trails.get(trails.size() - 1).currentPos();
        trails.add(new Trail(from, new Vec3(x, y, z), trailLength));
        motionX *= 0.99f;
        motionY *= 0.99f;
        motionZ *= 0.99f;
        return false;
    }

    public float x(float partialTick) {
        return previousX + (x - previousX) * partialTick;
    }

    public float y(float partialTick) {
        return previousY + (y - previousY) * partialTick;
    }

    public float z(float partialTick) {
        return previousZ + (z - previousZ) * partialTick;
    }

    public float alpha() {
        return Math.max(0.0f, Math.min(1.0f, (float) age / maxAge));
    }

    public float size() {
        return size;
    }

    public List<Trail> trails() {
        return trails;
    }

    public int trailColor(int index, int total, float alpha) {
        float trailPosition = 1.0f - (float) index / total;
        if (customColors != null && customColors.length > 1) {
            float normalized = Math.max(0.0f, Math.min(1.0f, trailPosition));
            float scaled = normalized * (customColors.length - 1);
            int segment = Math.min(
                (int) Math.floor(scaled),
                customColors.length - 2
            );
            float local = scaled - segment;
            return withAlpha(
                interpolate(customColors[segment], customColors[segment + 1], local),
                alpha
            );
        }
        return withAlpha(color, alpha);
    }

    private static int interpolate(int first, int second, float factor) {
        int a = channel(first, second, factor, 24);
        int r = channel(first, second, factor, 16);
        int g = channel(first, second, factor, 8);
        int b = channel(first, second, factor, 0);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    private static int channel(int first, int second, float factor, int shift) {
        int start = (first >>> shift) & 0xFF;
        int end = (second >>> shift) & 0xFF;
        return (int) (start + (end - start) * factor);
    }

    private static int withAlpha(int color, float alpha) {
        int alphaByte = Math.round(
            Math.max(0.0f, Math.min(1.0f, alpha)) * 255.0f
        );
        return (alphaByte << 24) | (color & 0x00FFFFFF);
    }

    /**
     * One fading trail segment.
     */
    public static final class Trail {
        private Vec3 previous;
        private Vec3 current;
        private int ticks;
        private int previousTicks;
        private final int maxTicks;

        private Trail(Vec3 previous, Vec3 current, int maxTicks) {
            this.previous = previous;
            this.current = current;
            this.ticks = maxTicks;
            this.maxTicks = maxTicks;
        }

        private boolean update() {
            previousTicks = ticks;
            previous = current;
            return ticks-- <= 0;
        }

        public Vec3 interpolate(float partialTick) {
            double x = previous.x + (current.x - previous.x) * partialTick;
            double y = previous.y + (current.y - previous.y) * partialTick;
            double z = previous.z + (current.z - previous.z) * partialTick;
            return new Vec3(x, y, z);
        }

        public float animation(float partialTick) {
            float currentTicks = previousTicks
                + (ticks - previousTicks) * partialTick;
            return Math.max(0.0f, currentTicks / maxTicks);
        }

        private Vec3 currentPos() {
            return current;
        }
    }
}
