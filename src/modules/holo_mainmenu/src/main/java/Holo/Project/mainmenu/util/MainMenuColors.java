/**
 * Color palette for the Holo main menu.
 *
 * <p>Warm, elegant palette inspired by WeTTeA / Anthropic design language.</p>
 * <p>All colors use ARGB format ({@code 0xAARRGGBB}).</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.mainmenu.util;

public final class MainMenuColors {

    // ═══════════════════════════════════════════════════════════════
    // Accent — тёплый терракотовый, как у WeTTeA (#d97757)
    // ═══════════════════════════════════════════════════════════════
    public static final int ACCENT = 0xFFD97757;
    public static final int ACCENT_LIGHT = 0xFFE8A87C;
    public static final int ACCENT_SUBTLE = 0x20D97757;

    // ═══════════════════════════════════════════════════════════════
    // Фон — тёплый кремовый (#fbfaf5), как у Anthropic
    // ═══════════════════════════════════════════════════════════════
    public static final int BACKGROUND_GRADIENT_TOP = 0xFFFBFAF5;
    public static final int BACKGROUND_GRADIENT_BOTTOM = 0xFFF3F1E8;
    public static final int BACKGROUND_PRIMARY = 0xFFFBFAF5;
    public static final int BACKGROUND_SECONDARY = 0xFFF5F4EF;

    // ═══════════════════════════════════════════════════════════════
    // Частицы — мягкие, едва заметные
    // ═══════════════════════════════════════════════════════════════
    public static final int PARTICLE = 0xFFD9D5C8;
    public static final int PARTICLE_ACCENT = 0xFFD97757;

    // ═══════════════════════════════════════════════════════════════
    // Кнопки — минималистичные, с тонкой рамкой
    // ═══════════════════════════════════════════════════════════════
    public static final int BUTTON_BACKGROUND = 0x00000000;           // Прозрачный
    public static final int BUTTON_BACKGROUND_HOVER = 0x0A1D1D1B;    // Едва видимый
    public static final int BUTTON_BORDER = 0x30A09D93;               // Тонкая, приглушённая
    public static final int BUTTON_BORDER_HOVER = 0xFFD97757;         // Акцент при hover
    public static final int BUTTON_TEXT = 0xFF1D1D1B;                 // Тёмный текст
    public static final int BUTTON_TEXT_HOVER = 0xFFD97757;           // Акцент при hover

    // ═══════════════════════════════════════════════════════════════
    // Текст
    // ═══════════════════════════════════════════════════════════════
    public static final int TEXT_PRIMARY = 0xFF1D1D1B;
    public static final int TEXT_SECONDARY = 0xFF666362;
    public static final int TEXT_TERTIARY = 0xFF999795;

    // ═══════════════════════════════════════════════════════════════
    // Логотип
    // ═══════════════════════════════════════════════════════════════
    public static final int LOGO_TEXT = 0xFF1D1D1B;
    public static final int LOGO_ACCENT = 0xFFD97757;

    // ═══════════════════════════════════════════════════════════════
    // Декоративные элементы
    // ═══════════════════════════════════════════════════════════════
    public static final int DIVIDER = 0x25A09D93;
    public static final int SHADOW = 0x08000000;

    private MainMenuColors() {
        // utility class
    }

    /**
     * Применяет множитель прозрачности к цвету.
     *
     * @param color исходный ARGB-цвет
     * @param alpha множитель (0.0 — полностью прозрачный, 1.0 — исходная alpha)
     * @return модифицированный цвет
     */
    public static int withAlpha(int color, float alpha) {
        int a = (int) (((color >> 24) & 0xFF) * Math.max(0f, Math.min(1f, alpha)));
        return (a << 24) | (color & 0x00FFFFFF);
    }

    /**
     * Линейная интерполяция между двумя цветами.
     *
     * @param from начальный цвет
     * @param to конечный цвет
     * @param progress прогресс (0.0–1.0)
     * @return интерполированный цвет
     */
    public static int lerp(int from, int to, float progress) {
        float p = Math.max(0f, Math.min(1f, progress));
        int fa = (from >> 24) & 0xFF, fr = (from >> 16) & 0xFF, fg = (from >> 8) & 0xFF, fb = from & 0xFF;
        int ta = (to >> 24) & 0xFF, tr = (to >> 16) & 0xFF, tg = (to >> 8) & 0xFF, tb = to & 0xFF;
        int a = (int) (fa + (ta - fa) * p);
        int r = (int) (fr + (tr - fr) * p);
        int g = (int) (fg + (tg - fg) * p);
        int b = (int) (fb + (tb - fb) * p);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }
}