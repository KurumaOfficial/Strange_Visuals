/**
 * Базовый интерфейс виджета настройки.
 *
 * <p>Каждый тип настройки имеет свой виджет для рендера и обработки ввода.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.devgui.widget;

import Holo.Project.api.feature.setting.Setting;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

public interface SettingWidget {

    /**
     * Настройка, которую отображает виджет.
     */
    @NotNull
    Setting<?> setting();

    /**
     * Высота виджета в пикселях.
     */
    int height();

    /**
     * Рендерит виджет.
     *
     * @param context  контекст рендера
     * @param x        левый край
     * @param y        верхний край
     * @param width    доступная ширина
     * @param mouseX   X мыши
     * @param mouseY   Y мыши
     * @param hovered  true если мышь над виджетом
     */
    void render(@NotNull DrawContext context, int x, int y, int width, int mouseX, int mouseY, boolean hovered);

    /**
     * Обработка клика мыши.
     *
     * @param mouseX X мыши
     * @param mouseY Y мыши
     * @param button кнопка (0=LMB, 1=RMB, 2=MMB)
     * @param x      левый край виджета
     * @param y      верхний край виджета
     * @param width  ширина виджета
     * @return true если клик обработан
     */
    boolean mouseClicked(double mouseX, double mouseY, int button, int x, int y, int width);

    /**
     * Обработка отпускания мыши.
     */
    default boolean mouseReleased(double mouseX, double mouseY, int button) {
        return false;
    }

    /**
     * Обработка перетаскивания мыши.
     */
    default boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY, int x, int y, int width) {
        return false;
    }
}
