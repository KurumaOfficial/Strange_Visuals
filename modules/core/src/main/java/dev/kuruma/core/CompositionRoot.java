package dev.kuruma.core;

import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.ChatMessages;
import dev.kuruma.api.client.ChatTranslation;
import dev.kuruma.api.client.ClientCommands;
import dev.kuruma.api.client.ClientBranding;
import dev.kuruma.api.client.ClientInput;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.ClientTick;
import dev.kuruma.api.client.ActivityLog;
import dev.kuruma.api.client.ConfigProfiles;
import dev.kuruma.api.client.ConfigSections;
import dev.kuruma.api.client.Consumptions;
import dev.kuruma.api.client.ItemPickups;
import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.client.FeatureTransfer;
import dev.kuruma.api.client.Friends;
import dev.kuruma.api.client.HandPass;
import dev.kuruma.api.client.LatePasses;
import dev.kuruma.api.client.InventoryOverlays;
import dev.kuruma.api.client.Jumps;
import dev.kuruma.api.client.HudOverlays;
import dev.kuruma.api.client.CommandBinds;
import dev.kuruma.api.client.KeyPresses;
import dev.kuruma.api.client.MenuService;
import dev.kuruma.api.client.Notifications;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.PlayerDecorations;
import dev.kuruma.api.client.ServerTicks;
import dev.kuruma.api.client.ServerTimeUpdates;
import dev.kuruma.api.client.MediaPlayback;
import dev.kuruma.api.client.Sounds;
import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.client.Themes;
import dev.kuruma.api.client.TotemPops;
import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.client.WorldProjection;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureListener;
import dev.kuruma.api.feature.FeatureProvider;
import dev.kuruma.api.gui.GuiOverlays;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.GuiThemeProvider;
import dev.kuruma.api.gui.GuiThemeRegistry;
import dev.kuruma.api.gui.MenuMemory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudStyleProvider;
import dev.kuruma.api.hud.HudSurface;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.api.runtime.McpIntegration;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.start.StartScreenStyle;
import dev.kuruma.api.start.StartScreenStyleProvider;
import dev.kuruma.api.start.StartScreens;
import dev.kuruma.api.style.StyleSelection;
import dev.kuruma.api.style.StyleService;
import dev.kuruma.core.client.PlatformMediaPlayback;
import dev.kuruma.core.client.AttackDispatcher;
import dev.kuruma.core.client.ChatDispatcher;
import dev.kuruma.core.client.ChatTranslator;
import dev.kuruma.core.client.ClientCommandDispatcher;
import dev.kuruma.core.client.ClientSounds;
import dev.kuruma.core.client.ActivityTracker;
import dev.kuruma.core.client.ClientTicker;
import dev.kuruma.core.client.ConsumptionDispatcher;
import dev.kuruma.core.client.ItemPickupDispatcher;
import dev.kuruma.core.client.FriendCommand;
import dev.kuruma.core.client.ResetCommand;
import dev.kuruma.core.config.FeatureDefaults;
import dev.kuruma.core.client.FriendList;
import dev.kuruma.core.client.HandPassDispatcher;
import dev.kuruma.core.client.LatePassDispatcher;
import dev.kuruma.core.client.CommandBindsImpl;
import dev.kuruma.core.client.InputDispatcher;
import dev.kuruma.core.client.InventoryOverlayDispatcher;
import dev.kuruma.core.client.JumpDispatcher;
import dev.kuruma.core.client.MenuServiceImpl;
import dev.kuruma.core.client.NotificationService;
import dev.kuruma.core.client.OverrideRegistry;
import dev.kuruma.core.client.PlayerDecorationDispatcher;
import dev.kuruma.core.client.ServerTickMeter;
import dev.kuruma.core.client.ThemeHost;
import dev.kuruma.core.client.TotemPopDispatcher;
import dev.kuruma.core.client.VanillaHudService;
import dev.kuruma.core.client.WorldProjectionImpl;
import dev.kuruma.core.client.HudOverlayDispatcher;
import dev.kuruma.core.client.WorldRenderDispatcher;
import dev.kuruma.core.config.ConfigProfilesImpl;
import dev.kuruma.core.config.ClientBrandingConfig;
import dev.kuruma.core.config.ConfigService;
import dev.kuruma.core.config.FeatureTransferImpl;
import dev.kuruma.core.feature.FeatureManager;
import dev.kuruma.core.feature.QuietToggles;
import dev.kuruma.core.gui.GuiOverlaysImpl;
import dev.kuruma.core.gui.GuiThemeContextImpl;
import dev.kuruma.core.client.CosmeticsRegistry;
import dev.kuruma.core.gui.MenuMemoryImpl;
import dev.kuruma.core.hud.HudHost;
import dev.kuruma.core.localization.ClasspathLocalization;
import dev.kuruma.core.module.ModuleSource;
import dev.kuruma.core.service.DefaultServiceRegistry;
import dev.kuruma.core.start.MinecraftScreenSurface;
import dev.kuruma.core.start.StartScreenHost;
import dev.kuruma.core.style.GuiThemeRegistryImpl;
import dev.kuruma.core.style.StyleServiceImpl;
import dev.kuruma.core.style.StylePolicy;
import dev.kuruma.core.style.StyleVariantLimits;
import dev.kuruma.core.style.StyleSlot;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.LongSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CompositionRoot {

    static final String CONFIG_FILE = "client.json";
    static final String GUI_SURFACE = "gui";
    static final String HUD_SURFACE = "hud";
    /** The defaults before the player chooses (ADR-0485): menu style 3, HUD style 8 and style 8's vanilla main menu. */
    static final String PREFERRED_GUI_STYLE = "style3";
    static final String PREFERRED_HUD_STYLE = "style8";
    static final String PREFERRED_START_STYLE = "style8_vanilla";

    private static final long IO_TERMINATION_SECONDS = 5;
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/core");

    private final FeatureManager features;
    private final ConfigService config;
    private final ExecutorService io;
    private final NotificationService notifications;
    private final List<ModuleSource.Entry<McpIntegration>> mcpIntegrations;
    private boolean stopped;

    private CompositionRoot(FeatureManager features, ConfigService config, ExecutorService io,
                            NotificationService notifications, List<ModuleSource.Entry<McpIntegration>> mcpIntegrations) {
        this.features = features;
        this.config = config;
        this.io = io;
        this.notifications = notifications;
        this.mcpIntegrations = mcpIntegrations;
    }

    /** Starts the runtime with every style on offer: the form tests use. The game starts it with the build's policy. */
    static CompositionRoot start(Path configDirectory, ModuleSource modules, LongSupplier clock) {
        return start(configDirectory, modules, clock, StylePolicy.unrestricted());
    }

    /**
     * Starts the client runtime.
     *
     * @param configDirectory directory of {@value #CONFIG_FILE}; created on the first write
     * @param modules where the optional modules are found
     * @param clock milliseconds, used to pace the config writes
     * @param policy the styles this build offers (ADR-0366); the registries take no other
     * @throws IllegalStateException if a runtime is already published
     */
    public static CompositionRoot start(Path configDirectory, ModuleSource modules, LongSupplier clock, StylePolicy policy) {
        Objects.requireNonNull(configDirectory, "configDirectory");
        Objects.requireNonNull(policy, "policy");
        Objects.requireNonNull(modules, "modules");
        Objects.requireNonNull(clock, "clock");

        DefaultServiceRegistry services = new DefaultServiceRegistry();
        KurumaRuntime.publish(services);
        ExecutorService io = Executors.newSingleThreadExecutor(CompositionRoot::configThread);
        try {
            FeatureManager features = new FeatureManager(services);
            features.onSuspended(feature -> announceSuspended(services, feature));
            GuiThemeRegistryImpl guiThemes = new GuiThemeRegistryImpl(policy.gui());
            StyleSlot<GuiTheme> guiStyles = new StyleSlot<>(GUI_SURFACE, PREFERRED_GUI_STYLE, policy.gui());
            StyleSlot<HudStyle> hudStyles = new StyleSlot<>(HUD_SURFACE, PREFERRED_HUD_STYLE, policy.hud());
            Map<String, StyleSelection<?>> styles = new LinkedHashMap<>();
            styles.put(GUI_SURFACE, guiStyles);
            styles.put(HUD_SURFACE, hudStyles);
            ConfigService config = new ConfigService(
                configDirectory.resolve(CONFIG_FILE), features, styles, io, clock);

            NotificationService notifications = new NotificationService(clock);
            services.register(Notifications.class, notifications);
            services.register(FeatureCatalog.class, features);
            AttackDispatcher attacks = new AttackDispatcher();
            services.register(ClientTick.class, new ClientTicker(features, config, attacks::tick));
            InputDispatcher input = new InputDispatcher(services);
            services.register(ClientInput.class, input);
            services.register(KeyPresses.class, input);
            CommandBindsImpl drafts = new CommandBindsImpl(text -> {
                Minecraft client = Minecraft.getInstance();
                if (client.screen != null || client.player == null || client.level == null) {
                    return false;
                }
                // Let the character event for the trigger key finish before focusing chat.
                client.schedule(() -> {
                    if (client.screen == null && client.player != null && client.level != null) {
                        client.setScreen(new net.minecraft.client.gui.screens.ChatScreen(text, false));
                    }
                });
                return true;
            });
            services.register(CommandBinds.class, drafts);
            input.addListener(drafts::pressed);
            config.addSection(drafts);
            ChatDispatcher chatMessages = new ChatDispatcher();
            services.register(ChatMessages.class, chatMessages);
            AtomicReference<GuiThemeContext> overlayContext = new AtomicReference<>();
            GuiOverlays overlays = new GuiOverlaysImpl(guiStyles, overlayContext::get);
            services.register(GuiOverlays.class, overlays);
            ChatTranslator translator = new ChatTranslator(
                () -> services.require(LocalizationService.class), chatMessages, overlays,
                typed -> services.require(ClientCommands.class).claims(typed));
            services.register(ChatTranslation.class, translator);
            config.addSection(translator);
            HudHost hud = new HudHost(hudStyles, clock);
            services.register(Hud.class, hud);
            services.register(HudSurface.class, hud);
            hud.editorText(key -> services.require(LocalizationService.class).get(key));
            config.addSection(hud);
            services.register(VanillaHud.class, new VanillaHudService());
            ServerTickMeter serverTicks = new ServerTickMeter(System::currentTimeMillis);
            services.register(ServerTicks.class, serverTicks);
            Overrides overrides = new OverrideRegistry();
            services.register(Overrides.class, overrides);
            Sounds sounds = new ClientSounds(overrides);
            services.register(Sounds.class, sounds);
            services.register(MediaPlayback.class, new PlatformMediaPlayback(configDirectory.resolve("bin")));
            services.register(Attacks.class, attacks);
            services.register(WorldRender.class, new WorldRenderDispatcher(features));
            services.register(PlayerDecorations.class, new PlayerDecorationDispatcher(features));
            services.register(HudOverlays.class, new HudOverlayDispatcher(features));
            services.register(Cosmetics.class, new CosmeticsRegistry());
            services.register(InventoryOverlays.class, new InventoryOverlayDispatcher(features));
            services.register(HandPass.class, new HandPassDispatcher(features));
            services.register(LatePasses.class, new LatePassDispatcher(features));
            services.register(Jumps.class, new JumpDispatcher());
            services.register(Consumptions.class, new ConsumptionDispatcher());
            services.register(ItemPickups.class, new ItemPickupDispatcher());
            services.register(TotemPops.class, new TotemPopDispatcher());
            services.register(WorldProjection.class, new WorldProjectionImpl());
            ClientCommandDispatcher commands = new ClientCommandDispatcher();
            services.register(ClientCommands.class, commands);
            FriendList friends = new FriendList(sounds::playInterface);
            services.register(Friends.class, friends);
            config.addSection(friends);
            services.register(ActivityLog.class,
                new ActivityTracker(configDirectory, TimeZone.getDefault().toZoneId(), clock, io));
            MenuMemoryImpl menuMemory = new MenuMemoryImpl(() -> sounds.playInterface(InterfaceEvent.FAVOURITE_ADD));
            services.register(MenuMemory.class, menuMemory);
            config.addSection(menuMemory);
            services.register(FeatureTransfer.class,
                new FeatureTransferImpl(features, config));
            ConfigProfilesImpl profiles = new ConfigProfilesImpl(config, features, io);
            services.register(ConfigProfiles.class, profiles);
            services.register(ConfigSections.class, config::addSection);
            config.addSection(profiles);
            java.util.function.Consumer<String> chatReply = text -> {
                var player = Minecraft.getInstance().player;
                if (player != null) {
                    player.displayClientMessage(Component.literal(text)
                        .withStyle(net.minecraft.ChatFormatting.GREEN), false);
                }
            };
            commands.register(FriendCommand.syntax(friends), new FriendCommand(friends,
                () -> services.require(LocalizationService.class), chatReply));
            services.register(ServerTimeUpdates.class, serverTicks);
            ClientBrandingConfig branding = new ClientBrandingConfig(configDirectory, modules.productName(),
                key -> services.require(LocalizationService.class).get(key));
            services.register(ClientBranding.class, branding);
            config.addSection(branding);
            ThemeHost themeHost = new ThemeHost();
            services.register(ClientTheme.class, themeHost);
            services.register(Themes.class, themeHost);
            LocalizationService lang = new ClasspathLocalization("/assets/kuruma/lang", "en_us", modules.moduleIds());
            services.register(LocalizationService.class, lang);

            StartScreenHost startScreens = new StartScreenHost(services,
                new MinecraftScreenSurface(() -> services.require(LocalizationService.class)), policy.start());
            registerStartScreens(startScreens, modules);
            startScreens.preferDefault(PREFERRED_START_STYLE);
            services.register(StartScreens.class, startScreens);
            commands.register(ResetCommand.syntax(), new ResetCommand(new FeatureDefaults(features), () -> {
                guiStyles.select(guiStyles.defaultId());
                hudStyles.select(hudStyles.defaultId());
                startScreens.selectPreferred();
                config.requestSave();
            }, () -> services.require(LocalizationService.class), chatReply, clock));
            config.addSection(startScreens);

            registerGuiThemes(guiThemes, modules);
            registerHudStyles(hudStyles, modules, services);
            for (GuiTheme theme : guiThemes.themes()) {
                guiStyles.register(theme);
            }
            StyleService styleService = new StyleServiceImpl(
                guiStyles, hudStyles, guiStyles.defaultId(), hudStyles.defaultId());
            services.register(StyleService.class, styleService);
            services.register(GuiThemeRegistry.class, guiThemes);

            int providers = registerFeatures(features, modules);
            StyleVariantLimits.apply(features.all(), policy);
            if (guiStyles.available().isEmpty()) {
                LOGGER.warn("No GUI style is installed; the menu key does nothing");
            } else {
                GuiThemeContext context = new GuiThemeContextImpl(features, lang, styleService, guiThemes, services.require(ClientTheme.class),
                    services.require(Sounds.class), services);
                services.register(MenuService.class, new MenuServiceImpl(guiStyles, context));
                overlayContext.set(context);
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
                    if (QuietToggles.active()) {
                        return;
                    }
                    var presentation = new Notifications.Presentation(
                        enabled ? Notifications.Kind.ENABLED : Notifications.Kind.DISABLED, "module." + feature.id(),
                        Component.literal(lang.get(feature.nameKey())), Component.literal(lang.get(
                            enabled ? "notification.module.state.enabled" : "notification.module.state.disabled")));
                    notifications.push(toggleMessage(lang, feature, enabled), TOGGLE_NOTICE_MILLIS, presentation);
                    playToggleSound(services, enabled);
                }
            });
            KurumaRuntime.markReady();

            reportReady(features, guiStyles, hudStyles, providers);
            warnAboutEmptySurfaces(policy, guiStyles, hudStyles, startScreens);
            return new CompositionRoot(features, config, io, notifications, startMcp(modules, features, config));
        } catch (RuntimeException | Error failure) {
            io.shutdownNow();
            KurumaRuntime.clear();
            throw failure;
        }
    }

    private static List<ModuleSource.Entry<McpIntegration>> startMcp(ModuleSource modules, FeatureCatalog features,
                                                                    ConfigService config) {
        List<ModuleSource.Entry<McpIntegration>> entries = modules.find(McpIntegration.class, McpIntegration.ENTRYPOINT);
        for (ModuleSource.Entry<McpIntegration> entry : entries) {
            try {
                entry.provider().start(features, () -> !config.isReadOnly());
            } catch (RuntimeException | LinkageError failure) {
                LOGGER.warn("Could not start MCP integration from '{}'", entry.modId(), failure);
            }
        }
        return entries;
    }

    /**
     * Tells the player in chat that a feature was turned off after its code failed (ADR-0146): its
     * switch in the menu shows off, and turning it on again retries.
     */
    private static void announceSuspended(ServiceRegistry services, dev.kuruma.api.feature.Feature feature) {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        LocalizationService lang = services.require(LocalizationService.class);
        String text = String.format(java.util.Locale.ROOT, lang.get("message.feature.suspended"), lang.get(feature.nameKey()));
        player.displayClientMessage(Component.literal(text).withStyle(net.minecraft.ChatFormatting.RED), false);
    }

    /** The toggle sound the toggle-sound override asks for, style 1's when nothing overrides it. */
    private static void playToggleSound(ServiceRegistry services, boolean enabled) {
        Sounds sounds = services.require(Sounds.class);
        if (sounds.playInterface(enabled ? InterfaceEvent.MODULE_ENABLE : InterfaceEvent.MODULE_DISABLE)) {
            return;
        }
        OverrideSlots.ToggleSound sound = services.require(Overrides.class)
            .get(OverrideSlots.TOGGLE_SOUND);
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
        for (ModuleSource.Entry<McpIntegration> entry : mcpIntegrations) {
            try {
                entry.provider().close();
            } catch (RuntimeException | LinkageError failure) {
                LOGGER.warn("Could not stop MCP integration from '{}'", entry.modId(), failure);
            }
        }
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
    static Component toggleMessage(LocalizationService lang, Feature feature, boolean enabled) {
        String pattern = lang.get(enabled ? "notification.module.enabled" : "notification.module.disabled");
        Component name = Component.literal(lang.get(feature.nameKey()))
            .withStyle(enabled ? net.minecraft.ChatFormatting.GREEN : net.minecraft.ChatFormatting.RED);
        int at = pattern.indexOf("%s");
        if (at < 0) {
            return Component.literal(pattern + ' ').append(name);
        }
        return Component.literal(pattern.substring(0, at)).append(name)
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

    /** Registers every start screen style the modules contribute; a broken provider does not stop the others. */
    private static void registerStartScreens(StartScreenHost host, ModuleSource modules) {
        for (ModuleSource.Entry<StartScreenStyleProvider> entry
            : modules.find(StartScreenStyleProvider.class, StartScreenStyleProvider.ENTRYPOINT)) {
            try {
                for (StartScreenStyle style : entry.provider().provideStyles()) {
                    host.register(style);
                }
            } catch (RuntimeException e) {
                LOGGER.error("Module '{}' failed to register its start screen styles", entry.modId(), e);
            }
        }
        LOGGER.info("Start screen styles installed: {}", host.size());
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

    /** A build that allows styles whose modules are not there offers less than it says; the log says so. */
    private static void warnAboutEmptySurfaces(
        StylePolicy policy, StyleSelection<?> guiStyles, StyleSelection<?> hudStyles, StartScreenHost startScreens) {
        if (policy.gui().restricted() && guiStyles.available().isEmpty()) {
            LOGGER.warn("This build allows the GUI styles {} but none is installed", policy.gui());
        }
        if (policy.hud().restricted() && hudStyles.available().isEmpty()) {
            LOGGER.warn("This build allows the HUD styles {} but none is installed", policy.hud());
        }
        if (policy.start().restricted() && startScreens.size() == 0) {
            LOGGER.info("No start screen style of this build is installed; vanilla's screens are used");
        }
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
