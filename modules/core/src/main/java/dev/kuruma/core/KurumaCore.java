package dev.kuruma.core;

import dev.kuruma.core.module.FabricModuleSource;
import dev.kuruma.core.style.StylePolicy;
import java.nio.file.Path;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;

/**
 * The mod's client entry point. It owns nothing: it hands the game's environment to the composition
 * root and installs the shutdown hook that stops the root when the JVM exits.
 */
public final class KurumaCore implements ClientModInitializer {

    private static final String CONFIG_DIRECTORY = "kuruma";
    private static final String SHUTDOWN_THREAD = "kuruma-shutdown";

    @Override
    public void onInitializeClient() {
        Path configDirectory = FabricLoader.getInstance().getConfigDir().resolve(CONFIG_DIRECTORY);
        FabricModuleSource modules = new FabricModuleSource();
        CompositionRoot root = CompositionRoot.start(
            configDirectory, modules, System::currentTimeMillis, StylePolicy.load(modules));
        Runtime.getRuntime().addShutdownHook(new Thread(root::shutdown, SHUTDOWN_THREAD));
    }
}
