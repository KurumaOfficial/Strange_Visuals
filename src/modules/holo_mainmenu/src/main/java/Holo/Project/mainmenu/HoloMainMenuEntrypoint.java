/**
 * Точка входа для модуля главного меню и экрана загрузки.
 *
 * <p>Этот модуль отвечает за:</p>
 * <ul>
 *   <li>Кастомное главное меню Holo</li>
 *   <li>Кастомный экран загрузки</li>
 * </ul>
 *
 * <h2>Архитектура:</h2>
 * <p>Реализация {@link Holo.Project.api.mainmenu.MainMenuService} живёт здесь,
 * а не в {@code holo_core}. Это критически важно для соблюдения модульности:</p>
 * <ul>
 *   <li>{@code holo_core} НЕ зависит от {@code holo_mainmenu}</li>
 *   <li>{@code holo_hooks} НЕ зависит от {@code holo_mainmenu}</li>
 *   <li>Связь идёт только через {@code ServiceRegistry} в рантайме</li>
 * </ul>
 *
 * <h2>Регистрация:</h2>
 * <p>При инициализации модуль регистрирует {@code MainMenuServiceImpl}
 * в {@code ServiceRegistry}, после чего миксины в {@code holo_hooks}
 * могут получить сервис и использовать его.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.mainmenu;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.mainmenu.MainMenuService;
import Holo.Project.api.service.ServiceRegistry;
import Holo.Project.mainmenu.service.MainMenuServiceImpl;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class HoloMainMenuEntrypoint implements ClientModInitializer {

    private static final Logger LOGGER = LoggerFactory.getLogger("HoloMainMenu");

    public static final String MOD_ID = "holo_mainmenu";
    public static final String VERSION = "4.0.0";

    @Override
    public void onInitializeClient() {
        LOGGER.info("═══════════════════════════════════════════════════════════════");
        LOGGER.info(" Holo Main Menu v{} initializing...", VERSION);
        LOGGER.info("═══════════════════════════════════════════════════════════════");

        // Ждём инициализации Core и регистрируем сервис
        // ВАЖНО: Core должен быть инициализирован первым (зависимость в fabric.mod.json)
        registerServices();

        LOGGER.info("Holo Main Menu module loaded successfully.");
        LOGGER.info("  - Custom main menu: enabled");
        LOGGER.info("  - Custom loading screen: enabled");
    }

    /**
     * Регистрирует MainMenuService в ServiceRegistry.
     *
     * <p>Это ключевой момент архитектуры: реализация сервиса живёт здесь,
     * но доступна всем модулям через API.</p>
     */
    private void registerServices() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            LOGGER.error("Holo Core not initialized! Main menu will not work.");
            LOGGER.error("Make sure holo_core is loaded before holo_mainmenu.");
            return;
        }

        ServiceRegistry services = core.services();

        // Создаём и регистрируем реализацию MainMenuService
        MainMenuServiceImpl menuService = new MainMenuServiceImpl(services, core.events());
        services.register(MainMenuService.class, menuService);

        LOGGER.debug("MainMenuService registered in ServiceRegistry");
    }
}
