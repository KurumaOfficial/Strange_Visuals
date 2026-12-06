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
import dev.kuruma.core.style.StylePolicy;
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

    private CompositionRoot start(StylePolicy policy) {
        CompositionRoot root = CompositionRoot.start(directory, modules, clock::get, policy);
        started.add(root);
        return root;
    }

    private static GuiTheme guiTheme(String id) {
        return new GuiTheme() {
            @Override
            public String id() {
                return id;
            }

            @Override
            public String nameKey() {
                return "gui.theme." + id + ".name";
            }

            @Override
            public String descriptionKey() {
                return "gui.theme." + id + ".desc";
            }

            @Override
            public dev.kuruma.api.gui.GuiOverlayRenderer overlays() {
                return null;
            }

            public net.minecraft.client.gui.screens.Screen createScreen(dev.kuruma.api.gui.GuiThemeContext context) {
                return null;
            }
        };
    }

    private record HudLayout(String id) implements dev.kuruma.api.hud.HudStyle {
        @Override
        public String nameKey() {
            return "hud.style." + id + ".name";
        }

        @Override
        public <V extends dev.kuruma.api.hud.HudView> dev.kuruma.api.hud.HudRenderer<V> renderer(
            dev.kuruma.api.hud.HudElementType<V> type) {
            return null;
        }

        @Override
        public void drawGuide(net.minecraft.client.gui.GuiGraphics graphics, float x, float y, float width, float height) {
        }
    }

    /** Every module of the full build on the class path, as in a development run: the ids of all styles. */
    private void installEveryStyle() {
        modules.add(GuiThemeProvider.class, "kuruma_gui_all", () -> List.of(
            guiTheme("style1"), guiTheme("style2"), guiTheme("style2_new"), guiTheme("style3"), guiTheme("style4"),
            guiTheme("style5"), guiTheme("style5_panel"), guiTheme("style6"), guiTheme("style7"), guiTheme("style9")));
        modules.add(HudStyleProvider.class, "kuruma_hud_all", services -> List.of(
            new HudLayout("style1"), new HudLayout("style5"), new HudLayout("style6"), new HudLayout("style7"),
            new HudLayout("style9"), new HudLayout("style2"), new HudLayout("style8"), new HudLayout("style8_classic"),
            new HudLayout("style4")));
        modules.add(dev.kuruma.api.start.StartScreenStyleProvider.class, "kuruma_start_all", () -> List.of(
            startStyle("style2"), startStyle("style5"), startStyle("style6"), startStyle("style7"), startStyle("style8")));
    }

    private static dev.kuruma.api.start.StartScreenStyle startStyle(String id) {
        return new dev.kuruma.api.start.StartScreenStyle() {
            @Override
            public String id() {
                return id;
            }

            @Override
            public String nameKey() {
                return "style.start." + id + ".name";
            }

            @Override
            public net.minecraft.client.gui.screens.Screen titleScreen(dev.kuruma.api.start.StartScreenContext context) {
                return null;
            }
        };
    }

    private void writeConfig(String styles) throws IOException {
        Files.createDirectories(directory);
        Files.writeString(directory.resolve(CompositionRoot.CONFIG_FILE),
            "{\"schemaVersion\":" + ConfigService.SCHEMA_VERSION + ",\"styles\":" + styles + "}", StandardCharsets.UTF_8);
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

    // --- a build that offers only some styles (ADR-0365, ADR-0366) ---------------------------------

    @Test
    void aBuildOfStyle6OffersOnlyStyle6OnEverySurfaceEvenWithEveryModuleOnTheClassPath() {
        installEveryStyle();
        start(StylePolicy.of(List.of("style6"), List.of("style6"), List.of("style6")));

        ServiceRegistry services = KurumaRuntime.services();
        StyleService styles = services.require(StyleService.class);
        assertEquals(List.of("style6"), styles.availableGuiThemes());
        assertEquals(List.of("style6"), styles.availableHudThemes());
        assertEquals(List.of("style6"), styles.guiThemeOptions().stream().map(option -> option.id()).toList());
        assertEquals(List.of("style6"), styles.hudThemeOptions().stream().map(option -> option.id()).toList());
        assertEquals("style6", styles.activeGuiTheme());
        assertEquals("style6", styles.activeHudTheme());
        assertEquals("style6", styles.defaultGuiTheme());
        assertEquals(List.of("style6"), services.require(dev.kuruma.api.gui.GuiThemeRegistry.class).themes().stream()
            .map(GuiTheme::id).toList());
        assertTrue(services.require(dev.kuruma.api.gui.GuiThemeRegistry.class).find("style1").isEmpty());
        assertEquals(List.of("vanilla", "style6"), services.require(dev.kuruma.api.start.StartScreens.class).options().stream()
            .map(option -> option.id()).toList());
    }

    @Test
    void aForbiddenStyleCannotBeSelectedByAnyPath() {
        installEveryStyle();
        start(StylePolicy.of(List.of("style6"), List.of("style6"), List.of("style6")));

        ServiceRegistry services = KurumaRuntime.services();
        StyleService styles = services.require(StyleService.class);
        assertFalse(styles.setActiveGuiTheme("style1"));
        assertFalse(styles.setActiveGuiTheme("style2_new"));
        assertFalse(styles.setActiveHudTheme("style9"));
        assertEquals("style6", styles.activeGuiTheme());
        assertEquals("style6", styles.activeHudTheme());
        var startScreens = services.require(dev.kuruma.api.start.StartScreens.class);
        startScreens.select("style5");
        assertEquals("vanilla", startScreens.selectedId());
    }

    @Test
    void aSeveralStyleBuildListsThemInOrderAndTheFirstOfItsListIsTheDefault() {
        installEveryStyle();
        start(StylePolicy.of(List.of("style9", "style2", "style4"), List.of("style4", "style8"), null));

        StyleService styles = KurumaRuntime.services().require(StyleService.class);
        assertEquals(List.of("style2", "style2_new", "style4", "style9"), styles.availableGuiThemes());
        assertEquals(List.of("style4", "style8", "style8_classic"), styles.availableHudThemes());
        assertEquals("style9", styles.activeGuiTheme());
        assertEquals("style4", styles.activeHudTheme());
        assertEquals("style9", styles.defaultGuiTheme());
        // start screens were not restricted here: every one is offered
        assertEquals(6, KurumaRuntime.services().require(dev.kuruma.api.start.StartScreens.class).options().size());
    }

    @Test
    void anOldConfigWithAForbiddenStyleFallsBackToTheFirstAllowedOneAndIsRepaired() throws IOException {
        writeConfig("{\"gui\":\"style3\",\"hud\":\"style1\"}");
        installEveryStyle();
        CompositionRoot root = start(StylePolicy.of(List.of("style6", "style7"), List.of("style7", "style6"), null));

        StyleService styles = KurumaRuntime.services().require(StyleService.class);
        assertEquals("style6", styles.activeGuiTheme());
        assertEquals("style7", styles.activeHudTheme());

        root.shutdown();
        JsonObject saved = configFile().getAsJsonObject("styles");
        assertEquals("style6", saved.get("gui").getAsString(), "the forbidden id does not stay in the file");
        assertEquals("style7", saved.get("hud").getAsString());
    }

    @Test
    void aStoredStyleThatTheBuildOffersIsKept() throws IOException {
        writeConfig("{\"gui\":\"style7\",\"hud\":\"style7\"}");
        installEveryStyle();
        start(StylePolicy.of(List.of("style6", "style7"), List.of("style6", "style7"), null));

        StyleService styles = KurumaRuntime.services().require(StyleService.class);
        assertEquals("style7", styles.activeGuiTheme());
        assertEquals("style7", styles.activeHudTheme());
    }

    @Test
    void aBuildWhoseRecordCannotBeTrustedOffersNoStyle() {
        installEveryStyle();
        start(StylePolicy.denyAll());

        ServiceRegistry services = KurumaRuntime.services();
        StyleService styles = services.require(StyleService.class);
        assertTrue(styles.availableGuiThemes().isEmpty());
        assertTrue(styles.availableHudThemes().isEmpty());
        assertEquals("", styles.activeGuiTheme());
        assertFalse(services.isRegistered(MenuService.class), "no GUI style: the menu key does nothing");
        assertEquals(List.of("vanilla"), services.require(dev.kuruma.api.start.StartScreens.class).options().stream()
            .map(option -> option.id()).toList());
    }

    @Test
    void theUnrestrictedBuildOffersEveryStyle() {
        installEveryStyle();
        start();

        StyleService styles = KurumaRuntime.services().require(StyleService.class);
        assertEquals(10, styles.availableGuiThemes().size());
        assertEquals(9, styles.availableHudThemes().size());
        assertEquals("style3", styles.activeGuiTheme(), "the preferred default (ADR-0485)");
        assertEquals("style8", styles.activeHudTheme());
        assertEquals(6, KurumaRuntime.services().require(dev.kuruma.api.start.StartScreens.class).options().size());
    }

    // --- the designs follow the styles (ADR-0378) ---------------------------------------------------

    /** Stands for the theme feature: a design for the menu and one for the HUD. */
    private static final class DesignProbe extends Feature {
        private final dev.kuruma.api.setting.EnumSetting<dev.kuruma.api.client.DesignPreset> gui = settings()
            .enumValue("guidesign", dev.kuruma.api.client.DesignPreset.class, dev.kuruma.api.client.DesignPreset.NATIVE)
            .styleVariants(dev.kuruma.api.setting.StyleVariants.GUI, dev.kuruma.api.client.DesignPreset::styleId);
        private final dev.kuruma.api.setting.EnumSetting<dev.kuruma.api.client.DesignPreset> hud = settings()
            .enumValue("huddesign", dev.kuruma.api.client.DesignPreset.class, dev.kuruma.api.client.DesignPreset.NATIVE)
            .styleVariants(dev.kuruma.api.setting.StyleVariants.HUD, dev.kuruma.api.client.DesignPreset::styleId);

        private DesignProbe() {
            super("designprobe", FeatureCategory.CLIENT);
        }
    }

    private void writeDesigns(String gui, String hud) throws IOException {
        Files.createDirectories(directory);
        Files.writeString(directory.resolve(CompositionRoot.CONFIG_FILE), "{\"schemaVersion\":" + ConfigService.SCHEMA_VERSION
            + ",\"features\":{\"designprobe\":{\"enabled\":true,\"settings\":{\"guidesign\":\"" + gui
            + "\",\"huddesign\":\"" + hud + "\"}}}}", StandardCharsets.UTF_8);
    }

    @Test
    void aBuildOfSomeStylesOffersOnlyTheirDesignsAndRepairsAConfigThatNamesOthers() throws IOException {
        writeDesigns("STYLE4", "STYLE6");
        DesignProbe probe = new DesignProbe();
        modules.add(FeatureProvider.class, "kuruma_features_test", registry -> registry.register(probe));
        installEveryStyle();
        CompositionRoot root = start(StylePolicy.of(List.of("style3", "style6"), List.of("style6"), null));

        assertEquals(List.of(dev.kuruma.api.client.DesignPreset.NATIVE, dev.kuruma.api.client.DesignPreset.STYLE6),
            probe.gui.options());
        assertEquals(dev.kuruma.api.client.DesignPreset.NATIVE, probe.gui.value(), "style 4 is not on offer: the surface's own design");
        assertEquals(dev.kuruma.api.client.DesignPreset.STYLE6, probe.hud.value(), "style 6 is");

        root.shutdown();
        JsonObject saved = configFile().getAsJsonObject("features").getAsJsonObject("designprobe").getAsJsonObject("settings");
        assertEquals("NATIVE", saved.get("guidesign").getAsString(), "the design of a style that is not on offer does not stay in the file");
        assertEquals("STYLE6", saved.get("huddesign").getAsString());
    }

    @Test
    void theFullBuildOffersEveryDesignAndKeepsWhatTheConfigNames() throws IOException {
        writeDesigns("STYLE4", "STYLE9");
        DesignProbe probe = new DesignProbe();
        modules.add(FeatureProvider.class, "kuruma_features_test", registry -> registry.register(probe));
        installEveryStyle();
        start();

        assertEquals(List.of(dev.kuruma.api.client.DesignPreset.values()), probe.gui.options());
        assertEquals(dev.kuruma.api.client.DesignPreset.STYLE4, probe.gui.value());
        assertEquals(dev.kuruma.api.client.DesignPreset.STYLE9, probe.hud.value());
    }
}
