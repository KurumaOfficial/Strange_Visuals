/**
 * ParticleColorUtil — утилиты расчёта цвета для 3D-частиц.
 *
 * <p>Порт {@code padej.holo.base.util.particle.ParticleColorUtil} из оригинала.
 * Реализует два режима анимации цвета: Wave (плавная смена) и Vertex (позиционный градиент).</p>
 *
 * <h2>Режимы:</h2>
 * <ul>
 *   <li><b>Wave</b> — плавная синусоидальная интерполяция между цветами, сдвинутая по фазе (colorOffset).</li>
 *   <li><b>Vertex</b> — цвет зависит от angleOffset (угла квада в биллборд-рендере), создаёт градиент.</li>
 * </ul>
 *
 * @author Kuruma (порт из оригинала)
 * @since 4.0.0
 */
package Holo.Project.rendering.particle;

import java.awt.Color;

public final class ParticleColorUtil {

    /** Период волны в тиках (360 тиков = 18 секунд при 20 TPS). */
    private static final float WAVE_PERIOD = 360.0F;

    private ParticleColorUtil() {}

    // ═══════════════════════════════════════════════════════════════════════════════
    // WAVE COLOR
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Возвращает волновой ARGB-цвет.
     *
     * <p>1:1: {@code ParticleColorUtil.getWaveColor(int[] colors, float alpha, int offset)} из оригинала.</p>
     *
     * <p>Алгоритм:
     * <ol>
     *   <li>t = (currentTick + offset) % WAVE_PERIOD / WAVE_PERIOD → 0..1 (sin-кривая)</li>
     *   <li>Интерполирует между соседними цветами в массиве по t</li>
     *   <li>Применяет alpha</li>
     * </ol>
     * </p>
     *
     * @param colors       массив ARGB-цветов (1..4)
     * @param alpha        прозрачность 0.0..1.0
     * @param colorOffset  смещение фазы (0..3599)
     * @return ARGB-цвет с применённой alpha
     */
    public static int getWaveColor(int[] colors, float alpha, int colorOffset) {
        if (colors == null || colors.length == 0) {
            return applyAlpha(0xFFFFFFFF, alpha);
        }
        if (colors.length == 1) {
            return applyAlpha(colors[0], alpha);
        }

        long tick = currentTick() + colorOffset;
        float t = (tick % (long) WAVE_PERIOD) / WAVE_PERIOD;
        // Синусоидальная кривая: плавное качание 0→1→0
        float phase = (float)(0.5 - 0.5 * Math.cos(t * 2.0 * Math.PI));

        int n = colors.length;
        // Распределяем по сегментам
        float scaled = phase * n;
        int idx0 = (int) scaled;
        float frac = scaled - idx0;
        if (idx0 >= n) { idx0 = n - 1; frac = 0.0F; }
        int idx1 = (idx0 + 1) % n;

        return lerpArgb(colors[idx0], colors[idx1], frac, alpha);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // VERTEX GRADIENT COLOR
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Возвращает цвет для конкретной вершины квада (Vertex-режим).
     *
     * <p>1:1: {@code ParticleColorUtil.getVertexGradientColor(int angleOffset, int[] colors, float alpha)}.</p>
     *
     * <p>Каждый угол квада (0..3) получает свой цвет из массива по cyclic-индексу,
     * создавая угловой градиент на биллборд-спрайте.</p>
     *
     * @param angleOffset  индекс вершины квада (0..3)
     * @param colors       массив цветов
     * @param alpha        прозрачность
     * @return ARGB-цвет вершины
     */
    public static int getVertexGradientColor(int angleOffset, int[] colors, float alpha) {
        if (colors == null || colors.length == 0) {
            return applyAlpha(0xFFFFFFFF, alpha);
        }
        int c = colors[angleOffset % colors.length];
        return applyAlpha(c, alpha);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // COMBINED ENTRY POINT
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Выбирает цвет по режиму анимации.
     *
     * @param colorAnimation  {@code "Wave"} или {@code "Vertex"}
     * @param angleOffset     индекс вершины (только для Vertex)
     * @param colors          массив кастомных цветов
     * @param alpha           прозрачность
     * @param colorOffset     смещение фазы волны
     * @return ARGB-цвет
     */
    public static int getColor(
            String colorAnimation,
            int angleOffset,
            int[] colors,
            float alpha,
            int colorOffset
    ) {
        return switch (colorAnimation) {
            case "Vertex" -> getVertexGradientColor(angleOffset, colors, alpha);
            default -> getWaveColor(colors, alpha, colorOffset); // "Wave"
        };
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // PRIVATE HELPERS
    // ═══════════════════════════════════════════════════════════════════════════════

    private static long currentTick() {
        // Игровой тик недоступен напрямую из holo_rendering,
        // используем системное время / 50ms ≈ тик
        return System.currentTimeMillis() / 50L;
    }

    /**
     * Линейная интерполяция двух ARGB-цветов с применением alpha.
     */
    private static int lerpArgb(int argb0, int argb1, float t, float alpha) {
        int r0 = (argb0 >> 16) & 0xFF; int g0 = (argb0 >> 8) & 0xFF; int b0 = argb0 & 0xFF;
        int r1 = (argb1 >> 16) & 0xFF; int g1 = (argb1 >> 8) & 0xFF; int b1 = argb1 & 0xFF;

        int r = (int)(r0 + (r1 - r0) * t);
        int g = (int)(g0 + (g1 - g0) * t);
        int b = (int)(b0 + (b1 - b0) * t);
        int a = (int)(alpha * 255.0F);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    /**
     * Применяет alpha к ARGB-цвету.
     */
    public static int applyAlpha(int argb, float alpha) {
        int a = (int)(alpha * 255.0F);
        return (argb & 0x00FFFFFF) | (a << 24);
    }
}
