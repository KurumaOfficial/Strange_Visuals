/**
 * AbstractWorldParticle — базовый класс для 3D-частиц в мировом пространстве.
 *
 * <p>Порт {@code padej.holo.base.util.particle.AbstractParticle} из оригинала.
 * Содержит физику движения (Fall/Fly/Emerge), систему жизни (age/maxAge),
 * расчёт alpha по возрасту, вращение и интерполяцию позиций.</p>
 *
 * <h2>Физические режимы:</h2>
 * <ul>
 *   <li><b>Fall</b> — падение вниз (motionY = -0.05 ... -0.2, без горизонтальной скорости)</li>
 *   <li><b>Fly</b> — разлёт во все стороны (Gaussian motionX/Z, слабое Y)</li>
 *   <li><b>Emerge</b> — выбрасывание вверх (сильный motionY вверх, затухание)</li>
 * </ul>
 *
 * <h2>Жизненный цикл:</h2>
 * <pre>
 *   age = maxAge + random(21) at spawn
 *   update(): age-- каждый тик; alpha = age/maxAge
 *   update() returns true если age &lt; 0 → удалить
 * </pre>
 *
 * @author Kuruma (порт из оригинала)
 * @since 4.0.0
 */
package Holo.Project.rendering.particle;

import net.minecraft.client.util.math.MatrixStack;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;

public abstract class AbstractWorldParticle {

    // ═══════════════════════════════════════════════════════════════════════════════
    // POSITION (current + previous for interpolation)
    // ═══════════════════════════════════════════════════════════════════════════════

    protected float x, y, z;
    /** Предыдущая позиция (для интерполяции при рендере). */
    protected float px, py, pz;

    // ═══════════════════════════════════════════════════════════════════════════════
    // MOTION (physics)
    // ═══════════════════════════════════════════════════════════════════════════════

    protected float motionX, motionY, motionZ;

    // ═══════════════════════════════════════════════════════════════════════════════
    // ROTATION
    // ═══════════════════════════════════════════════════════════════════════════════

    protected float rotationAngle;
    /** Предыдущий угол поворота (для интерполяции). */
    protected float prevRotationAngle;
    protected float rotationSpeed;

    // ═══════════════════════════════════════════════════════════════════════════════
    // LIFECYCLE
    // ═══════════════════════════════════════════════════════════════════════════════

    protected long time;
    protected float lifeTime;
    protected int age;
    protected int maxAge;

    // ═══════════════════════════════════════════════════════════════════════════════
    // VISUAL
    // ═══════════════════════════════════════════════════════════════════════════════

    protected Color color;
    protected float scale;
    protected float cachedAlpha = 1.0F;
    protected boolean isVisible = true;
    /** Тики без обновления (для невидимых частиц — пакетный skip). */
    protected int ticksSinceLastUpdate = 0;
    /** Смещение фазы для волновой анимации цвета (random 0..3599). */
    protected int colorOffset;

    // ═══════════════════════════════════════════════════════════════════════════════
    // PHYSICS CONFIG
    // ═══════════════════════════════════════════════════════════════════════════════

    protected final String physicsMode;
    protected final boolean enableCollision;

    // ═══════════════════════════════════════════════════════════════════════════════
    // CONSTRUCTOR
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * 1:1: {@code AbstractParticle(x,y,z,color,rotAngle,rotSpeed,lifeTime,scale,physicsMode,enableCollision)}.
     */
    protected AbstractWorldParticle(
            float x, float y, float z,
            Color color,
            float rotationAngle, float rotationSpeed,
            float lifeTime, float scale,
            String physicsMode, boolean enableCollision
    ) {
        this.x = x; this.px = x;
        this.y = y; this.py = y;
        this.z = z; this.pz = z;
        this.color = color;
        this.rotationAngle = rotationAngle;
        this.prevRotationAngle = rotationAngle;
        this.rotationSpeed = rotationSpeed;
        this.time = System.currentTimeMillis();
        this.lifeTime = lifeTime;
        this.scale = scale;
        this.physicsMode = physicsMode;
        this.enableCollision = enableCollision;
        this.colorOffset = ThreadLocalRandom.current().nextInt(3600);

        if (lifeTime > 0.0F) {
            this.maxAge = (int)(lifeTime * 20.0F);
            this.age = this.maxAge + ThreadLocalRandom.current().nextInt(21);
        } else {
            this.age = ThreadLocalRandom.current().nextInt(100, 201);
            this.maxAge = this.age;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // MOTION INIT
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Инициализирует начальный импульс по физическому режиму.
     * 1:1: {@code AbstractParticle.initMotion(float speed)}.
     */
    protected void initMotion(float speed) {
        ThreadLocalRandom r = ThreadLocalRandom.current();
        switch (physicsMode) {
            case "Fall" -> {
                motionX = 0.0F;
                motionY = (float) r.nextDouble(-0.2, -0.05);
                motionZ = 0.0F;
            }
            case "Emerge" -> {
                motionX = (float) r.nextDouble(-0.2, 0.2);
                motionY = (float) r.nextDouble(0.4, 0.7);
                motionZ = (float) r.nextDouble(-0.2, 0.2);
            }
            default -> {
                // Fly (default) — Gaussian-like spread, 1:1
                float scaledSpeed = speed * 0.05F;
                motionX = (float)(r.nextGaussian() * scaledSpeed);
                motionY = (float)(r.nextGaussian() * scaledSpeed);
                motionZ = (float)(r.nextGaussian() * scaledSpeed);
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // UPDATE (physics + lifecycle)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Обновляет физику и lifecycle частицы.
     *
     * <p>1:1: {@code AbstractParticle.update(long currentTime, boolean isVisible)}.</p>
     *
     * @param currentTime  текущее время в мс
     * @param visible      видима ли частица в данный момент
     * @return {@code true} если частицу нужно удалить (age &lt; 0)
     */
    public boolean update(long currentTime, boolean visible) {
        this.isVisible = visible;

        if (!visible) {
            ticksSinceLastUpdate++;
            if (ticksSinceLastUpdate < 20) return false;
            age -= ticksSinceLastUpdate;
            ticksSinceLastUpdate = 0;
        } else {
            age--;
            ticksSinceLastUpdate = 0;
        }

        if (age < 0) return true;

        // Обновляем предыдущую позицию (для интерполяции)
        px = x; py = y; pz = z;

        // Применяем импульс
        x += motionX; y += motionY; z += motionZ;

        // Затухание
        motionX *= 0.9F;
        motionZ *= 0.9F;
        switch (physicsMode) {
            case "Fly" -> { motionY *= 0.9F; motionY -= 0.001F; }
            case "Emerge" -> motionY *= 0.85F;
            default -> motionY -= 0.001F; // Fall
        }

        prevRotationAngle = rotationAngle;
        rotationAngle += rotationSpeed;

        updateAlpha(currentTime);
        return false;
    }

    /**
     * Обновляет cachedAlpha на основе возраста.
     * 1:1: {@code AbstractParticle.updateAlpha(long currentTime)} — alpha = age/maxAge.
     */
    protected void updateAlpha(long currentTime) {
        cachedAlpha = maxAge > 0 ? (float) age / maxAge : 0.0F;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // RENDER (abstract)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Рендерит частицу.
     *
     * @param matrixStack  мировой MatrixStack (из WorldRenderEvent)
     * @param currentTime  текущее время в мс
     * @param tickDelta    интерполяция тика (для плавного движения)
     */
    public abstract void render(MatrixStack matrixStack, long currentTime, float tickDelta);

    // ═══════════════════════════════════════════════════════════════════════════════
    // ACCESSORS
    // ═══════════════════════════════════════════════════════════════════════════════

    public float getX()  { return x; }
    public float getY()  { return y; }
    public float getZ()  { return z; }
    public float getPx() { return px; }
    public float getPy() { return py; }
    public float getPz() { return pz; }

    public long  getTime()      { return time; }
    public float getLifeTime()  { return lifeTime; }
    public Color getColor()     { return color; }
    public float getScale()     { return scale; }
    public float getAlpha()     { return cachedAlpha; }
    public int   getColorOffset() { return colorOffset; }
    public boolean isVisible()  { return isVisible; }

    /**
     * Перезаписывает начальный импульс (для кастомной физики после initMotion).
     *
     * <p>1:1: anonymous {@code initMotion()} override в {@code TotemParticles.spawnParticle()}
     * — сферический Gaussian спред: {@code scale = 0.1 * speed; motionX/Y/Z = Gaussian * scale}.</p>
     *
     * <p>Вызывается сразу после конструктора {@link WorldParticle}, перезаписывая
     * мотивацию, которую проставил {@link #initMotion(float)}.</p>
     *
     * @param mx X-импульс
     * @param my Y-импульс
     * @param mz Z-импульс
     */
    public void resetMotion(float mx, float my, float mz) {
        this.motionX = mx;
        this.motionY = my;
        this.motionZ = mz;
    }

    /** Null-safe interpolation: {@code prev + (cur - prev) * tickDelta}. */
    protected static double lerp(double prev, double cur, float tickDelta) {
        return prev + (cur - prev) * tickDelta;
    }
}
