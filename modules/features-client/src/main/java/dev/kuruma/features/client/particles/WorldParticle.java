package dev.kuruma.features.client.particles;

import java.util.concurrent.ThreadLocalRandom;

/**
 * One shared world-space Soup particle.
 */
public final class WorldParticle {
    private float x;
    private float y;
    private float z;
    private float previousX;
    private float previousY;
    private float previousZ;
    private float motionX;
    private float motionY;
    private float motionZ;
    private final float rotationSpeed;
    private float rotationAngle;
    private float previousRotationAngle;
    private final int color;
    private final int colorOffset;
    private final float scale;
    private final float health;
    private final ParticleMode mode;
    private final ParticlePhysics physics;
    private final String glyphTexture;
    private final int maxAge;
    private int age;

    public WorldParticle(
        float x,
        float y,
        float z,
        int color,
        float rotationAngle,
        float rotationSpeed,
        float health,
        ParticleMode mode,
        ParticlePhysics physics,
        String glyphTexture,
        float lifeTime,
        float scale,
        float motionStrength
    ) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.previousX = x;
        this.previousY = y;
        this.previousZ = z;
        this.color = color;
        this.rotationAngle = rotationAngle;
        this.previousRotationAngle = rotationAngle;
        this.rotationSpeed = rotationSpeed;
        this.health = health;
        this.mode = mode;
        this.physics = physics;
        this.glyphTexture = glyphTexture;
        this.scale = scale;
        ThreadLocalRandom random = ThreadLocalRandom.current();
        this.colorOffset = random.nextInt(3600);
        this.maxAge = Math.max(1, (int) (lifeTime * 20.0f));
        this.age = maxAge + random.nextInt(21);
        this.motionX = (float) (random.nextGaussian() * motionStrength);
        this.motionY = (float) (random.nextGaussian() * motionStrength);
        this.motionZ = (float) (random.nextGaussian() * motionStrength);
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
        previousZ = z;
        x += motionX;
        y += motionY;
        z += motionZ;
        motionX *= 0.9f;
        motionZ *= 0.9f;
        if (physics == ParticlePhysics.FLY) {
            motionY *= 0.9f;
            motionY -= 0.001f;
        } else if (physics == ParticlePhysics.EMERGE) {
            motionY *= 0.85f;
        } else {
            motionY -= 0.001f;
        }
        previousRotationAngle = rotationAngle;
        rotationAngle += rotationSpeed;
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

    public float rotation(float partialTick) {
        return previousRotationAngle
            + (rotationAngle - previousRotationAngle) * partialTick;
    }

    public float alpha() {
        return Math.max(0.0f, Math.min(1.0f, (float) age / maxAge));
    }

    public int color() {
        return color;
    }

    public int colorOffset() {
        return colorOffset;
    }

    public float scale() {
        return scale;
    }

    public float health() {
        return health;
    }

    public ParticleMode mode() {
        return mode;
    }

    public String glyphTexture() {
        return glyphTexture;
    }
}
