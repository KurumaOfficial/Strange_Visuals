/**
 * Base color palette for GUI/HUD styles.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.theme.palette;

public abstract class ColorPalette {
    public abstract int mainGuiColor();
    public abstract int guiRectColor();
    public abstract int guiRectColor2();
    public abstract int rectColor();
    public abstract int rectDarkerColor();
    public abstract int textColor();
    public abstract int descriptionColor();
    public abstract int outlineColor();
    public abstract int friendColor();
    public abstract String getName();
    public abstract boolean isDark();
}
