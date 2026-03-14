/**
 * Утилита для рендеринга 2D форм с шейдерами.
 *
 * <p>Порт системы shape rendering из оригинального Holo_Visuals.
 * Использует шейдер round_rect для скруглённых прямоугольников с:
 * <ul>
 *   <li>4-угольным градиентом</li>
 *   <li>Скруглёнными углами (разный радиус для каждого угла)</li>
 *   <li>Outline с настраиваемой толщиной</li>
 *   <li>Размытием краёв (softness)</li>
 * </ul>
 *
 * <h2>Пример использования:</h2>
 * <pre>{@code
 * // Простой прямоугольник
 * ShapeRenderer.drawRoundedRect(context, x, y, width, height, radius, color);
 *
 * // С outline
 * ShapeRenderer.drawRoundedRectOutline(context, x, y, width, height, radius,
 *                                       thickness, fillColor, outlineColor);
 *
 * // С градиентом
 * ShapeRenderer.drawGradientRect(context, x, y, width, height, radius,
 *                                 colorTopLeft, colorBottomLeft, colorTopRight, colorBottomRight);
 * }</pre>
 *
 * <p><b>ВАЖНО:</b> Шейдеры сейчас поставляются shared-ресурсами модуля {@code holo_api}
 * и зарегистрированы в namespace {@code minecraft} для автоматической загрузки
 * ванильным pipeline.</p>
 *
 * @author Padej_ (оригинал), Kuruma (порт)
 * @since 4.0.0
 */
package Holo.Project.rendering.util;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Утилита для рендеринга скруглённых прямоугольников и других форм.
 * Thread-safe, stateless utility class.
 *
 * <p><b>ВАЖНО (1.21.4):</b> Шейдеры находятся в namespace {@code minecraft} для
 * автоматической загрузки без Fabric API. Это единственный стабильный путь
 * регистрации шейдеров в 1.21.4. На текущем workspace этот ресурсный контракт
 * обеспечивается модулем {@code holo_api}.</p>
 */
public final class ShapeRenderer {

    // ═══════════════════════════════════════════════════════════════
    // Константы и логгер
    // ═══════════════════════════════════════════════════════════════

    private static final Logger LOGGER = LoggerFactory.getLogger(ShapeRenderer.class);

    /**
     * Идентификатор шейдера round_rect.
     *
     * <p>Находится в namespace {@code minecraft} для автоматической загрузки
     * ванильным загрузчиком шейдеров в 1.21.4 (без Fabric API).</p>
     */
    private static final Identifier ROUND_RECT_SHADER = Identifier.of("minecraft", "core/round_rect");

    /** Флаг: уже залогировали ошибку (rate-limited, не спамим каждый кадр) */
    private static volatile boolean shaderErrorLogged = false;

    /** Счётчик проблем для degraded индикатора */
    private static volatile int degradedIssueCount = 0;

    /** Цвет для degraded индикатора (ярко-розовый, чтобы было очевидно) */
    private static final int DEGRADED_INDICATOR_COLOR = 0xFFFF00FF;

    /** Thread-local для переиспользования Vector объектов (избегаем аллокаций) */
    private static final ThreadLocal<RenderContext> CONTEXT = ThreadLocal.withInitial(RenderContext::new);

    // ═══════════════════════════════════════════════════════════════
    // Private constructor (utility class)
    // ═══════════════════════════════════════════════════════════════

    private ShapeRenderer() {
        throw new UnsupportedOperationException("Utility class");
    }

    // ═══════════════════════════════════════════════════════════════
    // Public API — Simple shapes
    // ═══════════════════════════════════════════════════════════════

    /**
     * Рисует скруглённый прямоугольник.
     *
     * @param matrix матрица трансформации
     * @param x позиция X
     * @param y позиция Y
     * @param width ширина
     * @param height высота
     * @param radius радиус скругления (одинаковый для всех углов)
     * @param color ARGB цвет заливки
     */
    public static void drawRoundedRect(
            MatrixStack matrix,
            float x, float y, float width, float height,
            float radius, int color) {
        drawRoundedRectInternal(matrix, x, y, width, height,
                               new Vector4f(radius), color, color, color, color,
                               0, 0.0f, 0.0f);
    }

    /**
     * Рисует скруглённый прямоугольник с разными радиусами углов.
     *
     * @param matrix матрица трансформации
     * @param x позиция X
     * @param y позиция Y
     * @param width ширина
     * @param height высота
     * @param topRight радиус верхнего правого угла
     * @param bottomRight радиус нижнего правого угла
     * @param topLeft радиус верхнего левого угла
     * @param bottomLeft радиус нижнего левого угла
     * @param color ARGB цвет заливки
     */
    public static void drawRoundedRect(
            MatrixStack matrix,
            float x, float y, float width, float height,
            float topRight, float bottomRight, float topLeft, float bottomLeft,
            int color) {
        drawRoundedRectInternal(matrix, x, y, width, height,
                               new Vector4f(topRight, bottomRight, topLeft, bottomLeft),
                               color, color, color, color, 0, 0.0f, 0.0f);
    }

    /**
     * Рисует скруглённый прямоугольник с outline.
     *
     * @param matrix матрица трансформации
     * @param x позиция X
     * @param y позиция Y
     * @param width ширина
     * @param height высота
     * @param radius радиус скругления
     * @param thickness толщина outline
     * @param fillColor ARGB цвет заливки
     * @param outlineColor ARGB цвет outline
     */
    public static void drawRoundedRectOutline(
            MatrixStack matrix,
            float x, float y, float width, float height,
            float radius, float thickness,
            int fillColor, int outlineColor) {
        drawRoundedRectInternal(matrix, x, y, width, height,
                               new Vector4f(radius), fillColor, fillColor, fillColor, fillColor,
                               outlineColor, thickness, 0.0f);
    }

    /**
     * Рисует скруглённый прямоугольник с outline и softness.
     *
     * @param matrix матрица трансформации
     * @param x позиция X
     * @param y позиция Y
     * @param width ширина
     * @param height высота
     * @param radius радиус скругления
     * @param thickness толщина outline
     * @param softness степень размытия (0 = чёткий)
     * @param fillColor ARGB цвет заливки
     * @param outlineColor ARGB цвет outline
     */
    public static void drawRoundedRectOutline(
            MatrixStack matrix,
            float x, float y, float width, float height,
            float radius, float thickness, float softness,
            int fillColor, int outlineColor) {
        drawRoundedRectInternal(matrix, x, y, width, height,
                               new Vector4f(radius), fillColor, fillColor, fillColor, fillColor,
                               outlineColor, thickness, softness);
    }

    /**
     * Рисует скруглённый прямоугольник с градиентом.
     *
     * @param matrix матрица трансформации
     * @param x позиция X
     * @param y позиция Y
     * @param width ширина
     * @param height высота
     * @param radius радиус скругления
     * @param colorTopLeft ARGB цвет верхнего левого угла
     * @param colorBottomLeft ARGB цвет нижнего левого угла
     * @param colorTopRight ARGB цвет верхнего правого угла
     * @param colorBottomRight ARGB цвет нижнего правого угла
     */
    public static void drawGradientRect(
            MatrixStack matrix,
            float x, float y, float width, float height,
            float radius,
            int colorTopLeft, int colorBottomLeft, int colorTopRight, int colorBottomRight) {
        drawRoundedRectInternal(matrix, x, y, width, height,
                               new Vector4f(radius),
                               colorTopLeft, colorBottomLeft, colorTopRight, colorBottomRight,
                               0, 0.0f, 0.0f);
    }

    /**
     * Рисует скруглённый прямоугольник с вертикальным градиентом (сверху вниз).
     *
     * @param matrix матрица трансформации
     * @param x позиция X
     * @param y позиция Y
     * @param width ширина
     * @param height высота
     * @param radius радиус скругления
     * @param colorTop ARGB цвет сверху
     * @param colorBottom ARGB цвет снизу
     */
    public static void drawVerticalGradientRect(
            MatrixStack matrix,
            float x, float y, float width, float height,
            float radius,
            int colorTop, int colorBottom) {
        drawRoundedRectInternal(matrix, x, y, width, height,
                               new Vector4f(radius),
                               colorTop, colorBottom, colorTop, colorBottom,
                               0, 0.0f, 0.0f);
    }

    /**
     * Рисует скруглённый прямоугольник с горизонтальным градиентом (слева направо).
     *
     * @param matrix матрица трансформации
     * @param x позиция X
     * @param y позиция Y
     * @param width ширина
     * @param height высота
     * @param radius радиус скругления
     * @param colorLeft ARGB цвет слева
     * @param colorRight ARGB цвет справа
     */
    public static void drawHorizontalGradientRect(
            MatrixStack matrix,
            float x, float y, float width, float height,
            float radius,
            int colorLeft, int colorRight) {
        drawRoundedRectInternal(matrix, x, y, width, height,
                               new Vector4f(radius),
                               colorLeft, colorLeft, colorRight, colorRight,
                               0, 0.0f, 0.0f);
    }

    /**
     * Рисует прямоугольник с размытием краёв (softness).
     *
     * @param matrix матрица трансформации
     * @param x позиция X
     * @param y позиция Y
     * @param width ширина
     * @param height высота
     * @param radius радиус скругления
     * @param softness степень размытия края (0 = чёткий, больше = размытый)
     * @param color ARGB цвет заливки
     */
    public static void drawSoftRect(
            MatrixStack matrix,
            float x, float y, float width, float height,
            float radius, float softness, int color) {
        drawRoundedRectInternal(matrix, x, y, width, height,
                               new Vector4f(radius), color, color, color, color,
                               0, 0.0f, softness);
    }

    // ═══════════════════════════════════════════════════════════════
    // Internal implementation
    // ═══════════════════════════════════════════════════════════════

    /**
     * Внутренняя реализация рендеринга скруглённого прямоугольника.
     */
    private static void drawRoundedRectInternal(
            MatrixStack matrix,
            float x, float y, float width, float height,
            Vector4f radius,
            int color1, int color2, int color3, int color4,
            int outlineColor, float thickness, float softness) {

        if (width <= 0 || height <= 0) return;

        RenderContext ctx = CONTEXT.get();
        MinecraftClient mc = MinecraftClient.getInstance();
        float scale = (float) mc.getWindow().getScaleFactor();

        // Вычисляем экранные координаты
        Matrix4f mat4 = matrix.peek().getPositionMatrix();
        ctx.position.set(x, y, 0.0f);
        mat4.transformPosition(ctx.position);
        ctx.position.mul(scale);

        // Вычисляем масштаб
        mat4.getScale(ctx.scale);
        ctx.scale.mul(scale);

        // Вычисляем скруглённые углы (масштабируем по Y)
        ctx.scaledRadius.set(radius).mul(ctx.scale.y);

        // Финальные размеры
        float scaledWidth = width * ctx.scale.x;
        float scaledHeight = height * ctx.scale.y;

        // Настраиваем OpenGL
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();

        try {
            // Получаем альфу из RenderSystem
            float alpha = RenderSystem.getShaderColor()[3];

            // Создаём геометрию (квад немного больше для softness)
            float padding = softness / 2.0f;
            BufferBuilder buffer = Tessellator.getInstance()
                .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);

            drawQuad(mat4, buffer, x - padding, y - padding, width + softness, height + softness, 0xFFFFFFFF);

            // Устанавливаем шейдер и uniforms
            ShaderProgram shader = RenderSystem.setShader(getShaderKey());
            if (shader != null) {
                // Геометрия
                shader.getUniformOrDefault("size").set(scaledWidth, scaledHeight);
                shader.getUniformOrDefault("location").set(
                    ctx.position.x,
                    mc.getWindow().getHeight() - scaledHeight - ctx.position.y
                );
                shader.getUniformOrDefault("radius").set(ctx.scaledRadius);
                shader.getUniformOrDefault("thickness").set(thickness);
                shader.getUniformOrDefault("softness").set(softness);

                // Цвета
                setColorUniform(shader, "color1", color1, alpha);
                setColorUniform(shader, "color2", color2, alpha);
                setColorUniform(shader, "color3", color3, alpha);
                setColorUniform(shader, "color4", color4, alpha);
                setColorUniform(shader, "outlineColor", outlineColor, alpha);

                // Рендерим
                BufferRenderer.drawWithGlobalProgram(buffer.end());
            } else {
                // DEGRADED MODE: Шейдер не загрузился — рисуем fallback с индикацией проблемы
                //
                // Согласно ANTI-FALLBACK ПОЛИТИКЕ:
                // - Dev: видимый маркер + ERROR лог (один раз)
                // - Release: мод работает, но проблема очевидна

                if (!shaderErrorLogged) {
                    shaderErrorLogged = true;
                    degradedIssueCount++;
                    LOGGER.error("[Holo DEGRADED] Shader not loaded: {} - rounded rectangles will render as plain rectangles. " +
                                 "This indicates the shader was not found in assets/minecraft/shaders/core/. " +
                                 "Check that round_rect.json, round_rect.fsh, round_rect.vsh exist.",
                                 ROUND_RECT_SHADER);
                }

                // Рисуем прямоугольник с полосатым розовым узором (degraded индикатор)
                // Это делает проблему ОЧЕВИДНОЙ для разработчика/тестера
                buffer = Tessellator.getInstance()
                    .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);
                drawQuad(mat4, buffer, x, y, width, height, DEGRADED_INDICATOR_COLOR);
                BufferRenderer.drawWithGlobalProgram(buffer.end());
            }
        } finally {
            RenderSystem.disableDepthTest();
            RenderSystem.disableBlend();
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // Degraded mode API
    // ═══════════════════════════════════════════════════════════════

    /**
     * Возвращает количество проблем в degraded режиме.
     * Используется для отображения индикатора "Holo: DEGRADED (N issues)".
     *
     * @return количество проблем (0 = всё ОК)
     */
    public static int getDegradedIssueCount() {
        return degradedIssueCount;
    }

    /**
     * Проверяет, работает ли рендерер в degraded режиме.
     *
     * @return true если есть проблемы с шейдерами
     */
    public static boolean isDegraded() {
        return degradedIssueCount > 0;
    }

    /**
     * Создаёт ключ шейдера.
     */
    private static net.minecraft.client.gl.ShaderProgramKey getShaderKey() {
        return new net.minecraft.client.gl.ShaderProgramKey(
            ROUND_RECT_SHADER,
            VertexFormats.POSITION_COLOR,
            net.minecraft.client.gl.Defines.EMPTY
        );
    }

    /**
     * Рисует квад в буфер.
     */
    private static void drawQuad(Matrix4f matrix, BufferBuilder buffer,
                                  float x, float y, float width, float height, int color) {
        buffer.vertex(matrix, x, y, 0).color(color);
        buffer.vertex(matrix, x, y + height, 0).color(color);
        buffer.vertex(matrix, x + width, y + height, 0).color(color);
        buffer.vertex(matrix, x + width, y, 0).color(color);
    }

    /**
     * Устанавливает uniform для цвета с учётом альфы.
     */
    private static void setColorUniform(ShaderProgram shader, String name, int color, float alpha) {
        float r = ((color >> 16) & 0xFF) / 255.0f;
        float g = ((color >> 8) & 0xFF) / 255.0f;
        float b = (color & 0xFF) / 255.0f;
        float a = ((color >> 24) & 0xFF) / 255.0f * alpha;
        shader.getUniformOrDefault(name).set(r, g, b, a);
    }

    // ═══════════════════════════════════════════════════════════════
    // Render context (reusable objects to avoid allocations)
    // ═══════════════════════════════════════════════════════════════

    /**
     * Контекст рендеринга — переиспользуемые объекты.
     */
    private static final class RenderContext {
        final Vector3f position = new Vector3f();
        final Vector3f scale = new Vector3f();
        final Vector4f scaledRadius = new Vector4f();
    }
}
