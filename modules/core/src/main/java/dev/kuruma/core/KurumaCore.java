package dev.kuruma.core;

import dev.kuruma.api.activity.ActivityService;
import dev.kuruma.api.config.ConfigProfileService;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureBindings;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureProvider;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeProvider;
import dev.kuruma.api.gui.MenuService;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.hud.NotificationService;
import dev.kuruma.api.hud.VanillaHudElement;
import dev.kuruma.api.hud.VanillaHudService;
import dev.kuruma.api.input.KeyInputService;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.render.AspectRatioService;
import dev.kuruma.api.render.BlockHighlightService;
import dev.kuruma.api.render.BrightService;
import dev.kuruma.api.render.EndCrystalService;
import dev.kuruma.api.render.FireOverlayService;
import dev.kuruma.api.render.JumpService;
import dev.kuruma.api.render.FogService;
import dev.kuruma.api.render.GuiRenderBridge;
import dev.kuruma.api.render.HandShaderService;
import dev.kuruma.api.render.HandTweakService;
import dev.kuruma.api.render.ItemOverlayService;
import dev.kuruma.api.render.LightService;
import dev.kuruma.api.render.TimeService;
import dev.kuruma.api.render.TotemParticleService;
import dev.kuruma.api.social.ClientUserManagementService;
import dev.kuruma.api.social.ClientUserService;
import dev.kuruma.api.social.FriendManagementService;
import dev.kuruma.api.social.FriendManagementService;
import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.sound.HitSoundService;
import dev.kuruma.api.text.NameProtectionService;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.api.world.CooldownFeedService;
import dev.kuruma.api.world.ServerTpsService;
import dev.kuruma.core.config.ConfigService;
import dev.kuruma.core.activity.ActivityServiceImpl;
import dev.kuruma.core.config.ConfigProfileServiceImpl;
import dev.kuruma.core.gui.GuiThemeContextImpl;
import dev.kuruma.core.gui.GuiThemeRegistryImpl;
import dev.kuruma.core.hud.HudPositionServiceImpl;
import dev.kuruma.core.hud.HudRenderServiceImpl;
import dev.kuruma.core.hud.VanillaHudServiceImpl;
import dev.kuruma.core.input.KeyInputServiceImpl;
import dev.kuruma.core.localization.JsonLocalizationService;
import dev.kuruma.core.render.AspectRatioServiceImpl;
import dev.kuruma.core.render.BrightServiceImpl;
import dev.kuruma.core.render.FireOverlayServiceImpl;
import dev.kuruma.core.render.JumpServiceImpl;
import dev.kuruma.core.render.FogServiceImpl;
import dev.kuruma.core.render.LightServiceImpl;
import dev.kuruma.core.render.TimeServiceImpl;
import dev.kuruma.core.service.SimpleServiceRegistry;
import dev.kuruma.core.social.MutableClientUserService;
import dev.kuruma.core.social.MutableFriendService;
import dev.kuruma.core.theme.MutableThemeService;
import dev.kuruma.core.world.CooldownFeedServiceImpl;
import dev.kuruma.core.world.ServerTpsServiceImpl;
import dev.kuruma.render.KurumaRender;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;
import java.util.List;

/**
 * Client composition root for Kuruma.
 *
 * <p>Loads all {@code kuruma:features} providers, freezes the feature registry and exposes the
 * single client-tick bridge used by the hooks module.</p>
 */
public final class KurumaCore implements ClientModInitializer {
    /** Entrypoint key used by feature modules. */
    public static final String FEATURE_ENTRYPOINT = "kuruma:features";
    /** Entrypoint key used by GUI theme modules. */
    public static final String THEME_GUI_ENTRYPOINT = "kuruma:theme_gui";
    /** Entrypoint key used by the hooks GUI render bridge. */
    public static final String GUI_RENDER_BRIDGE_ENTRYPOINT = "kuruma:gui_render_bridge";

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/core");
    private static volatile KurumaCore instance;

    private final FeatureManager featureManager = new FeatureManager();
    private final FeatureCatalogImpl featureCatalog = new FeatureCatalogImpl(featureManager);
    private final FeatureBindingsImpl featureBindings = new FeatureBindingsImpl(featureManager);
    private final GuiThemeRegistryImpl guiThemeRegistry = new GuiThemeRegistryImpl();
    private final SimpleServiceRegistry services = new SimpleServiceRegistry();
    private final JsonLocalizationService localizationService = new JsonLocalizationService();
    private final MutableThemeService themeService = new MutableThemeService();
    private final HudRenderServiceImpl hudRenderService = new HudRenderServiceImpl();
    private final HudPositionServiceImpl hudPositionService = new HudPositionServiceImpl();
    private final VanillaHudServiceImpl vanillaHudService = new VanillaHudServiceImpl();
    private final ServerTpsServiceImpl serverTpsService = new ServerTpsServiceImpl();
    private final FireOverlayServiceImpl fireOverlayService = new FireOverlayServiceImpl();
    private final JumpServiceImpl jumpService = new JumpServiceImpl();
    private final FogServiceImpl fogService = new FogServiceImpl();
    private final AspectRatioServiceImpl aspectRatioService = new AspectRatioServiceImpl();
    private final BrightServiceImpl brightService = new BrightServiceImpl();
    private final LightServiceImpl lightService = new LightServiceImpl();
    private final TimeServiceImpl timeService = new TimeServiceImpl();
    private final CooldownFeedServiceImpl cooldownFeedService = new CooldownFeedServiceImpl();
    private final KeyInputServiceImpl keyInputService = new KeyInputServiceImpl();
    private MutableFriendService friendService;
    private MutableClientUserService clientUserService;
    private GuiThemeContextImpl guiThemeContext;
    private ConfigService configService;
    private ConfigProfileServiceImpl profileService;
    private ActivityServiceImpl activityService;
    private ItemOverlayService itemOverlayService;
    private EndCrystalService endCrystalService;
    private HitSoundService hitSoundService;
    private HandTweakService handTweakService;
    private HandShaderService handShaderService;
    private TotemParticleService totemParticleService;
    private NameProtectionService nameProtectionService;
    private FeatureBindDispatcher featureBindDispatcher;
    private boolean firstTickLogged;

    @Override
    public void onInitializeClient() {
        instance = this;
        services.register(LocalizationService.class, localizationService);
        services.register(ThemeService.class, themeService);
        services.register(FeatureCatalog.class, featureCatalog);
        services.register(FeatureBindings.class, featureBindings);
        services.register(HudRenderService.class, hudRenderService);
        services.register(HudPositionService.class, hudPositionService);
        services.register(VanillaHudService.class, vanillaHudService);
        services.register(ServerTpsService.class, serverTpsService);
        services.register(FireOverlayService.class, fireOverlayService);
        services.register(JumpService.class, jumpService);
        services.register(FogService.class, fogService);
        services.register(AspectRatioService.class, aspectRatioService);
        services.register(BrightService.class, brightService);
        services.register(LightService.class, lightService);
        services.register(TimeService.class, timeService);
        services.register(CooldownFeedService.class, cooldownFeedService);
        Path configDirectory = FabricLoader.getInstance()
            .getConfigDir()
            .resolve("kuruma");
        friendService = new MutableFriendService(configDirectory.resolve("friends.json"));
        services.register(FriendService.class, friendService);
        services.register(FriendManagementService.class, friendService);
        clientUserService = new MutableClientUserService(
            configDirectory.resolve("client-users.json")
        );
        services.register(ClientUserService.class, clientUserService);
        services.register(ClientUserManagementService.class, clientUserService);
        services.register(KeyInputService.class, keyInputService);
        services.register(MenuService.class, this::openMenu);
        loadFeatureProviders();
        itemOverlayService = services.find(ItemOverlayService.class);
        endCrystalService = services.find(EndCrystalService.class);
        hitSoundService = services.find(HitSoundService.class);
        handTweakService = services.find(HandTweakService.class);
        handShaderService = services.find(HandShaderService.class);
        totemParticleService = services.find(TotemParticleService.class);
        nameProtectionService = services.find(NameProtectionService.class);

        Path configFile = FabricLoader.getInstance()
            .getConfigDir()
            .resolve("kuruma")
            .resolve("client.json");
        configService = new ConfigService(configFile, featureManager.registeredFeatures());
        hudPositionService.attach(configService);
        configService.load();

        List<Feature> registered = featureManager.registeredFeatures();
        for (int i = 0; i < registered.size(); i++) {
            Feature feature = registered.get(i);
            Integer bind = configService.featureBind(feature.id());
            if (bind != null) {
                applyInitialBind(feature.id(), bind);
            }
            Boolean enabled = configService.featureEnabled(feature.id());
            if (enabled != null) {
                featureManager.applyInitialState(feature.id(), enabled);
            }
        }

        featureManager.freeze();
        featureManager.setStateListener(configService::setFeatureEnabled);
        featureBindings.setChangeListener(configService::setFeatureBind);
        profileService = new ConfigProfileServiceImpl(
            configDirectory.resolve("profiles"),
            configService,
            featureManager,
            featureBindings
        );
        profileService.initialize();
        configService.setAfterSave(profileService::saveActiveSnapshot);
        services.register(ConfigProfileService.class, profileService);
        activityService = new ActivityServiceImpl(configDirectory.resolve("activity.json"));
        services.register(ActivityService.class, activityService);
        featureBindDispatcher = new FeatureBindDispatcher(
            featureCatalog,
            featureBindings,
            keyInputService
        );
        featureManager.setNotificationListener((id, enabled) -> {
            NotificationService service = services.find(NotificationService.class);
            if (service != null) {
                service.onFeatureToggled(id, enabled);
            }
        });
        loadGuiThemes();
        loadGuiRenderBridge();
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            activityService.close();
            configService.close();
        }, "kuruma-save"));

        LOGGER.info(
            "Kuruma core initialized with {} feature(s), config {}",
            featureManager.size(),
            configFile
        );
    }

    /**
     * Dispatches one client tick to the feature runtime.
     *
     * <p>Called from the narrow Minecraft hook. The method is allocation-free in the normal path.</p>
     */
    public static void onClientTick() {
        KurumaCore core = instance;
        if (core == null) {
            LOGGER.debug("Client tick received before Kuruma core initialization");
            return;
        }
        if (!core.firstTickLogged) {
            core.firstTickLogged = true;
            LOGGER.info("Kuruma client tick hook active");
        }
        core.activityService.tick();
        core.featureManager.tick();
    }

    /**
     * Dispatches the Fabric HUD layer into the registered Kuruma HUD elements.
     *
     * <p>Called by the hooks-side {@code HudElementRegistry} bridge. Respects the vanilla
     * {@code hideGui} option, matching Soup's HUD visibility rule.</p>
     *
     * @param graphics    current GUI graphics
     * @param partialTick game-time partial tick
     */
    public static void renderHud(GuiGraphics graphics, float partialTick) {
        KurumaCore core = instance;
        if (core == null) {
            return;
        }
        if (Minecraft.getInstance().options.hideGui) {
            return;
        }
        core.hudRenderService.renderAll(graphics, partialTick);
    }

    /**
     * Returns whether a vanilla HUD layer is suppressed by a feature.
     *
     * <p>Called from the narrow hooks mixins; reads a volatile mask and performs no allocation.</p>
     *
     * @param element vanilla HUD layer
     * @return {@code true} when the layer must not render
     */
    public static boolean isVanillaHudHidden(VanillaHudElement element) {
        KurumaCore core = instance;
        return core != null && core.vanillaHudService.isHidden(element);
    }

    /**
     * Records one server time packet for the TPS estimate.
     *
     * <p>Called from the hooks packet mixin on the client thread.</p>
     */
    public static void recordServerTimePacket() {
        KurumaCore core = instance;
        if (core != null) {
            core.serverTpsService.recordTimePacket();
        }
    }

    /**
     * Returns the fire-overlay bridge, or {@code null} before core initialization.
     *
     * @return fire-overlay service
     */
    public static FireOverlayService fireOverlayService() {
        KurumaCore core = instance;
        return core == null ? null : core.fireOverlayService;
    }

    /**
     * Returns the block-highlight bridge, or {@code null} before registration.
     *
     * @return block-highlight service
     */
    public static BlockHighlightService blockHighlightService() {
        KurumaCore core = instance;
        return core == null ? null : core.services.find(BlockHighlightService.class);
    }

    /**
     * Returns the jump bridge, or {@code null} before core initialization.
     *
     * @return jump service
     */
    public static JumpService jumpService() {
        KurumaCore core = instance;
        return core == null ? null : core.jumpService;
    }

    /**
     * Returns the item-overlay bridge, or {@code null} before registration.
     *
     * @return item-overlay service
     */
    public static ItemOverlayService itemOverlayService() {
        KurumaCore core = instance;
        return core == null ? null : core.itemOverlayService;
    }

    /**
     * Returns the terrain-fog bridge, or {@code null} before core initialization.
     *
     * @return fog service
     */
    public static FogService fogService() {
        KurumaCore core = instance;
        return core == null ? null : core.fogService;
    }

    /**
     * Returns the projection-aspect bridge, or {@code null} before core initialization.
     *
     * @return aspect-ratio service
     */
    public static AspectRatioService aspectRatioService() {
        KurumaCore core = instance;
        return core == null ? null : core.aspectRatioService;
    }

    /**
     * Returns the lightmap-brightness bridge, or {@code null} before core initialization.
     *
     * @return bright service
     */
    public static BrightService brightService() {
        KurumaCore core = instance;
        return core == null ? null : core.brightService;
    }

    /**
     * Returns the lightmap-color bridge, or {@code null} before core initialization.
     *
     * @return light service
     */
    public static LightService lightService() {
        KurumaCore core = instance;
        return core == null ? null : core.lightService;
    }

    /**
     * Returns the client-world-time bridge, or {@code null} before core initialization.
     *
     * @return time service
     */
    public static TimeService timeService() {
        KurumaCore core = instance;
        return core == null ? null : core.timeService;
    }

    /**
     * Returns the mutable friend list, or {@code null} before core initialization.
     *
     * @return friend-management service
     */
    public static FriendManagementService friendManagementService() {
        KurumaCore core = instance;
        return core == null ? null : core.friendService;
    }

    /**
     * Returns the mutable client-user list, or {@code null} before core initialization.
     *
     * @return client-user management service
     */
    public static ClientUserManagementService clientUserManagementService() {
        KurumaCore core = instance;
        return core == null ? null : core.clientUserService;
    }

    /**
     * Returns the end-crystal bridge, or {@code null} before registration.
     *
     * @return end-crystal service
     */
    public static EndCrystalService endCrystalService() {
        KurumaCore core = instance;
        return core == null ? null : core.endCrystalService;
    }

    /**
     * Returns the hit-sound volume bridge, or {@code null} before registration.
     *
     * @return hit-sound service
     */
    public static HitSoundService hitSoundService() {
        KurumaCore core = instance;
        return core == null ? null : core.hitSoundService;
    }

    /**
     * Returns the hand-tweak bridge, or {@code null} before registration.
     *
     * @return hand-tweak service
     */
    public static HandTweakService handTweakService() {
        KurumaCore core = instance;
        return core == null ? null : core.handTweakService;
    }

    /**
     * Returns the hand-shader bridge, or {@code null} before registration.
     *
     * @return hand-shader service
     */
    public static HandShaderService handShaderService() {
        KurumaCore core = instance;
        return core == null ? null : core.handShaderService;
    }

    /**
     * Returns the totem-particle bridge, or {@code null} before registration.
     *
     * @return totem-particle service
     */
    public static TotemParticleService totemParticleService() {
        KurumaCore core = instance;
        return core == null ? null : core.totemParticleService;
    }

    /**
     * Returns the name-protection bridge, or {@code null} before registration.
     *
     * @return name-protection service
     */
    public static NameProtectionService nameProtectionService() {
        KurumaCore core = instance;
        return core == null ? null : core.nameProtectionService;
    }

    /**
     * Records one item-cooldown packet.
     *
     * @param group cooldown group
     * @param ticks duration in ticks
     */
    public static void recordCooldownPacket(net.minecraft.resources.Identifier group, int ticks) {
        KurumaCore core = instance;
        if (core != null) {
            core.cooldownFeedService.push(group, ticks);
        }
    }

    /**
     * Returns the cooldown packet feed, or {@code null} before core initialization.
     *
     * @return cooldown feed service
     */
    public static CooldownFeedService cooldownFeedService() {
        KurumaCore core = instance;
        return core == null ? null : core.cooldownFeedService;
    }

    /**
     * Dispatches a keyboard action into the client runtime.
     *
     * <p>Keyboard presses arrive from the narrow {@code KeyboardHandler} hook. Mouse buttons use
     * the same dispatcher through {@link #onMouseButton(int, int)} so module binds can use Soup's
     * shared key/mouse code space.</p>
     *
     * @param key    GLFW key code
     * @param action GLFW action
     */
    public static void onKeyPressed(int key, int action) {
        KurumaCore core = instance;
        if (core == null) {
            return;
        }
        core.keyInputService.dispatch(key, action);
    }

    /**
     * Dispatches a mouse button action into the client runtime.
     *
     * @param button GLFW mouse button code
     * @param action GLFW action
     */
    public static void onMouseButton(int button, int action) {
        KurumaCore core = instance;
        if (core == null) {
            return;
        }
        core.keyInputService.dispatch(button, action);
    }

    /**
     * Opens the Kuruma menu with the first registered GUI theme.
     *
     * <p>Used by devtools screenshot automation and, later, by the KeyBind feature.</p>
     *
     * @return {@code true} when a menu screen was opened
     */
    public static boolean openMenuScreen() {
        KurumaCore core = instance;
        if (core == null) {
            LOGGER.error("Cannot open the Kuruma menu before core initialization");
            return false;
        }
        return core.openMenu();
    }

    /**
     * Resolves a service from the composition root.
     *
     * <p>Internal bridge for hooks and devtools. Feature modules must use
     * {@link dev.kuruma.api.feature.FeatureContext} instead of this accessor.</p>
     *
     * @param type service contract
     * @param <T>  service type
     * @return registered service
     */
    public static <T> T service(Class<T> type) {
        KurumaCore core = instance;
        if (core == null) {
            throw new IllegalStateException("Kuruma core is not initialized");
        }
        return core.services.get(type);
    }

    private void applyInitialBind(String featureId, int key) {
        try {
            featureBindings.setBind(featureId, key);
        } catch (IllegalArgumentException exception) {
            LOGGER.warn(
                "Ignoring persisted bind {} for feature '{}': {}",
                key,
                featureId,
                exception.getMessage()
            );
            configService.setFeatureBind(featureId, FeatureBindings.UNBOUND);
        }
    }

    private void loadFeatureProviders() {
        List<EntrypointContainer<FeatureProvider>> containers = FabricLoader.getInstance()
            .getEntrypointContainers(FEATURE_ENTRYPOINT, FeatureProvider.class);
        CoreFeatureContext context = new CoreFeatureContext(featureManager, services);

        for (int i = 0; i < containers.size(); i++) {
            EntrypointContainer<FeatureProvider> container = containers.get(i);
            String providerId = container.getProvider().getMetadata().getId();
            try {
                container.getEntrypoint().registerFeatures(context);
            } catch (RuntimeException exception) {
                LOGGER.error("Feature provider '{}' failed to register", providerId, exception);
            }
        }
    }

    private void loadGuiThemes() {
        guiThemeContext = new GuiThemeContextImpl(
            featureCatalog,
            featureBindings,
            localizationService,
            themeService,
            guiThemeRegistry,
            profileService,
            activityService,
            friendService
        );
        List<EntrypointContainer<GuiThemeProvider>> containers = FabricLoader.getInstance()
            .getEntrypointContainers(THEME_GUI_ENTRYPOINT, GuiThemeProvider.class);
        for (int i = 0; i < containers.size(); i++) {
            EntrypointContainer<GuiThemeProvider> container = containers.get(i);
            String providerId = container.getProvider().getMetadata().getId();
            try {
                container.getEntrypoint().registerThemes(guiThemeContext);
            } catch (RuntimeException exception) {
                LOGGER.error("GUI theme provider '{}' failed to register", providerId, exception);
            }
        }
        if (guiThemeRegistry.size() == 0) {
            LOGGER.error("No {} entrypoint registered a GUI theme; the menu is disabled", THEME_GUI_ENTRYPOINT);
            return;
        }
        LOGGER.info("Loaded {} GUI theme(s)", guiThemeRegistry.size());
    }

    private boolean openMenu() {
        List<GuiTheme> themes = guiThemeRegistry.themes();
        if (themes.isEmpty()) {
            LOGGER.error("Cannot open the Kuruma menu: no GUI theme is registered");
            return false;
        }
        GuiTheme theme = themes.get(0);
        try {
            Screen screen = theme.createScreen(guiThemeContext);
            Minecraft.getInstance().setScreen(screen);
            LOGGER.info("Kuruma GUI opened with theme '{}'", theme.id());
            return true;
        } catch (RuntimeException exception) {
            LOGGER.error("GUI theme '{}' failed to create the menu screen", theme.id(), exception);
            return false;
        }
    }

    private void loadGuiRenderBridge() {
        List<EntrypointContainer<GuiRenderBridge>> containers = FabricLoader.getInstance()
            .getEntrypointContainers(GUI_RENDER_BRIDGE_ENTRYPOINT, GuiRenderBridge.class);
        if (containers.isEmpty()) {
            LOGGER.error("No {} entrypoint found; SDF GUI rendering is disabled", GUI_RENDER_BRIDGE_ENTRYPOINT);
            return;
        }

        EntrypointContainer<GuiRenderBridge> container = containers.get(0);
        String providerId = container.getProvider().getMetadata().getId();
        try {
            KurumaRender.installBridge(container.getEntrypoint());
        } catch (RuntimeException exception) {
            LOGGER.error("GUI render bridge provider '{}' failed to initialize", providerId, exception);
        }
    }
}
