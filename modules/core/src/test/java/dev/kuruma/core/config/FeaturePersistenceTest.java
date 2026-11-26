package dev.kuruma.core.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.style.StyleSelection;
import dev.kuruma.core.feature.FeatureManager;
import dev.kuruma.core.service.DefaultServiceRegistry;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.lwjgl.glfw.GLFW;

/** What a feature stores must come back unchanged on the next start. */
class FeaturePersistenceTest {

    @TempDir
    Path directory;

    private final AtomicLong clock = new AtomicLong(10_000);

    /** Shaped like a real feature: one key and one value, both user-visible. */
    private static final class Probe extends Feature {
        private final KeyBindSetting openMenu = settings().keyBind("openmenu", GLFW.GLFW_KEY_0);
        private final FloatSetting level = settings().floating("level", 1.0f, 0.0f, 2.0f);
        private boolean failing;

        private Probe() {
            super("probe", FeatureCategory.WORLD);
        }

        @Override
        public void onTick(ServiceRegistry services) {
            if (failing) {
                throw new IllegalStateException("tick failure under test");
            }
        }
    }

    private record Session(FeatureManager features, ConfigService config, Probe probe) {
    }

    private Session start() {
        DefaultServiceRegistry registry = new DefaultServiceRegistry();
        FeatureManager features = new FeatureManager(registry);
        Probe probe = new Probe();
        features.register(probe);
        ConfigService config = new ConfigService(
            directory.resolve("client.json"), features, Map.<String, StyleSelection<?>>of(), Runnable::run, clock::get);
        config.load();
        features.freeze();
        config.start();
        return new Session(features, config, probe);
    }

    @Test
    void stateSurvivesARestart() throws Exception {
        Session first = start();
        first.features.setEnabled("probe", true);
        first.probe.openMenu.set(GLFW.GLFW_KEY_R);
        first.probe.level.set(0.25f);
        clock.addAndGet(5_000);
        first.config.tick();

        String json = Files.readString(directory.resolve("client.json"), StandardCharsets.UTF_8);
        assertTrue(json.contains("\"openmenu\": " + GLFW.GLFW_KEY_R), json);
        assertTrue(json.contains("\"level\": 0.25"), json);

        Session second = start();

        assertEquals(GLFW.GLFW_KEY_R, second.probe.openMenu.get());
        assertEquals(0.25f, second.probe.level.get());
        assertTrue(second.features.isEnabled("probe"));
    }

    /** A feature the client turned off after it failed is still stored as on: the user did not turn it off. */
    @Test
    void aSuspendedFeatureIsStoredAsTheUsersChoice() throws Exception {
        Session first = start();
        first.features.setEnabled("probe", true);
        first.probe.failing = true;
        for (int tick = 0; tick < 3; tick++) {
            first.features.tick();
        }
        assertFalse(first.features.isEnabled("probe"));
        first.probe.level.set(0.5f);
        clock.addAndGet(5_000);
        first.config.tick();

        String json = Files.readString(directory.resolve("client.json"), StandardCharsets.UTF_8);
        assertTrue(json.contains("\"enabled\": true"), json);
        assertTrue(start().features.isEnabled("probe"));
    }

    @Test
    void defaultsAreWrittenWhenNothingWasChanged() throws Exception {
        Session session = start();
        session.config.saveNowBlocking();

        String json = Files.readString(directory.resolve("client.json"), StandardCharsets.UTF_8);
        assertTrue(json.contains("\"openmenu\": " + GLFW.GLFW_KEY_0), json);
        assertTrue(json.contains("\"enabled\": false"), json);
    }

    @Test
    void aStoredValueOutsideTheRangeIsRepairedAndWrittenBack() throws Exception {
        Session first = start();
        first.config.saveNowBlocking();
        Path file = directory.resolve("client.json");
        Files.writeString(file, Files.readString(file, StandardCharsets.UTF_8).replace("\"level\": 1.0", "\"level\": 99.0"),
            StandardCharsets.UTF_8);

        Session second = start();

        assertEquals(2.0f, second.probe.level.get(), "the range end is the repaired value");
        assertFalse(second.config.isReadOnly());
    }

    @Test
    void anUnknownFeatureBlockIsKeptForTheModuleThatOwnsIt() throws Exception {
        Path file = directory.resolve("client.json");
        Files.createDirectories(file.getParent());
        Files.writeString(file,
            "{\"schemaVersion\":2,\"features\":{\"ghost\":{\"enabled\":true,\"settings\":{\"x\":1}}}}",
            StandardCharsets.UTF_8);

        Session session = start();
        session.config.saveNowBlocking();

        String json = Files.readString(file, StandardCharsets.UTF_8);
        assertTrue(json.contains("\"ghost\""), json);
        assertTrue(json.contains("\"x\": 1"), json);
    }

    @Test
    void theActiveFeatureStateIsReadBeforeFreeze() throws Exception {
        Path file = directory.resolve("client.json");
        Files.createDirectories(file.getParent());
        Files.writeString(file, "{\"schemaVersion\":2,\"features\":{\"probe\":{\"enabled\":true}}}", StandardCharsets.UTF_8);

        Session session = start();

        FeatureCatalog catalog = session.features;
        assertTrue(catalog.isEnabled("probe"));
    }
}
