package dev.kuruma.features.hud.trinket;

import net.minecraft.resources.Identifier;

import java.util.concurrent.ThreadLocalRandom;

/**
 * One 2D trinket particle.
 *
 * <p>Matches Soup's TargetHud particle motion: radial slowdown toward the maximum radius, 0.9 drag,
 * a small upward drift and a lifetime with 20% random variance.</p>
 */
final class TrinketParticle {
    private final float spawnX;
    private final float spawnY;
    private final float baseSpeed;
    private final float maxRadius;
    private final TrinketParticleMode type;
    private final Identifier texture;
    private final int color;
    private final int maxAge;

    private float x;
    private float y;
    private float previousX;
    private float previousY;
    private float motionX;
    private float motionY;
    private final float size;
    private float rotation;
    private float previousRotation;
    private final float rotationSpeed;
    private int age;
    private float alpha = 1.0f;

    TrinketParticle(
        float x,
        float y,
        float motionX,
        float motionY,
        float size,
        int color,
        TrinketParticleMode type,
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

    boolean update() {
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
        // Soup spawns trinket particles with the "Fly" physics mode, which damps the
        // vertical motion a second time.
        motionY *= 0.9f;
        if (distance < maxRadius * 0.8f) {
            motionY += 0.001f;
        }
        previousRotation = rotation;
        rotation += rotationSpeed;
        alpha = (float) age / (float) maxAge;
        return false;
    }

    float x() {
        return x;
    }

    float y() {
        return y;
    }

    float previousX() {
        return previousX;
    }

    float previousY() {
        return previousY;
    }

    float size() {
        return size;
    }

    float rotation() {
        return rotation;
    }

    float previousRotation() {
        return previousRotation;
    }

    float alpha() {
        return alpha;
    }

    int color() {
        return color;
    }

    TrinketParticleMode type() {
        return type;
    }

    Identifier texture() {
        return texture;
    }
}
