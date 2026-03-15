/**
 * Render3DUtil — батчевый рендеринг 3D-объектов в мировом пространстве.
 *
 * <p>Порт ключевых методов из оригинального {@code padej.holo.base.util.render.Render3DUtil}.
 * Поддерживает только текстурный рендеринг (нужный для F040 HitBubbles).</p>
 *
 * <h2>Архитектура батчинга:</h2>
 * <pre>
 *   Фичи вызывают drawTexture() → данные складываются в очереди TEXTURE / TEXTURE_DEPTH
 *   MixinGameRenderer вызывает onWorldRender() → все очереди флашатся одним батчем
 * </pre>
 *
 * <h2>Использование:</h2>
 * <pre>
 *   // В feature (WorldRenderEvent handler):
 *   Render3DUtil.drawTexture(entry, identifier, x, y, w, h, colors, true);
 *
 *   // В MixinGameRenderer (после публикации WorldRenderEvent):
 *   Render3DUtil.onWorldRender();
 * </pre>
 *
 * <h2>Доступные шейдеры:</h2>
 * <ul>
 *   <li>POSITION_TEX_COLOR — для текстурированных квадов (1:1 с POSITION_TEXTURE_COLOR)</li>
 * </ul>
 *
 * @author Kuruma (порт из Padej_/оригинала)
 * @since 4.0.0
 */
package Holo.Project.rendering.util;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector4i;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public final class Render3DUtil {

    // ═══════════════════════════════════════════════════════════════════════════════
    // QUEUES (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Текстурные квады без depth test. */
    public static final List<Texture> TEXTURE       = new ArrayList<>();

    /** Текстурные квады с depth test. */
    public static final List<Texture> TEXTURE_DEPTH = new ArrayList<>();

    // ═══════════════════════════════════════════════════════════════════════════════
    // WORLD-SPACE MATRIX STATE
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Последняя матрица проекции (устанавливается из MixinGameRenderer). */
    public static Matrix4f lastProjMat = new Matrix4f();

    /** Последняя матрица мирового пространства (устанавливается из MixinGameRenderer). */
    public static MatrixStack.Entry lastWorldSpaceMatrix = new MatrixStack().peek();

    public static void setLastProjMat(Matrix4f mat) {
        lastProjMat = mat;
    }

    public static void setLastWorldSpaceMatrix(MatrixStack.Entry entry) {
        lastWorldSpaceMatrix = entry;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // DRAW API
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Добавляет текстурный квад в очередь рендеринга.
     *
     * <p>1:1: {@code Render3DUtil.drawTexture(Entry, Identifier, float, float, float, float, Vector4i, boolean)}
     * из оригинала.</p>
     *
     * @param entry  матрица трансформации из MatrixStack
     * @param id     идентификатор текстуры
     * @param x      позиция X (в локальном пространстве entry)
     * @param y      позиция Y
     * @param width  ширина квада
     * @param height высота квада
     * @param color  цвета четырёх вершин (Vector4i = 4 ARGB int)
     * @param depth  true = рендерить с depth test
     */
    public static void drawTexture(
            MatrixStack.Entry entry,
            Identifier id,
            float x, float y,
            float width, float height,
            Vector4i color,
            boolean depth
    ) {
        Texture texture = new Texture(entry, id, x, y, width, height, color);
        if (depth) {
            TEXTURE_DEPTH.add(texture);
        } else {
            TEXTURE.add(texture);
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // FLUSH (вызывается из MixinGameRenderer)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Флашит все накопленные draw-команды.
     *
     * <p>1:1: {@code Render3DUtil.onWorldRender()} из оригинала (только texture-часть).</p>
     *
     * <p>Должен вызываться из MixinGameRenderer сразу после публикации WorldRenderEvent,
     * пока GL-состояние мирового рендера ещё активно.</p>
     */
    public static void onWorldRender() {
        // ── WORLD PARTICLES (WorldParticleBatchRenderer) ─────────────────────────
        // Рендеринг частиц HitParticles (F041) и будущих 3D-particle фич
        Holo.Project.rendering.particle.WorldParticleBatchRenderer.renderBatches();

        // ── TEXTURE (no depth) ────────────────────────────────────────────────────
        if (!TEXTURE.isEmpty()) {
            Set<Identifier> ids = TEXTURE.stream()
                .map(t -> t.id)
                .collect(Collectors.toCollection(LinkedHashSet::new));

            RenderSystem.enableBlend();
            RenderSystem.blendFunc(
                GlStateManager.SrcFactor.SRC_ALPHA,
                GlStateManager.DstFactor.ONE_MINUS_CONSTANT_ALPHA
            );

            ids.forEach(id -> {
                RenderSystem.setShaderTexture(0, id);
                RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
                BufferBuilder buffer = Tessellator.getInstance()
                    .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                TEXTURE.stream()
                    .filter(t -> t.id.equals(id))
                    .forEach(t -> quadTexture(t.entry, buffer, t.x, t.y, t.width, t.height, t.color));
                BufferRenderer.drawWithGlobalProgram(buffer.end());
            });

            RenderSystem.disableBlend();
            TEXTURE.clear();
        }

        // ── TEXTURE_DEPTH (with depth test) ───────────────────────────────────────
        if (!TEXTURE_DEPTH.isEmpty()) {
            Set<Identifier> ids = TEXTURE_DEPTH.stream()
                .map(t -> t.id)
                .collect(Collectors.toCollection(LinkedHashSet::new));

            RenderSystem.enableBlend();
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();
            RenderSystem.blendFunc(
                GlStateManager.SrcFactor.SRC_ALPHA,
                GlStateManager.DstFactor.ONE_MINUS_CONSTANT_ALPHA
            );

            ids.forEach(id -> {
                RenderSystem.setShaderTexture(0, id);
                RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
                BufferBuilder buffer = Tessellator.getInstance()
                    .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                TEXTURE_DEPTH.stream()
                    .filter(t -> t.id.equals(id))
                    .forEach(t -> quadTexture(t.entry, buffer, t.x, t.y, t.width, t.height, t.color));
                BufferRenderer.drawWithGlobalProgram(buffer.end());
            });

            RenderSystem.disableBlend();
            RenderSystem.depthMask(true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableCull();
            TEXTURE_DEPTH.clear();
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // VERTEX HELPERS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Записывает 4 вершины текстурного квада в буфер.
     *
     * <p>1:1: {@code Render3DUtil.quadTexture(Entry, BufferBuilder, float, float, float, float, Vector4i)}
     * из оригинала.</p>
     *
     * <p>UV-порядок соответствует оригиналу (инвертированный по V для корректного
     * отображения circle-текстур).</p>
     *
     * @param entry  матрица трансформации
     * @param buffer BufferBuilder в который пишем
     * @param x      X левого нижнего угла
     * @param y      Y верхнего угла
     * @param width  ширина
     * @param height высота
     * @param color  цвета вершин (x=BL, y=BR, z=TL, w=TR в Vector4i)
     */
    public static void quadTexture(
            MatrixStack.Entry entry,
            BufferBuilder buffer,
            float x, float y,
            float width, float height,
            Vector4i color
    ) {
        // 1:1 с оригинальным quadTexture — порядок UV соответствует original
        buffer.vertex(entry, x,         y + height, 0f).texture(0f, 0f).color(color.x);
        buffer.vertex(entry, x + width, y + height, 0f).texture(0f, 1f).color(color.y);
        buffer.vertex(entry, x + width, y,          0f).texture(1f, 1f).color(color.w);
        buffer.vertex(entry, x,         y,          0f).texture(1f, 0f).color(color.z);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // RECORDS
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Запись текстурного квада в очереди. */
    public record Texture(
        MatrixStack.Entry entry,
        Identifier id,
        float x, float y,
        float width, float height,
        Vector4i color
    ) {}

    private Render3DUtil() {
        throw new UnsupportedOperationException("Utility class");
    }
}
