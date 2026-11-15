package dev.kuruma.core;

import dev.kuruma.api.client.BrightOverride;
import dev.kuruma.api.client.ClientInput;
import dev.kuruma.api.client.ClientTick;
import dev.kuruma.api.client.FogTint;
import dev.kuruma.api.client.HudRenderer;
import dev.kuruma.api.client.LightOverride;
import dev.kuruma.api.client.MenuService;
import dev.kuruma.api.client.Notifications;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.client.TimeOverride;
import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.client.AspectOverride;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureListener;
import dev.kuruma.api.feature.FeatureProvider;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.GuiThemeProvider;
import dev.kuruma.api.gui.GuiThemeRegistry;
import dev.kuruma.api.render.GuiRenderBridge;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.api.style.Style;
import dev.kuruma.api.style.StyleSelection;
import dev.kuruma.api.style.StyleService;
import dev.kuruma.core.client.ClientTicker;
import dev.kuruma.core.client.AspectOverrideService;
import dev.kuruma.core.client.BrightOverrideService;
import dev.kuruma.core.client.FogTintService;
import dev.kuruma.core.client.HudRendererService;
import dev.kuruma.core.client.LightOverrideService;
import dev.kuruma.core.client.MenuServiceImpl;
import dev.kuruma.core.client.NotificationService;
import dev.kuruma.core.localization.ClasspathLocalization;
import dev.kuruma.core.client.TimeOverrideService;
import dev.kuruma.core.client.VanillaHudService;
import dev.kuruma.core.client.InputDispatcher;
import dev.kuruma.core.config.ConfigService;
import dev.kuruma.core.feature.FeatureManager;
import dev.kuruma.core.gui.GuiThemeContextImpl;
import dev.kuruma.core.module.ModuleSource;
import dev.kuruma.core.service.DefaultServiceRegistry;
import dev.kuruma.core.style.GuiThemeRegistryImpl;
import dev.kuruma.core.style.StyleServiceImpl;
import dev.kuruma.core.style.StyleSlot;
import dev.kuruma.render.KurumaRender;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The composition root: it builds the client out of the modules it finds, in one fixed order, and
 * tears it down in the reverse one.
 *
 * <p>The start sequence is the contract the rest of the client relies on:
 *
 * <ol>
 *   <li>the service registry is created and published, so a module can reach it at any point after
 *       this;
 *   <li>the runtime services are registered, the feature modules are asked for their features;
 *   <li>the config file is read and applied - it decides what turns on;
 *   <li>features and styles are frozen, which turns on exactly the features that should be on;
 *   <li>the registry is frozen, listeners start tracking user changes, the runtime becomes ready;
 *   <li>the shutdown hook is installed by the caller.
 * </ol>
 *
 * <p>Shutdown saves first and disables afterwards, so the all-off state of a stopping client is
 * never what reaches the file. The root is client-thread confined except for {@link #shutdown()},
 * which may also run on the JVM shutdown thread.
 */
public final class CompositionRoot {

    static final String CONFIG_FILE = "client.json";
    static final String GUI_SURFACE = "gui";
    static final String HUD_SURFACE = "hud";
    static final String PREFERRED_GUI_STYLE = "kuruma_gui_theme_1";
    static final String PREFERRED_HUD_STYLE = "kuruma_hud_theme_1";

    private static final long IO_TERMINATION_SECONDS = 5;
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/core");

    private final FeatureManager features;
    private final ConfigService config;
    private final ExecutorService io;
    private final NotificationService notifications;
    private boolean stopped;

    private CompositionRoot(FeatureManager features, ConfigService config, ExecutorService io, NotificationService notifications) {
        this.features = features;
        this.config = config;
        this.io = io;
        this.notifications = notifications;
    }

    /**
     * Starts the client runtime.
     *
     * @param configDirectory directory of {@value #CONFIG_FILE}; created on the first write
     * @param modules where the optional modules are found
     * @param clock milliseconds, used to pace the config writes
     * @throws IllegalStateException if a runtime is already published
     */
    public static CompositionRoot start(Path configDirectory, ModuleSource modules, LongSupplier clock) {
        Objects.requireNonNull(configDirectory, "configDirectory");
        Objects.requireNonNull(modules, "modules");
        Objects.requireNonNull(clock, "clock");

        DefaultServiceRegistry services = new DefaultServiceRegistry();
        KurumaRuntime.publish(services);
        ExecutorService io = Executors.newSingleThreadExecutor(CompositionRoot::configThread);
        try {
            FeatureManager features = new FeatureManager(services);
            GuiThemeRegistryImpl guiThemes = new GuiThemeRegistryImpl();
            StyleSlot<GuiTheme> guiStyles = new StyleSlot<>(GUI_SURFACE, PREFERRED_GUI_STYLE);
            StyleSlot<Style> hudStyles = new StyleSlot<>(HUD_SURFACE, PREFERRED_HUD_STYLE);
            Map<String, StyleSelection<?>> styles = new LinkedHashMap<>();
            styles.put(GUI_SURFACE, guiStyles);
            styles.put(HUD_SURFACE, hudStyles);
            ConfigService config = new ConfigService(
                configDirectory.resolve(CONFIG_FILE), features, styles, io, clock);

            NotificationService notifications = new NotificationService();
            services.register(Notifications.class, notifications);
            services.register(FeatureCatalog.class, features);
            services.register(ClientTick.class, new ClientTicker(features, config, notifications));
            services.register(ClientInput.class, new InputDispatcher(services));
            services.register(FogTint.class, new FogTintService());
            services.register(TimeOverride.class, new TimeOverrideService());
            services.register(AspectOverride.class, new AspectOverrideService());
            services.register(LightOverride.class, new LightOverrideService());
            services.register(BrightOverride.class, new BrightOverrideService());
            services.register(HudRenderer.class, new HudRendererService());
            services.register(VanillaHud.class, new VanillaHudService());
            LocalizationService lang = new ClasspathLocalization("/assets/kuruma/lang", "en_us");
            services.register(LocalizationService.class, lang);
            registerGuiBridge(services, modules);

            registerGuiThemes(guiThemes, modules);
            for (GuiTheme theme : guiThemes.themes()) {
                guiStyles.register(theme);
            }
            StyleService styleService = new StyleServiceImpl(
                guiStyles, hudStyles, PREFERRED_GUI_STYLE, PREFERRED_HUD_STYLE);
            services.register(StyleService.class, styleService);
            services.register(GuiThemeRegistry.class, guiThemes);

            int providers = registerFeatures(features, modules);
            if (!guiStyles.available().isEmpty()) {
                GuiThemeContext context = new GuiThemeContextImpl(features, lang, styleService, guiThemes);
                services.register(MenuService.class, new MenuServiceImpl(guiStyles, context));
            }
            config.load();
            features.freeze();
            guiStyles.freeze();
            hudStyles.freeze();
            guiThemes.freeze();
            services.freeze();
            config.start();
            features.addListener(new FeatureListener() {
                @Override
                public void onEnabledChanged(Feature feature, boolean enabled) {
                    notifications.push(lang.get(feature.nameKey()) + ' ' + lang.get(enabled ? "notification.on" : "notification.off"));
                }
            });
            KurumaRuntime.markReady();

            reportReady(features, guiStyles, hudStyles, providers);
            return new CompositionRoot(features, config, io, notifications);
        } catch (RuntimeException | Error failure) {
            io.shutdownNow();
            KurumaRuntime.clear();
            throw failure;
        }
    }

    /**
     * Stops the runtime: saves the config, turns the features off, ends the IO thread and clears the
     * runtime accessor. Calling it twice, or from two threads, is harmless.
     */
    public synchronized void shutdown() {
        if (stopped) {
            return;
        }
        stopped = true;
        LOGGER.info("Kuruma runtime stopping");
        config.saveNowBlocking();
        features.disableAll();
        io.shutdown();
        try {
            if (!io.awaitTermination(IO_TERMINATION_SECONDS, TimeUnit.SECONDS)) {
                io.shutdownNow();
                LOGGER.warn("The config IO thread did not finish within {} s", IO_TERMINATION_SECONDS);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            io.shutdownNow();
        }
        KurumaRuntime.clear();
        LOGGER.info("Kuruma runtime stopped");
    }

    /**
     * Registers the bridge {@code hooks} supplies, and hands the same instance to the render module.
     *
     * <p>Without it no custom GUI can draw. It is reported as one ERROR and the client keeps
     * running with vanilla rendering; a screen that needs the bridge shows its own diagnostic
     * instead of a blank window.
     *
     * @return whether a bridge was installed
     */
    private static boolean registerGuiBridge(DefaultServiceRegistry services, ModuleSource modules) {
        List<ModuleSource.Entry<GuiRenderBridge>> bridges =
            modules.find(GuiRenderBridge.class, GuiRenderBridge.ENTRYPOINT);
        if (bridges.isEmpty()) {
            LOGGER.error("No GUI render bridge is installed; the Kuruma GUI cannot draw");
            return false;
        }
        if (bridges.size() > 1) {
            LOGGER.warn("Modules '{}' and others provide a GUI render bridge; keeping the first",
                bridges.get(0).modId());
        }
        GuiRenderBridge bridge = bridges.get(0).provider();
        services.register(GuiRenderBridge.class, bridge);
        KurumaRender.installBridge(bridge);
        return true;
    }

    /** Registers every GUI theme the modules contribute; a broken provider does not stop the others. */
    private static void registerGuiThemes(GuiThemeRegistryImpl registry, ModuleSource modules) {
        for (ModuleSource.Entry<GuiThemeProvider> entry : modules.find(GuiThemeProvider.class, GuiThemeProvider.ENTRYPOINT)) {
            try {
                for (GuiTheme theme : entry.provider().provideThemes()) {
                    registry.register(theme);
                }
            } catch (RuntimeException e) {
                LOGGER.error("Module '{}' failed to register its GUI themes", entry.modId(), e);
            }
        }
        LOGGER.info("GUI themes installed: {}", registry.size());
    }

    /** @return how many modules contributed features */
    private static int registerFeatures(FeatureManager features, ModuleSource modules) {
        int count = 0;
        for (ModuleSource.Entry<FeatureProvider> entry : modules.find(FeatureProvider.class, FeatureProvider.ENTRYPOINT)) {
            count++;
            try {
                entry.provider().registerFeatures(features);
            } catch (RuntimeException e) {
                LOGGER.error("Module '{}' failed to register its features", entry.modId(), e);
            }
        }
        return count;
    }

    private static void reportReady(
        FeatureManager features, StyleSelection<?> guiStyles, StyleSelection<?> hudStyles, int providers) {
        LOGGER.info("Kuruma runtime ready: {} features from {} modules", features.all().size(), providers);
        LOGGER.info("Active styles: gui '{}', hud '{}'", styleId(guiStyles), styleId(hudStyles));
    }

    private static String styleId(StyleSelection<?> selection) {
        return selection.active().map(style -> style.id()).orElse("none");
    }

    private static Thread configThread(Runnable job) {
        Thread thread = new Thread(job, "kuruma-config-io");
        thread.setDaemon(true);
        return thread;
    }
}
