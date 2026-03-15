/**
 * WorldParticleBatchRenderer — батчевый рендерер 3D-частиц в мировом пространстве.
 *
 * <p>Порт {@code padej.holo.implement.features.modules.particles.render.ParticleBatchRenderer}
 * из оригинала. Рендерит 5 типов данных:</p>
 * <ul>
 *   <li><b>BLOOM</b> — аддитивный блеск (bloom_small.png), рендерится первым</li>
 *   <li><b>TEXTURED</b> — текстурные квады (star, heart, glyph и т.д.), аддитивный blend</li>
 *   <li><b>CUBE</b> — проволочный куб (DEBUG_LINES)</li>
 *   <li><b>PYRAMID</b> — проволочная пирамида (DEBUG_LINES)</li>
 *   <li><b>TEXT</b> — текст (health delta), через MinecraftClient.textRenderer</li>
 * </ul>
 *
 * <h2>Жизненный цикл:</h2>
 * <pre>
 *   WorldParticle.render() → queue*(...)  → данные в очередях
 *   Render3DUtil.onWorldRender() → renderBatches() → flush all
 * </pre>
 *
 * <h2>GL-состояния (1:1 с оригиналом):</h2>
 * <ul>
 *   <li>BLOOM/TEXTURED: blendFunc(SRC_ALPHA, ONE), depthMask(false), depthTest(true)</li>
 *   <li>CUBE/PYRAMID: defaultBlendFunc, depthTest(true)</li>
 * </ul>
 *
 * <h2>Оптимизации:</h2>
 * <ul>
 *   <li>Matrix pool (256 pre-allocated Matrix4f) → zero allocation per particle</li>
 *   <li>TEXTURED grouped by texture ID → batched by texture</li>
 * </ul>
 *
 * @author Kuruma (порт из оригинала)
 * @since 4.0.0
 */
package Holo.Project.rendering.particle;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;

public final class WorldParticleBatchRenderer {

    // ═══════════════════════════════════════════════════════════════════════════════
    // MATRIX POOL (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════════════════════

    private static final int POOL_SIZE = 512;
    private static final Queue<Matrix4f> MATRIX_POOL = new ArrayBlockingQueue<>(POOL_SIZE);

    static {
        for (int i = 0; i < POOL_SIZE; i++) {
            MATRIX_POOL.offer(new Matrix4f());
        }
    }

    private static Matrix4f acquireMatrix(Matrix4f source) {
        Matrix4f m = MATRIX_POOL.poll();
        if (m == null) m = new Matrix4f();
        return m.set(source);
    }

    private static void releaseMatrix(Matrix4f m) {
        if (MATRIX_POOL.size() < POOL_SIZE) {
            MATRIX_POOL.offer(m);
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // QUEUES
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Текстурные квады: аддитивный blend, группируются по текстуре. */
    private static final ConcurrentLinkedQueue<TexturedData> TEXTURED = new ConcurrentLinkedQueue<>();

    /** Bloom-квады (bloom_small.png): аддитивный blend. */
    private static final ConcurrentLinkedQueue<BloomData> BLOOM = new ConcurrentLinkedQueue<>();

    /** Wireframe куб (DEBUG_LINES). */
    private static final ConcurrentLinkedQueue<WireframeData> CUBE = new ConcurrentLinkedQueue<>();

    /** Wireframe пирамида (DEBUG_LINES). */
    private static final ConcurrentLinkedQueue<WireframeData> PYRAMID = new ConcurrentLinkedQueue<>();

    /** Текстовые частицы (health delta). */
    private static final ConcurrentLinkedQueue<TextData> TEXT = new ConcurrentLinkedQueue<>();

    // Grouping maps (переиспользуются, очищаются перед каждым рендером)
    private static final Map<Identifier, List<TexturedData>> TEXTURE_GROUPS = new HashMap<>();

    // ═══════════════════════════════════════════════════════════════════════════════
    // ENQUEUE API (вызывается из WorldParticle.render())
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Добавляет текстурный квад в очередь.
     *
     * <p>1:1: {@code ParticleBatchRenderer.queueTexturedParticle(matrices, texture, size, alpha,
     * color, useVertexGradient, gradientColors, module)}.</p>
     *
     * @param matrix            снимок Matrix4f (копируется внутри)
     * @param texture           идентификатор текстуры (holo_core namespace)
     * @param size              размер квада
     * @param alpha             прозрачность 0.0..1.0
     * @param color             base ARGB цвет (для wave режима)
     * @param useVertexGradient true = использовать per-vertex цвета
     * @param gradientColors    массив цветов для vertex gradient (null если wave/single)
     */
    public static void queueTexturedParticle(
            Matrix4f matrix, Identifier texture,
            float size, float alpha,
            int color, boolean useVertexGradient, int[] gradientColors
    ) {
        TEXTURED.add(new TexturedData(
                acquireMatrix(matrix), texture, size, alpha, color, useVertexGradient, gradientColors
        ));
    }

    /**
     * Добавляет bloom-квад в очередь.
     *
     * <p>1:1: {@code ParticleBatchRenderer.queueBloomParticle(matrices, size, alpha,
     * useVertexGradient, gradientColors, module, colorOffset)}.</p>
     */
    public static void queueBloomParticle(
            Matrix4f matrix,
            float size, float alpha,
            int color, boolean useVertexGradient, int[] gradientColors, int colorOffset
    ) {
        BLOOM.add(new BloomData(
                acquireMatrix(matrix), size, alpha, color, useVertexGradient, gradientColors, colorOffset
        ));
    }

    /**
     * Добавляет wireframe куб в очередь.
     *
     * <p>1:1: {@code ParticleBatchRenderer.queueCubeParticle(matrices, size, alpha, color)}.</p>
     */
    public static void queueCubeParticle(Matrix4f matrix, float size, float alpha, int color) {
        CUBE.add(new WireframeData(acquireMatrix(matrix), size, alpha, color));
    }

    /**
     * Добавляет wireframe пирамиду в очередь.
     *
     * <p>1:1: {@code ParticleBatchRenderer.queuePyramidParticle(matrices, size, alpha, color)}.</p>
     */
    public static void queuePyramidParticle(Matrix4f matrix, float size, float alpha, int color) {
        PYRAMID.add(new WireframeData(acquireMatrix(matrix), size, alpha, color));
    }

    /**
     * Добавляет текстовую частицу в очередь.
     *
     * <p>1:1: {@code ParticleBatchRenderer.queueTextParticle(matrices, text, color)}.</p>
     */
    public static void queueTextParticle(Matrix4f matrix, String text, int color) {
        TEXT.add(new TextData(acquireMatrix(matrix), text, color));
    }

    /**
     * Добавляет trail-квад светлячка в BLOOM очередь.
     *
     * <p>1:1: {@code ParticleBatchRenderer.queueFireflyTrail(matrix, size, colorArgb)} из оригинала.
     * Firefly trail рендерится через BLOOM очередь — аддитивный blend, bloom_small.png текстура.</p>
     *
     * @param matrix    снимок Matrix4f (копируется внутри)
     * @param size      размер квада trail-сегмента
     * @param colorArgb ARGB цвет (alpha уже закодирован в старший байт)
     */
    public static void queueFireflyTrail(Matrix4f matrix, float size, int colorArgb) {
        BLOOM.add(new BloomData(acquireMatrix(matrix), size, 1.0f, colorArgb, false, null, 0));
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // RENDER DISPATCH (вызывается из Render3DUtil.onWorldRender())
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Рендерит все накопленные батчи.
     *
     * <p>1:1: {@code ParticleBatchRenderer.renderBatches()} из оригинала.
     * Порядок: BLOOM → TEXTURED → CUBE → PYRAMID → TEXT.</p>
     *
     * <p>Должен вызываться из render-потока (после WorldRenderEvent).</p>
     */
    public static void renderBatches() {
        if (!BLOOM.isEmpty())    renderBloomBatch();
        if (!TEXTURED.isEmpty()) renderTexturedBatch();
        if (!CUBE.isEmpty())     renderCubeBatch();
        if (!PYRAMID.isEmpty())  renderPyramidBatch();
        if (!TEXT.isEmpty())     renderTextBatch();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // BATCH RENDER IMPL
    // ═══════════════════════════════════════════════════════════════════════════════

    /** 1:1: {@code ParticleBatchRenderer.renderBloomBatch()} */
    private static void renderBloomBatch() {
        RenderSystem.enableDepthTest();
        RenderSystem.enableBlend();
        RenderSystem.depthMask(false);
        RenderSystem.blendFunc(GlStateManager.SrcFactor.SRC_ALPHA, GlStateManager.DstFactor.ONE);
        RenderSystem.setShaderTexture(0, BLOOM_TEXTURE);
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);

        BufferBuilder buf = Tessellator.getInstance()
                .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

        while (!BLOOM.isEmpty()) {
            BloomData d = BLOOM.poll();
            if (d == null) continue;

            if (d.useVertexGradient && d.gradientColors != null) {
                int col1 = ParticleColorUtil.getVertexGradientColor(d.colorOffset,       d.gradientColors, d.alpha);
                int col2 = ParticleColorUtil.getVertexGradientColor(d.colorOffset + 90,  d.gradientColors, d.alpha);
                int col3 = ParticleColorUtil.getVertexGradientColor(d.colorOffset + 180, d.gradientColors, d.alpha);
                int col4 = ParticleColorUtil.getVertexGradientColor(d.colorOffset + 270, d.gradientColors, d.alpha);
                quadTexture(buf, d.matrix, d.size, col1, col2, col3, col4);
            } else {
                quadTexture(buf, d.matrix, d.size, d.color, d.color, d.color, d.color);
            }
            releaseMatrix(d.matrix);
        }

        BufferRenderer.drawWithGlobalProgram(buf.end());
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
        RenderSystem.depthMask(true);
        RenderSystem.disableBlend();
        RenderSystem.disableDepthTest();
    }

    /** 1:1: {@code ParticleBatchRenderer.renderTexturedBatch()} */
    private static void renderTexturedBatch() {
        RenderSystem.enableDepthTest();
        RenderSystem.enableBlend();
        RenderSystem.depthMask(false);
        RenderSystem.blendFunc(GlStateManager.SrcFactor.SRC_ALPHA, GlStateManager.DstFactor.ONE);
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);

        TEXTURE_GROUPS.clear();
        while (!TEXTURED.isEmpty()) {
            TexturedData d = TEXTURED.poll();
            if (d == null) continue;
            TEXTURE_GROUPS.computeIfAbsent(d.texture, k -> new ArrayList<>()).add(d);
        }

        TEXTURE_GROUPS.forEach((texture, list) -> {
            RenderSystem.setShaderTexture(0, texture);
            BufferBuilder buf = Tessellator.getInstance()
                    .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

            for (TexturedData d : list) {
                if (d.useVertexGradient && d.gradientColors != null) {
                    int c1 = ParticleColorUtil.getVertexGradientColor(0,   d.gradientColors, d.alpha);
                    int c2 = ParticleColorUtil.getVertexGradientColor(90,  d.gradientColors, d.alpha);
                    int c3 = ParticleColorUtil.getVertexGradientColor(180, d.gradientColors, d.alpha);
                    int c4 = ParticleColorUtil.getVertexGradientColor(270, d.gradientColors, d.alpha);
                    quadTexture(buf, d.matrix, d.size, c1, c2, c3, c4);
                } else {
                    quadTexture(buf, d.matrix, d.size, d.color, d.color, d.color, d.color);
                }
                releaseMatrix(d.matrix);
            }

            BufferRenderer.drawWithGlobalProgram(buf.end());
        });

        TEXTURE_GROUPS.clear();
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
        RenderSystem.depthMask(true);
        RenderSystem.disableBlend();
        RenderSystem.disableDepthTest();
    }

    /** 1:1: {@code ParticleBatchRenderer.renderCubeBatch()} — точные координаты куба, 32 вершины. */
    private static void renderCubeBatch() {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.enableDepthTest();

        BufferBuilder buf = Tessellator.getInstance()
                .begin(VertexFormat.DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);

        while (!CUBE.isEmpty()) {
            WireframeData d = CUBE.poll();
            if (d == null) continue;
            float r = ((d.color >> 16) & 0xFF) / 255f;
            float g = ((d.color >>  8) & 0xFF) / 255f;
            float b = ( d.color        & 0xFF) / 255f;
            float a = ((d.color >> 24) & 0xFF) / 255f;
            float h = d.size / 2f;
            // Bottom face edges
            buf.vertex(d.matrix, -h, -h, -h).color(r, g, b, a);
            buf.vertex(d.matrix,  h, -h, -h).color(r, g, b, a);
            buf.vertex(d.matrix,  h, -h, -h).color(r, g, b, a);
            buf.vertex(d.matrix,  h, -h,  h).color(r, g, b, a);
            buf.vertex(d.matrix,  h, -h,  h).color(r, g, b, a);
            buf.vertex(d.matrix, -h, -h,  h).color(r, g, b, a);
            buf.vertex(d.matrix, -h, -h,  h).color(r, g, b, a);
            buf.vertex(d.matrix, -h, -h, -h).color(r, g, b, a);
            // Top face edges
            buf.vertex(d.matrix, -h,  h, -h).color(r, g, b, a);
            buf.vertex(d.matrix,  h,  h, -h).color(r, g, b, a);
            buf.vertex(d.matrix,  h,  h, -h).color(r, g, b, a);
            buf.vertex(d.matrix,  h,  h,  h).color(r, g, b, a);
            buf.vertex(d.matrix,  h,  h,  h).color(r, g, b, a);
            buf.vertex(d.matrix, -h,  h,  h).color(r, g, b, a);
            buf.vertex(d.matrix, -h,  h,  h).color(r, g, b, a);
            buf.vertex(d.matrix, -h,  h, -h).color(r, g, b, a);
            // Connecting edges (bottom to top)
            buf.vertex(d.matrix, -h, -h, -h).color(r, g, b, a);
            buf.vertex(d.matrix, -h,  h, -h).color(r, g, b, a);
            buf.vertex(d.matrix,  h, -h, -h).color(r, g, b, a);
            buf.vertex(d.matrix,  h,  h, -h).color(r, g, b, a);
            buf.vertex(d.matrix,  h, -h,  h).color(r, g, b, a);
            buf.vertex(d.matrix,  h,  h,  h).color(r, g, b, a);
            buf.vertex(d.matrix, -h, -h,  h).color(r, g, b, a);
            buf.vertex(d.matrix, -h,  h,  h).color(r, g, b, a);
            // 1:1 extra diagonals (matches original ParticleBatchRenderer)
            buf.vertex(d.matrix, -h, -h, -h).color(r, g, b, a);
            buf.vertex(d.matrix,  h,  h,  h).color(r, g, b, a);
            buf.vertex(d.matrix,  h, -h, -h).color(r, g, b, a);
            buf.vertex(d.matrix, -h,  h,  h).color(r, g, b, a);
            buf.vertex(d.matrix,  h, -h,  h).color(r, g, b, a);
            buf.vertex(d.matrix, -h,  h, -h).color(r, g, b, a);
            buf.vertex(d.matrix, -h, -h,  h).color(r, g, b, a);
            buf.vertex(d.matrix,  h,  h, -h).color(r, g, b, a);
            releaseMatrix(d.matrix);
        }

        BufferRenderer.drawWithGlobalProgram(buf.end());
        RenderSystem.disableBlend();
        RenderSystem.disableDepthTest();
    }

    /** 1:1: {@code ParticleBatchRenderer.renderPyramidBatch()} — тетраэдр, 12 вершин. */
    private static void renderPyramidBatch() {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.enableDepthTest();

        BufferBuilder buf = Tessellator.getInstance()
                .begin(VertexFormat.DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);

        final float SQRT_3 = (float) Math.sqrt(3.0);
        final float SQRT_6 = (float) Math.sqrt(6.0);

        while (!PYRAMID.isEmpty()) {
            WireframeData d = PYRAMID.poll();
            if (d == null) continue;
            float r = ((d.color >> 16) & 0xFF) / 255f;
            float g = ((d.color >>  8) & 0xFF) / 255f;
            float b = ( d.color        & 0xFF) / 255f;
            float a = ((d.color >> 24) & 0xFF) / 255f;
            // 1:1 тетраэдр (те же формулы что в оригинальном ParticleBatchRenderer)
            float v1x =  0f,          v1y = 0f,                       v1z =  d.size * SQRT_6 / 4f;
            float v2x = -d.size/2f,   v2y = -d.size * SQRT_3 / 6f,   v2z = -d.size * SQRT_6 / 12f;
            float v3x =  d.size/2f,   v3y = -d.size * SQRT_3 / 6f,   v3z = -d.size * SQRT_6 / 12f;
            float v4x =  0f,          v4y =  d.size * SQRT_3 / 3f,   v4z = -d.size * SQRT_6 / 12f;
            // Base edges (triangle)
            buf.vertex(d.matrix, v2x, v2y, v2z).color(r, g, b, a);
            buf.vertex(d.matrix, v3x, v3y, v3z).color(r, g, b, a);
            buf.vertex(d.matrix, v3x, v3y, v3z).color(r, g, b, a);
            buf.vertex(d.matrix, v4x, v4y, v4z).color(r, g, b, a);
            buf.vertex(d.matrix, v4x, v4y, v4z).color(r, g, b, a);
            buf.vertex(d.matrix, v2x, v2y, v2z).color(r, g, b, a);
            // Apex edges
            buf.vertex(d.matrix, v1x, v1y, v1z).color(r, g, b, a);
            buf.vertex(d.matrix, v2x, v2y, v2z).color(r, g, b, a);
            buf.vertex(d.matrix, v1x, v1y, v1z).color(r, g, b, a);
            buf.vertex(d.matrix, v3x, v3y, v3z).color(r, g, b, a);
            buf.vertex(d.matrix, v1x, v1y, v1z).color(r, g, b, a);
            buf.vertex(d.matrix, v4x, v4y, v4z).color(r, g, b, a);
            releaseMatrix(d.matrix);
        }

        BufferRenderer.drawWithGlobalProgram(buf.end());
        RenderSystem.disableBlend();
        RenderSystem.disableDepthTest();
    }

    /** 1:1: {@code ParticleBatchRenderer.renderTextBatch()} */
    private static void renderTextBatch() {
        TextRenderer tr = MinecraftClient.getInstance().textRenderer;
        if (tr == null) return;

        while (!TEXT.isEmpty()) {
            TextData d = TEXT.poll();
            if (d == null) continue;
            float textX = -tr.getWidth(d.text) / 2f;
            tr.draw(
                d.text, textX, 0f, d.color, false,
                d.matrix,
                MinecraftClient.getInstance().getBufferBuilders().getEntityVertexConsumers(),
                TextRenderer.TextLayerType.NORMAL,
                0, 15728880
            );
            releaseMatrix(d.matrix);
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // NETWORK LINKS (immediate, not queued)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Рендерит связи между сетевыми частицами.
     *
     * <p>1:1: {@code NetworkRenderer.renderNetworkLinks(...)} из оригинала.</p>
     *
     * <p>Должен вызываться из WorldRenderEvent handler после render всех частиц.</p>
     *
     * @param worldMatrix    матрица мирового пространства (из WorldRenderEvent stack)
     * @param camX           позиция камеры X
     * @param camY           позиция камеры Y
     * @param camZ           позиция камеры Z
     * @param networkParticles список сетевых частиц
     * @param spatialGrid    пространственная сетка для proximity-поиска
     * @param currentTime    текущее время в мс
     * @param maxDist        максимальная дистанция связи
     * @param module         модуль-провайдер цветов
     * @param tickDelta      интерполяция тика
     */
    public static void renderNetworkLinks(
            Matrix4f worldMatrix,
            float camX, float camY, float camZ,
            java.util.List<WorldParticle> networkParticles,
            SpatialGrid3D<WorldParticle> spatialGrid,
            long currentTime,
            float maxDist,
            WorldParticleModule module,
            float tickDelta
    ) {
        if (networkParticles.size() < 2 || spatialGrid == null) return;

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.enableDepthTest();

        BufferBuilder buf = Tessellator.getInstance()
                .begin(VertexFormat.DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);

        int lineCount = 0;
        java.util.Set<Long> processedPairs = new java.util.HashSet<>();

        for (WorldParticle p1 : networkParticles) {
            float lx1 = (float) lerp(p1.getPx(), p1.getX(), tickDelta) - camX;
            float ly1 = (float) lerp(p1.getPy(), p1.getY() + 0.1, tickDelta) - camY;
            float lz1 = (float) lerp(p1.getPz(), p1.getZ(), tickDelta) - camZ;

            float wx1 = lx1 + camX;
            float wy1 = ly1 + camY + 0.1f;
            float wz1 = lz1 + camZ;

            for (SpatialGrid3D.GridEntry<WorldParticle> entry : spatialGrid.queryRadiusWithPositions(wx1, wy1 - 0.1f, wz1, maxDist)) {
                WorldParticle p2 = entry.value();
                if (p1 == p2) continue;

                // Dedup pair using identity hash
                long id1 = System.identityHashCode(p1);
                long id2 = System.identityHashCode(p2);
                long pairKey = (Math.min(id1, id2) << 32) | Math.max(id1, id2);
                if (!processedPairs.add(pairKey)) continue;

                float lx2 = (float) lerp(p2.getPx(), p2.getX(), tickDelta) - camX;
                float ly2 = (float) lerp(p2.getPy(), p2.getY() + 0.1, tickDelta) - camY;
                float lz2 = (float) lerp(p2.getPz(), p2.getZ(), tickDelta) - camZ;

                float dx = lx2 - lx1;
                float dy = ly2 - ly1;
                float dz = lz2 - lz1;
                float dist = (float) Math.sqrt(dx*dx + dy*dy + dz*dz);

                if (dist >= maxDist || dist < 0.01f) continue;

                float lineAlpha = 1f - dist / maxDist;
                float alpha = Math.min(lineAlpha, Math.min(p1.getAlpha(), p2.getAlpha()));

                int color1, color2;
                if ("Sync".equals(module.getColorMode())) {
                    int base = module.getSyncColor();
                    color1 = multAlpha(base, alpha);
                    color2 = color1;
                } else {
                    int[] colors = module.getCustomColors();
                    if (colors != null && colors.length > 0) {
                        if ("Vertex".equals(module.getColorAnimation())) {
                            int off1 = System.identityHashCode(p1) % 360;
                            int off2 = System.identityHashCode(p2) % 360;
                            color1 = ParticleColorUtil.getVertexGradientColor(off1, colors, alpha);
                            color2 = ParticleColorUtil.getVertexGradientColor(off2, colors, alpha);
                        } else {
                            color1 = ParticleColorUtil.getWaveColor(colors, alpha, p1.getColorOffset());
                            color2 = ParticleColorUtil.getWaveColor(colors, alpha, p2.getColorOffset());
                        }
                    } else {
                        color1 = multAlpha(0xFFFFFFFF, alpha);
                        color2 = color1;
                    }
                }

                buf.vertex(worldMatrix, lx1, ly1, lz1)
                   .color(r(color1)/255f, g(color1)/255f, b(color1)/255f, a(color1)/255f);
                buf.vertex(worldMatrix, lx2, ly2, lz2)
                   .color(r(color2)/255f, g(color2)/255f, b(color2)/255f, a(color2)/255f);
                lineCount++;
            }
        }

        if (lineCount > 0) {
            BufferRenderer.drawWithGlobalProgram(buf.end());
        }

        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
        RenderSystem.disableDepthTest();
    }

    /**
     * Рендерит связи между сетевыми частицами с ограничением числа линков на частицу.
     *
     * <p>1:1: {@code AmbientParticles.renderNetworkLinks(...)} из оригинала.
     * Расширяет {@link #renderNetworkLinks} поддержкой {@code maxLinksPerParticle} —
     * ограничение на количество связей, исходящих из одной частицы.</p>
     *
     * @param worldMatrix          матрица мирового пространства
     * @param camX                 позиция камеры X
     * @param camY                 позиция камеры Y
     * @param camZ                 позиция камеры Z
     * @param networkParticles     список сетевых частиц
     * @param spatialGrid          пространственная сетка
     * @param currentTime          текущее время в мс
     * @param maxDist              максимальная дистанция связи
     * @param module               провайдер цветов
     * @param tickDelta            интерполяция тика
     * @param maxLinksPerParticle  максимальное число связей на одну частицу (LOD)
     */
    public static void renderNetworkLinksWithLimit(
            Matrix4f worldMatrix,
            float camX, float camY, float camZ,
            java.util.List<WorldParticle> networkParticles,
            SpatialGrid3D<WorldParticle> spatialGrid,
            long currentTime,
            float maxDist,
            WorldParticleModule module,
            float tickDelta,
            int maxLinksPerParticle
    ) {
        if (networkParticles.size() < 2 || spatialGrid == null) return;

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.enableDepthTest();

        BufferBuilder buf = Tessellator.getInstance()
                .begin(VertexFormat.DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);

        int lineCount = 0;
        java.util.Set<Long> processedPairs  = new java.util.HashSet<>();
        java.util.Map<WorldParticle, Integer> linkCounts = new java.util.HashMap<>();

        for (WorldParticle p1 : networkParticles) {
            int p1Links = linkCounts.getOrDefault(p1, 0);
            if (p1Links >= maxLinksPerParticle) continue;

            float lx1 = (float) lerp(p1.getPx(), p1.getX(), tickDelta) - camX;
            float ly1 = (float) lerp(p1.getPy(), p1.getY() + 0.1, tickDelta) - camY;
            float lz1 = (float) lerp(p1.getPz(), p1.getZ(), tickDelta) - camZ;

            float wx1 = lx1 + camX;
            float wy1 = ly1 + camY + 0.1f;
            float wz1 = lz1 + camZ;

            for (SpatialGrid3D.GridEntry<WorldParticle> entry : spatialGrid.queryRadiusWithPositions(wx1, wy1 - 0.1f, wz1, maxDist)) {
                WorldParticle p2 = entry.value();
                if (p1 == p2) continue;

                long id1 = System.identityHashCode(p1);
                long id2 = System.identityHashCode(p2);
                long pairKey = (Math.min(id1, id2) << 32) | Math.max(id1, id2);
                if (!processedPairs.add(pairKey)) continue;

                int p2Links = linkCounts.getOrDefault(p2, 0);
                if (p2Links >= maxLinksPerParticle) continue;

                float lx2 = (float) lerp(p2.getPx(), p2.getX(), tickDelta) - camX;
                float ly2 = (float) lerp(p2.getPy(), p2.getY() + 0.1, tickDelta) - camY;
                float lz2 = (float) lerp(p2.getPz(), p2.getZ(), tickDelta) - camZ;

                float dx = lx2 - lx1;
                float dy = ly2 - ly1;
                float dz = lz2 - lz1;
                float dist = (float) Math.sqrt(dx*dx + dy*dy + dz*dz);

                if (dist >= maxDist || dist < 0.01f) continue;

                float lineAlpha = 1f - dist / maxDist;
                float alpha = Math.min(lineAlpha, Math.min(p1.getAlpha(), p2.getAlpha()));

                int color1, color2;
                if ("Sync".equals(module.getColorMode())) {
                    int base = module.getSyncColor();
                    color1 = multAlpha(base, alpha);
                    color2 = color1;
                } else {
                    int[] colors = module.getCustomColors();
                    if (colors != null && colors.length > 0) {
                        if ("Vertex".equals(module.getColorAnimation())) {
                            int off1 = System.identityHashCode(p1) % 360;
                            int off2 = System.identityHashCode(p2) % 360;
                            color1 = ParticleColorUtil.getVertexGradientColor(off1, colors, alpha);
                            color2 = ParticleColorUtil.getVertexGradientColor(off2, colors, alpha);
                        } else {
                            color1 = ParticleColorUtil.getWaveColor(colors, alpha, p1.getColorOffset());
                            color2 = ParticleColorUtil.getWaveColor(colors, alpha, p2.getColorOffset());
                        }
                    } else {
                        color1 = multAlpha(0xFFFFFFFF, alpha);
                        color2 = color1;
                    }
                }

                buf.vertex(worldMatrix, lx1, ly1, lz1)
                   .color(r(color1)/255f, g(color1)/255f, b(color1)/255f, a(color1)/255f);
                buf.vertex(worldMatrix, lx2, ly2, lz2)
                   .color(r(color2)/255f, g(color2)/255f, b(color2)/255f, a(color2)/255f);
                lineCount++;

                linkCounts.put(p1, p1Links + 1);
                linkCounts.put(p2, p2Links + 1);
                p1Links++;
                if (p1Links >= maxLinksPerParticle) break;
            }
        }

        if (lineCount > 0) {
            BufferRenderer.drawWithGlobalProgram(buf.end());
        }

        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
        RenderSystem.disableDepthTest();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // VERTEX HELPERS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Записывает 4 вершины текстурного квада, центрированного в (0,0,0).
     * Quad spans: (-size/2, -size/2, 0) to (size/2, size/2, 0).
     *
     * <p>1:1: вершины из {@code ParticleBatchRenderer.renderTexturedBatch()}.</p>
     */
    private static void quadTexture(
            BufferBuilder buf, Matrix4f matrix, float size,
            int col1, int col2, int col3, int col4
    ) {
        // (0, size) to (size, 0) — UV top-left = BL vertex, 1:1 with original
        buf.vertex(matrix, 0f,   size, 0f).texture(0f, 1f).color(col1);
        buf.vertex(matrix, size, size, 0f).texture(1f, 1f).color(col2);
        buf.vertex(matrix, size, 0f,   0f).texture(1f, 0f).color(col3);
        buf.vertex(matrix, 0f,   0f,   0f).texture(0f, 0f).color(col4);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // CONSTANTS & COLOR HELPERS
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Bloom текстура (1:1 с оригинальным bloom_small.png). */
    private static final Identifier BLOOM_TEXTURE =
            Identifier.of("holo_core", "textures/particles/bloom/bloom_small.png");

    private static double lerp(double prev, double cur, float td) { return prev + (cur - prev) * td; }
    private static float  lerp(float  prev, float  cur, float td) { return prev + (cur - prev) * td; }
    private static int  r(int c) { return (c >> 16) & 0xFF; }
    private static int  g(int c) { return (c >>  8) & 0xFF; }
    private static int  b(int c) { return  c        & 0xFF; }
    private static int  a(int c) { return (c >> 24) & 0xFF; }
    private static int multAlpha(int color, float alpha) {
        int a = (int)(((color >> 24) & 0xFF) * alpha);
        return (color & 0x00FFFFFF) | (a << 24);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // DATA RECORDS (1:1 с оригинальными records ParticleBatchRenderer)
    // ═══════════════════════════════════════════════════════════════════════════════

    private record TexturedData(
            Matrix4f matrix, Identifier texture,
            float size, float alpha, int color,
            boolean useVertexGradient, int[] gradientColors
    ) {}

    private record BloomData(
            Matrix4f matrix,
            float size, float alpha, int color,
            boolean useVertexGradient, int[] gradientColors, int colorOffset
    ) {}

    private record WireframeData(Matrix4f matrix, float size, float alpha, int color) {}

    private record TextData(Matrix4f matrix, String text, int color) {}

    // ═══════════════════════════════════════════════════════════════════════════════
    // CONSTRUCTOR (utility class)
    // ═══════════════════════════════════════════════════════════════════════════════

    private WorldParticleBatchRenderer() {
        throw new UnsupportedOperationException("Utility class");
    }
}
