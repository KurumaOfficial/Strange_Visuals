/**
 * Цветовая палитра главного меню.
 *
 * <p>Все цвета в формате ARGB (0xAARRGGBB).</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.mainmenu.util;

public final class MainMenuColors {

    private MainMenuColors() {
        // utility class
    }

    // ═══════════════════════════════════════════════════════════════
    // Основные цвета
    // ═══════════════════════════════════════════════════════════════

    /** Основной accent цвет Holo (голубой) */
    public static final int ACCENT = 0xFF00D4FF;

    /** Вторичный accent цвет */
    public static final int ACCENT_SECONDARY = 0xFF00AAFF;

    // ═══════════════════════════════════════════════════════════════
    // Фон
    // ═══════════════════════════════════════════════════════════════

    /** Градиент фона (верх) */
    public static final int BACKGROUND_GRADIENT_TOP = 0xFF0D0D14;

    /** Градиент фона (низ) */
    public static final int BACKGROUND_GRADIENT_BOTTOM = 0xFF050508;

    /** Цвет частиц фона */
    public static final int PARTICLE = 0xFF4488FF;

    // ═══════════════════════════════════════════════════════════════
    // Кнопки
    // ═══════════════════════════════════════════════════════════════

    /** Фон кнопки (нормальный) */
    public static final int BUTTON_BACKGROUND = 0x60101018;

    /** Фон кнопки (hover) */
    public static final int BUTTON_BACKGROUND_HOVER = 0x80151520;

    /** Рамка кнопки (нормальный) */
    public static final int BUTTON_BORDER = 0x40FFFFFF;

    /** Рамка кнопки (hover) */
    public static final int BUTTON_BORDER_HOVER = ACCENT;

    /** Текст кнопки */
    public static final int BUTTON_TEXT = 0xFFFFFFFF;

    // ═══════════════════════════════════════════════════════════════
    // Текст
    // ═══════════════════════════════════════════════════════════════

    /** Основной текст */
    public static final int TEXT_PRIMARY = 0xFFFFFFFF;

    /** Вторичный текст */
    public static final int TEXT_SECONDARY = 0xFF888888;

    /** Затемнённый текст */
    public static final int TEXT_DIM = 0xFF505050;

    // ═══════════════════════════════════════════════════════════════
    // Фоны экранов
    // ═══════════════════════════════════════════════════════════════

    /** Основной фон экрана */
    public static final int BACKGROUND_PRIMARY = 0xFF0A0E14;

    /** Вторичный фон (панели, карточки) */
    public static final int BACKGROUND_SECONDARY = 0xFF12161C;

    // ═══════════════════════════════════════════════════════════════
    // Логотип
    // ═══════════════════════════════════════════════════════════════

    /** Цвет текста логотипа */
    public static final int LOGO_TEXT = 0xFFFFFFFF;

    /** Цвет свечения логотипа */
    public static final int LOGO_GLOW = ACCENT;

    // ═══════════════════════════════════════════════════════════════
    // Экран загрузки
    // ═══════════════════════════════════════════════════════════════

    /** Фон прогресс-бара */
    public static final int PROGRESS_BAR_BACKGROUND = 0x40FFFFFF;

    /** Рамка прогресс-бара */
    public static final int PROGRESS_BAR_BORDER = 0x60FFFFFF;

    // ═══════════════════════════════════════════════════════════════
    // Утилиты
    // ═══════════════════════════════════════════════════════════════

    /**
     * Применяет альфа-канал к цвету.
     *
     * @param color исходный цвет (ARGB)
     * @param alpha множитель альфы (0.0 - 1.0)
     * @return цвет с изменённой альфой
     */
    public static int withAlpha(int color, float alpha) {
        int a = (int) (((color >> 24) & 0xFF) * alpha);
        return (a << 24) | (color & 0x00FFFFFF);
    }

    /**
     * Интерполирует между двумя цветами.
     *
     * @param from начальный цвет
     * @param to конечный цвет
     * @param progress прогресс (0.0 - 1.0)
     * @return интерполированный цвет
     */
    public static int lerp(int from, int to, float progress) {
        int fa = (from >> 24) & 0xFF;
        int fr = (from >> 16) & 0xFF;
        int fg = (from >> 8) & 0xFF;
        int fb = from & 0xFF;

        int ta = (to >> 24) & 0xFF;
        int tr = (to >> 16) & 0xFF;
        int tg = (to >> 8) & 0xFF;
        int tb = to & 0xFF;

        int a = (int) (fa + (ta - fa) * progress);
        int r = (int) (fr + (tr - fr) * progress);
        int g = (int) (fg + (tg - fg) * progress);
        int b = (int) (fb + (tb - fb) * progress);

        return (a << 24) | (r << 16) | (g << 8) | b;
    }
}
