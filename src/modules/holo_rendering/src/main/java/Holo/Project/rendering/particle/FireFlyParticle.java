/**
 * FireFlyParticle — частица «светлячок» с trail-системой.
 *
 * <p>Порт {@code padej.holo.implement.features.modules.particles.types.FireFlyParticle}
 * из оригинала. Не наследует {@link AbstractWorldParticle} — имеет собственную
 * физику случайного блуждания и trail-рендер через {@link WorldParticleBatchRenderer#queueFireflyTrail}.</p>
 *
 * <h2>Жизненный цикл:</h2>
 * <pre>
 *   AmbientParticlesFeature.fireflyParticles.removeIf(ff -> ff.tick(visibilityChecker))
 *   AmbientParticlesFeature.onWorldRender → ff.render(stack, tickDelta)
 * </pre>
 *
 * <h2>Trail-система (1:1 с оригиналом):</h2>
 * <ul>
 *   <li>Каждый тик добавляет {@link FireFlyTrail}(prevPos, curPos, trailLength)</li>
 *   <li>Trail живёт trailLength тиков, alpha = ticks/maxLifetime (fade-out)</li>
 *   <li>Рендер: per-trail bloom-квад через {@link WorldParticleBatchRenderer#queueFireflyTrail}</li>
 * </ul>
 *
 * <h2>Физика (1:1 с оригиналом):</h2>
 * <ul>
 *   <li>Начальный импульс: motionX/Z ∈ [-0.2, 0.2], motionY ∈ [-0.1, 0.1]</li>
 *   <li>Случайное блуждание ±0.01 per tick для X/Z, ±0.005 для Y</li>
 *   <li>Затухание: motionX/Y/Z *= 0.99 per tick</li>
 *   <li>Clamp: |motionX/Z| ≤ 0.3, |motionY| ≤ 0.15</li>
 * </ul>
 *
 * @author Kuruma (порт из оригинала)
 * @since 4.0.0
 */
package Holo.Project.rendering.particle;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;

public final class FireFlyParticle {

    // ═══════════════════════════════════════════════════════════════════════════════
    // POSITION (current + previous for per-trail interpolation)
    // ═══════════════════════════════════════════════════════════════════════════════

    private float x, y, z;
    private float px, py, pz;

    // ═══════════════════════════════════════════════════════════════════════════════
    // MOTION (random-walk physics)
    // ═══════════════════════════════════════════════════════════════════════════════

    private float motionX, motionY, motionZ;

    // ═══════════════════════════════════════════════════════════════════════════════
    // LIFECYCLE
    // ═══════════════════════════════════════════════════════════════════════════════

    private int age;
    private final int maxAge;
    private boolean visible = true;

    // ═══════════════════════════════════════════════════════════════════════════════
    // VISUAL
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Базовый RGB цвет (alpha вычисляется из age/maxAge при рендере). */
    private final int baseColor;
    /** Размер bloom-квада на каждом trail-сегменте. */
    private final float size;
    /** Максимальная длина trail в тиках (= fireflyTrailLength setting). */
    private final int trailLength;

    // ═══════════════════════════════════════════════════════════════════════════════
    // TRAIL SEGMENTS
    // ═══════════════════════════════════════════════════════════════════════════════

    private final List<FireFlyTrail> trails = new ArrayList<>();

    // ═══════════════════════════════════════════════════════════════════════════════
    // CONSTRUCTOR (1:1 с оригинальным FireFlyParticle constructor)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Создаёт FireFlyParticle.
     *
     * @param x           мировая координата X
     * @param y           мировая координата Y
     * @param z           мировая координата Z
     * @param baseColor   RGB цвет (alpha = 0xFF задаётся при рендере)
     * @param size        размер bloom-квада (= fireflyScale setting)
     * @param trailLength длина trail в тиках (= fireflyTrailLength setting)
     */
    public FireFlyParticle(float x, float y, float z, int baseColor, float size, int trailLength) {
        this.x = x; this.px = x;
        this.y = y; this.py = y;
        this.z = z; this.pz = z;
        this.baseColor   = baseColor;
        this.size        = size;
        this.trailLength = trailLength;

        ThreadLocalRandom r = ThreadLocalRandom.current();
        this.age    = r.nextInt(100, 301);
        this.maxAge = this.age;

        // 1:1: случайный начальный импульс
        this.motionX = (float)(r.nextDouble() * 0.4 - 0.2);   // [-0.2, 0.2]
        this.motionY = (float)(r.nextDouble() * 0.2 - 0.1);   // [-0.1, 0.1]
        this.motionZ = (float)(r.nextDouble() * 0.4 - 0.2);   // [-0.2, 0.2]
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // TICK (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Обновляет физику, trail и lifecycle.
     *
     * <p>1:1: {@code FireFlyParticle.tick(Predicate&lt;FireFlyParticle&gt; visibilityChecker)}.</p>
     *
     * @param visibilityChecker предикат видимости (false → ускоренное старение)
     * @return {@code true} если частицу нужно удалить (age &lt; 0)
     */
    public boolean tick(Predicate<FireFlyParticle> visibilityChecker) {
        visible = visibilityChecker.test(this);

        // 1. Обновляем trail-сегменты (каждый сегмент декрементирует ticks)
        trails.removeIf(FireFlyTrail::update);

        // 2. Сохраняем предыдущую позицию для нового trail-сегмента
        px = x; py = y; pz = z;

        // 3. Применяем движение
        x += motionX;
        y += motionY;
        z += motionZ;

        // 4. Добавляем trail-сегмент (если пул не переполнен)
        if (trails.size() < trailLength) {
            trails.add(new FireFlyTrail(px, py, pz, x, y, z, trailLength));
        }

        // 5. Затухание импульса (1:1: *= 0.99)
        motionX *= 0.99F;
        motionY *= 0.99F;
        motionZ *= 0.99F;

        // 6. Случайное блуждание (1:1: небольшой random drift)
        ThreadLocalRandom r = ThreadLocalRandom.current();
        motionX += (float)(r.nextDouble() * 0.02 - 0.01);
        motionY += (float)(r.nextDouble() * 0.01 - 0.005);
        motionZ += (float)(r.nextDouble() * 0.02 - 0.01);

        // 7. Ограничение скорости (clamp)
        final float maxH = 0.3F;
        final float maxV = 0.15F;
        if (motionX >  maxH) motionX =  maxH;
        if (motionX < -maxH) motionX = -maxH;
        if (motionY >  maxV) motionY =  maxV;
        if (motionY < -maxV) motionY = -maxV;
        if (motionZ >  maxH) motionZ =  maxH;
        if (motionZ < -maxH) motionZ = -maxH;

        // 8. Старение (быстрее при невидимости)
        age -= visible ? 1 : 2;

        return age < 0;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // RENDER (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Рендерит все trail-сегменты через {@link WorldParticleBatchRenderer#queueFireflyTrail}.
     *
     * <p>1:1: {@code FireFlyParticle.render(MatrixStack)} из оригинала.
     * Каждый trail-сегмент — отдельный bloom-квад с camera-billboard transform.</p>
     *
     * @param ignoredStack мировой MatrixStack (не используется — создаём fresh MatrixStack, как в WorldParticle)
     * @param tickDelta    интерполяция тика
     */
    public void render(MatrixStack ignoredStack, float tickDelta) {
        if (!visible || trails.isEmpty()) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        Camera camera = mc.getEntityRenderDispatcher().camera;

        float camPitch = camera.getPitch();
        float camYaw   = camera.getYaw();
        float camX     = (float) camera.getPos().x;
        float camY     = (float) camera.getPos().y;
        float camZ     = (float) camera.getPos().z;

        // Общая alpha по возрасту (1:1: overallAlpha = age / maxAge)
        float overallAlpha = maxAge > 0 ? (float) age / maxAge : 0f;
        if (overallAlpha <= 0f) return;

        int baseR = (baseColor >> 16) & 0xFF;
        int baseG = (baseColor >>  8) & 0xFF;
        int baseB =  baseColor        & 0xFF;

        for (FireFlyTrail trail : trails) {
            // Интерполированная позиция trail-сегмента (lerp внутри одного тика)
            float lx = trail.interpolateX(tickDelta) - camX;
            float ly = trail.interpolateY(tickDelta) - camY;
            float lz = trail.interpolateZ(tickDelta) - camZ;

            // Trail animation: ticks/maxLifetime (0.0 = умер, 1.0 = только создан)
            float trailAnim = trail.animation(tickDelta);
            float combinedAlpha = overallAlpha * trailAnim;
            if (combinedAlpha <= 0.0F) continue;

            // Размер квада убывает по мере старения сегмента
            float trailSize = size * trailAnim;
            if (trailSize <= 0.001F) continue;

            int a = (int)(255 * combinedAlpha);
            int colorArgb = (a << 24) | (baseR << 16) | (baseG << 8) | baseB;

            // ── FRESH MatrixStack (1:1 паттерн WorldParticle) ────────────────────
            MatrixStack matrices = new MatrixStack();
            matrices.push();

            // Camera orientation (align axes with view)
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(camPitch));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(camYaw + 180.0F));

            // Translate to trail segment position (camera-relative)
            matrices.translate(lx, ly, lz);

            // Scale (1:1: renderScale = 0.07F, как у обычных WorldParticle)
            final float RENDER_SCALE = 0.07F;
            matrices.scale(RENDER_SCALE, RENDER_SCALE, RENDER_SCALE);

            // Billboard: face camera
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-camYaw));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(camPitch));

            // Pivot + no rotation for firefly trail (1:1: без Z-spin)
            matrices.translate(trailSize / 2f, trailSize / 2f, trailSize / 2f);
            matrices.translate(-trailSize / 2f, -trailSize / 2f, -trailSize / 2f);

            WorldParticleBatchRenderer.queueFireflyTrail(
                matrices.peek().getPositionMatrix(), trailSize, colorArgb
            );

            matrices.pop();
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // ACCESSORS
    // ═══════════════════════════════════════════════════════════════════════════════

    public boolean isVisible() { return visible; }
    public float   getX()     { return x; }
    public float   getY()     { return y; }
    public float   getZ()     { return z; }

    // ═══════════════════════════════════════════════════════════════════════════════
    // FireFlyTrail (1:1 с оригинальным inner class)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Один сегмент trail-следа светлячка.
     *
     * <p>1:1: {@code FireFlyParticle.FireFlyTrail} из оригинала.
     * Хранит фиксированные prev/cur позиции (позиция частицы за одну тик-дельту)
     * и декрементирует {@code ticks} для fade-анимации.</p>
     */
    static final class FireFlyTrail {

        /** Позиция частицы в начале тика (для lerp при рендере). */
        private final float prevX, prevY, prevZ;
        /** Позиция частицы в конце тика (для lerp при рендере). */
        private final float curX, curY, curZ;

        /** Текущий счётчик тиков жизни (убывает до 0). */
        private int ticks;
        /** Предыдущий счётчик тиков (для smooth alpha lerp). */
        private int prevTicks;
        /** Максимальное время жизни (= trailLength setting). */
        private final int maxLifetime;

        /**
         * Создаёт trail-сегмент.
         *
         * @param prevX       X до движения в этом тике
         * @param prevY       Y до движения в этом тике
         * @param prevZ       Z до движения в этом тике
         * @param curX        X после движения в этом тике
         * @param curY        Y после движения в этом тике
         * @param curZ        Z после движения в этом тике
         * @param maxLifetime время жизни сегмента в тиках
         */
        FireFlyTrail(float prevX, float prevY, float prevZ,
                     float curX,  float curY,  float curZ,
                     int maxLifetime) {
            this.prevX       = prevX; this.prevY = prevY; this.prevZ = prevZ;
            this.curX        = curX;  this.curY  = curY;  this.curZ  = curZ;
            this.maxLifetime = maxLifetime;
            this.ticks       = maxLifetime;
            this.prevTicks   = maxLifetime;
        }

        /** Интерполированная X-позиция сегмента (lerp за один тик). */
        float interpolateX(float pt) { return prevX + (curX - prevX) * pt; }
        /** Интерполированная Y-позиция сегмента. */
        float interpolateY(float pt) { return prevY + (curY - prevY) * pt; }
        /** Интерполированная Z-позиция сегмента. */
        float interpolateZ(float pt) { return prevZ + (curZ - prevZ) * pt; }

        /**
         * Анимационная фаза [0.0, 1.0]: 1.0 = только создан, 0.0 = умирает.
         * Используется для alpha fade и размера bloom-квада.
         */
        float animation(float pt) {
            float lerped = prevTicks + (ticks - prevTicks) * pt;
            return maxLifetime > 0 ? Math.max(0f, lerped / maxLifetime) : 0f;
        }

        /**
         * Обновляет счётчик тика.
         *
         * @return {@code true} если сегмент истёк (ticks &lt; 0)
         */
        boolean update() {
            prevTicks = ticks;
            ticks--;
            return ticks < 0;
        }
    }
}
