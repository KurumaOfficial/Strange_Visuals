package dev.kuruma.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuruma.api.client.ClientInput;
import dev.kuruma.api.client.ClientTick;
import dev.kuruma.api.client.MenuService;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.feature.FeatureProvider;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeProvider;
import dev.kuruma.api.hud.HudStyleProvider;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.api.runtime.McpIntegration;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.style.StyleService;
import dev.kuruma.core.config.ConfigService;
import dev.kuruma.core.module.ModuleSource;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BooleanSupplier;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class CompositionRootTest {

    @TempDir
    Path directory;

    private final AtomicLong clock = new AtomicLong(1_000);
    private final FakeModules modules = new FakeModules();
    private final List<CompositionRoot> started = new ArrayList<>();

    /** A feature that only records whether it is on. */
    private static final class Probe extends Feature {
        private final boolean byDefault;
        private boolean on;

        private Probe(String id, boolean byDefault) {
            super(id, FeatureCategory.CLIENT);
            this.byDefault = byDefault;
        }

        @Override
        public boolean enabledByDefault() {
            return byDefault;
        }

        @Override
        public void onEnable(ServiceRegistry services) {
            on = true;
        }

        @Override
        public void onDisable(ServiceRegistry services) {
            on = false;
        }
    }

    /** Stands in for Fabric's entrypoints; keeps the providers a test registers. */
    private static final class FakeModules implements ModuleSource {
        private final Map<Class<?>, List<Entry<?>>> entries = new LinkedHashMap<>();
        private final List<String> requestedKeys = new ArrayList<>();

        private <T> void add(Class<T> type, String modId, T provider) {
            entries.computeIfAbsent(type, key -> new ArrayList<>()).add(new Entry<>(modId, provider));
        }

        @Override
        @SuppressWarnings("unchecked")
        public <T> List<Entry<T>> find(Class<T> type, String entrypointKey) {
            requestedKeys.add(entrypointKey);
            return (List<Entry<T>>) (List<?>) entries.getOrDefault(type, List.of());
        }

        @Override
        public List<String> moduleIds() {
            return List.of("kuruma_core");
        }
    }

    @AfterEach
    void stopRuntime() {
        for (CompositionRoot root : started) {
            root.shutdown();
        }
        started.clear();
        KurumaRuntime.clear();
    }

    private CompositionRoot start() {
        CompositionRoot root = CompositionRoot.start(directory, modules, clock::get);
        started.add(root);
        return root;
    }

    private JsonObject configFile() throws IOException {
        Path file = directory.resolve(CompositionRoot.CONFIG_FILE);
        assertTrue(Files.exists(file), "the config file must be written");
        return JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8)).getAsJsonObject();
    }

    @Test
    void startRegistersTheRuntimeServicesAndMarksTheRuntimeReady() {
        start();

        assertTrue(KurumaRuntime.isReady());
        ServiceRegistry services = KurumaRuntime.services();
        assertTrue(services.isFrozen());
        assertTrue(services.isRegistered(FeatureCatalog.class));
        assertTrue(services.isRegistered(ClientTick.class));
        assertTrue(services.isRegistered(ClientInput.class));
        assertTrue(services.isRegistered(StyleService.class));
        assertTrue(services.isRegistered(dev.kuruma.api.start.StartScreens.class));
        assertEquals(List.of(dev.kuruma.api.start.StartScreenStyleProvider.ENTRYPOINT, GuiThemeProvider.ENTRYPOINT, HudStyleProvider.ENTRYPOINT, FeatureProvider.ENTRYPOINT,
            McpIntegration.ENTRYPOINT), modules.requestedKeys);
    }

    @Test
    void mcpReceivesReadyFeaturesAndConfigStatusAndClosesBeforeTheyAreDisabled() throws IOException {
        Files.writeString(directory.resolve(CompositionRoot.CONFIG_FILE), "{\"schemaVersion\":999}");
        Probe feature = new Probe("sample", true);
        AtomicBoolean closed = new AtomicBoolean();
        modules.add(FeatureProvider.class, "kuruma_features_test", registry -> registry.register(feature));
        modules.add(McpIntegration.class, "kuruma_features_test", new McpIntegration() {
            @Override
            public void start(FeatureCatalog features, BooleanSupplier writableConfig) {
                assertTrue(KurumaRuntime.isReady());
                assertTrue(features.isEnabled(feature.id()));
                assertFalse(writableConfig.getAsBoolean());
            }

            @Override
            public void close() {
                assertTrue(feature.on);
                assertFalse(closed.getAndSet(true));
            }
        });

        CompositionRoot root = start();
        assertFalse(closed.get());
        root.shutdown();
        root.shutdown();
        assertTrue(closed.get());
        assertFalse(feature.on);
    }

    @Test
    void aThemeProviderInstallsTheMenuServiceAndActivatesItsTheme() {
        GuiTheme theme = new GuiTheme() {
            @Override
            public String id() {
                return "test_theme";
            }

            @Override
            public String nameKey() {
                return "gui.theme.test.name";
            }

            @Override
            public String descriptionKey() {
                return "gui.theme.test.desc";
            }

            @Override
            public dev.kuruma.api.gui.GuiOverlayRenderer overlays() {
                return null;
            }

            public net.minecraft.client.gui.screens.Screen createScreen(dev.kuruma.api.gui.GuiThemeContext context) {
                return null;
            }
        };
        modules.add(GuiThemeProvider.class, "kuruma_gui_test", () -> List.of(theme));

        start();

        ServiceRegistry services = KurumaRuntime.services();
        assertTrue(services.isRegistered(MenuService.class));
        assertEquals("test_theme", services.require(StyleService.class).activeGuiTheme());
    }

    @Test
    void featureModulesAreAskedForTheirFeaturesAndDefaultsTurnOn() {
        List<Probe> probes = new ArrayList<>();
        modules.add(FeatureProvider.class, "kuruma_features_test", registry -> {
            probes.add(new Probe("onbydefault", true));
            probes.add(new Probe("offbydefault", false));
            probes.forEach(registry::register);
        });

        start();

        FeatureCatalog features = KurumaRuntime.services().require(FeatureCatalog.class);
        assertEquals(2, features.all().size());
        assertTrue(features.isEnabled("onbydefault"));
        assertFalse(features.isEnabled("offbydefault"));
        assertTrue(probes.get(0).on, "the default-on feature must really be turned on");
        assertFalse(probes.get(1).on);
    }

    @Test
    void aModuleThatThrowsDoesNotStopTheOthers() {
        modules.add(FeatureProvider.class, "kuruma_features_broken", registry -> {
            throw new IllegalStateException("module under test");
        });
        modules.add(FeatureProvider.class, "kuruma_features_test", registry -> registry.register(new Probe("survivor", true)));

        start();

        FeatureCatalog features = KurumaRuntime.services().require(FeatureCatalog.class);
        assertEquals(1, features.all().size());
        assertTrue(features.isEnabled("survivor"));
    }

    @Test
    void shutdownWritesTheConfigBeforeTurningFeaturesOff() throws IOException {
        modules.add(FeatureProvider.class, "kuruma_features_test", registry -> registry.register(new Probe("fog", false)));
        CompositionRoot root = start();
        FeatureCatalog features = KurumaRuntime.services().require(FeatureCatalog.class);
        assertTrue(features.setEnabled("fog", true));

        root.shutdown();

        assertFalse(features.isEnabled("fog"));
        JsonObject saved = configFile();
        assertEquals(ConfigService.SCHEMA_VERSION, saved.get("schemaVersion").getAsInt());
        assertTrue(saved.getAsJsonObject("features").getAsJsonObject("fog").get("enabled").getAsBoolean());
        assertFalse(saved.has("styles"), "a surface without styles writes no block");
        assertFalse(KurumaRuntime.isReady());
    }

    @Test
    void savingAgainAfterStoppingIsHarmless() throws IOException {
        CompositionRoot root = start();

        root.shutdown();
        root.shutdown();

        assertEquals(ConfigService.SCHEMA_VERSION, configFile().get("schemaVersion").getAsInt());
        assertFalse(KurumaRuntime.isReady());
    }

    @Test
    void theRuntimeIsPublishedOnlyOnce() {
        start();

        assertThrows(IllegalStateException.class, () -> CompositionRoot.start(directory, modules, clock::get));
        assertTrue(KurumaRuntime.isReady(), "the failed second start must not disturb the running one");
    }
}
