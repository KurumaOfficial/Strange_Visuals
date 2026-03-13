/**
 * Точка входа Holo Core.
 *
 * <p>Инициализирует:</p>
 * <ul>
 *   <li>ServiceRegistry — реестр сервисов</li>
 *   <li>EventBus — шина событий</li>
 *   <li>FeatureManager — управление фичами</li>
 *   <li>ThemeManager — управление темами</li>
 *   <li>HudManager — реестр HUD элементов и рендеринг</li>
 *   <li>Diagnostics — диагностика и healthcheck</li>
 * </ul>
 *
 * <p>Реализует {@link Holo.Project.api.core.HoloCoreAccessor} для
 * доступа из других модулей без прямой зависимости от Core.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core;

import Holo.Project.api.HoloApiVersion;
import Holo.Project.api.animation.AnimationFactory;
import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.event.EventBus;
import Holo.Project.api.feature.FeatureManagerService;
import Holo.Project.api.system.font.Fonts;
import Holo.Project.api.sound.GuiSoundService;
import Holo.Project.api.service.ServiceRegistry;
import Holo.Project.api.system.localization.LocalizationService;
import Holo.Project.api.theme.SystemThemeService;
import Holo.Project.api.theme.ThemeManagerService;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.api.service.GuiScreenService;
import Holo.Project.api.activity.ActivityService;
import Holo.Project.api.config.ClientConfigService;
import Holo.Project.api.discord.DiscordService;
import Holo.Project.api.friend.FriendService;
import Holo.Project.api.role.RoleService;
import Holo.Project.core.activity.ActivityServiceFileImpl;
import java.time.LocalDate;
import Holo.Project.core.animation.AnimationFactoryImpl;
import Holo.Project.core.config.ClientConfigServiceImpl;
import Holo.Project.core.discord.DiscordServiceImpl;
import Holo.Project.core.config.HoloConfig;
import Holo.Project.core.diagnostics.DiagnosticsService;
import Holo.Project.core.friend.FriendServiceFileImpl;
import Holo.Project.core.role.NicknameRoleServiceImpl;
import Holo.Project.core.event.EventBusImpl;
import Holo.Project.core.feature.FeatureManager;
import Holo.Project.core.gui.DefaultGuiDataSource;
import Holo.Project.core.gui.GuiScreenServiceImpl;
import Holo.Project.core.localization.LocalizationServiceImpl;
import Holo.Project.core.sound.GuiSoundServiceImpl;
import Holo.Project.api.theme.gui.GuiDataSource;
import Holo.Project.core.service.ServiceRegistryImpl;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.core.hud.HudManager;
import Holo.Project.core.theme.SystemThemeServiceImpl;
import Holo.Project.core.theme.ThemeManager;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;
import org.jetbrains.annotations.NotNull;

public final class HoloCoreEntrypoint implements ClientModInitializer, HoloCoreAccessor {

    private static HoloCoreEntrypoint instance;

    private final ServiceRegistryImpl serviceRegistry = new ServiceRegistryImpl();
    private final EventBusImpl eventBus = new EventBusImpl();
    private final HoloConfig config = new HoloConfig();

    private FeatureManager featureManager;
    private ThemeManager themeManager;
    private HudManager hudManager;
    private DiagnosticsService diagnostics;
    private DiscordServiceImpl discordService;
    private ClientConfigServiceImpl clientConfigService;

    private boolean initialized = false;

    @Override
    public void onInitializeClient() {
        instance = this;

        // Регистрируем accessor для API
        HoloCoreAccessor.setInstance(this);

        HoloLogger.info("═══════════════════════════════════════════════════════════════");
        HoloLogger.info(" Holo Visuals RECODE v" + HoloApiVersion.VERSION);
        HoloLogger.info(" Minecraft 1.21.4 | Java 21 | Fabric");
        HoloLogger.info("═══════════════════════════════════════════════════════════════");

        Fonts.init();
        initServices();
        initManagers();
        discoverModules();

        initialized = true;

        HoloLogger.info("Holo Core initialized successfully!");

        // Показываем диагностику если TestMode включён
        if (config.isTestMode()) {
            diagnostics.printDiagnostics();
        }

        // Shutdown hook для сохранения конфига
        Runtime.getRuntime().addShutdownHook(new Thread(this::shutdown, "Holo-Shutdown"));
    }

    private void initServices() {
        // Регистрируем базовые сервисы
        serviceRegistry.register(ServiceRegistry.class, serviceRegistry);
        serviceRegistry.register(EventBus.class, eventBus);
        serviceRegistry.register(HoloConfig.class, config);

        // Регистрируем AnimationFactory
        serviceRegistry.register(AnimationFactory.class, AnimationFactoryImpl.INSTANCE);

        // Регистрируем GuiSoundService
        serviceRegistry.register(GuiSoundService.class, new GuiSoundServiceImpl());

        // Регистрируем LocalizationService
        serviceRegistry.register(LocalizationService.class, new LocalizationServiceImpl());
        serviceRegistry.register(SystemThemeService.class, new SystemThemeServiceImpl());

        // P2: ActivityService — FALLBACK_IMPL (file-based, holo/activity.json).
        // Записывает одну сессию при каждом запуске игры.
        // TODO: основная система активности (server-provided) — заменит эту реализацию в ServiceRegistry.
        ActivityServiceFileImpl activityService = new ActivityServiceFileImpl();
        activityService.recordSession(LocalDate.now());
        serviceRegistry.register(ActivityService.class, activityService);

        // P2: FriendService — FALLBACK_IMPL (file-based, holo/friends.json).
        // TODO: основная система друзей (server-based/Discord) — заменит эту реализацию в ServiceRegistry.
        serviceRegistry.register(FriendService.class, new FriendServiceFileImpl());

        // ClientConfigService — file-based persistence of full feature state in holo/configs/.
        // Сохраняем ссылку на impl для прямого вызова loadDefaultOnStartup() / saveOnShutdown().
        clientConfigService = new ClientConfigServiceImpl(serviceRegistry);
        serviceRegistry.register(ClientConfigService.class, clientConfigService);

        // P2: RoleService — FALLBACK_IMPL (role by nickname, holo/roles.json).
        // TODO: основная система ролей (server-provided/Discord-linked) — заменит эту реализацию.
        NicknameRoleServiceImpl roleService = new NicknameRoleServiceImpl();
        serviceRegistry.register(RoleService.class, roleService);

        // Discord IPC реальная реализация: подключается к локальному сокету Discord без native-библиотек,
        // получает данные пользователя/аватар, устанавливает Rich Presence (1:1 оригинал).
        // Fallback: если Discord не запущен, isConnected()==false, аватар == null, роль через RoleService.
        discordService = new DiscordServiceImpl(roleService);
        serviceRegistry.register(DiscordService.class, discordService);

        HoloLogger.debug("Core services registered");
    }

    private void initManagers() {
        MinecraftClient client = MinecraftClient.getInstance();

        // FeatureManager
        featureManager = new FeatureManager(client, serviceRegistry, eventBus);
        serviceRegistry.register(FeatureManager.class, featureManager);
        serviceRegistry.register(FeatureManagerService.class, featureManager);

        // GuiDataSource
        serviceRegistry.register(GuiDataSource.class, new DefaultGuiDataSource(featureManager));

        // ThemeManager
        themeManager = new ThemeManager();
        serviceRegistry.register(ThemeManager.class, themeManager);
        serviceRegistry.register(ThemeManagerService.class, themeManager);

        // HudManager — реестр HUD элементов + рендер через RenderHudEvent
        // featureManager передаётся для проверки enabled-состояния каждой HUD-фичи (1:1 с Module.isEnabled())
        hudManager = new HudManager(eventBus, themeManager, featureManager);
        serviceRegistry.register(HudManager.class, hudManager);
        serviceRegistry.register(HudManagerService.class, hudManager);

        // GuiScreenService — сервис для открытия GUI экрана
        serviceRegistry.register(GuiScreenService.class, new GuiScreenServiceImpl(serviceRegistry));

        // Diagnostics
        diagnostics = new DiagnosticsService(featureManager, themeManager);
        serviceRegistry.register(DiagnosticsService.class, diagnostics);

        HoloLogger.debug("Managers initialized");
    }

    private void discoverModules() {
        // ВАЖНО: Темы должны быть обнаружены ДО фич,
        // т.к. StyleSwitcherFeature применяет стиль в onRegister
        themeManager.discoverAndRegisterThemes();

        // FeatureManager обнаруживает провайдеры через entrypoints
        featureManager.discoverAndRegisterFeatures();

        // Auto-load сохранённого конфига "default" (если существует).
        // ОБЯЗАТЕЛЬНО после discoverAndRegisterFeatures() — фичи должны быть зарегистрированы.
        if (clientConfigService != null) {
            clientConfigService.loadDefaultOnStartup();
        }

        HoloLogger.info("Discovered {} features, {} GUI themes, {} HUD themes, {} HUD elements registered",
            featureManager.getFeatureCount(),
            themeManager.getGuiThemeCount(),
            themeManager.getHudThemeCount(),
            hudManager.getElementCount());
    }

    private void shutdown() {
        HoloLogger.info("Shutting down Holo Core...");

        // ВАЖНО: сохраняем настройки фич ДО disableAll().
        // disableAll() устанавливает enabled=false для всех фич,
        // поэтому после него конфиг сохранил бы все фичи как выключенные.
        if (clientConfigService != null) {
            clientConfigService.saveOnShutdown();
        }

        // Останавливаем Discord IPC
        if (discordService != null) {
            discordService.shutdown();
        }

        // Отключаем все фичи (cleanup ресурсов/сущностей)
        if (featureManager != null) {
            featureManager.disableAll();
        }

        // Сохраняем core-конфиг (testMode, debugLogging)
        if (config != null) {
            config.save();
        }

        HoloLogger.info("Holo Core shutdown complete");
    }

    /**
     * Получает ServiceRegistry.
     *
     * @return реестр сервисов
     */
    @Override
    @NotNull
    public ServiceRegistry services() {
        if (instance == null) {
            throw new IllegalStateException("Holo Core not initialized");
        }
        return instance.serviceRegistry;
    }

    /**
     * Получает EventBus.
     *
     * @return шина событий
     */
    @Override
    @NotNull
    public EventBus events() {
        if (instance == null) {
            throw new IllegalStateException("Holo Core not initialized");
        }
        return instance.eventBus;
    }

    /**
     * Проверяет, инициализировано ли ядро.
     *
     * @return true если инициализировано
     */
    @Override
    public boolean isInitialized() {
        return instance != null && instance.initialized;
    }

}
