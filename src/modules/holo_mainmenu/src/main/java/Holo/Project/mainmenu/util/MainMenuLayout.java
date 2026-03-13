/**
 * Main menu layout calculator.
 *
 * <p>Computes stable positions and sizes for the currently rendered screen.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.mainmenu.util;

public final class MainMenuLayout {

    private final int screenHeight;
    private final int centerX;
    private final int buttonWidth;
    private final int buttonHeight;
    private final int buttonSpacing;

    public MainMenuLayout(int screenWidth, int screenHeight) {
        this.screenHeight = screenHeight;
        this.centerX = screenWidth / 2;
        this.buttonWidth = Math.min(220, Math.max(180, screenWidth / 3));
        this.buttonHeight = 20;
        this.buttonSpacing = 4;
    }

    public int getCenterX() {
        return centerX;
    }

    public int getButtonWidth() {
        return buttonWidth;
    }

    public int getButtonHeight() {
        return buttonHeight;
    }

    public int getButtonSpacing() {
        return buttonSpacing;
    }

    public int getButtonsStartY() {
        return (int) (screenHeight * 0.4);
    }

    public int getLogoX() {
        return centerX;
    }

    public int getLogoY() {
        return (int) (screenHeight * 0.15);
    }
}
