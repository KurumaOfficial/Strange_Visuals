package dev.kuruma.core.config;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuruma.api.config.ConfigProfile;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;
import dev.kuruma.core.FeatureBindingsImpl;
import dev.kuruma.core.FeatureManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConfigProfileServiceImplTest {
    @Test
    void savesLoadsRenamesAndDeletesProfiles(@TempDir Path tempDir) throws IOException {
        Harness harness = new Harness(tempDir);
        ConfigProfileServiceImpl profiles = harness.profiles();
        profiles.initialize();

        assertEquals("default", profiles.activeProfile());
        assertEquals(1, profiles.profiles().size());

        harness.manager.enable("test");
        harness.bindings.setBind("test", 71);
        harness.count.set(7);
        assertTrue(profiles.save("PvP"));
        assertEquals("PvP", profiles.activeProfile());

        JsonObject saved = read(harness.profileFile("PvP"));
        assertEquals(7, saved.getAsJsonObject("features").getAsJsonObject("test").get("count").getAsInt());
        assertTrue(saved.getAsJsonObject("features").getAsJsonObject("test").get("enabled").getAsBoolean());
        assertEquals(71, saved.getAsJsonObject("features").getAsJsonObject("test").get("bind").getAsInt());

        harness.manager.disable("test");
        harness.bindings.clearBind("test");
        harness.count.set(2);
        assertTrue(profiles.load("PvP"));
        assertTrue(harness.manager.isEnabled("test"));
        assertEquals(71, harness.bindings.bind("test"));
        assertEquals(7, harness.count.value());

        assertTrue(profiles.rename("PvP", "Combat"));
        assertEquals("Combat", profiles.activeProfile());
        assertTrue(Files.exists(harness.profileFile("Combat")));
        assertFalse(Files.exists(harness.profileFile("PvP")));

        assertTrue(profiles.delete("Combat"));
        assertEquals("default", profiles.activeProfile());
        assertFalse(Files.exists(harness.profileFile("Combat")));
        assertEquals(1, profiles.profiles().size());
    }

    @Test
    void rejectsInvalidAndDuplicateNames(@TempDir Path tempDir) throws IOException {
        Harness harness = new Harness(tempDir);
        ConfigProfileServiceImpl profiles = harness.profiles();
        profiles.initialize();
        Path outside = tempDir.resolve("escape.json");
        Files.writeString(outside, "{\"schemaVersion\": 1}");

        assertFalse(profiles.save("../escape"));
        assertFalse(profiles.load("../escape"));
        assertFalse(profiles.delete("../escape"));
        assertTrue(Files.exists(outside), "profile paths must not escape the profile directory");
        assertFalse(profiles.save("active"));
        assertFalse(profiles.save(""));
        assertFalse(profiles.save("x".repeat(33)));
        assertTrue(profiles.save("Combat"));
        assertFalse(profiles.save("combat"));
        assertTrue(profiles.rename("Combat", "Main"));
        assertFalse(profiles.rename("Main", "default"));
    }

    @Test
    void refusesNewerProfileSchema(@TempDir Path tempDir) throws IOException {
        Harness harness = new Harness(tempDir);
        ConfigProfileServiceImpl profiles = harness.profiles();
        profiles.initialize();
        Files.writeString(harness.profileFile("Future"), """
            {"schemaVersion": 99, "features": {"test": {"count": 4}}, "hudPositions": {}}
            """);

        assertFalse(profiles.load("Future"));
        assertEquals(3, harness.count.value());
    }

    @Test
    void activeSnapshotFollowsClientConfigSaves(@TempDir Path tempDir) throws IOException {
        Harness harness = new Harness(tempDir);
        ConfigProfileServiceImpl profiles = harness.profiles();
        profiles.initialize();
        harness.config.setAfterSave(profiles::saveActiveSnapshot);
        harness.count.set(9);
        harness.config.saveNowBlocking();

        JsonObject saved = read(harness.profileFile("default"));
        assertEquals(9, saved.getAsJsonObject("features").getAsJsonObject("test").get("count").getAsInt());
    }

    private static JsonObject read(Path file) throws IOException {
        return JsonParser.parseString(Files.readString(file)).getAsJsonObject();
    }

    private static final class Harness implements AutoCloseable {
        private final ConfigService config;
        private final FeatureManager manager;
        private final FeatureBindingsImpl bindings;
        private final Setting<Integer> count = Settings.integer("count", 3, 0, 10);
        private final ConfigProfileServiceImpl profiles;
        private final Path profileDirectory;

        private Harness(Path tempDir) {
            manager = new FeatureManager();
            manager.register(new TestFeature(count));
            manager.freeze();
            bindings = new FeatureBindingsImpl(manager);
            config = new ConfigService(
                tempDir.resolve("client.json"),
                List.of(new TestFeature(count)),
                Duration.ofMillis(10),
                Duration.ofMillis(20),
                Duration.ofMillis(5)
            );
            config.load();
            profileDirectory = tempDir.resolve("profiles");
            profiles = new ConfigProfileServiceImpl(
                profileDirectory,
                config,
                manager,
                bindings
            );
        }

        private ConfigProfileServiceImpl profiles() {
            return profiles;
        }

        private Path profileFile(String name) {
            return profileDirectory.resolve(name + ".json");
        }

        @Override
        public void close() {
            config.close();
        }
    }

    private record TestFeature(Setting<Integer> count) implements Feature {
        @Override
        public String id() {
            return "test";
        }

        @Override
        public List<Setting<?>> settings() {
            return List.of(count);
        }
    }
}
