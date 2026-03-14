/**
 * Окно группы настроек (GroupWindow).
 *
 * <p>Отображает вложенные настройки из GroupSetting во всплывающем окне.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.window;

import Holo.Project.api.feature.setting.GroupSetting;
import Holo.Project.api.feature.setting.Setting;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.theme.gui.t1.component.setting.AbstractSettingComponent;
import Holo.Project.theme.gui.t1.component.setting.SettingComponentFactory;
import Holo.Project.theme.gui.t1.component.setting.SelectSettingComponent;
import Holo.Project.theme.gui.t1.component.setting.MultiSelectSettingComponent;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.rendering.util.ScissorStack;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Окно с вложенными настройками группы.
 */
public final class GroupWindow extends AbstractWindow {

    // ═══════════════════════════════════════════════════════════════
    // Константы (1:1 из оригинала GroupWindow.java)
    // ═══════════════════════════════════════════════════════════════

    /** Ширина окна - оригинал: 137 */
    private static final int WINDOW_WIDTH = 137;

    /** Максимальная высота окна - оригинал: 200 */
    private static final int MAX_HEIGHT = 200;

    /** Высота заголовка - оригинал: Y компонентов начинается с y + 19.0F */
    private static final int HEADER_HEIGHT = 19;

    /** Нижний отступ - оригинал: height - 25.0F в формуле */
    private static final int BOTTOM_PADDING = 6;

    /** Round окна - оригинал: 4.0F */
    private static final float WINDOW_ROUND = 4.0f;

    /** Thickness outline - оригинал: 2.0F */
    private static final float WINDOW_THICKNESS = 2.0f;

    /** Softness - оригинал: 1.0F */
    private static final float WINDOW_SOFTNESS = 1.0f;

    /** Позиция заголовка Y - оригинал: y + 10.0F */
    private static final float TITLE_Y_OFFSET = 10.0f;

    /** Позиция заголовка X - оригинал: x + 9.0F */
    private static final float TITLE_X_OFFSET = 9.0f;

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    private final GroupSetting groupSetting;
    private final List<AbstractSettingComponent> components = new ArrayList<>();

    /** Кэш суммарной высоты компонентов */
    private int cachedComponentHeight = 0;

    /** Текущий scroll (как в оригинале) */
    private double scroll = 0.0;

    /** Сглаженный scroll (как в оригинале) */
    private double smoothedScroll = 0.0;

    // ═══════════════════════════════════════════════════════════════
    // Конструктор
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт окно группы настроек.
     * 1:1 из оригинала GroupWindow конструктор.
     *
     * @param groupSetting настройка-группа
     */
    public GroupWindow(@NotNull GroupSetting groupSetting) {
        this.groupSetting = groupSetting;

        // Оригинал: new SettingComponentAdder().addSettingComponent(setting.getSubSettings(), components)
        for (Setting<?> child : groupSetting.children()) {
            AbstractSettingComponent component = SettingComponentFactory.create(child);
            if (component != null) {
                components.add(component);
            }
        }

        // Оригинал: width = 137 (задаётся в spawnWindow)
        this.width = WINDOW_WIDTH;
        // Высота вычисляется динамически в drawWindow
        this.height = calculateComponentHeight();
    }

    /**
     * Вычисляет высоту на основе видимых компонентов.
     * 1:1 из оригинала GroupWindow.calculateComponentHeight()
     */
    private int calculateComponentHeight() {
        float offsetY = 0.0f;
        for (AbstractSettingComponent component : components) {
            if (component.getSetting().isVisible()) {
                offsetY += component.getHeight();
            }
        }
        // Оригинал: (int)(offsetY + 25.0F)
        return (int)(offsetY + 25.0f);
    }

    // ═══════════════════════════════════════════════════════════════
    // Render
    // ═══════════════════════════════════════════════════════════════

    @Override
    protected void drawWindow(DrawContext context, int mouseX, int mouseY, float delta) {
        // Оригинал: this.height = MathHelper.clamp(componentHeight, 0, 200)
        cachedComponentHeight = calculateComponentHeight();
        this.height = MathHelper.clamp(cachedComponentHeight, 0, MAX_HEIGHT);
        boolean isLimitedHeight = this.height == MAX_HEIGHT;

        // Фон окна через ShapeRenderer (1:1 из оригинала)
        // Оригинал: rectangle().render(ShapeProperties.create(matrix, x, y, width, height)
        //   .round(4.0F).thickness(2.0F).softness(1.0F)
        //   .outlineColor(ColorUtil.getOutline()).color(ColorUtil.getGuiRectColor(1.0F)).build())
        int bgColor = GuiColors.GUI_RECT_COLOR;  // getGuiRectColor(1.0F) = GUI_RECT_COLOR
        int outlineColor = GuiColors.OUTLINE_COLOR;

        Holo.Project.rendering.util.ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            x, y, width, height,
            WINDOW_ROUND,      // 4.0f
            WINDOW_THICKNESS,  // 2.0f
            WINDOW_SOFTNESS,   // 1.0f
            bgColor,
            outlineColor
        );

        // Заголовок (1:1 из оригинала)
        // Оригинал: Fonts.getSize(15, INTER_BOLD).drawString(matrix, setting.getLocalizedName(), x + 9.0F, y + 10.0F, ColorUtil.getText())
        String title = groupSetting.displayName();
        int titleColor = GuiColors.TEXT_COLOR;
        Fonts.getSize(15, Fonts.Type.INTER_BOLD)
            .drawString(context.getMatrices(), title, x + TITLE_X_OFFSET, y + TITLE_Y_OFFSET, titleColor);

        // Scissor для прокрутки (1:1 с оригиналом)
        if (isLimitedHeight) {
            ScissorStack.push(
                context,
                x, y + 23.0f, width, height - 28.0f
            );
        }

        // Рендерим компоненты (1:1 из оригинала: снизу вверх с offset)
        // Оригинал: for (int i = components.size() - 1; i >= 0; i--)
        //   component.y = y + 19.0F + offset + (height - 25.0F - component.height) + smoothedScroll
        //   offset -= component.height
        float offset = 0.0f;
        int totalHeight = 0;
        for (int i = components.size() - 1; i >= 0; i--) {
            AbstractSettingComponent component = components.get(i);
            if (!component.getSetting().isVisible()) {
                continue;
            }

            // Формула из оригинала: y + 19.0F + offset + (height - 25.0F - component.height) + smoothedScroll
            float componentY = (float) (y + HEADER_HEIGHT + offset + (height - 25.0f - component.getHeight()) + smoothedScroll);
            component.position(x, componentY);
            component.size(width, component.getHeight());

            component.render(context, mouseX, mouseY, delta);
            offset -= component.getHeight();
            totalHeight += (int) component.getHeight();
        }

        if (isLimitedHeight) {
            ScissorStack.pop(context);
        }

        // Deferred rendering: dropdown'\u044b рендерятся ПОСЛЕ скиссора (isLimitedHeight) или
        // сразу после цикла (isLimitedHeight=false), чтобы дропдаун не обрезался.
        for (AbstractSettingComponent comp : components) {
            if (comp instanceof SelectSettingComponent sel) {
                sel.renderDropdownDeferred(context, mouseX, mouseY);
            } else if (comp instanceof MultiSelectSettingComponent multi) {
                multi.renderDropdownDeferred(context, mouseX, mouseY);
            }
        }

        int maxScroll = (int) Math.max(0.0, totalHeight - (height - 23.0f));
        scroll = MathHelper.clamp(scroll, -maxScroll, 0.0);
        smoothedScroll = MathHelper.lerp(0.1, smoothedScroll, scroll);
    }

    // ═══════════════════════════════════════════════════════════════
    // Input
    // ═══════════════════════════════════════════════════════════════

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // RMB по заголовку закрывает окно (1:1)
        if (GuiMath.isHovered(mouseX, mouseY, x, y, width, HEADER_HEIGHT) && button == 1) {
            closeChildGroupWindows(groupSetting);
            WindowManager.getInstance().close(this);
            return true;
        }

        // Drag только по заголовку и только ЛКМ (1:1)
        draggable(GuiMath.isHovered(mouseX, mouseY, x, y, width, HEADER_HEIGHT) && button == 0);

        boolean isAnyComponentHovered = false;
        for (AbstractSettingComponent component : components) {
            if (component.isHover(mouseX, mouseY)) {
                isAnyComponentHovered = true;
                break;
            }
        }

        if (isAnyComponentHovered) {
            closeChildGroupWindows(groupSetting);
            for (AbstractSettingComponent component : components) {
                if (component.isHover(mouseX, mouseY) && component.mouseClicked(mouseX, mouseY, button)) {
                    return true;
                }
            }
            return super.mouseClicked(mouseX, mouseY, button);
        }

        for (AbstractSettingComponent component : components) {
            component.mouseClicked(mouseX, mouseY, button);
        }

        if (super.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        for (AbstractSettingComponent component : components) {
            component.mouseReleased(mouseX, mouseY, button);
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY)) {
            return true;
        }

        for (AbstractSettingComponent component : components) {
            if (component.mouseDragged(mouseX, mouseY, button, deltaX, deltaY)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        for (AbstractSettingComponent component : components) {
            component.keyPressed(keyCode, scanCode, modifiers);
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        for (AbstractSettingComponent component : components) {
            component.charTyped(chr, modifiers);
        }
        return super.charTyped(chr, modifiers);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        boolean scrolled = this.height == MAX_HEIGHT
            && GuiMath.isHovered(mouseX, mouseY, x, y, width, height);
        if (scrolled) {
            scroll += amount * 20.0;
        }

        for (AbstractSettingComponent component : components) {
            component.mouseScrolled(mouseX, mouseY, amount);
        }

        return scrolled;
    }

    @Override
    public boolean isHovered(double mouseX, double mouseY) {
        for (AbstractSettingComponent component : components) {
            if (component.isHover(mouseX, mouseY)) {
                return true;
            }
        }

        return super.isHovered(mouseX, mouseY);
    }

    private void closeChildGroupWindows(GroupSetting parentSetting) {
        List<AbstractWindow> windowsCopy = WindowManager.getInstance().getWindows();

        for (Setting<?> childSetting : parentSetting.children()) {
            if (childSetting instanceof GroupSetting childGroup) {
                closeChildGroupWindows(childGroup);

                for (AbstractWindow window : windowsCopy) {
                    if (window instanceof GroupWindow groupWindow && groupWindow.getSetting() == childGroup) {
                        WindowManager.getInstance().close(window);
                        break;
                    }
                }
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // Getters
    // ═══════════════════════════════════════════════════════════════

    /**
     * Возвращает настройку-группу.
     */
    public GroupSetting getSetting() {
        return groupSetting;
    }

    /**
     * Возвращает список компонентов настроек.
     */
    public List<AbstractSettingComponent> getComponents() {
        return new ArrayList<>(components);
    }
}
