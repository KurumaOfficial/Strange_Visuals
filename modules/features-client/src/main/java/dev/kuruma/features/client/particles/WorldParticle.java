package dev.kuruma.features.client.particles;

import dev.kuruma.render.KurumaRenderTypes;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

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
    private final Identifier texture;
    private final RenderType renderType;
    private final int maxAge;
    private int age;
    private boolean visible = true;
    private int ticksSinceLastUpdate;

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
        this(
            x,
            y,
            z,
            color,
            rotationAngle,
            rotationSpeed,
            health,
            mode,
            physics,
            glyphTexture,
            lifeTime,
            scale,
            motionStrength,
            ParticleMotion.GAUSSIAN
        );
    }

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
        float motionStrength,
        ParticleMotion motion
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
        this.texture = mode.textured()
            ? ParticleTextures.texture(mode, glyphTexture)
            : null;
        this.renderType = texture == null
            ? null
            : KurumaRenderTypes.additiveTextured(texture);
        this.scale = scale;
        ThreadLocalRandom random = ThreadLocalRandom.current();
        this.colorOffset = random.nextInt(3600);
        if (lifeTime > 0.0f) {
            this.maxAge = Math.max(1, (int) (lifeTime * 20.0f));
            this.age = maxAge + random.nextInt(21);
        } else {
            this.age = random.nextInt(100, 201);
            this.maxAge = this.age;
        }
        if (motion == ParticleMotion.BASE) {
            if (physics == ParticlePhysics.FALL) {
                this.motionX = 0.0f;
                this.motionY = (float) random.nextDouble(-0.2, -0.05);
                this.motionZ = 0.0f;
            } else if (physics == ParticlePhysics.EMERGE) {
                this.motionX = (float) random.nextDouble(-0.2, 0.2);
                this.motionY = (float) random.nextDouble(0.4, 0.7);
                this.motionZ = (float) random.nextDouble(-0.2, 0.2);
            } else {
                this.motionX = (float) random.nextDouble(-0.4, 0.4);
                this.motionY = (float) random.nextDouble(-0.1, 0.1);
                this.motionZ = (float) random.nextDouble(-0.4, 0.4);
            }
        } else {
            this.motionX = (float) (random.nextGaussian() * motionStrength);
            this.motionY = (float) (random.nextGaussian() * motionStrength);
            this.motionZ = (float) (random.nextGaussian() * motionStrength);
        }
    }

    /**
     * Advances one client tick.
     *
     * @return {@code true} when the particle expired
     */
    public boolean update() {
        if (!visible) {
            ticksSinceLastUpdate++;
            if (ticksSinceLastUpdate < 20) {
                return false;
            }
            age -= ticksSinceLastUpdate;
            ticksSinceLastUpdate = 0;
        } else {
            age--;
            ticksSinceLastUpdate = 0;
        }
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

    public boolean visible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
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

    public Identifier texture() {
        return texture;
    }

    public RenderType renderType() {
        return renderType;
    }

    float motionX() {
        return motionX;
    }

    float motionY() {
        return motionY;
    }

    float motionZ() {
        return motionZ;
    }

    int maxAge() {
        return maxAge;
    }
}
