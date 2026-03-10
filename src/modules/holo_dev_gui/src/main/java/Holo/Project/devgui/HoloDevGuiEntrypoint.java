/**
 * Точка входа Holo Dev GUI.
 *
 * <p>Опциональный модуль с Dev-темой для разработчиков:</p>
 * <ul>
 *   <li>Регистрирует Dev GUI как обычную GUI тему</li>
 *   <li>Диагностика (статусы модулей/фич)</li>
 *   <li>Не красивый, но функциональный</li>
 * </ul>
 *
 * <h2>Архитектурное изменение (v4.0.0):</h2>
 * <p>Keybinding для открытия GUI теперь в holo_hooks, а НЕ здесь.
 * Dev GUI — это просто ещё одна тема, которая регистрируется через entrypoint.
 * Если этот модуль отключён, GUI всё равно открывается (с другой темой).</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.devgui;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class HoloDevGuiEntrypoint implements ClientModInitializer {

    private static final Logger LOGGER = LoggerFactory.getLogger("HoloDevGui");

    @Override
    public void onInitializeClient() {
        LOGGER.info("Holo Dev GUI initializing...");

        // Dev GUI регистрируется как тема через entrypoint (holo:theme_gui)
        // Keybinding теперь в holo_hooks — этот модуль полностью опционален

        LOGGER.info("Holo Dev GUI initialized. Theme registered via entrypoint.");
    }
}
