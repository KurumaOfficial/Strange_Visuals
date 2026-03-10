/**
 * Менеджер всплывающих окон для GUI Theme 1.
 *
 * <p>Управляет жизненным циклом окон:</p>
 * <ul>
 *   <li>Добавление/удаление окон</li>
 *   <li>Z-ordering (последнее кликнутое - сверху)</li>
 *   <li>Анимации открытия/закрытия</li>
 *   <li>Проброс событий мыши/клавиатуры</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.window;

import Holo.Project.theme.gui.t1.component.ModuleDescriptionComponent;
import Holo.Project.theme.gui.t1.component.setting.AbstractSettingComponent;
import Holo.Project.theme.gui.t1.window.component.AbstractComponent;
import Holo.Project.theme.gui.t1.window.component.AlphaComponent;
import Holo.Project.theme.gui.t1.window.component.ColorEditorComponent;
import Holo.Project.theme.gui.t1.window.component.ColorPresetComponent;
import Holo.Project.theme.gui.t1.window.component.HueComponent;
import Holo.Project.theme.gui.t1.window.component.SaturationComponent;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public final class WindowManager {

    // ═══════════════════════════════════════════════════════════════
    // Singleton
    // ═══════════════════════════════════════════════════════════════

    private static final WindowManager INSTANCE = new WindowManager();

    public static WindowManager getInstance() {
        return INSTANCE;
    }

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    private final List<AbstractWindow> windows = new ArrayList<>();

    @Nullable
    private ModuleDescriptionComponent descriptionComponent;

    private WindowManager() {
    }

    // ═══════════════════════════════════════════════════════════════
    // Управление окнами
    // ═══════════════════════════════════════════════════════════════

    /**
     * Добавляет окно.
     *
     * @param window окно для добавления
     */
    public void add(@NotNull AbstractWindow window) {
        windows.add(window);
    }

    /**
     * Устанавливает компонент описаний (tooltip для модулей/настроек).
     */
    public void setDescriptionComponent(@Nullable ModuleDescriptionComponent descriptionComponent) {
        this.descriptionComponent = descriptionComponent;
    }

    /**
     * Запускает анимацию закрытия окна.
     *
     * @param window окно для закрытия
     */
    public void close(@NotNull AbstractWindow window) {
        window.startCloseAnimation();
    }

    /**
     * Немедленно удаляет окно.
     *
     * @param window окно для удаления
     */
    public void remove(@NotNull AbstractWindow window) {
        windows.remove(window);
    }

    /**
     * Закрывает все окна.
     */
    public void closeAll() {
        for (AbstractWindow window : windows) {
            window.startCloseAnimation();
        }
    }

    /**
     * Возвращает список всех окон (read-only).
     *
     * @return копия списка окон
     */
    public List<AbstractWindow> getWindows() {
        return new ArrayList<>(windows);
    }

    /**
     * Ищет окно по типу.
     *
     * @param type класс окна
     * @return первое найденное окно или null
     */
    @Nullable
    @SuppressWarnings("unchecked")
    public <T extends AbstractWindow> T findWindow(@NotNull Class<T> type) {
        for (AbstractWindow window : windows) {
            if (type.isInstance(window)) {
                return (T) window;
            }
        }
        return null;
    }

    /**
     * Ищет окно по предикату.
     *
     * @param predicate условие поиска
     * @return первое найденное окно или null
     */
    @Nullable
    public AbstractWindow findWindow(@NotNull Predicate<AbstractWindow> predicate) {
        for (AbstractWindow window : windows) {
            if (predicate.test(window)) {
                return window;
            }
        }
        return null;
    }

    /**
     * Проверяет, есть ли окно над позицией.
     *
     * @param mouseX позиция X
     * @param mouseY позиция Y
     * @return true если мышь над каким-либо окном
     */
    public boolean isMouseOverAnyWindow(double mouseX, double mouseY) {
        for (AbstractWindow window : windows) {
            if (window.isHovered(mouseX, mouseY)) {
                return true;
            }
        }
        return false;
    }

    // ═══════════════════════════════════════════════════════════════
    // Render
    // ═══════════════════════════════════════════════════════════════

    /**
     * Рендерит все окна.
     *
     * @param context контекст рисования
     * @param mouseX  позиция мыши X
     * @param mouseY  позиция мыши Y
     * @param delta   дельта времени
     */
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Собираем окна для удаления
        List<AbstractWindow> toRemove = new ArrayList<>();

        // Рендерим в порядке z-order (первое - под остальными)
        for (AbstractWindow window : windows) {
            window.render(context, mouseX, mouseY, delta);

            // Проверяем завершение анимации закрытия
            if (window.isCloseAnimationFinished()) {
                toRemove.add(window);
            }
        }

        // Удаляем закрытые окна
        windows.removeAll(toRemove);

        updateWindowHoverDescriptions(mouseX, mouseY);
    }

    private void updateWindowHoverDescriptions(int mouseX, int mouseY) {
        if (descriptionComponent == null) {
            return;
        }

        boolean mouseOverWindow = false;
        for (int i = windows.size() - 1; i >= 0; i--) {
            AbstractWindow window = windows.get(i);
            if (window.isHovered(mouseX, mouseY)) {
                mouseOverWindow = true;
                handleWindowHoverDescriptions(window, mouseX, mouseY);
                break;
            }
        }

        if (!mouseOverWindow) {
            descriptionComponent.hide();
        }
    }

    private void handleWindowHoverDescriptions(AbstractWindow window, int mouseX, int mouseY) {
        if (window instanceof GroupWindow groupWindow) {
            for (AbstractSettingComponent settingComponent : groupWindow.getComponents()) {
                if (settingComponent.isHover(mouseX, mouseY)) {
                    descriptionComponent.setHoveredSetting(settingComponent.getSetting());
                    return;
                }
            }
        }

        if (window instanceof ColorWindow colorWindow) {
            for (AbstractComponent component : colorWindow.getComponents()) {
                if (component.isHover(mouseX, mouseY)) {
                    String descriptionKey = getColorComponentDescription(component);
                    if (descriptionKey != null && !descriptionKey.isEmpty()) {
                        descriptionComponent.setHoveredSettingDescription(descriptionKey);
                        return;
                    }
                }
            }
        }

        descriptionComponent.hide();
    }

    @Nullable
    private String getColorComponentDescription(@NotNull AbstractComponent component) {
        if (component instanceof HueComponent) {
            return "setting.color.hue.name";
        }
        if (component instanceof SaturationComponent) {
            return "setting.color.saturation.name";
        }
        if (component instanceof AlphaComponent) {
            return "setting.color.alpha.name";
        }
        if (component instanceof ColorEditorComponent) {
            return "setting.color.editor.name";
        }
        if (component instanceof ColorPresetComponent) {
            return "setting.color.preset.name";
        }
        return null;
    }

    // ═══════════════════════════════════════════════════════════════
    // Input (события в обратном порядке z-order)
    // ═══════════════════════════════════════════════════════════════

    /**
     * Обрабатывает клик мыши.
     *
     * @return true если клик обработан окном
     */
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // Обрабатываем в обратном порядке (сверху вниз по z-order)
        for (int i = windows.size() - 1; i >= 0; i--) {
            AbstractWindow window = windows.get(i);

            if (window.isHovered(mouseX, mouseY)) {
                // Перемещаем на верх z-order
                windows.remove(i);
                windows.add(window);

                // Передаём клик
                window.mouseClicked(mouseX, mouseY, button);
                return true;
            }
        }

        // Клик вне окон - закрываем все
        closeAll();
        return false;
    }

    /**
     * Обрабатывает отпускание мыши.
     */
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        boolean handled = false;
        for (AbstractWindow window : windows) {
            handled |= window.mouseReleased(mouseX, mouseY, button);
        }
        return handled;
    }

    /**
     * Обрабатывает перетаскивание мыши.
     */
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        boolean handled = false;
        for (AbstractWindow window : windows) {
            handled |= window.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
        }
        return handled;
    }

    /**
     * Обрабатывает скролл мыши.
     */
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        // В обратном порядке
        for (int i = windows.size() - 1; i >= 0; i--) {
            AbstractWindow window = windows.get(i);
            if (window.isHovered(mouseX, mouseY)) {
                if (window.mouseScrolled(mouseX, mouseY, amount)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Обрабатывает нажатие клавиши.
     */
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        // Только верхнее окно получает клавиатуру
        if (!windows.isEmpty()) {
            return windows.get(windows.size() - 1).keyPressed(keyCode, scanCode, modifiers);
        }
        return false;
    }

    /**
     * Обрабатывает отпускание клавиши.
     */
    public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        if (!windows.isEmpty()) {
            return windows.get(windows.size() - 1).keyReleased(keyCode, scanCode, modifiers);
        }
        return false;
    }

    /**
     * Обрабатывает ввод символа.
     */
    public boolean charTyped(char chr, int modifiers) {
        if (!windows.isEmpty()) {
            return windows.get(windows.size() - 1).charTyped(chr, modifiers);
        }
        return false;
    }
}
