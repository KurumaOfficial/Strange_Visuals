package dev.kuruma.core;

import dev.kuruma.api.client.ClientInput;
import dev.kuruma.api.client.ClientTick;
import dev.kuruma.api.client.MenuService;
import dev.kuruma.api.client.KeyPresses;
import dev.kuruma.api.client.Notifications;
import dev.kuruma.api.client.ServerTicks;
import dev.kuruma.api.client.ServerTimeUpdates;
import dev.kuruma.core.client.ServerTickMeter;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Themes;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureListener;
import dev.kuruma.api.feature.FeatureProvider;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudStyleProvider;
import dev.kuruma.api.hud.HudSurface;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.GuiThemeProvider;
import dev.kuruma.api.gui.GuiThemeRegistry;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.api.style.StyleSelection;
import dev.kuruma.api.style.StyleService;
import dev.kuruma.core.client.ClientTicker;
import dev.kuruma.core.hud.HudHost;
import dev.kuruma.core.client.MenuServiceImpl;
import dev.kuruma.core.client.NotificationService;
import dev.kuruma.core.localization.ClasspathLocalization;
import dev.kuruma.core.client.ThemeHost;
import dev.kuruma.core.client.OverrideRegistry;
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
import java.nio.file.Path;
import java.util.LinkedHashMap;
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
    static final String PREFERRED_GUI_STYLE = "soup";
    static final String PREFERRED_HUD_STYLE = "soup";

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
            StyleSlot<HudStyle> hudStyles = new StyleSlot<>(HUD_SURFACE, PREFERRED_HUD_STYLE);
            Map<String, StyleSelection<?>> styles = new LinkedHashMap<>();
            styles.put(GUI_SURFACE, guiStyles);
            styles.put(HUD_SURFACE, hudStyles);
            ConfigService config = new ConfigService(
                configDirectory.resolve(CONFIG_FILE), features, styles, io, clock);

            NotificationService notifications = new NotificationService(clock);
            services.register(Notifications.class, notifications);
            services.register(FeatureCatalog.class, features);
            dev.kuruma.core.client.AttackDispatcher attacks = new dev.kuruma.core.client.AttackDispatcher();
            services.register(ClientTick.class, new ClientTicker(features, config, attacks::tick));
            InputDispatcher input = new InputDispatcher(services);
            services.register(ClientInput.class, input);
            services.register(KeyPresses.class, input);
            dev.kuruma.core.client.ChatDispatcher chatMessages = new dev.kuruma.core.client.ChatDispatcher();
            services.register(dev.kuruma.api.client.ChatMessages.class, chatMessages);
            dev.kuruma.core.client.ChatTranslator translator = new dev.kuruma.core.client.ChatTranslator(
                () -> services.require(dev.kuruma.api.localization.LocalizationService.class), chatMessages);
            services.register(dev.kuruma.api.client.ChatTranslation.class, translator);
            config.addSection(translator);
            HudHost hud = new HudHost(hudStyles, clock);
            services.register(Hud.class, hud);
            services.register(HudSurface.class, hud);
            config.addSection(hud);
            services.register(VanillaHud.class, new VanillaHudService());
            ServerTickMeter serverTicks = new ServerTickMeter(System::currentTimeMillis);
            services.register(ServerTicks.class, serverTicks);
            services.register(dev.kuruma.api.client.Sounds.class, new dev.kuruma.core.client.ClientSounds());
            services.register(dev.kuruma.api.client.Attacks.class, attacks);
            services.register(dev.kuruma.api.client.WorldRender.class, new dev.kuruma.core.client.WorldRenderDispatcher());
            services.register(dev.kuruma.api.client.PlayerDecorations.class, new dev.kuruma.core.client.PlayerDecorationDispatcher());
            services.register(dev.kuruma.api.client.InventoryOverlays.class, new dev.kuruma.core.client.InventoryOverlayDispatcher());
            services.register(dev.kuruma.api.client.HandPass.class, new dev.kuruma.core.client.HandPassDispatcher());
            services.register(dev.kuruma.api.client.Jumps.class, new dev.kuruma.core.client.JumpDispatcher());
            services.register(dev.kuruma.api.client.TotemPops.class, new dev.kuruma.core.client.TotemPopDispatcher());
            services.register(dev.kuruma.api.client.WorldProjection.class, new dev.kuruma.core.client.WorldProjectionImpl());
            dev.kuruma.core.client.ClientCommandDispatcher commands = new dev.kuruma.core.client.ClientCommandDispatcher();
            services.register(dev.kuruma.api.client.ClientCommands.class, commands);
            dev.kuruma.core.client.FriendList friends = new dev.kuruma.core.client.FriendList();
            services.register(dev.kuruma.api.client.Friends.class, friends);
            config.addSection(friends);
            dev.kuruma.core.gui.MenuMemoryImpl menuMemory = new dev.kuruma.core.gui.MenuMemoryImpl();
            services.register(dev.kuruma.api.gui.MenuMemory.class, menuMemory);
            config.addSection(menuMemory);
            services.register(dev.kuruma.api.client.FeatureTransfer.class,
                new dev.kuruma.core.config.FeatureTransferImpl(features, config));
            dev.kuruma.core.config.ConfigProfilesImpl profiles = new dev.kuruma.core.config.ConfigProfilesImpl(config, features, io);
            services.register(dev.kuruma.api.client.ConfigProfiles.class, profiles);
            config.addSection(profiles);
            commands.register("friend", new dev.kuruma.core.client.FriendCommand(friends,
                () -> services.require(dev.kuruma.api.localization.LocalizationService.class),
                text -> {
                    var player = net.minecraft.client.Minecraft.getInstance().player;
                    if (player != null) {
                        player.displayClientMessage(net.minecraft.network.chat.Component.literal(text)
                            .withStyle(net.minecraft.ChatFormatting.GREEN), false);
                    }
                }));
            services.register(ServerTimeUpdates.class, serverTicks);
            services.register(Overrides.class, new OverrideRegistry());
            ThemeHost themeHost = new ThemeHost();
            services.register(ClientTheme.class, themeHost);
            services.register(Themes.class, themeHost);
            LocalizationService lang = new ClasspathLocalization("/assets/kuruma/lang", "en_us", modules.moduleIds());
            services.register(LocalizationService.class, lang);

            registerGuiThemes(guiThemes, modules);
            registerHudStyles(hudStyles, modules, services);
            for (GuiTheme theme : guiThemes.themes()) {
                guiStyles.register(theme);
            }
            StyleService styleService = new StyleServiceImpl(
                guiStyles, hudStyles, PREFERRED_GUI_STYLE, PREFERRED_HUD_STYLE);
            services.register(StyleService.class, styleService);
            services.register(GuiThemeRegistry.class, guiThemes);

            int providers = registerFeatures(features, modules);
            if (guiStyles.available().isEmpty()) {
                LOGGER.warn("No GUI style is installed; the menu key does nothing");
            } else {
                GuiThemeContext context = new GuiThemeContextImpl(features, lang, styleService, guiThemes, services.require(ClientTheme.class),
                    services.require(dev.kuruma.api.client.Sounds.class), services);
                services.register(MenuService.class, new MenuServiceImpl(guiStyles, context));
            }
            config.load();
            profiles.start();
            features.freeze();
            guiStyles.freeze();
            hudStyles.freeze();
            hud.start();
            guiThemes.freeze();
            services.freeze();
            config.start();
            features.addListener(new FeatureListener() {
                @Override
                public void onEnabledChanged(Feature feature, boolean enabled) {
                    if (dev.kuruma.core.feature.QuietToggles.active()) {
                        return;
                    }
                    notifications.push(toggleMessage(lang, feature, enabled), TOGGLE_NOTICE_MILLIS);
                    playToggleSound(services, enabled);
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

    /** The toggle sound the toggle-sound override asks for, SOUP's when nothing overrides it. */
    private static void playToggleSound(dev.kuruma.api.service.ServiceRegistry services, boolean enabled) {
        dev.kuruma.api.client.Sounds sounds = services.require(dev.kuruma.api.client.Sounds.class);
        dev.kuruma.api.client.OverrideSlots.ToggleSound sound = services.require(dev.kuruma.api.client.Overrides.class)
            .get(dev.kuruma.api.client.OverrideSlots.TOGGLE_SOUND);
        if (sound == null) {
            sounds.play(enabled ? "module_enable" : "module_disable");
            return;
        }
        String name = enabled ? sound.on() : sound.off();
        if (name == null) {
            return;
        }
        if (sound.wav()) {
            sounds.playWav(name, sound.volume() * 100.0f);
        } else {
            sounds.play(name, sound.volume(), 1);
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

    /** How long the reference shows a feature switching on or off. */
    private static final long TOGGLE_NOTICE_MILLIS = 2000;

    /** The reference's toggle message: "Module <name> - enabled!", the name green or red. */
    static net.minecraft.network.chat.Component toggleMessage(LocalizationService lang, Feature feature, boolean enabled) {
        String pattern = lang.get(enabled ? "notification.module.enabled" : "notification.module.disabled");
        net.minecraft.network.chat.Component name = net.minecraft.network.chat.Component.literal(lang.get(feature.nameKey()))
            .withStyle(enabled ? net.minecraft.ChatFormatting.GREEN : net.minecraft.ChatFormatting.RED);
        int at = pattern.indexOf("%s");
        if (at < 0) {
            return net.minecraft.network.chat.Component.literal(pattern + ' ').append(name);
        }
        return net.minecraft.network.chat.Component.literal(pattern.substring(0, at)).append(name)
            .append(pattern.substring(at + 2));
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

    /** Registers every HUD style the modules contribute; a broken provider does not stop the others. */
    private static void registerHudStyles(StyleSlot<HudStyle> slot, ModuleSource modules, DefaultServiceRegistry services) {
        for (ModuleSource.Entry<HudStyleProvider> entry : modules.find(HudStyleProvider.class, HudStyleProvider.ENTRYPOINT)) {
            try {
                for (HudStyle style : entry.provider().provideStyles(services)) {
                    slot.register(style);
                }
            } catch (RuntimeException e) {
                LOGGER.error("Module '{}' failed to register its HUD styles", entry.modId(), e);
            }
        }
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
