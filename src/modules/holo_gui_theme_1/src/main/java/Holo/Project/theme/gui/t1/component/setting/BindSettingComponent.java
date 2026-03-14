/**
 * Компонент привязки клавиши для BindSetting.
 *
 * <p>Визуал (как в оригинале BindComponent):</p>
 * <ul>
 *   <li>Текст настройки слева</li>
 *   <li>Кнопка с названием клавиши справа</li>
 *   <li>Режим binding: "(KEY) ..." мигает</li>
 *   <li>Клик - начать привязку</li>
 *   <li>Нажатие клавиши - установить</li>
 *   <li>Delete - сбросить привязку</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component.setting;

import Holo.Project.api.feature.setting.BindSetting;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.rendering.util.StringUtil;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;

/**
 * Компонент настройки типа Bind (привязка клавиши).
 */
public final class BindSettingComponent extends AbstractSettingComponent {

    // ═══════════════════════════════════════════════════════════════
    // Константы (из оригинала BindComponent)
    // ═══════════════════════════════════════════════════════════════

    /** Высота кнопки */
    private static final float BIND_BUTTON_HEIGHT = 11.5f;

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    private final BindSetting bindSetting;
    /** Режим ожидания нажатия клавиши */
    private boolean binding = false;

    // ═══════════════════════════════════════════════════════════════
    // Конструктор
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт компонент привязки клавиши.
     *
     * @param setting настройка типа Bind
     */
    public BindSettingComponent(@NotNull BindSetting setting) {
        super(setting);
        this.bindSetting = setting;
    }

    // ═══════════════════════════════════════════════════════════════
    // Render
    // ═══════════════════════════════════════════════════════════════

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        updateVisibilityAnimation();

        float textOffset = getTextOffset();
        String wrapped = StringUtil.wrap(bindSetting.displayName(), (int) (width - 74.0F - textOffset), 14);
        float wrappedHeight = Fonts.getSize(14).getStringHeight(wrapped);
        height = (int) (DEFAULT_HEIGHT + Math.max(0.0F, (wrappedHeight - 14.0F) / 2.0F));

        FontRenderer nameFont = Fonts.getSize(14, Fonts.Type.INTER_BOLD);
        FontRenderer bindFont = Fonts.getSize(13, Fonts.Type.INTER_BOLD);

        // Рендерим иконку сброса
        resetIcon.position(x, y)
                 .alpha(currentAlpha)
                 .modified(isModified())
                 .render(context, mouseX, mouseY);

        // Рендерим текст настройки (слева)
        float textX = x + PADDING_LEFT + textOffset;
        float textY = y + 9.0f;
        int textColor = GuiColors.multAlpha(GuiColors.TEXT_COLOR, currentAlpha);
        nameFont.drawString(context.getMatrices(), wrapped, textX, textY, textColor);

        // Рендерим кнопку привязки справа
        renderBindButton(context, bindFont, mouseX, mouseY);
    }

    /**
     * Рендерит кнопку с названием привязанной клавиши.
     * Использует ShapeRenderer для скруглённого прямоугольника (round=2).
     */
    private void renderBindButton(DrawContext context, FontRenderer fontRenderer, int mouseX, int mouseY) {
        String bindName = StringUtil.getBindName(bindSetting.key());
        String displayText = binding ? "(" + bindName + ") ..." : bindName;

        float textWidth = fontRenderer.getStringWidth(displayText) - 2.0f; // 1:1 с оригиналом
        float buttonWidth = textWidth + 10.0f;
        float buttonX = x + width - textWidth - 17.0f;
        float buttonY = y + height / 2.0f - 5.75f;

        // Фон и outline кнопки с ShapeRenderer (round=2, thickness=2)
        int bgColor = GuiColors.getGuiRectColor(1.0f);
        int outlineColor = GuiColors.OUTLINE_COLOR;

        ShapeRenderer.drawRoundedRectOutline(
                context.getMatrices(),
                buttonX, buttonY,
                buttonWidth, BIND_BUTTON_HEIGHT,
                2.0f,  // round
                2.0f,  // thickness
                bgColor,
                outlineColor
        );

        // Текст кнопки
        int bindTextColor = 0xFF878894; // BINDING_COLOR из оригинала (ARGB)

        // Позиции как в оригинале
        float textX = x + width - 12.0f - textWidth - 1.0f;
        float textY = y + height / 2.0f - 1.0f + 0.25f;
        fontRenderer.drawString(context.getMatrices(), displayText, textX, textY, bindTextColor);
    }


    // ═══════════════════════════════════════════════════════════════
    // Input
    // ═══════════════════════════════════════════════════════════════

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!setting.isVisible()) {
            return false;
        }

        // Клик по иконке сброса
        if (button == 0 && resetIcon.isHovered(mouseX, mouseY)) {
            bindSetting.reset();
            return true;
        }

        // Клик в области компонента
        if (button == 0 && isHovered(mouseX, mouseY)) {
            binding = !binding;
            return true;
        }

        // Клик мыши как привязка (кнопки > 1)
        if (binding && button > 1) {
            bindSetting.setKey(button);
            binding = false;
            return true;
        }

        // Клик вне области — отмена binding
        if (binding && button == 0) {
            binding = false;
        }

        return false;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (!binding) {
            return false;
        }

        int key = keyCode == GLFW.GLFW_KEY_DELETE ? -1 : keyCode;
        bindSetting.setKey(key);
        binding = false;
        return true;
    }

    /**
     * Проверяет, наведена ли мышь на компонент.
     */
    private boolean isHovered(double mouseX, double mouseY) {
        return GuiMath.isHovered(mouseX, mouseY, x, y, width, height);
    }

    /**
     * Возвращает состояние binding.
     */
    public boolean isBinding() {
        return binding;
    }

    /**
     * Устанавливает состояние binding.
     */
    public void setBinding(boolean binding) {
        this.binding = binding;
    }
}
