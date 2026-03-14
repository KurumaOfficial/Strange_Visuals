/**
 * Компонент настройки типа Button (кнопка-действие).
 *
 * <p><b>1:1 портировано из:</b> {@code SButtonComponent.java} (оригинальный Default-стиль)</p>
 *
 * <h2>Архитектура (1:1 оригинал):</h2>
 * <ul>
 *   <li>Содержит внутренний {@link InnerButtonComponent} (= оригинальный {@code ButtonComponent})</li>
 *   <li>Рендерит label слева (Fonts 14 INTER_BOLD), кнопку справа</li>
 *   <li>Текст кнопки: {@code ButtonSetting.getButtonName()} или
 *       {@code GuiLocalization.get("module.setting.button_click")}</li>
 *   <li>Поддерживает resetIcon (хотя ButtonSetting.isModified() всегда false)</li>
 *   <li>Динамическая высота при multiline wrap (1:1 оригинал)</li>
 * </ul>
 *
 * <h2>Визуальные константы (кнопка, 1:1 ButtonComponent):</h2>
 * <ul>
 *   <li>Button width: {@code Fonts.getSize(12).getStringWidth(text) + 13.0F}</li>
 *   <li>Button height: {@code 12.0F}</li>
 *   <li>Round: {@code 2.0F}</li>
 *   <li>Button text font: {@code Fonts.getSize(12, INTER_BOLD)}</li>
 *   <li>Button text Y offset: {@code 5.0F}</li>
 *   <li>Default button color: {@code -8288257} = {@code 0xFF818283}</li>
 * </ul>
 *
 * <h2>Визуальные константы (setting label):</h2>
 * <ul>
 *   <li>Label font: {@code Fonts.getSize(14, INTER_BOLD)}</li>
 *   <li>Label X: {@code x + 9.0F + textOffset}</li>
 *   <li>Label Y: {@code y + 9.0F}</li>
 *   <li>Wrap width: {@code width - 89.0F - textOffset}</li>
 *   <li>Wrap font size: {@code 14}</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component.setting;

import Holo.Project.api.feature.setting.ButtonSetting;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.rendering.util.StringUtil;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiLocalization;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.theme.gui.t1.util.GuiSounds;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

/**
 * Компонент настройки типа Button.
 *
 * <p>Привязан к {@link ButtonSetting}. Рендерит label + кнопку-действие.</p>
 * <p>1:1 порт {@code SButtonComponent} из оригинала.</p>
 */
public final class ButtonSettingComponent extends AbstractSettingComponent {

    // ═══════════════════════════════════════════════════════════════
    // Константы (1:1 с оригиналом SButtonComponent)
    // ═══════════════════════════════════════════════════════════════

    /** Отступ для wrap: width - 89.0F - textOffset (1:1 оригинал) */
    private static final float WRAP_RIGHT_MARGIN = 89.0f;

    /** Размер шрифта для wrap (1:1 оригинал: 14) */
    private static final int WRAP_FONT_SIZE = 14;

    /** Y-отступ текста настройки (1:1 оригинал: 9.0F) */
    private static final float LABEL_Y_OFFSET = 9.0f;

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    /** Привязанная настройка */
    private final ButtonSetting buttonSetting;

    /** Внутренний компонент кнопки (= оригинальный ButtonComponent) */
    private final InnerButtonComponent buttonComponent = new InnerButtonComponent();

    // ═══════════════════════════════════════════════════════════════
    // Конструктор
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт компонент для ButtonSetting.
     *
     * @param setting привязанная настройка
     */
    public ButtonSettingComponent(@NotNull ButtonSetting setting) {
        super(setting);
        this.buttonSetting = setting;
    }

    // ═══════════════════════════════════════════════════════════════
    // Render (1:1 с оригиналом SButtonComponent.render)
    // ═══════════════════════════════════════════════════════════════

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // 1. Обновить анимацию видимости (1:1 оригинал)
        updateVisibilityAnimation();

        // 2. Вычислить отступ для reset-иконки (1:1 оригинал: ДО проверки видимости)
        boolean isModified = isModified();
        float textOffset = isModified ? ResetIconComponent.TEXT_OFFSET : 0.0f;

        // 3. Wrap label текста (1:1 оригинал: StringUtil.wrap(name, width-89-offset, 14))
        String wrapped = StringUtil.wrap(
            buttonSetting.displayName(),
            (int) (width - WRAP_RIGHT_MARGIN - textOffset),
            WRAP_FONT_SIZE
        );

        // 4. Динамическая высота (1:1 оригинал: 18 + max(0, (wrappedH-14)/2))
        float wrappedHeight = Fonts.getSize(WRAP_FONT_SIZE).getStringHeight(wrapped);
        height = (int) (DEFAULT_HEIGHT + Math.max(0.0f, (wrappedHeight - 14.0f) / 2.0f));

        // 5. Цвет текста с alpha (1:1 оригинал: ColorUtil.multAlpha(getText(), alpha))
        int textColor = GuiColors.multAlpha(GuiColors.TEXT_COLOR, currentAlpha);

        // 6. Рендер reset-иконки (1:1 оригинал)
        resetIcon.position(x, y)
                 .alpha(currentAlpha)
                 .modified(isModified)
                 .render(context, mouseX, mouseY);

        // 7. Рендер label слева (1:1 оригинал: Fonts.getSize(14, INTER_BOLD).drawString)
        float textX = x + PADDING_LEFT + textOffset;
        float textY = y + LABEL_Y_OFFSET;
        Fonts.getSize(WRAP_FONT_SIZE, Fonts.Type.INTER_BOLD)
             .drawString(context.getMatrices(), wrapped, textX, textY, textColor);

        // 8. Определить текст кнопки (1:1 оригинал: LocalizationManager.get("module.setting.button_click"))
        String buttonText = buttonSetting.getButtonName();
        if (buttonText == null || buttonText.isEmpty()) {
            buttonText = GuiLocalization.get("module.setting.button_click");
        }

        // 9. Рендер кнопки справа (1:1 оригинал: buttonComponent.setText/setRunnable/position/render)
        Runnable action = buttonSetting.getRunnable();
        buttonComponent.setText(buttonText);
        buttonComponent.setRunnable(action != null ? action : () -> {});
        buttonComponent.position(
            x + width - PADDING_RIGHT - buttonComponent.getWidth(),
            y + height / 2.0f - InnerButtonComponent.BUTTON_HEIGHT / 2.0f
        );
        buttonComponent.render(context, mouseX, mouseY, delta);
    }

    // ═══════════════════════════════════════════════════════════════
    // Input (1:1 с оригиналом SButtonComponent)
    // ═══════════════════════════════════════════════════════════════

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // 1. Reset icon (1:1 оригинал)
        if (button == 0 && resetIcon.isHovered(mouseX, mouseY)) {
            buttonSetting.reset();
            return true;
        }

        // 2. Delegate к внутренней кнопке (1:1 оригинал)
        if (buttonComponent.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    // ═══════════════════════════════════════════════════════════════
    // Hover (1:1 с оригиналом SButtonComponent.isHover)
    // ═══════════════════════════════════════════════════════════════

    /**
     * Двухзонный hover: кнопка ИЛИ текст.
     * <p>1:1 с оригиналом: проверяет область кнопки и область текста отдельно.</p>
     */
    @Override
    public boolean isHover(double mouseX, double mouseY) {
        if (!buttonSetting.isVisible()) {
            return false;
        }

        // Зона 1: кнопка (1:1 оригинал)
        float btnX = x + width - PADDING_RIGHT - buttonComponent.getWidth();
        float btnY = y + height / 2.0f - InnerButtonComponent.BUTTON_HEIGHT / 2.0f;
        if (GuiMath.isHovered(mouseX, mouseY, btnX, btnY,
                buttonComponent.getWidth(), InnerButtonComponent.BUTTON_HEIGHT)) {
            return true;
        }

        // Зона 2: текст (1:1 оригинал: x+9, y+6, width-btnWidth-18, height-12)
        return GuiMath.isHovered(mouseX, mouseY,
            x + PADDING_LEFT,
            y + 6.0f,
            width - buttonComponent.getWidth() - 18.0f,
            height - 12.0f
        );
    }

    // ═══════════════════════════════════════════════════════════════
    // Внутренний компонент кнопки (= оригинальный ButtonComponent)
    // ═══════════════════════════════════════════════════════════════

    /**
     * Standalone кнопка (1:1 порт {@code ButtonComponent.java} из оригинала).
     *
     * <p>Рендерит: скруглённый прямоугольник + центрированный текст.
     * Обрабатывает: клик + звук.</p>
     */
    static final class InnerButtonComponent {

        // Константы (1:1 с оригиналом ButtonComponent)

        /** Отступ от текста до краёв кнопки (1:1 оригинал: 13.0F) */
        private static final float BUTTON_PADDING = 13.0f;

        /** Высота кнопки (1:1 оригинал: 12.0F) */
        static final float BUTTON_HEIGHT = 12.0f;

        /** Скругление углов (1:1 оригинал: 2.0F) */
        private static final float BUTTON_ROUND = 2.0f;

        /** Цвет кнопки по умолчанию (1:1 оригинал: -8288257 = 0xFF818283) */
        private static final int DEFAULT_COLOR = 0xFF818283;

        /** Цвет текста (1:1 оригинал: -1 = white) */
        private static final int TEXT_COLOR = 0xFFFFFFFF;

        /** Y-отступ текста (1:1 оригинал: 5.0F) */
        private static final float TEXT_Y_OFFSET = 5.0f;

        // Поля

        private String text = "";
        private Runnable runnable = () -> {};
        private int color = DEFAULT_COLOR;
        private float x;
        private float y;
        private float width;

        // API

        void setText(String text) {
            this.text = text != null ? text : "";
        }

        void setRunnable(Runnable runnable) {
            this.runnable = runnable != null ? runnable : () -> {};
        }

        void setColor(int color) {
            this.color = color;
        }

        void position(float x, float y) {
            this.x = x;
            this.y = y;
        }

        /**
         * Возвращает текущую ширину кнопки.
         * Ширина пересчитывается каждый render() (1:1 оригинал).
         */
        float getWidth() {
            return width;
        }

        // Render (1:1 с оригиналом ButtonComponent.render)

        void render(DrawContext context, int mouseX, int mouseY, float delta) {
            // 1:1 оригинал: width = Fonts.getSize(12).getStringWidth(text) + 13.0F
            FontRenderer font = Fonts.getSize(12);
            width = font.getStringWidth(text) + BUTTON_PADDING;

            // 1:1 оригинал: rectangle().render(ShapeProperties(matrix, x,y,w,h).round(2).color(color))
            ShapeRenderer.drawRoundedRect(
                context.getMatrices(),
                x, y,
                width, BUTTON_HEIGHT,
                BUTTON_ROUND,
                color
            );

            // 1:1 оригинал: Fonts.getSize(12, INTER_BOLD).drawCenteredString(matrix, text, x+w/2, y+5, -1)
            Fonts.getSize(12, Fonts.Type.INTER_BOLD).drawCenteredString(
                context.getMatrices(),
                text,
                x + width / 2.0f,
                y + TEXT_Y_OFFSET,
                TEXT_COLOR
            );
        }

        // Input (1:1 с оригиналом ButtonComponent.mouseClicked)

        boolean mouseClicked(double mouseX, double mouseY, int button) {
            if (GuiMath.isHovered(mouseX, mouseY, x, y, width, BUTTON_HEIGHT) && button == 0) {
                GuiSounds.click();
                runnable.run();
                return true;
            }
            return false;
        }
    }
}
