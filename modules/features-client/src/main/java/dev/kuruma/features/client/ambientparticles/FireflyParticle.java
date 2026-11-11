package dev.kuruma.features.client.ambientparticles;

import dev.kuruma.render.PaletteColor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Soup-compatible Firefly particle with a fading positional trail.
 */
public final class FireflyParticle {
    private final List<Trail> trails = new ArrayList<>();
    private final Deque<Trail> trailPool = new ArrayDeque<>();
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
    private boolean visible = true;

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
        if (!visible) {
            age -= 2;
        } else if (distanceSq > 100.0) {
            age -= 4;
        } else if (!level.getBlockState(BlockPos.containing(x, y, z)).isAir()) {
            age -= 8;
        } else {
            age--;
        }
        if (age < 0) {
            return true;
        }
        for (int index = trails.size() - 1; index >= 0; index--) {
            Trail trail = trails.get(index);
            if (trail.update()) {
                trails.remove(index);
                trailPool.addLast(trail);
            }
        }
        previousX = x;
        previousY = y;
        previousZ = z;
        x += motionX;
        y += motionY;
        z += motionZ;
        Trail last = trails.isEmpty() ? null : trails.get(trails.size() - 1);
        float fromX = last == null ? previousX : last.toX();
        float fromY = last == null ? previousY : last.toY();
        float fromZ = last == null ? previousZ : last.toZ();
        Trail trail = trailPool.pollLast();
        if (trail == null) {
            trail = new Trail();
        }
        trail.reset(fromX, fromY, fromZ, x, y, z, trailLength);
        trails.add(trail);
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

    public boolean visible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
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
            return PaletteColor.withAlpha(
                PaletteColor.mix(customColors[segment], customColors[segment + 1], local),
                alpha
            );
        }
        return PaletteColor.withAlpha(color, alpha);
    }

    /**
     * One fading trail segment.
     *
     * <p>Segments are pooled and reset instead of allocating a new object and two vectors every
     * tick. All coordinates stay as floats so rendering does not allocate either.</p>
     */
    public static final class Trail {
        private float fromX;
        private float fromY;
        private float fromZ;
        private float toX;
        private float toY;
        private float toZ;
        private int ticks;
        private int previousTicks;
        private int maxTicks;

        Trail() {
        }

        void reset(
            float fromX,
            float fromY,
            float fromZ,
            float toX,
            float toY,
            float toZ,
            int maxTicks
        ) {
            this.fromX = fromX;
            this.fromY = fromY;
            this.fromZ = fromZ;
            this.toX = toX;
            this.toY = toY;
            this.toZ = toZ;
            this.ticks = maxTicks;
            this.previousTicks = 0;
            this.maxTicks = maxTicks;
        }

        boolean update() {
            previousTicks = ticks;
            fromX = toX;
            fromY = toY;
            fromZ = toZ;
            return ticks-- <= 0;
        }

        public float interpolateX(float partialTick) {
            return fromX + (toX - fromX) * partialTick;
        }

        public float interpolateY(float partialTick) {
            return fromY + (toY - fromY) * partialTick;
        }

        public float interpolateZ(float partialTick) {
            return fromZ + (toZ - fromZ) * partialTick;
        }

        float toX() {
            return toX;
        }

        float toY() {
            return toY;
        }

        float toZ() {
            return toZ;
        }

        public float animation(float partialTick) {
            float currentTicks = previousTicks
                + (ticks - previousTicks) * partialTick;
            return Math.max(0.0f, currentTicks / maxTicks);
        }
    }
}
