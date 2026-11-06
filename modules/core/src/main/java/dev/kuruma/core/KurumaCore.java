package dev.kuruma.core;

import dev.kuruma.api.feature.FeatureProvider;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.render.GuiRenderBridge;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.core.config.ConfigService;
import dev.kuruma.core.localization.JsonLocalizationService;
import dev.kuruma.core.service.SimpleServiceRegistry;
import dev.kuruma.core.theme.MutableThemeService;
import dev.kuruma.render.KurumaRender;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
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
    /** Entrypoint key used by the hooks GUI render bridge. */
    public static final String GUI_RENDER_BRIDGE_ENTRYPOINT = "kuruma:gui_render_bridge";

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/core");
    private static volatile KurumaCore instance;

    private final FeatureManager featureManager = new FeatureManager();
    private final SimpleServiceRegistry services = new SimpleServiceRegistry();
    private final JsonLocalizationService localizationService = new JsonLocalizationService();
    private final MutableThemeService themeService = new MutableThemeService();
    private ConfigService configService;
    private boolean firstTickLogged;

    @Override
    public void onInitializeClient() {
        instance = this;
        services.register(LocalizationService.class, localizationService);
        services.register(ThemeService.class, themeService);
        loadFeatureProviders();
        featureManager.freeze();
        loadGuiRenderBridge();

        Path configFile = FabricLoader.getInstance()
            .getConfigDir()
            .resolve("kuruma")
            .resolve("client.json");
        configService = new ConfigService(configFile, featureManager.features());
        configService.load();
        Runtime.getRuntime().addShutdownHook(new Thread(configService::close, "kuruma-config-save"));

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
    public static void onClientTick() {        KurumaCore core = instance;
        if (core == null) {
            LOGGER.debug("Client tick received before Kuruma core initialization");
            return;
        }
        if (!core.firstTickLogged) {
            core.firstTickLogged = true;
            LOGGER.info("Kuruma client tick hook active");
        }
        core.featureManager.tick();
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
