/**
 * Панель настроек фичи для Dev GUI.
 *
 * <p>Отображает список настроек выбранной фичи с виджетами.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.devgui.widget;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.Setting;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public final class FeatureSettingsPanel {

    // Layout
    private static final int HEADER_HEIGHT = 24;
    private static final int PADDING = 8;
    private static final int WIDGET_GAP = 4;

    // Colors
    private static final int PANEL_BG = 0xB8111318;
    private static final int PANEL_BORDER = 0x40303840;
    private static final int HEADER_BG = 0xC0181C24;
    private static final int HEADER_TEXT = 0xFFFFFFFF;
    private static final int HEADER_ACCENT = 0xFF4FC3F7;
    private static final int DESC_TEXT = 0xFF808890;
    private static final int CLOSE_BTN = 0xFF606878;
    private static final int CLOSE_BTN_HOVER = 0xFFFFFFFF;

    @Nullable
    private Feature feature;

    @Nullable
    private List<SettingWidget> widgets;

    /** Scroll offset */
    private int scrollOffset = 0;
    private int maxScrollOffset = 0;

    /** Размеры панели (устанавливаются извне) */
    private int panelX, panelY, panelWidth, panelHeight;

    /** Текущая позиция мыши для hover */
    private int mouseX, mouseY;

    /** Виджет, который сейчас перетаскивают (для slider) */
    @Nullable
    private SettingWidget draggingWidget;

    /**
     * Устанавливает фичу для отображения.
     *
     * @param feature фича или null для скрытия панели
     */
    public void setFeature(@Nullable Feature feature) {
        this.feature = feature;
        this.scrollOffset = 0;
        this.draggingWidget = null;

        if (feature == null) {
            this.widgets = null;
            return;
        }

        // Создаём виджеты для всех настроек
        this.widgets = new ArrayList<>();
        FeatureSettings settings = feature.settings();

        for (Setting<?> setting : settings.all()) {
            SettingWidget widget = SettingWidgetFactory.create(setting);
            if (widget != null) {
                widgets.add(widget);
            } else {
                HoloLogger.warn(
                    "Dev GUI settings panel skipped unsupported setting '{}' ({}) for feature '{}'",
                    setting.id(),
                    setting.type(),
                    feature.id()
                );
            }
        }
    }

    /**
     * Проверяет, отображается ли панель.
     */
    public boolean isVisible() {
        return feature != null;
    }

    /**
     * Закрывает панель.
     */
    public void close() {
        setFeature(null);
    }

    /**
     * Возвращает текущую фичу.
     */
    @Nullable
    public Feature getFeature() {
        return feature;
    }

    /**
     * Устанавливает границы панели.
     */
    public void setBounds(int x, int y, int width, int height) {
        this.panelX = x;
        this.panelY = y;
        this.panelWidth = width;
        this.panelHeight = height;
    }

    /**
     * Рендерит панель.
     */
    public void render(@NotNull DrawContext context, int mouseX, int mouseY) {
        if (feature == null || widgets == null) return;

        this.mouseX = mouseX;
        this.mouseY = mouseY;

        TextRenderer textRenderer = MinecraftClient.getInstance().textRenderer;

        // Фон панели
        context.fill(panelX, panelY, panelX + panelWidth, panelY + panelHeight, PANEL_BG);

        // Border
        context.fill(panelX, panelY, panelX + panelWidth, panelY + 1, PANEL_BORDER);
        context.fill(panelX, panelY + panelHeight - 1, panelX + panelWidth, panelY + panelHeight, PANEL_BORDER);
        context.fill(panelX, panelY, panelX + 1, panelY + panelHeight, PANEL_BORDER);
        context.fill(panelX + panelWidth - 1, panelY, panelX + panelWidth, panelY + panelHeight, PANEL_BORDER);

        // Header
        context.fill(panelX + 1, panelY + 1, panelX + panelWidth - 1, panelY + HEADER_HEIGHT, HEADER_BG);

        // Название фичи
        String title = feature.displayName();
        context.drawTextWithShadow(textRenderer, title, panelX + PADDING, panelY + (HEADER_HEIGHT - 9) / 2, HEADER_ACCENT);

        // Кнопка закрытия [X]
        String closeBtn = "✕";
        int closeBtnX = panelX + panelWidth - PADDING - textRenderer.getWidth(closeBtn);
        int closeBtnY = panelY + (HEADER_HEIGHT - 9) / 2;
        boolean closeHovered = mouseX >= closeBtnX - 2 && mouseX < closeBtnX + textRenderer.getWidth(closeBtn) + 2 &&
                               mouseY >= closeBtnY - 2 && mouseY < closeBtnY + 11;
        context.drawTextWithShadow(textRenderer, closeBtn, closeBtnX, closeBtnY, closeHovered ? CLOSE_BTN_HOVER : CLOSE_BTN);

        // Область для виджетов
        int contentTop = panelY + HEADER_HEIGHT + PADDING;
        int contentBottom = panelY + panelHeight - PADDING;
        int contentHeight = contentBottom - contentTop;

        // Вычисляем max scroll
        int totalHeight = 0;
        for (SettingWidget widget : widgets) {
            totalHeight += widget.height() + WIDGET_GAP;
        }
        totalHeight -= WIDGET_GAP; // Убираем последний gap
        maxScrollOffset = Math.max(0, totalHeight - contentHeight);
        scrollOffset = Math.max(0, Math.min(scrollOffset, maxScrollOffset));

        // Scissor для виджетов
        context.enableScissor(panelX + PADDING, contentTop, panelX + panelWidth - PADDING, contentBottom);

        // Рендерим виджеты
        int y = contentTop - scrollOffset;
        int widgetWidth = panelWidth - PADDING * 2;

        for (SettingWidget widget : widgets) {
            boolean widgetVisible = y + widget.height() > contentTop && y < contentBottom;
            if (widgetVisible) {
                boolean hovered = mouseX >= panelX + PADDING && mouseX < panelX + panelWidth - PADDING &&
                                  mouseY >= y && mouseY < y + widget.height();
                widget.render(context, panelX + PADDING, y, widgetWidth, mouseX, mouseY, hovered);
            }
            y += widget.height() + WIDGET_GAP;
        }

        context.disableScissor();

        // Scrollbar если нужен
        if (maxScrollOffset > 0) {
            renderScrollbar(context, contentTop, contentHeight);
        }
    }

    private void renderScrollbar(DrawContext context, int contentTop, int contentHeight) {
        int scrollbarX = panelX + panelWidth - 6;
        int scrollbarWidth = 4;

        // Track
        context.fill(scrollbarX, contentTop, scrollbarX + scrollbarWidth, contentTop + contentHeight, 0x30303840);

        // Thumb
        float ratio = (float) contentHeight / (contentHeight + maxScrollOffset);
        int thumbHeight = Math.max(16, (int) (contentHeight * ratio));
        int thumbY = contentTop + (int) ((float) scrollOffset / maxScrollOffset * (contentHeight - thumbHeight));

        context.fill(scrollbarX, thumbY, scrollbarX + scrollbarWidth, thumbY + thumbHeight, 0x804FC3F7);
    }

    /**
     * Обработка скролла.
     */
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        if (feature == null) return false;

        // Проверяем, что мышь над панелью
        if (mouseX >= panelX && mouseX < panelX + panelWidth &&
            mouseY >= panelY && mouseY < panelY + panelHeight) {
            scrollOffset -= (int) (amount * 12);
            scrollOffset = Math.max(0, Math.min(scrollOffset, maxScrollOffset));
            return true;
        }
        return false;
    }

    /**
     * Обработка клика.
     */
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (feature == null || widgets == null) return false;

        // Проверяем клик вне панели — закрываем
        if (mouseX < panelX || mouseX >= panelX + panelWidth ||
            mouseY < panelY || mouseY >= panelY + panelHeight) {
            return false;
        }

        TextRenderer textRenderer = MinecraftClient.getInstance().textRenderer;

        // Кнопка закрытия
        String closeBtn = "✕";
        int closeBtnX = panelX + panelWidth - PADDING - textRenderer.getWidth(closeBtn);
        int closeBtnY = panelY + (HEADER_HEIGHT - 9) / 2;
        if (mouseX >= closeBtnX - 2 && mouseX < closeBtnX + textRenderer.getWidth(closeBtn) + 2 &&
            mouseY >= closeBtnY - 2 && mouseY < closeBtnY + 11) {
            close();
            return true;
        }

        // Клик по виджетам
        int contentTop = panelY + HEADER_HEIGHT + PADDING;
        int y = contentTop - scrollOffset;
        int widgetWidth = panelWidth - PADDING * 2;

        for (SettingWidget widget : widgets) {
            if (mouseY >= y && mouseY < y + widget.height()) {
                if (widget.mouseClicked(mouseX, mouseY, button, panelX + PADDING, y, widgetWidth)) {
                    draggingWidget = widget;
                    return true;
                }
            }
            y += widget.height() + WIDGET_GAP;
        }

        return true; // Поглощаем клик внутри панели
    }

    /**
     * Обработка отпускания мыши.
     */
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (draggingWidget != null) {
            draggingWidget.mouseReleased(mouseX, mouseY, button);
            draggingWidget = null;
            return true;
        }
        return false;
    }

    /**
     * Обработка перетаскивания.
     */
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (draggingWidget != null && widgets != null) {
            int contentTop = panelY + HEADER_HEIGHT + PADDING;
            int y = contentTop - scrollOffset;
            int widgetWidth = panelWidth - PADDING * 2;

            for (SettingWidget widget : widgets) {
                if (widget == draggingWidget) {
                    return widget.mouseDragged(mouseX, mouseY, button, deltaX, deltaY, panelX + PADDING, y, widgetWidth);
                }
                y += widget.height() + WIDGET_GAP;
            }
        }
        return false;
    }
}
