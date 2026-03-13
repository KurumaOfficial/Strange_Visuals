/**
 * Color palette for the Holo main menu.
 *
 * <p>All colors use ARGB format ({@code 0xAARRGGBB}).</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.mainmenu.util;

public final class MainMenuColors {

    public static final int ACCENT = 0xFF00D4FF;

    public static final int BACKGROUND_GRADIENT_TOP = 0xFF0D0D14;
    public static final int BACKGROUND_GRADIENT_BOTTOM = 0xFF050508;
    public static final int PARTICLE = 0xFF4488FF;

    public static final int BUTTON_BACKGROUND = 0x60101018;
    public static final int BUTTON_BACKGROUND_HOVER = 0x80151520;
    public static final int BUTTON_BORDER = 0x40FFFFFF;
    public static final int BUTTON_BORDER_HOVER = ACCENT;
    public static final int BUTTON_TEXT = 0xFFFFFFFF;

    public static final int TEXT_PRIMARY = 0xFFFFFFFF;
    public static final int TEXT_SECONDARY = 0xFF888888;

    public static final int BACKGROUND_PRIMARY = 0xFF0A0E14;
    public static final int BACKGROUND_SECONDARY = 0xFF12161C;

    public static final int LOGO_TEXT = 0xFFFFFFFF;

    private MainMenuColors() {
        // utility class
    }

    public static int withAlpha(int color, float alpha) {
        int a = (int) (((color >> 24) & 0xFF) * alpha);
        return (a << 24) | (color & 0x00FFFFFF);
    }
}
