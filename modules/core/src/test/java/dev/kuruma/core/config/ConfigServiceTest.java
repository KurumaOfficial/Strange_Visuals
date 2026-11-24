package dev.kuruma.core.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuruma.api.client.ConfigSection;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.style.Style;
import dev.kuruma.core.feature.FeatureManager;
import dev.kuruma.core.service.DefaultServiceRegistry;
import dev.kuruma.core.style.StyleSlot;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ConfigServiceTest {

    private static final class Fog extends Feature {
        private final FloatSetting distance = settings().floating("fogdistance", 100.0f, 20.0f, 200.0f);
        private final BooleanSetting custom = settings().bool("customfogcolor", false);
        private final BooleanSetting view = settings().unpersisted().bool("view", true);

        Fog() {
            super("fog", FeatureCategory.WORLD);
        }
    }

    private static final class Theme extends Feature {
        private final BooleanSetting soft = settings().bool("soft", false);

        Theme() {
            super("theme", FeatureCategory.CLIENT);
        }

        @Override
        public boolean alwaysEnabled() {
            return true;
        }

        @Override
        public boolean bindable() {
            return false;
        }
    }

    private record Look(String id, String nameKey) implements Style {
    }

    /** One freshly started client: features, manager and config service over a shared file. */
    private final class Client {
        private final Fog fog = new Fog();
        private final Theme theme = new Theme();
        private final FeatureManager features = new FeatureManager(new DefaultServiceRegistry());
        private final StyleSlot<Look> gui = new StyleSlot<>("gui", "style1");
        private final StyleSlot<Look> hud = new StyleSlot<>("hud", "style1");
        private final ConfigService config;

        Client() {
            features.register(fog);
            features.register(theme);
            for (String id : guiStyles) {
                gui.register(new Look(id, "gui.style." + id + ".name"));
            }
            config = new ConfigService(file, features, Map.of("gui", gui, "hud", hud), Runnable::run, () -> now);
            config.load();
            features.freeze();
            gui.freeze();
            hud.freeze();
            config.start();
        }
    }

    @TempDir
    Path directory;
    private Path file;
    private long now = 1_000_000;
    private List<String> guiStyles = List.of();

    private Client start(String stored) throws IOException {
        file = directory.resolve("client.json");
        if (stored != null) {
            Files.writeString(file, stored);
        }
        return new Client();
    }

    private JsonObject written() throws IOException {
        return JsonParser.parseString(Files.readString(file)).getAsJsonObject();
    }

    private void flush(Client client) {
        now += ConfigService.MIN_WRITE_INTERVAL_MILLIS;
        client.config.tick();
    }

    @Test
    void sectionRegisteredDuringFeatureInstallationReadsAndWritesTheLoadedDocument() throws IOException {
        file = directory.resolve("client.json");
        Files.writeString(file, "{\"schemaVersion\":3,\"extension\":{\"value\":5,\"future\":true}}");
        var manager = new FeatureManager(new DefaultServiceRegistry());
        var config = new ConfigService(file, manager, Map.of(), Runnable::run, () -> now);
        config.load();

        class Extension implements ConfigSection {
            int value;
            Runnable dirty;

            @Override public String key() {
                return "extension";
            }

            @Override public void read(JsonObject stored) {
                value = stored.get("value").getAsInt();
            }

            @Override public void write(JsonObject block) {
                block.addProperty("value", value);
            }

            @Override public void listen(Runnable changed) {
                dirty = changed;
            }
        }
        var extension = new Extension();
        config.addSection(extension);
        assertEquals(5, extension.value);
        manager.freeze();
        config.start();
        extension.value = 7;
        extension.dirty.run();
        now += ConfigService.MIN_WRITE_INTERVAL_MILLIS;
        config.tick();
        JsonObject stored = written().getAsJsonObject("extension");
        assertEquals(7, stored.get("value").getAsInt());
        assertTrue(stored.get("future").getAsBoolean());
    }

    @Test
    void firstRunUsesDefaultsAndWritesNothingUntilSomethingChanges() throws IOException {
        Client client = start(null);

        flush(client);
        assertFalse(Files.exists(file));
        assertFalse(client.config.isReadOnly());

        client.features.setEnabled("fog", true);
        flush(client);

        assertEquals(
            JsonParser.parseString("""
                {"schemaVersion":%d,"features":{
                  "fog":{"enabled":true,"bind":-1,"settings":{"fogdistance":100.0,"customfogcolor":false}},
                  "theme":{"settings":{"soft":false}}}}""".formatted(ConfigService.SCHEMA_VERSION)),
            written());
    }

    @Test
    void storedStateIsRestoredOnTheNextStart() throws IOException {
        Client first = start(null);
        first.features.setEnabled("fog", true);
        first.features.setBind("fog", 70);
        first.fog.distance.set(42.5f);
        first.theme.soft.set(true);
        first.config.saveNowBlocking();
        String stored = Files.readString(file);

        Client second = new Client();

        assertTrue(second.features.isEnabled("fog"));
        assertEquals(70, second.features.bind("fog"));
        assertEquals(42.5f, second.fog.distance.get());
        assertTrue(second.theme.soft.get());
        assertTrue(second.fog.view.get());
        Files.delete(file);
        flush(second);
        assertFalse(Files.exists(file), "a cleanly loaded config must not schedule a rewrite");
        second.config.saveNowBlocking();
        assertEquals(stored, Files.readString(file));
    }

    @Test
    void writesWaitForAQuietSecondAndAreSpacedFourSecondsApart() throws IOException {
        Client client = start(null);

        client.fog.distance.set(50.0f);
        now += ConfigService.DEBOUNCE_MILLIS - 1;
        client.config.tick();
        assertFalse(Files.exists(file));
        now += 1;
        client.config.tick();
        assertEquals(50.0f, written().getAsJsonObject("features").getAsJsonObject("fog")
            .getAsJsonObject("settings").get("fogdistance").getAsFloat());

        client.fog.distance.set(60.0f);
        now += ConfigService.DEBOUNCE_MILLIS;
        client.config.tick();
        assertEquals(50.0f, written().getAsJsonObject("features").getAsJsonObject("fog")
            .getAsJsonObject("settings").get("fogdistance").getAsFloat());
        now += ConfigService.MIN_WRITE_INTERVAL_MILLIS - ConfigService.DEBOUNCE_MILLIS;
        client.config.tick();
        assertEquals(60.0f, written().getAsJsonObject("features").getAsJsonObject("fog")
            .getAsJsonObject("settings").get("fogdistance").getAsFloat());
    }

    @Test
    void keysOfOtherBuildsSurviveARewrite() throws IOException {
        Client client = start("""
            {"schemaVersion":2,
             "features":{"fog":{"enabled":true,"settings":{"fogdistance":80.0,"removedsetting":7}},
                         "notinstalled":{"enabled":true,"settings":{"x":1}}},
             "styles":{"gui":"style1"}}""");

        client.fog.custom.set(true);
        flush(client);

        JsonObject root = written();
        assertEquals("style1", root.getAsJsonObject("styles").get("gui").getAsString());
        assertEquals(1, root.getAsJsonObject("features").getAsJsonObject("notinstalled")
            .getAsJsonObject("settings").get("x").getAsInt());
        JsonObject fogSettings = root.getAsJsonObject("features").getAsJsonObject("fog").getAsJsonObject("settings");
        assertEquals(7, fogSettings.get("removedsetting").getAsInt());
        assertEquals(80.0f, fogSettings.get("fogdistance").getAsFloat());
        assertTrue(fogSettings.get("customfogcolor").getAsBoolean());
        assertFalse(fogSettings.has("view"));
    }

    @Test
    void invalidValuesFallBackAndTheFileIsRepaired() throws IOException {
        Client client = start("""
            {"schemaVersion":2,"features":{
              "fog":{"enabled":"yes","bind":20,"settings":{"fogdistance":9000,"customfogcolor":"no"}},
              "theme":{"enabled":false,"bind":70,"settings":[]}}}""");

        assertFalse(client.features.isEnabled("fog"));
        assertEquals(-1, client.features.bind("fog"));
        assertEquals(200.0f, client.fog.distance.get());
        assertFalse(client.fog.custom.get());
        assertTrue(client.features.isEnabled("theme"));

        flush(client);

        JsonObject sections = written().getAsJsonObject("features");
        assertFalse(sections.getAsJsonObject("fog").get("enabled").getAsBoolean());
        assertEquals(200.0f, sections.getAsJsonObject("fog").getAsJsonObject("settings").get("fogdistance").getAsFloat());
        assertFalse(sections.getAsJsonObject("theme").has("enabled"));
        assertFalse(sections.getAsJsonObject("theme").has("bind"));
        assertFalse(sections.getAsJsonObject("theme").getAsJsonObject("settings").get("soft").getAsBoolean());
    }

    @Test
    void unreadableFileIsSetAsideAndDefaultsAreUsed() throws IOException {
        for (String broken : List.of("{ not json", "[1,2,3]", "{\"features\":{}}")) {
            Files.deleteIfExists(directory.resolve("client.json"));
            Client client = start(broken);
            Path backup = directory.resolve("client.json.corrupt-" + now);

            assertEquals(broken, Files.readString(backup));
            assertFalse(Files.exists(file));
            assertFalse(client.config.isReadOnly());
            assertEquals(100.0f, client.fog.distance.get());
            Files.delete(backup);
        }
    }

    @Test
    void fileFromANewerSchemaIsNeverOverwritten() throws IOException {
        String newer = """
            {"schemaVersion":%d,"features":{"fog":{"enabled":true}}}
            """.formatted(ConfigService.SCHEMA_VERSION + 1);
        Client client = start(newer);

        assertTrue(client.config.isReadOnly());
        assertFalse(client.features.isEnabled("fog"));
        client.features.setEnabled("fog", true);
        flush(client);
        client.config.saveNowBlocking();

        assertEquals(newer, Files.readString(file));
        try (Stream<Path> files = Files.list(directory)) {
            assertEquals(1, files.count());
        }
    }

    @Test
    void versionOneFileIsUpgradedByNestingItsSettings() throws IOException {
        Client client = start("""
            {"schemaVersion":1,"features":{"fog":{"enabled":true,"bind":70,"fogdistance":55.0,"customfogcolor":true}},
             "hudPositions":{"watermark":{"x":10,"y":10}}}""");

        assertTrue(client.features.isEnabled("fog"));
        assertEquals(70, client.features.bind("fog"));
        assertEquals(55.0f, client.fog.distance.get());
        assertTrue(client.fog.custom.get());

        flush(client);

        JsonObject root = written();
        assertEquals(ConfigService.SCHEMA_VERSION, root.get("schemaVersion").getAsInt());
        JsonObject fog = root.getAsJsonObject("features").getAsJsonObject("fog");
        assertFalse(fog.has("fogdistance"));
        assertEquals(55.0f, fog.getAsJsonObject("settings").get("fogdistance").getAsFloat());
        assertEquals(10, root.getAsJsonObject("hudPositions").getAsJsonObject("watermark").get("x").getAsInt());
    }

    @Test
    void shutdownSaveWritesTheLiveStateEvenWithoutPendingChanges() throws IOException {
        Client client = start(null);
        client.features.setEnabled("fog", true);

        client.config.saveNowBlocking();
        client.features.disableAll();
        flush(client);

        assertTrue(written().getAsJsonObject("features").getAsJsonObject("fog").get("enabled").getAsBoolean());
    }

    @Test
    void failedWriteDoesNotThrowIntoTheClientThread() throws IOException {
        Path blocker = directory.resolve("blocker");
        Files.writeString(blocker, "a file where the config directory should be");
        file = blocker.resolve("client.json");
        Client client = new Client();

        client.features.setEnabled("fog", true);
        flush(client);
        client.config.saveNowBlocking();

        assertFalse(client.config.isReadOnly());
        assertEquals("a file where the config directory should be", Files.readString(blocker));
    }

    @Test
    void configThatCannotBeReadIsLeftAloneAndMakesTheServiceReadOnly() throws IOException {
        file = directory.resolve("client.json");
        Files.createDirectory(file);
        Client client = new Client();

        client.features.setEnabled("fog", true);
        flush(client);
        client.config.saveNowBlocking();

        assertTrue(client.config.isReadOnly());
        assertTrue(Files.isDirectory(file));
    }

    @Test
    void activeStyleIsStoredRestoredAndRepairedWhenItsModuleIsGone() throws IOException {
        guiStyles = List.of("style1", "neon");
        Client first = start(null);
        first.gui.select("neon");
        flush(first);
        assertEquals("neon", written().getAsJsonObject("styles").get("gui").getAsString());
        assertFalse(written().getAsJsonObject("styles").has("hud"));

        Client second = new Client();
        assertEquals("neon", second.gui.active().orElseThrow().id());

        guiStyles = List.of("style1");
        Client third = new Client();
        assertEquals("style1", third.gui.active().orElseThrow().id());
        flush(third);
        assertEquals("style1", written().getAsJsonObject("styles").get("gui").getAsString());
    }

    @Test
    void storedStyleOfASurfaceWithoutStylesIsKept() throws IOException {
        Client client = start("{\"schemaVersion\":2,\"styles\":{\"gui\":\"neon\",\"hud\":\"style1\",\"menu\":\"aurora\"}}");

        client.features.setEnabled("fog", true);
        flush(client);

        JsonObject styles = written().getAsJsonObject("styles");
        assertEquals("neon", styles.get("gui").getAsString());
        assertEquals("style1", styles.get("hud").getAsString());
        assertEquals("aurora", styles.get("menu").getAsString());
    }
}
