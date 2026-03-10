/**
 * Палитра и утилиты цветов для Theme 1.
 *
 * <p>Значения соответствуют дефолтам оригинального Theme (DarkPalette).</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.util;

import Holo.Project.api.theme.palette.ColorPalette;

public final class GuiColors {

    // ═══════════════════════════════════════════════════════════════
    // DarkPalette дефолты оригинального Theme (ARGB)
    // ═══════════════════════════════════════════════════════════════

    /** Основной цвет GUI фона */
    public static final int DEFAULT_MAIN_GUI_COLOR = -15066592;
    public static int MAIN_GUI_COLOR = DEFAULT_MAIN_GUI_COLOR;

    /** Цвет прямоугольников GUI */
    public static final int DEFAULT_GUI_RECT_COLOR = -14803420;
    public static int GUI_RECT_COLOR = DEFAULT_GUI_RECT_COLOR;

    /** Альтернативный цвет прямоугольников */
    public static final int DEFAULT_GUI_RECT_COLOR_2 = -14540246;
    public static int GUI_RECT_COLOR_2 = DEFAULT_GUI_RECT_COLOR_2;

    /** Цвет прямоугольника */
    public static final int DEFAULT_RECT_COLOR = -14935006;
    public static int RECT_COLOR = DEFAULT_RECT_COLOR;

    /** Тёмный цвет прямоугольника */
    public static final int DEFAULT_RECT_DARKER_COLOR = -15198176;
    public static int RECT_DARKER_COLOR = DEFAULT_RECT_DARKER_COLOR;

    /** Цвет текста */
    public static final int DEFAULT_TEXT_COLOR = -2829096;
    public static int TEXT_COLOR = DEFAULT_TEXT_COLOR;

    /** Цвет описания (серый) */
    public static final int DEFAULT_DESCRIPTION_COLOR = -7894892;
    public static int DESCRIPTION_COLOR = DEFAULT_DESCRIPTION_COLOR;

    /** Цвет outline (оригинал DarkPalette.outlineColor) */
    public static final int DEFAULT_OUTLINE_COLOR = -12961214;
    public static int OUTLINE_COLOR = DEFAULT_OUTLINE_COLOR;

    /** Цвет друзей */
    public static final int DEFAULT_FRIEND_COLOR = -11870592;
    public static int FRIEND_COLOR = DEFAULT_FRIEND_COLOR;

    /**
     * Клиентский цвет (акцент) — дефолт из оригинала (Theme.colorSetting Color1).
     *
     * <p>Обновляется каждый кадр через {@code DefaultGuiThemeRenderer.syncThemeColors()}
     * → {@code ThemeColorService.getClientColorFade(GUI, themeId, 0)}
     * → {@code ThemeFeature.multiColorFade(colors, 0, fadeSpeed)}.
     * colorMode (Solo/Duo/Triple/Quartet) и fadeSpeed управляются настройками ThemeFeature.</p>
     */
    public static final int DEFAULT_CLIENT_COLOR = -1499549;
    public static int CLIENT_COLOR = DEFAULT_CLIENT_COLOR;

    private GuiColors() {
    }

    // ═══════════════════════════════════════════════════════════════
    // Методы работы с alpha
    // ═══════════════════════════════════════════════════════════════

    /**
     * Применяет alpha к цвету (float 0.0-1.0).
     *
     * @param color исходный цвет ARGB
     * @param alpha прозрачность (0.0 - 1.0)
     * @return цвет с новой прозрачностью
     */
    public static int withAlpha(int color, float alpha) {
        int a = Math.max(0, Math.min(255, (int) (alpha * 255.0f)));
        return (color & 0x00FFFFFF) | (a << 24);
    }

    /**
     * Применяет alpha к цвету (int 0-255).
     *
     * @param color исходный цвет ARGB
     * @param alpha прозрачность (0 - 255)
     * @return цвет с новой прозрачностью
     */
    public static int withAlpha(int color, int alpha) {
        int a = Math.max(0, Math.min(255, alpha));
        return (color & 0x00FFFFFF) | (a << 24);
    }

    /**
     * Умножает alpha цвета.
     *
     * @param color  исходный цвет ARGB
     * @param factor множитель (0.0 - 1.0)
     * @return цвет с умноженной прозрачностью
     */
    public static int multAlpha(int color, float factor) {
        int a = (color >> 24) & 0xFF;
        int newA = Math.max(0, Math.min(255, (int) (a * factor)));
        return (color & 0x00FFFFFF) | (newA << 24);
    }

    // ═══════════════════════════════════════════════════════════════
    // Интерполяция
    // ═══════════════════════════════════════════════════════════════

    /**
     * Линейная интерполяция между двумя цветами.
     *
     * @param from начальный цвет
     * @param to   конечный цвет
     * @param t    прогресс (0.0 - 1.0)
     * @return интерполированный цвет
     */
    public static int lerp(int from, int to, float t) {
        t = Math.max(0.0f, Math.min(1.0f, t));
        int a1 = (from >> 24) & 0xFF;
        int r1 = (from >> 16) & 0xFF;
        int g1 = (from >> 8) & 0xFF;
        int b1 = from & 0xFF;

        int a2 = (to >> 24) & 0xFF;
        int r2 = (to >> 16) & 0xFF;
        int g2 = (to >> 8) & 0xFF;
        int b2 = to & 0xFF;

        int a = a1 + (int) ((a2 - a1) * t);
        int r = r1 + (int) ((r2 - r1) * t);
        int g = g1 + (int) ((g2 - g1) * t);
        int b = b1 + (int) ((b2 - b1) * t);

        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    /**
     * Алиас для lerp (совместимость).
     */
    public static int lerpColor(int from, int to, float t) {
        return lerp(from, to, t);
    }

    // ═══════════════════════════════════════════════════════════════
    // Утилиты
    // ═══════════════════════════════════════════════════════════════

    /**
     * Делает цвет темнее.
     *
     * @param color  исходный цвет
     * @param factor множитель яркости (0.0 - 1.0)
     * @return затемнённый цвет
     */
    public static int darker(int color, float factor) {
        int a = (color >> 24) & 0xFF;
        int r = (int) (((color >> 16) & 0xFF) * factor);
        int g = (int) (((color >> 8) & 0xFF) * factor);
        int b = (int) ((color & 0xFF) * factor);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    /**
     * Делает цвет светлее.
     *
     * @param color  исходный цвет
     * @param factor множитель (1.0+)
     * @return осветлённый цвет
     */
    public static int brighter(int color, float factor) {
        int a = (color >> 24) & 0xFF;
        int r = Math.min(255, (int) (((color >> 16) & 0xFF) * factor));
        int g = Math.min(255, (int) (((color >> 8) & 0xFF) * factor));
        int b = Math.min(255, (int) ((color & 0xFF) * factor));
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    /**
     * Устанавливает клиентский цвет (акцент).
     *
     * @param color новый клиентский цвет
     */
    public static void setClientColor(int color) {
        CLIENT_COLOR = color;
    }

    /**
     * Применяет палитру цветов.
     */
    public static void applyPalette(ColorPalette palette) {
        if (palette == null) {
            return;
        }
        MAIN_GUI_COLOR = palette.mainGuiColor();
        GUI_RECT_COLOR = palette.guiRectColor();
        GUI_RECT_COLOR_2 = palette.guiRectColor2();
        RECT_COLOR = palette.rectColor();
        RECT_DARKER_COLOR = palette.rectDarkerColor();
        TEXT_COLOR = palette.textColor();
        DESCRIPTION_COLOR = palette.descriptionColor();
        OUTLINE_COLOR = palette.outlineColor();
        FRIEND_COLOR = palette.friendColor();
    }

    /**
     * Сбрасывает цвета к дефолтам DarkPalette.
     */
    public static void resetDefaults() {
        MAIN_GUI_COLOR = DEFAULT_MAIN_GUI_COLOR;
        GUI_RECT_COLOR = DEFAULT_GUI_RECT_COLOR;
        GUI_RECT_COLOR_2 = DEFAULT_GUI_RECT_COLOR_2;
        RECT_COLOR = DEFAULT_RECT_COLOR;
        RECT_DARKER_COLOR = DEFAULT_RECT_DARKER_COLOR;
        TEXT_COLOR = DEFAULT_TEXT_COLOR;
        DESCRIPTION_COLOR = DEFAULT_DESCRIPTION_COLOR;
        OUTLINE_COLOR = DEFAULT_OUTLINE_COLOR;
        FRIEND_COLOR = DEFAULT_FRIEND_COLOR;
        CLIENT_COLOR = DEFAULT_CLIENT_COLOR;
    }

    /**
     * Возвращает GUI_RECT_COLOR с указанной прозрачностью.
     *
     * @param alpha прозрачность (0.0 - 1.0)
     * @return GUI_RECT_COLOR с alpha
     */
    public static int getGuiRectColor(float alpha) {
        return withAlpha(GUI_RECT_COLOR, alpha);
    }
}
