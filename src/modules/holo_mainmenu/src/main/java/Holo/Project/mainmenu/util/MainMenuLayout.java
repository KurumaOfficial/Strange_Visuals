/**
 * Калькулятор layout главного меню.
 *
 * <p>Адаптирует позиции элементов под разные разрешения экрана.</p>
 *
 * <p>Все размеры и позиции рассчитываются относительно размера экрана,
 * чтобы меню выглядело хорошо на любом разрешении.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.mainmenu.util;

public final class MainMenuLayout {

    private final int screenWidth;
    private final int screenHeight;
    private final double guiScale;

    // Рассчитанные значения (кэшируем для производительности)
    private final int centerX;
    private final int centerY;
    private final int buttonWidth;
    private final int buttonHeight;
    private final int buttonSpacing;

    public MainMenuLayout(int screenWidth, int screenHeight, double guiScale) {
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.guiScale = guiScale;

        this.centerX = screenWidth / 2;
        this.centerY = screenHeight / 2;

        // Адаптивные размеры кнопок
        // Минимум 180, максимум 220, или 1/3 ширины экрана
        this.buttonWidth = Math.min(220, Math.max(180, screenWidth / 3));
        this.buttonHeight = 20;
        this.buttonSpacing = 4;
    }

    // ═══════════════════════════════════════════════════════════════
    // Базовые параметры
    // ═══════════════════════════════════════════════════════════════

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

    // ═══════════════════════════════════════════════════════════════
    // Кнопки
    // ═══════════════════════════════════════════════════════════════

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
     * Возвращает Y-координату начала блока кнопок.
     *
     * <p>Кнопки располагаются примерно на 40% высоты экрана.</p>
     */
    public int getButtonsStartY() {
        return (int) (screenHeight * 0.4);
    }

    // ═══════════════════════════════════════════════════════════════
    // Логотип
    // ═══════════════════════════════════════════════════════════════

    /**
     * X-координата центра логотипа.
     */
    public int getLogoX() {
        return centerX;
    }

    /**
     * Y-координата логотипа (верхняя часть экрана).
     */
    public int getLogoY() {
        return (int) (screenHeight * 0.15);
    }

    /**
     * Максимальная ширина логотипа.
     */
    public int getLogoWidth() {
        return Math.min(400, screenWidth - 40);
    }

    // ═══════════════════════════════════════════════════════════════
    // Информационные панели
    // ═══════════════════════════════════════════════════════════════

    /**
     * Ширина боковых панелей.
     */
    public int getPanelWidth() {
        return Math.min(150, screenWidth / 5);
    }

    /**
     * X-координата левой панели (статус).
     */
    public int getStatusPanelX() {
        return 10;
    }

    /**
     * Y-координата левой панели.
     */
    public int getStatusPanelY() {
        return screenHeight - 90;
    }

    /**
     * X-координата правой панели (info).
     */
    public int getInfoPanelX() {
        return screenWidth - getPanelWidth() - 10;
    }

    /**
     * Y-координата правой панели.
     */
    public int getInfoPanelY() {
        return screenHeight - 90;
    }
}
