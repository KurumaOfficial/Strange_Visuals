/**
 * Компонент группы настроек для GroupSetting.
 *
 * <p>Визуал (как в оригинале GroupComponent):</p>
 * <ul>
 *   <li>Текст настройки слева</li>
 *   <li>Иконка шестерёнки справа (открывает GroupWindow)</li>
 *   <li>Опционально: чекбокс для toggle группы</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component.setting;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.Direction;
import Holo.Project.api.animation.EasingFunction;
import Holo.Project.api.feature.setting.GroupSetting;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.theme.gui.t1.util.GuiSounds;
import Holo.Project.theme.gui.t1.util.Animations;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.StringUtil;
import Holo.Project.theme.gui.t1.resources.GuiTextures;
import Holo.Project.theme.gui.t1.window.AbstractWindow;
import Holo.Project.theme.gui.t1.window.GroupWindow;
import Holo.Project.theme.gui.t1.window.WindowManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.RotationAxis;
import org.jetbrains.annotations.NotNull;

/**
 * Компонент настройки типа Group (группа настроек).
 */
public final class GroupSettingComponent extends AbstractSettingComponent {

    // ═══════════════════════════════════════════════════════════════
    // Константы (1:1 из оригинала GroupComponent + CheckComponent + SettingComponent)
    // ═══════════════════════════════════════════════════════════════

    /** Размер иконки шестерёнки (визуальный) - оригинал: 7.0 */
    private static final float GEAR_ICON_SIZE = 7.0f;

    /** Hover area шестерёнки (для isHovered) - оригинал: 12.0 в mouseClicked */
    private static final float GEAR_HOVER_SIZE = 12.0f;

    /** Размер чекбокса - оригинал CheckComponent: 8.0 */
    private static final float CHECKBOX_SIZE = 8.0f;

    /** Позиция X чекбокса (от правого края) - оригинал: x + width - 15.0F */
    private static final float CHECKBOX_RIGHT_OFFSET = 15.0f;

    /** Позиция X шестерёнки (от правого края) без checkbox - оригинал: x + width - 15.0F */
    private static final float GEAR_RIGHT_OFFSET_SINGLE = 15.0f;

    /** Позиция X шестерёнки (от правого края) с checkbox - оригинал: x + width - 27.0F */
    private static final float GEAR_RIGHT_OFFSET_WITH_CHECKBOX = 27.0f;

    /** Round чекбокса - оригинал CheckComponent: 1.5F */
    private static final float CHECKBOX_ROUND = 1.5f;

    /** Thickness outline чекбокса - оригинал CheckComponent: 2.0F */
    private static final float CHECKBOX_THICKNESS = 2.0f;

    /** Softness чекбокса - оригинал CheckComponent: 0.5F */
    private static final float CHECKBOX_SOFTNESS = 0.5f;

    /** Размер галочки внутри checkbox - оригинал CheckComponent: 4.0 */
    private static final float CHECK_SIZE = 4.0f;

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    /** Ширина под wrap (оригинал: width - 42.0F - textOffset) */
    private static final float WRAP_RIGHT_MARGIN = 42.0f;

    /** Размер шрифта для имени настройки (оригинал: Fonts.getSize(14, INTER_BOLD)) */
    private static final int NAME_FONT_SIZE = 14;

    /** Hover area чекбокса (оригинал: 7x7 в isHover, не 8x8 как размер рендера) */
    private static final float CHECKBOX_HOVER_SIZE = 7.0f;

    /** X-offset чекбокса для hover (оригинал: x + width - 16.0F, не 15!) */
    private static final float CHECKBOX_HOVER_RIGHT_OFFSET = 16.0f;

    private final GroupSetting groupSetting;
    private final Animation rotationAnimation = Animations.create(600, 1.0, EasingFunction.EASE_IN_OUT);

    /** Анимация alpha чекбокса при toggle (300ms) — 1:1 оригинал CheckComponent.alphaAnimation */
    private final Animation checkAlphaAnimation = Animations.decelerate(300, 255.0);

    /** Анимация scale галочки при toggle (200ms) — 1:1 оригинал CheckComponent.stencilAnimation */
    private final Animation checkStencilAnimation = Animations.decelerate(200, CHECKBOX_SIZE);

    // ═══════════════════════════════════════════════════════════════
    // Конструктор
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт компонент группы настроек.
     *
     * @param setting настройка типа Group
     */
    public GroupSettingComponent(@NotNull GroupSetting setting) {
        super(setting);
        this.groupSetting = setting;
    }

    // ═══════════════════════════════════════════════════════════════
    // Render
    // ═══════════════════════════════════════════════════════════════

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        updateVisibilityAnimation();

        float textOffset = getTextOffset();

        // 1:1 оригинал GroupComponent: StringUtil.wrap(name, (int)(width - 42.0F - textOffset), 14)
        String wrapped = StringUtil.wrap(groupSetting.displayName(), (int) (width - WRAP_RIGHT_MARGIN - textOffset), NAME_FONT_SIZE);
        float wrappedHeight = Fonts.getSize(NAME_FONT_SIZE).getStringHeight(wrapped);
        // 1:1 оригинал: height = (int)(18.0F + Math.max(0.0F, (wrappedHeight - 14.0F) / 2.0F))
        height = (int) (DEFAULT_HEIGHT + Math.max(0.0f, (wrappedHeight - 14.0f) / 2.0f));

        FontRenderer nameFont = Fonts.getSize(NAME_FONT_SIZE, Fonts.Type.INTER_BOLD);

        boolean isWindowOpen = isGroupWindowOpen();

        // Рендерим иконку сброса
        resetIcon.position(x, y)
                 .alpha(currentAlpha)
                 .modified(isModified())
                 .render(context, mouseX, mouseY);

        // Рендерим текст настройки (слева)
        // 1:1 оригинал: Fonts.getSize(14, INTER_BOLD).drawString(matrix, wrapped, textX, y + 9.0F, textColor)
        float textX = x + PADDING_LEFT + textOffset;
        float textY = y + 9.0f;
        int textColor = GuiColors.multAlpha(GuiColors.TEXT_COLOR, currentAlpha);
        nameFont.drawString(context.getMatrices(), wrapped, textX, textY, textColor);

        // Рендерим элементы справа (1:1 из оригинала GroupComponent)
        if (groupSetting.hasCheckbox()) {
            // С чекбоксом: [checkbox справа] [gear левее]
            // Оригинал: checkComponent.position(x + width - 15.0F, y + height / 2 - 3.5F)
            float checkboxX = x + width - CHECKBOX_RIGHT_OFFSET;
            float checkboxY = y + height / 2.0f - 3.5f;
            renderCheckbox(context, checkboxX, checkboxY);

            // Оригинал: settingComponent.position(x + width - 27.0F, y + height / 2 - 2.0F)
            float gearX = x + width - GEAR_RIGHT_OFFSET_WITH_CHECKBOX;
            float gearY = y + height / 2.0f - 2.0f;
            renderGearIcon(context, gearX, gearY, isWindowOpen, mouseX, mouseY);
        } else {
            // Без чекбокса: только [gear]
            // Оригинал: settingComponent.position(x + width - 15.0F, y + height / 2 - 2.0F)
            float gearX = x + width - GEAR_RIGHT_OFFSET_SINGLE;
            float gearY = y + height / 2.0f - 2.0f;
            renderGearIcon(context, gearX, gearY, isWindowOpen, mouseX, mouseY);
        }
    }

    /**
     * Рендерит чекбокс для toggle группы.
     * 1:1 из оригинала CheckComponent.java (анимации alphaAnimation + stencilAnimation закрыты).
     *
     * <p>Оригинал CheckComponent:</p>
     * <ul>
     *   <li>alphaAnimation: DecelerateAnimation 300ms, 255.0 → fill fade при toggle</li>
     *   <li>stencilAnimation: DecelerateAnimation 200ms, 8.0 → scale галочки при toggle</li>
     *   <li>fill: MathUtil.applyOpacity(stateColor, opacity) — только animation opacity</li>
     *   <li>outline: outlineStateColor — без модификации opacity в оригинале (RECODE добавляет currentAlpha для visibility fade)</li>
     * </ul>
     */
    private void renderCheckbox(DrawContext context, float checkboxX, float checkboxY) {
        boolean enabled = groupSetting.isEnabled();

        // Обновляем анимации (1:1 оригинал CheckComponent)
        checkAlphaAnimation.setDirection(enabled ? Direction.FORWARDS : Direction.BACKWARDS);
        checkStencilAnimation.setDirection(enabled ? Direction.FORWARDS : Direction.BACKWARDS);

        float alphaValue = checkAlphaAnimation.getOutputFloat();  // 0-255
        float scaleValue = checkStencilAnimation.getOutputFloat(); // 0-8

        // Цвета (1:1 из оригинала CheckComponent)
        int stateColor = enabled ? GuiColors.CLIENT_COLOR : GuiColors.GUI_RECT_COLOR;
        int outlineStateColor = enabled ? GuiColors.CLIENT_COLOR : GuiColors.OUTLINE_COLOR;

        // Visibility alpha (0-255) — для fade при скрытии/показе компонента
        int visAlpha = (int)(currentAlpha * 255);

        // Fill: toggle animation × visibility (1:1 оригинал: MathUtil.applyOpacity(stateColor, opacity))
        int animatedAlpha = (int)(alphaValue * visAlpha / 255);
        int bgColor = (animatedAlpha << 24) | (stateColor & 0x00FFFFFF);

        // Outline: только visibility alpha (оригинал: outlineStateColor без анимации)
        int outlineColor = (visAlpha << 24) | (outlineStateColor & 0x00FFFFFF);

        // Рендер через ShapeRenderer (1:1 из оригинала CheckComponent):
        // rectangle().render(ShapeProperties.create(matrix, x, y, 8.0, 8.0)
        //   .round(1.5F).thickness(2.0F).softness(0.5F)
        //   .outlineColor(outlineStateColor).color(MathUtil.applyOpacity(stateColor, opacity)).build())
        Holo.Project.rendering.util.ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            checkboxX, checkboxY, CHECKBOX_SIZE, CHECKBOX_SIZE,
            CHECKBOX_ROUND,      // 1.5f
            CHECKBOX_THICKNESS,  // 2.0f
            CHECKBOX_SOFTNESS,   // 0.5f
            bgColor,
            outlineColor
        );

        // Галочка со scale-анимацией (1:1 оригинал CheckComponent.stencilAnimation)
        // Оригинал: scale = stencilAnimation.getOutput() / 8.0F → scale 0→1
        //           image().setTexture("check.png").render(...color(applyOpacity(-1, opacity)).build())
        float normalizedScale = scaleValue / CHECKBOX_SIZE;  // 0.0-1.0
        if (normalizedScale > 0.01f) {
            // Combined alpha: animation alpha × visibility alpha
            float checkMarkAlpha = alphaValue / 255.0f * currentAlpha;

            float centerX = checkboxX + CHECKBOX_SIZE / 2.0f;
            float centerY = checkboxY + CHECKBOX_SIZE / 2.0f;

            context.getMatrices().push();
            context.getMatrices().translate(centerX, centerY, 0.0f);
            context.getMatrices().scale(normalizedScale, normalizedScale, 1.0f);
            context.getMatrices().translate(-centerX, -centerY, 0.0f);

            // Рисуем текстуру check.png (1:1 с оригиналом)
            float checkX = checkboxX + 2.0f;
            float checkY = checkboxY + 2.0f;
            com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, checkMarkAlpha);
            context.drawTexture(
                net.minecraft.client.render.RenderLayer::getGuiTextured,
                GuiTextures.CHECK,
                (int) checkX, (int) checkY,
                0.0f, 0.0f,
                (int) CHECK_SIZE, (int) CHECK_SIZE,
                (int) CHECK_SIZE, (int) CHECK_SIZE
            );
            com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
            context.getMatrices().pop();
        }
    }

    /**
     * Рендерит иконку шестерёнки.
     * 1:1 из оригинала SettingComponent.java
     */
    private void renderGearIcon(DrawContext context, float gearX, float gearY, boolean isOpen, int mouseX, int mouseY) {
        // Цвет иконки (оригинал: -5263172 = 0xFFAFAFBC когда isOpen, иначе нет логики hover)
        // В оригинале SettingComponent.java используется только один цвет: -5263172
        // Но у нас добавим hover эффект для UX
        int iconColor = GuiColors.withAlpha(0xAFAFBC, currentAlpha);

        rotationAnimation.setDirection(isOpen ? Direction.FORWARDS : Direction.BACKWARDS);
        float rotationProgress = rotationAnimation.getOutputFloat();
        float rotationAngle = 90.0f + rotationProgress * 360.0f;
        float centerX = gearX + 3.5f;
        float centerY = gearY + 3.5f;
        context.getMatrices().push();
        context.getMatrices().translate(centerX, centerY, 0.0f);
        context.getMatrices().multiply(RotationAxis.POSITIVE_Z.rotationDegrees(rotationAngle));
        context.getMatrices().translate(-centerX, -centerY, 0.0f);

        // Рисуем текстуру settings.png (1:1 с оригиналом)
        // Оригинал: image().setTexture("textures/settings.png").render(
        //   ShapeProperties.create(matrix, x, y, 7.0, 7.0).color(-5263172).build());
        com.mojang.blaze3d.systems.RenderSystem.setShaderColor(
            ((iconColor >> 16) & 0xFF) / 255.0f,
            ((iconColor >> 8) & 0xFF) / 255.0f,
            (iconColor & 0xFF) / 255.0f,
            ((iconColor >> 24) & 0xFF) / 255.0f
        );
        context.drawTexture(
            net.minecraft.client.render.RenderLayer::getGuiTextured,
            GuiTextures.SETTINGS,
            (int) gearX, (int) gearY,
            0.0f, 0.0f,  // u, v (float)
            (int) GEAR_ICON_SIZE, (int) GEAR_ICON_SIZE,
            (int) GEAR_ICON_SIZE, (int) GEAR_ICON_SIZE
        );
        com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        context.getMatrices().pop();
    }

    /**
     * Проверяет, открыто ли окно группы.
     */
    private boolean isGroupWindowOpen() {
        WindowManager windowManager = WindowManager.getInstance();
        AbstractWindow existing = windowManager.findWindow(w ->
            w instanceof GroupWindow gw && gw.getSetting() == groupSetting
        );
        return existing != null;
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
            groupSetting.reset();
            return true;
        }

        // Клик по чекбоксу
        if (button == 0 && groupSetting.hasCheckbox() && isCheckboxHovered(mouseX, mouseY)) {
            boolean wasEnabled = groupSetting.isEnabled();
            groupSetting.toggle();
            if (wasEnabled) {
                GuiSounds.turnOff();
            } else {
                GuiSounds.turnOn();
            }
            return true;
        }

        // Клик по шестерёнке
        if (button == 0 && isGearHovered(mouseX, mouseY)) {
            toggleGroupWindow((int) mouseX, (int) mouseY);
            return true;
        }

        return false;
    }

    /**
     * Проверяет, наведена ли мышь на чекбокс.
     * 1:1 из оригинала GroupComponent.isHover():
     * {@code MathUtil.isHovered(mouseX, mouseY, x + width - 16.0F, y + height / 2 - 3.5F, 7.0, 7.0)}
     * Примечание: оригинал использует x-16 / 7x7 для hover (не x-15 / 8x8 как рендер).
     */
    private boolean isCheckboxHovered(double mouseX, double mouseY) {
        if (!groupSetting.hasCheckbox()) {
            return false;
        }
        // 1:1 оригинал: x + width - 16.0F, 7x7
        float checkboxX = x + width - CHECKBOX_HOVER_RIGHT_OFFSET;
        float checkboxY = y + height / 2.0f - 3.5f;
        return GuiMath.isHovered(mouseX, mouseY, checkboxX, checkboxY, CHECKBOX_HOVER_SIZE, CHECKBOX_HOVER_SIZE);
    }

    /**
     * Проверяет, наведена ли мышь на шестерёнку.
     * 1:1 из оригинала GroupComponent:
     * - с checkbox: MathUtil.isHovered(mouseX, mouseY, x + width - 27.0F, y + height / 2 - 2.0F, 12.0, 12.0)
     * - без checkbox: MathUtil.isHovered(mouseX, mouseY, x + width - 15.0F, y + height / 2 - 2.0F, 12.0, 12.0)
     */
    private boolean isGearHovered(double mouseX, double mouseY) {
        float gearX;
        if (groupSetting.hasCheckbox()) {
            gearX = x + width - GEAR_RIGHT_OFFSET_WITH_CHECKBOX;
        } else {
            gearX = x + width - GEAR_RIGHT_OFFSET_SINGLE;
        }
        float gearY = y + height / 2.0f - 2.0f;
        // Hover area = 12x12 (GEAR_HOVER_SIZE) как в оригинале
        return GuiMath.isHovered(mouseX, mouseY, gearX, gearY, GEAR_HOVER_SIZE, GEAR_HOVER_SIZE);
    }

    // ═══════════════════════════════════════════════════════════════
    // Hover (1:1 из оригинала GroupComponent.isHover)
    // ═══════════════════════════════════════════════════════════════

    /**
     * Проверяет наведение на компонент.
     * 1:1 из оригинала GroupComponent.isHover():
     * <ul>
     *   <li>Проверка visibility</li>
     *   <li>Checkbox area (if hasCheckbox): x+width-16, y+h/2-3.5, 7x7</li>
     *   <li>Gear area (if hasCheckbox): x+width-27, y+h/2-2, 12x12</li>
     *   <li>Gear area (no checkbox): x+width-15, y+h/2-2, 12x12</li>
     *   <li>Текстовая область: x+9, y+6, width-27, height-12</li>
     * </ul>
     */
    @Override
    public boolean isHover(double mouseX, double mouseY) {
        if (!setting.isVisible()) {
            return false;
        }
        // 1:1 оригинал: checkbox area
        if (groupSetting.hasCheckbox()
                && GuiMath.isHovered(mouseX, mouseY,
                    x + width - CHECKBOX_HOVER_RIGHT_OFFSET,
                    y + height / 2.0f - 3.5f,
                    CHECKBOX_HOVER_SIZE, CHECKBOX_HOVER_SIZE)) {
            return true;
        }
        // 1:1 оригинал: gear area
        if (groupSetting.hasCheckbox()) {
            if (GuiMath.isHovered(mouseX, mouseY,
                    x + width - GEAR_RIGHT_OFFSET_WITH_CHECKBOX,
                    y + height / 2.0f - 2.0f,
                    GEAR_HOVER_SIZE, GEAR_HOVER_SIZE)) {
                return true;
            }
        } else {
            if (GuiMath.isHovered(mouseX, mouseY,
                    x + width - GEAR_RIGHT_OFFSET_SINGLE,
                    y + height / 2.0f - 2.0f,
                    GEAR_HOVER_SIZE, GEAR_HOVER_SIZE)) {
                return true;
            }
        }
        // 1:1 оригинал: текстовая область
        // MathUtil.isHovered(mouseX, mouseY, x + 9.0F, y + 6.0F, width - 27.0F, height - 12.0F)
        return GuiMath.isHovered(mouseX, mouseY,
                x + PADDING_LEFT, y + 6.0f,
                width - 27.0f, height - 12.0f);
    }

    /**
     * Открывает/закрывает окно группы.
     * 1:1 из оригинала GroupComponent.spawnWindow()
     */
    private void toggleGroupWindow(int mouseX, int mouseY) {
        WindowManager windowManager = WindowManager.getInstance();

        // Ищем существующее окно
        GroupWindow existing = (GroupWindow) windowManager.findWindow(w ->
            w instanceof GroupWindow gw && gw.getSetting() == groupSetting
        );

        if (existing != null) {
            // Закрываем (+ рекурсивно закрываем дочерние GroupWindow)
            closeChildGroupWindows(groupSetting);
            windowManager.close(existing);
        } else {
            // Открываем

            // Оригинал: windowWidth = 137, windowHeight = 200
            int windowWidth = 137;
            int windowHeight = 200;

            // Оригинал: mouseX + 5, mouseY + 5
            int windowX = mouseX + 5;
            int windowY = mouseY + 5;

            MinecraftClient client = MinecraftClient.getInstance();
            int screenWidth = client.getWindow().getScaledWidth();
            int screenHeight = client.getWindow().getScaledHeight();

            // Clamp to screen bounds
            windowX = Math.max(0, Math.min(windowX, screenWidth - windowWidth));
            windowY = Math.max(0, Math.min(windowY, screenHeight - windowHeight));

            GroupWindow groupWindow = new GroupWindow(groupSetting);
            // Оригинал: .position(windowX, windowY).size(windowWidth, 23.0F).draggable(false)
            groupWindow.position(windowX, windowY)
                       .size(windowWidth, 23.0f)
                       .draggable(false);
            windowManager.add(groupWindow);
        }
    }

    /**
     * Рекурсивно закрывает дочерние GroupWindow.
     * 1:1 из оригинала GroupComponent.closeChildGroupWindows()
     */
    private void closeChildGroupWindows(GroupSetting parentSetting) {
        WindowManager windowManager = WindowManager.getInstance();

        for (var childSetting : parentSetting.children()) {
            if (childSetting instanceof GroupSetting childGroup) {
                // Рекурсивно закрываем дочерние
                closeChildGroupWindows(childGroup);

                // Закрываем окно этой группы
                GroupWindow childWindow = (GroupWindow) windowManager.findWindow(w ->
                    w instanceof GroupWindow gw && gw.getSetting() == childGroup
                );
                if (childWindow != null) {
                    windowManager.close(childWindow);
                }
            }
        }
    }
}
