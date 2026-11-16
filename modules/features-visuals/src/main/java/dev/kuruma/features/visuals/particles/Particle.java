package dev.kuruma.features.visuals.particles;

import dev.kuruma.render.WorldTexture;
import java.util.concurrent.ThreadLocalRandom;

/**
 * One particle, moved on game ticks; drawing interpolates between the last two ticks. The age
 * counts down from the lifetime plus up to a second, so a burst does not vanish all at once.
 */
public final class Particle {

    final ParticleLook look;
    final WorldTexture texture;
    final Physics physics;
    final float scale;
    final int colorOffset;
    final int maxAge;
    /** The particle's own colour, for the vanilla colouring. */
    int base = 0xFFFFFFFF;
    float x;
    float y;
    float z;
    float px;
    float py;
    float pz;
    float motionX;
    float motionY;
    float motionZ;
    float angle;
    float previousAngle;
    float spin;
    int age;
    boolean visible = true;
    /** Place among this frame's network particles, for pairing. */
    int index;
    private int skipped;

    /**
     * @param lifetime seconds; 0 or less for a random 5 to 10 seconds
     */
    public Particle(ParticleLook look, Physics physics, double x, double y, double z, float lifetime, float scale) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        this.look = look;
        this.texture = look.pick();
        this.physics = physics;
        this.scale = scale;
        this.x = this.px = (float) x;
        this.y = this.py = (float) y;
        this.z = this.pz = (float) z;
        this.angle = this.previousAngle = (float) (random.nextDouble() * 360);
        this.spin = (float) (random.nextDouble() * 25 + 5);
        this.colorOffset = random.nextInt(3600);
        if (lifetime > 0) {
            this.maxAge = (int) (lifetime * 20);
            this.age = maxAge + random.nextInt(21);
        } else {
            this.age = random.nextInt(100, 201);
            this.maxAge = age;
        }
    }

    /** Launches the particle as its physics does. */
    public Particle launch() {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        switch (physics) {
            case FALL -> {
                motionX = 0;
                motionY = (float) random.nextDouble(-0.2, -0.05);
                motionZ = 0;
            }
            case EMERGE -> {
                motionX = (float) random.nextDouble(-0.2, 0.2);
                motionY = (float) random.nextDouble(0.4, 0.7);
                motionZ = (float) random.nextDouble(-0.2, 0.2);
            }
            case FLY -> {
                motionX = (float) random.nextDouble(-0.4, 0.4);
                motionY = (float) random.nextDouble(-0.1, 0.1);
                motionZ = (float) random.nextDouble(-0.4, 0.4);
            }
        }
        return this;
    }

    /** Launches the particle in a random direction, {@code spread} wide on each axis. */
    public Particle burst(float spread) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        motionX = (float) (random.nextGaussian() * spread);
        motionY = (float) (random.nextGaussian() * spread);
        motionZ = (float) (random.nextGaussian() * spread);
        return this;
    }

    /** Sets the turn per tick, a random amount from {@code min} to {@code max} degrees. */
    public Particle spin(float min, float max) {
        spin = (float) (ThreadLocalRandom.current().nextDouble() * (max - min) + min);
        return this;
    }

    /** One game tick; {@code true} when the particle has run out. */
    boolean tick() {
        return tick(true);
    }

    /**
     * One game tick. A particle out of sight stands still and ages in steps of a second, as the
     * reference saves work on what cannot be seen.
     */
    boolean tick(boolean inSight) {
        visible = inSight;
        if (!inSight) {
            if (++skipped < 20) {
                return false;
            }
            age -= skipped;
            skipped = 0;
        } else {
            age--;
            skipped = 0;
        }
        if (age < 0) {
            return true;
        }
        px = x;
        py = y;
        pz = z;
        x += motionX;
        y += motionY;
        z += motionZ;
        motionX *= 0.9f;
        motionZ *= 0.9f;
        switch (physics) {
            case FLY -> motionY = motionY * 0.9f - 0.001f;
            case EMERGE -> motionY *= 0.85f;
            case FALL -> motionY -= 0.001f;
        }
        previousAngle = angle;
        angle += spin;
        return false;
    }

    /** Opacity between ticks: the age left over the lifetime, smoothly, at most 1. */
    float alpha(float partial) {
        return Math.clamp((age + 1 - partial) / maxAge, 0, 1);
    }

    /** Gives the particle its own colour, used when particles are coloured as vanilla's. */
    public Particle base(int argb) {
        base = argb;
        return this;
    }

    public ParticleLook look() {
        return look;
    }
}
