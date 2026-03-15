/**
 * ColorUtil — базовые цветовые утилиты для рендеринга.
 *
 * <p>Минимальный порт необходимых методов из оригинального
 * {@code padej.holo.base.util.color.ColorUtil}.</p>
 *
 * <h2>Используется:</h2>
 * <ul>
 *   <li>HitBubblesFeature — расчёт цветов пузырей</li>
 * </ul>
 *
 * <p><b>ВАЖНО:</b> Метод {@code getClientColor()} отсутствует намеренно —
 * тема доступна только через {@code ThemeColorService} в features-модулях
 * (holo_rendering не зависит от holo_api).</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.rendering.util;

public final class ColorUtil {

    // ═══════════════════════════════════════════════════════════════════════════════
    // COMPONENT EXTRACTION
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Красный компонент (0..255). */
    public static int red(int c)   { return (c >> 16) & 0xFF; }

    /** Зелёный компонент (0..255). */
    public static int green(int c) { return (c >> 8)  & 0xFF; }

    /** Синий компонент (0..255). */
    public static int blue(int c)  { return c         & 0xFF; }

    /** Альфа-компонент (0..255). */
    public static int alpha(int c) { return (c >> 24) & 0xFF; }

    // ═══════════════════════════════════════════════════════════════════════════════
    // COLOR CONSTRUCTION
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Собирает ARGB цвет из компонентов (0..255). */
    public static int getColor(int r, int g, int b, int a) {
        return ((a & 0xFF) << 24) | ((r & 0xFF) << 16) | ((g & 0xFF) << 8) | (b & 0xFF);
    }

    /** Собирает ARGB цвет (alpha=255). */
    public static int getColor(int r, int g, int b) {
        return getColor(r, g, b, 255);
    }

    /** Собирает ARGB цвет из float-компонентов [0.0..1.0]. */
    public static int getColor(float r, float g, float b, float a) {
        return getColor(Math.round(r * 255f), Math.round(g * 255f),
                Math.round(b * 255f), Math.round(a * 255f));
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // ALPHA
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Умножает альфа-компонент цвета.
     *
     * <p>1:1: {@code ColorUtil.multAlpha(int color, float percent01)} из оригинала.</p>
     *
     * @param color    исходный ARGB цвет
     * @param percent  множитель [0.0..1.0]
     * @return цвет с изменённой альфой
     */
    public static int multAlpha(int color, float percent) {
        return getColor(red(color), green(color), blue(color),
                Math.round(alpha(color) * percent));
    }

    /**
     * Заменяет альфа-компонент.
     *
     * @param color цвет
     * @param alpha новая альфа [0..255]
     */
    public static int replAlpha(int color, int alpha) {
        return getColor(red(color), green(color), blue(color), alpha);
    }

    /**
     * Умножает RGB-компоненты цвета (затемнение).
     *
     * <p>1:1: {@code ColorUtil.multDark(int color, float percent01)} из оригинала.</p>
     *
     * @param color   исходный ARGB цвет
     * @param percent множитель [0.0..1.0]
     * @return затемнённый цвет (альфа сохраняется)
     */
    public static int multDark(int color, float percent) {
        return getColor(
            Math.round(red(color)   * percent),
            Math.round(green(color) * percent),
            Math.round(blue(color)  * percent),
            alpha(color)
        );
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // BLENDING
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Линейная интерполяция двух цветов.
     *
     * <p>1:1: {@code ColorUtil.overCol(int color1, int color2, float percent01)} из оригинала.</p>
     *
     * @param color1  начальный цвет
     * @param color2  конечный цвет
     * @param percent прогресс [0.0..1.0]
     * @return смешанный цвет
     */
    public static int overCol(int color1, int color2, float percent) {
        float p = Math.max(0f, Math.min(1f, percent));
        return getColor(
            lerp(p, red(color1),   red(color2)),
            lerp(p, green(color1), green(color2)),
            lerp(p, blue(color1),  blue(color2)),
            lerp(p, alpha(color1), alpha(color2))
        );
    }

    // ─── Internal ─────────────────────────────────────────────────────────────────

    private static int lerp(float t, int a, int b) {
        return Math.round(a + (b - a) * t);
    }

    private ColorUtil() {
        throw new UnsupportedOperationException("Utility class");
    }
}
