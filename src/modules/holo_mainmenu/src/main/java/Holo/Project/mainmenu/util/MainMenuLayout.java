/**
 * Main menu layout calculator.
 *
 * <p>Computes elegant, centered positions inspired by modern web design.
 * Elements are vertically centered with generous spacing.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.mainmenu.util;

public final class MainMenuLayout {

    private final int screenWidth;
    private final int screenHeight;
    private final int centerX;
    private final int centerY;
    private final int buttonWidth;
    private final int buttonHeight;
    private final int buttonSpacing;

    public MainMenuLayout(int screenWidth, int screenHeight) {
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.centerX = screenWidth / 2;
        this.centerY = screenHeight / 2;

        // Кнопки — элегантная ширина, не слишком большие
        this.buttonWidth = Math.min(200, Math.max(160, screenWidth / 4));
        this.buttonHeight = 24;
        this.buttonSpacing = 6;
    }

    public int getScreenWidth() {
        return screenWidth;
    }

    public int getScreenHeight() {
        return screenHeight;
    }

    public int getCenterX() {
        return centerX;
    }

    public int getCenterY() {
        return centerY;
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

    /**
     * Кнопки начинаются чуть ниже центра, после логотипа.
     */
    public int getButtonsStartY() {
        return (int) (screenHeight * 0.45);
    }

    /**
     * Логотип — в верхней трети экрана.
     */
    public int getLogoX() {
        return centerX;
    }

    public int getLogoY() {
        return (int) (screenHeight * 0.18);
    }

    /**
     * Y-координата для нижней информационной строки.
     */
    public int getFooterY() {
        return screenHeight - 16;
    }

    /**
     * Y-координата для декоративного разделителя между логотипом и кнопками.
     */
    public int getDividerY() {
        return (int) (screenHeight * 0.38);
    }
}