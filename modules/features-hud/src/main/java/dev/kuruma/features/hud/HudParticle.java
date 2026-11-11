package dev.kuruma.features.hud;

import net.minecraft.resources.Identifier;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Shared Soup HUD particle motion.
 *
 * <p>TargetHud and Trinket both spawn {@code TargetHudParticle} instances with Soup's {@code Fly}
 * physics: radial slowdown toward the maximum radius, 0.9 drag, a second 0.9 vertical damping, a
 * small upward drift near the center and a lifetime with 20% random variance. Keeping the state and
 * update in one class guarantees the two HUDs cannot drift apart.</p>
 *
 * @param <T> feature-specific particle mode enum
 */
public abstract class HudParticle<T extends Enum<T>> {
    private final float spawnX;
    private final float spawnY;
    private final float baseSpeed;
    private final float maxRadius;
    private final T type;
    private final Identifier texture;
    private final int color;
    private final float size;
    private final int maxAge;

    private float x;
    private float y;
    private float previousX;
    private float previousY;
    private float motionX;
    private float motionY;
    private float rotation;
    private float previousRotation;
    private final float rotationSpeed;
    private int age;
    private float alpha = 1.0f;

    protected HudParticle(
        float x,
        float y,
        float motionX,
        float motionY,
        float size,
        int color,
        T type,
        Identifier texture,
        float lifetime,
        float baseSpeed,
        float maxRadius
    ) {
        this.x = x;
        this.y = y;
        this.spawnX = x;
        this.spawnY = y;
        this.previousX = x;
        this.previousY = y;
        this.motionX = motionX;
        this.motionY = motionY;
        this.size = size;
        this.color = color;
        this.type = type;
        this.texture = texture;
        this.baseSpeed = baseSpeed;
        this.maxRadius = maxRadius;
        int baseAge = Math.max(1, (int) (lifetime * 20.0f));
        int variance = Math.max(1, (int) (baseAge * 0.2f));
        this.age = baseAge + ThreadLocalRandom.current().nextInt(variance);
        this.maxAge = this.age;
        this.rotation = (float) (ThreadLocalRandom.current().nextDouble() * 360.0);
        this.previousRotation = this.rotation;
        this.rotationSpeed = (float) (ThreadLocalRandom.current().nextDouble() * 4.0 - 2.0);
    }

    /**
     * Advances one client tick.
     *
     * @return {@code true} when the particle expired
     */
    public boolean update() {
        age--;
        if (age < 0) {
            return true;
        }
        previousX = x;
        previousY = y;
        float dx = x - spawnX;
        float dy = y - spawnY;
        float distance = (float) Math.sqrt(dx * dx + dy * dy);
        float distanceRatio = Math.min(1.0f, distance / maxRadius);
        float speedMultiplier = baseSpeed * (1.0f - distanceRatio * distanceRatio);
        x += motionX * speedMultiplier;
        y += motionY * speedMultiplier;
        motionX *= 0.9f;
        motionY *= 0.9f;
        motionY *= 0.9f;
        if (distance < maxRadius * 0.8f) {
            motionY += 0.001f;
        }
        previousRotation = rotation;
        rotation += rotationSpeed;
        alpha = (float) age / (float) maxAge;
        return false;
    }

    public float x() {
        return x;
    }

    public float y() {
        return y;
    }

    public float previousX() {
        return previousX;
    }

    public float previousY() {
        return previousY;
    }

    public float size() {
        return size;
    }

    public float rotation() {
        return rotation;
    }

    public float previousRotation() {
        return previousRotation;
    }

    public float alpha() {
        return alpha;
    }

    public int color() {
        return color;
    }

    public T type() {
        return type;
    }

    public Identifier texture() {
        return texture;
    }
}
