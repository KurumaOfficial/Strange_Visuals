package dev.kuruma.core;

import dev.kuruma.api.feature.FeatureProvider;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/core");
    private static volatile KurumaCore instance;

    private final FeatureManager featureManager = new FeatureManager();
    private boolean firstTickLogged;

    @Override
    public void onInitializeClient() {
        instance = this;
        loadFeatureProviders();
        featureManager.freeze();
        LOGGER.info("Kuruma core initialized with {} feature(s)", featureManager.size());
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
        core.featureManager.tick();
    }

    private void loadFeatureProviders() {
        List<EntrypointContainer<FeatureProvider>> containers = FabricLoader.getInstance()
            .getEntrypointContainers(FEATURE_ENTRYPOINT, FeatureProvider.class);

        for (int i = 0; i < containers.size(); i++) {
            EntrypointContainer<FeatureProvider> container = containers.get(i);
            String providerId = container.getProvider().getMetadata().getId();
            try {
                container.getEntrypoint().registerFeatures(featureManager);
            } catch (RuntimeException exception) {
                LOGGER.error("Feature provider '{}' failed to register", providerId, exception);
            }
        }
    }
}
