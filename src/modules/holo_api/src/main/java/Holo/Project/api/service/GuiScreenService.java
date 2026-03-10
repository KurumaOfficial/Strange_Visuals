/**
 * Сервис для открытия GUI экрана Holo.
 *
 * <p>Обеспечивает единую точку входа для открытия главного GUI,
 * независимо от того, какая тема активна (Dev GUI, Theme 1/2/3 и т.д.).</p>
 *
 * <p>Реализация в holo_core, использование из holo_hooks для keybinding.</p>
 *
 * <h2>Архитектурная важность:</h2>
 * <ul>
 *   <li>Keybinding в holo_hooks НЕ должен знать про конкретные темы</li>
 *   <li>Открытие GUI происходит через этот сервис</li>
 *   <li>Сервис решает, какой Screen создать на основе активной темы</li>
 * </ul>
 *
 * <h2>Использование:</h2>
 * <pre>{@code
 * // В holo_hooks при нажатии keybind
 * GuiScreenService guiService = services.get(GuiScreenService.class).orElse(null);
 * if (guiService != null) {
 *     Screen screen = guiService.createMainGuiScreen();
 *     if (screen != null) {
 *         MinecraftClient.getInstance().setScreen(screen);
 *     }
 * }
 * }</pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.service;

import net.minecraft.client.gui.screen.Screen;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface GuiScreenService {

    /**
     * Создаёт главный GUI экран на основе активной темы.
     *
     * <p>Логика выбора темы:</p>
     * <ol>
     *   <li>Если есть активная GUI тема — создаёт Screen с её renderer</li>
     *   <li>Если активная тема не найдена — fallback на дефолтную тему</li>
     *   <li>Если тем вообще нет — возвращает null (не крашим игру)</li>
     * </ol>
     *
     * @return Screen для отображения или null если GUI недоступен
     */
    @Nullable
    Screen createMainGuiScreen();

    /**
     * Проверяет, открыт ли сейчас Holo GUI.
     *
     * <p>Используется для toggle-поведения (повторное нажатие закрывает GUI).</p>
     *
     * @param currentScreen текущий экран клиента
     * @return true если это Holo GUI Screen
     */
    boolean isHoloGuiScreen(@Nullable Screen currentScreen);

    /**
     * Проверяет, доступен ли GUI для открытия.
     *
     * <p>GUI доступен если:</p>
     * <ul>
     *   <li>Core инициализирован</li>
     *   <li>Есть хотя бы одна зарегистрированная GUI тема</li>
     * </ul>
     *
     * @return true если GUI можно открыть
     */
    boolean isGuiAvailable();

    /**
     * Получает ID текущей активной GUI темы.
     *
     * @return ID темы или null
     */
    @Nullable
    String getActiveThemeId();

    /**
     * Получает отображаемое имя активной темы (для диагностики/логов).
     *
     * @return имя темы или "Unknown"
     */
    @NotNull
    String getActiveThemeDisplayName();
}
