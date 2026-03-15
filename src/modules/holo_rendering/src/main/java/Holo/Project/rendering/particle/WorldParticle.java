/**
 * WorldParticle — конкретная 3D-частица в мировом пространстве.
 *
 * <p>Порт {@code padej.holo.implement.features.modules.particles.types.WorldParticle}
 * из оригинала. Расширяет {@link AbstractWorldParticle} и реализует billboard-рендер
 * через {@link WorldParticleBatchRenderer}.</p>
 *
 * <h2>Рендер-пайплайн (1:1 с оригиналом):</h2>
 * <ol>
 *   <li>Вычисляем интерполированную позицию (lerp(prev,cur,tickDelta))</li>
 *   <li>Создаём свежий MatrixStack (по образцу HitBubblesFeature)</li>
 *   <li>Применяем camera pitch+yaw → поворачиваем оси в мировое пространство</li>
 *   <li>translate(relX, relY, relZ) → позиционируем частицу</li>
 *   <li>scale(renderScale) → масштаб</li>
 *   <li>pivot → Z-rotation → un-pivot → очередь в BatchRenderer</li>
 * </ol>
 *
 * <h2>Типы режимов:</h2>
 * <ul>
 *   <li><b>Textured</b> (Stars, Hearts, Bloom, Glyph, Blink и т.д.) — текстурный квад, аддитивный blend</li>
 *   <li><b>Cube</b> — bloom-подложка + wireframe куб с Y/X-вращением</li>
 *   <li><b>Pyramid</b> — bloom-подложка + wireframe тетраэдр</li>
 *   <li><b>Text</b> — health delta текст через textRenderer</li>
 *   <li><b>Network</b> — текстурный квад + сетевые связи (через HitParticlesFeature)</li>
 * </ul>
 *
 * <h2>Масштаб (1:1 с оригиналом):</h2>
 * <pre>
 *   renderScale = "Text".equals(mode) ? 0.025F * scale : 0.07F
 * </pre>
 *
 * @author Kuruma (порт из оригинала)
 * @since 4.0.0
 */
package Holo.Project.rendering.particle;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

import java.awt.Color;

public final class WorldParticle extends AbstractWorldParticle {

    // ═══════════════════════════════════════════════════════════════════════════════
    // FIELDS (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Режим частицы: "Stars", "Glyph", "Cube", "Text", "Network" и т.д. */
    private final String particleMode;

    /**
     * Имя текстуры глифа (только для режимов Glyph и Things).
     * Для остальных режимов = null.
     */
    @Nullable
    private final String glyphTexture;

    /** Дельта здоровья (для режима "Text"): положительная = лечение, отрицательная = урон. */
    private final float health;

    /** Провайдер цвета и настроек (HitParticlesFeature). */
    private final WorldParticleModule module;

    /** Текстура для рендера (null для Cube/Pyramid/Text). */
    @Nullable
    private final Identifier texture;

    // ═══════════════════════════════════════════════════════════════════════════════
    // CONSTRUCTOR
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Создаёт WorldParticle.
     *
     * <p>1:1: {@code WorldParticle(x,y,z,color,rotAngle,rotSpeed,health,mode,physics,
     * glyphTexture,lifeTime,scale,speed,module)} из оригинала.</p>
     *
     * @param x            мировая координата X
     * @param y            мировая координата Y
     * @param z            мировая координата Z
     * @param color        базовый цвет
     * @param rotationAngle начальный угол вращения (degrees)
     * @param rotationSpeed скорость вращения (degrees/tick)
     * @param health       дельта здоровья (для Text режима)
     * @param mode         строка режима: "Stars", "Glyph", "Cube", "Network" и т.д.
     * @param physics      физический режим: "Fall", "Fly", "Emerge"
     * @param glyphTexture имя файла глифа (без пути), null для не-Glyph режимов
     * @param lifeTime     время жизни в секундах
     * @param scale        масштаб (1..10)
     * @param speed        начальная скорость движения
     * @param module       провайдер цвета
     * @param texture      идентификатор текстуры (null для Cube/Pyramid/Text)
     */
    public WorldParticle(
            float x, float y, float z,
            Color color,
            float rotationAngle, float rotationSpeed,
            float health,
            String mode, String physics,
            @Nullable String glyphTexture,
            float lifeTime, float scale, float speed,
            WorldParticleModule module,
            @Nullable Identifier texture
    ) {
        super(
            x, y, z, color, rotationAngle, rotationSpeed,
            lifeTime, scale, physics,
            // enableCollision: 1:1: !mode.equals("Network") — Network не коллайдирует
            !"Network".equals(mode)
        );
        this.particleMode = mode;
        this.glyphTexture = glyphTexture;
        this.health = health;
        this.module = module;
        this.texture = texture;

        // Инициализируем физику с заданной скоростью
        this.initMotion(speed);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // RENDER (1:1 с WorldParticle.render() оригинала)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Рендерит частицу в очереди WorldParticleBatchRenderer.
     *
     * <p>Структура трансформ-цепи полностью 1:1 с оригиналом, адаптированной
     * под RECODE-паттерн (fresh MatrixStack + camera rotation).</p>
     */
    @Override
    public void render(MatrixStack ignoredStack, long currentTime, float tickDelta) {
        MinecraftClient mc = MinecraftClient.getInstance();
        Camera camera = mc.getEntityRenderDispatcher().camera;

        float lerpX = (float) lerp(px, x, tickDelta);
        float lerpY = (float) lerp(py, y, tickDelta);
        float lerpZ = (float) lerp(pz, z, tickDelta);

        // Camera-relative position (как в HitBubblesFeature: subtract cam.getPos())
        float relX = lerpX - (float) camera.getPos().x;
        float relY = lerpY - (float) camera.getPos().y;
        float relZ = lerpZ - (float) camera.getPos().z;

        float camPitch = camera.getPitch();
        float camYaw   = camera.getYaw();

        // 1:1: renderScale = "Text".equals(mode) ? 0.025F * size : 0.07F
        float renderScale = "Text".equals(particleMode) ? 0.025F * scale : 0.07F;
        float alpha = cachedAlpha;

        // 1:1: interpolated rotation angle
        float lerpedAngle = (float) lerp(prevRotationAngle, rotationAngle, tickDelta);

        // ── FRESH MatrixStack (RECODE паттерн — как HitBubblesFeature) ────────────
        MatrixStack matrices = new MatrixStack();
        matrices.push();

        // Camera orientation transform (align axes with camera view)
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(camPitch));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(camYaw + 180.0F));

        // Translate to particle world position (relative to camera)
        matrices.translate(relX, relY, relZ);

        // Scale
        matrices.scale(renderScale, renderScale, renderScale);

        // ── BILLBOARD: face camera ────────────────────────────────────────────────
        // 1:1 с оригиналом: multiply(Y, -yaw) then multiply(X, pitch)
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-camYaw));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(camPitch));

        // ── PIVOT + ROTATION ──────────────────────────────────────────────────────
        // 1:1: translate(size/2, size/2, size/2) for pivot
        matrices.translate(scale / 2f, scale / 2f, scale / 2f);

        boolean isZAxisLocked = "Text".equals(particleMode) || "Flame".equals(particleMode);
        if (isZAxisLocked) {
            // 1:1: Text/Flame → flip 180° on Z
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(180.0F));
        } else if (!"Cube".equals(particleMode)) {
            // 1:1: standard Z-spin
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(lerpedAngle));
        }

        // ── DISPATCH BY MODE ──────────────────────────────────────────────────────
        if (!"Cube".equals(particleMode) && !"Pyramid".equals(particleMode)) {
            // 1:1: translate(-size/2, -size/2, -size/2) → position quad at corner
            matrices.translate(-scale / 2f, -scale / 2f, -scale / 2f);
            renderTexturedOrText(matrices, alpha, lerpedAngle);
        } else if ("Cube".equals(particleMode)) {
            renderCube(matrices, alpha, lerpedAngle);
        } else {
            renderPyramid(matrices, alpha, lerpedAngle);
        }

        matrices.pop();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // MODE DISPATCHERS (1:1 с ParticleRenderer.render)
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Рендер текстурных режимов и "Text". 1:1: {@code ParticleRenderer.render()} dispatch. */
    private void renderTexturedOrText(MatrixStack matrices, float alpha, float lerpedAngle) {
        Matrix4f mat = matrices.peek().getPositionMatrix();

        switch (particleMode) {
            case "Text" -> {
                // 1:1: TextRenderer рендер health delta
                String text = String.format("%.1f", health);
                boolean isHeal = health > 0f;
                int baseColor = isHeal ? module.getHealColor() : module.getDamageColor();
                int colorWithAlpha = replAlpha(baseColor, (int)(((baseColor >> 24) & 0xFF) * alpha));
                WorldParticleBatchRenderer.queueTextParticle(new Matrix4f(mat), text, colorWithAlpha);
            }
            case "Network" -> {
                // Network: обычный текстурный квад, связи рендерятся отдельно
                if (texture != null) queueTextured(new Matrix4f(mat), texture, alpha);
            }
            default -> {
                if (texture != null) queueTextured(new Matrix4f(mat), texture, alpha);
            }
        }
    }

    /** 1:1: {@code ParticleRenderer.drawCubeBloom + render("Cube")} */
    private void renderCube(MatrixStack matrices, float alpha, float lerpedAngle) {
        // Bloom background (centered, scaled x5)
        matrices.push();
        float bloomSize = scale * 5f;
        matrices.translate(-bloomSize / 2f, -bloomSize / 2f, 0f);
        queueBloom(matrices.peek().getPositionMatrix(), bloomSize, alpha);
        matrices.pop();

        // Cube wireframe: extra Y+X rotation
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(lerpedAngle));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(lerpedAngle * 0.7F));
        queueWireframeCube(matrices.peek().getPositionMatrix(), alpha);
    }

    /** 1:1: {@code ParticleRenderer.drawPyramidBloom + render("Pyramid")} */
    private void renderPyramid(MatrixStack matrices, float alpha, float lerpedAngle) {
        // Bloom background
        matrices.push();
        float bloomSize = scale * 5f;
        matrices.translate(-bloomSize / 2f, -bloomSize / 2f, 0f);
        queueBloom(matrices.peek().getPositionMatrix(), bloomSize, alpha);
        matrices.pop();

        // Pyramid wireframe: extra Y rotation
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(lerpedAngle));
        queueWireframePyramid(matrices.peek().getPositionMatrix(), alpha);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // QUEUE HELPERS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Очередь текстурного квада.
     * 1:1: {@code ParticleRenderer.queueTexturedParticle()} цветовая логика.
     */
    private void queueTextured(Matrix4f mat, Identifier tex, float alpha) {
        if ("Sync".equals(module.getColorMode())) {
            int c = multAlpha(module.getSyncColor(), alpha);
            WorldParticleBatchRenderer.queueTexturedParticle(mat, tex, scale, alpha, c, false, null);
        } else {
            int[] colors = module.getCustomColors();
            if (colors != null && colors.length > 0) {
                if ("Vertex".equals(module.getColorAnimation())) {
                    WorldParticleBatchRenderer.queueTexturedParticle(mat, tex, scale, alpha, 0, true, colors);
                } else {
                    int c = ParticleColorUtil.getWaveColor(colors, alpha, colorOffset);
                    WorldParticleBatchRenderer.queueTexturedParticle(mat, tex, scale, alpha, c, false, null);
                }
            } else {
                WorldParticleBatchRenderer.queueTexturedParticle(mat, tex, scale, alpha, multAlpha(0xFFFFFFFF, alpha), false, null);
            }
        }
    }

    /**
     * Очередь bloom квада.
     * 1:1: {@code ParticleRenderer.queueBloomEffect()}.
     */
    private void queueBloom(Matrix4f mat, float bloomSize, float alpha) {
        if ("Custom".equals(module.getColorMode())) {
            int[] colors = module.getCustomColors();
            if (colors != null && colors.length > 0 && "Vertex".equals(module.getColorAnimation())) {
                WorldParticleBatchRenderer.queueBloomParticle(mat, bloomSize, alpha, 0, true, colors, colorOffset);
                return;
            }
        }
        // Sync or no-custom: single color bloom
        int base = "Sync".equals(module.getColorMode()) ? module.getSyncColor() : 0xFFFFFFFF;
        int c = multAlpha(base, alpha);
        WorldParticleBatchRenderer.queueBloomParticle(mat, bloomSize, alpha, c, false, null, colorOffset);
    }

    /** Очередь wireframe куба с цветом по color-mode. */
    private void queueWireframeCube(Matrix4f mat, float alpha) {
        int c = getWireframeColor(alpha);
        WorldParticleBatchRenderer.queueCubeParticle(mat, scale, alpha, c);
    }

    /** Очередь wireframe пирамиды. */
    private void queueWireframePyramid(Matrix4f mat, float alpha) {
        int c = getWireframeColor(alpha);
        WorldParticleBatchRenderer.queuePyramidParticle(mat, scale, alpha, c);
    }

    /** Вычисляет цвет wireframe по текущему color-mode. 1:1: {@code ParticleRenderer.getColor()}. */
    private int getWireframeColor(float alpha) {
        if ("Sync".equals(module.getColorMode())) {
            return multAlpha(module.getSyncColor(), alpha);
        } else {
            int[] colors = module.getCustomColors();
            if (colors != null && colors.length > 0) {
                return "Wave".equals(module.getColorAnimation())
                    ? ParticleColorUtil.getWaveColor(colors, alpha, colorOffset)
                    : ParticleColorUtil.getVertexGradientColor(colorOffset, colors, alpha);
            }
            return multAlpha(0xFFFFFFFF, alpha);
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // ACCESSORS (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════════════════════

    public String getParticleMode() { return particleMode; }

    public float getHealth() { return health; }

    // ═══════════════════════════════════════════════════════════════════════════════
    // STATIC COLOR UTILS (private inline)
    // ═══════════════════════════════════════════════════════════════════════════════

    private static int multAlpha(int color, float alpha) {
        int a = (int)(((color >> 24) & 0xFF) * alpha);
        return (color & 0x00FFFFFF) | (a << 24);
    }

    private static int replAlpha(int color, int alpha) {
        return (color & 0x00FFFFFF) | ((alpha & 0xFF) << 24);
    }
}
