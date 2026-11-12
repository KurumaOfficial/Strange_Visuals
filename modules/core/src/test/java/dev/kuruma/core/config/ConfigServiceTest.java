package dev.kuruma.core.config;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.hud.HudPosition;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConfigServiceTest {
    @Test
    void writesDefaultsAndSchema(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("kuruma/client.json");
        Setting<Boolean> enabled = Settings.bool("enabled", true);
        Setting<Integer> count = Settings.integer("count", 3, 0, 10);

        try (ConfigService service = newService(file, new TestFeature("test", enabled, count))) {
            service.load();
            assertTrue(enabled.value());
            assertEquals(3, count.value());
            service.saveNowBlocking();
        }

        JsonObject root = read(file);
        assertEquals(1, root.get("schemaVersion").getAsInt());
        JsonObject test = root.getAsJsonObject("features").getAsJsonObject("test");
        assertTrue(test.get("enabled").getAsBoolean());
        assertEquals(3, test.get("count").getAsInt());
        assertTrue(root.getAsJsonObject("hudPositions").isEmpty());
    }

    @Test
    void preservesUnknownKeysAndSections(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("client.json");
        Files.writeString(file, """
            {
              "schemaVersion": 1,
              "customTop": {"keep": true},
              "features": {
                "test": {
                  "enabled": false,
                  "count": 7,
                  "unknownSetting": "keep"
                },
                "unknownFeature": {"x": 1}
              },
              "hudPositions": {"hud": {"x": 10, "y": 20}}
            }
            """);
        Setting<Boolean> enabled = Settings.bool("enabled", true);
        Setting<Integer> count = Settings.integer("count", 3, 0, 10);

        try (ConfigService service = newService(file, new TestFeature("test", enabled, count))) {
            service.load();
            assertFalse(enabled.value());
            assertEquals(7, count.value());
            service.saveNowBlocking();
        }

        JsonObject root = read(file);
        assertTrue(root.getAsJsonObject("customTop").get("keep").getAsBoolean());
        JsonObject features = root.getAsJsonObject("features");
        JsonObject test = features.getAsJsonObject("test");
        assertEquals("keep", test.get("unknownSetting").getAsString());
        assertTrue(features.has("unknownFeature"));
        assertEquals(10, root.getAsJsonObject("hudPositions").getAsJsonObject("hud").get("x").getAsInt());
    }

    @Test
    void invalidValueFallsBackToDefault(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("client.json");
        Files.writeString(file, "{\"schemaVersion\":1,\"features\":{\"test\":{\"count\":99}},\"hudPositions\":{}}");
        Setting<Integer> count = Settings.integer("count", 3, 0, 10);

        try (ConfigService service = newService(file, new TestFeature("test", count))) {
            service.load();
            assertEquals(3, count.value());
            service.saveNowBlocking();
        }

        assertEquals(3, read(file).getAsJsonObject("features").getAsJsonObject("test").get("count").getAsInt());
    }

    @Test
    void newerSchemaIsNotOverwritten(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("client.json");
        String original = "{\"schemaVersion\":999,\"features\":{\"test\":{\"count\":7}},\"hudPositions\":{}}";
        Files.writeString(file, original);
        Setting<Integer> count = Settings.integer("count", 3, 0, 10);

        try (ConfigService service = newService(file, new TestFeature("test", count))) {
            service.load();
            assertEquals(3, count.value());
            service.saveNowBlocking();
            count.set(5);
            service.saveNowBlocking();
        }

        assertEquals(original, Files.readString(file));
    }

    @Test
    void corruptFileIsBackedUp(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("client.json");
        Files.writeString(file, "{not json");
        Setting<Boolean> enabled = Settings.bool("enabled", true);

        try (ConfigService service = newService(file, new TestFeature("test", enabled))) {
            service.load();
            assertTrue(enabled.value());
            service.saveNowBlocking();
        }

        assertTrue(Files.exists(file));
        try (Stream<Path> files = Files.list(tempDir)) {
            assertTrue(files.anyMatch(path -> path.getFileName().toString().startsWith("client.json.corrupt-")));
        }
        assertEquals(1, read(file).get("schemaVersion").getAsInt());
    }

    @Test
    void debouncedSavePersistsChanges(@TempDir Path tempDir) throws IOException, InterruptedException {
        Path file = tempDir.resolve("client.json");
        Setting<Integer> count = Settings.integer("count", 3, 0, 10);

        try (ConfigService service = newService(file, new TestFeature("test", count))) {
            service.load();
            service.saveNowBlocking();
            count.set(9);

            Thread.sleep(500);
            assertEquals(9, read(file).getAsJsonObject("features").getAsJsonObject("test").get("count").getAsInt());
        }
    }

    @Test
    void closeFlushesDirtyState(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("client.json");
        Setting<Integer> count = Settings.integer("count", 3, 0, 10);
        ConfigService service = newService(file, new TestFeature("test", count));

        service.load();
        count.set(8);
        service.close();

        assertEquals(8, read(file).getAsJsonObject("features").getAsJsonObject("test").get("count").getAsInt());
    }

    @Test
    void duplicateSettingIdIsRejectedSafely(@TempDir Path tempDir) {
        Path file = tempDir.resolve("client.json");
        Setting<Integer> first = Settings.integer("same", 1, 0, 10);
        Setting<Integer> second = Settings.integer("same", 2, 0, 10);

        try (ConfigService service = newService(file, new TestFeature("test", first, second))) {
            service.load();
            assertEquals(1, first.value());
            assertEquals(2, second.value());
        }
    }

    @Test
    void missingSettingIsAddedWithDefault(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("client.json");
        Files.writeString(file, "{\"schemaVersion\":1,\"features\":{\"test\":{}},\"hudPositions\":{}}");
        Setting<Boolean> enabled = Settings.bool("enabled", true);

        try (ConfigService service = newService(file, new TestFeature("test", enabled))) {
            service.load();
            service.saveNowBlocking();
        }

        assertTrue(read(file).getAsJsonObject("features").getAsJsonObject("test").get("enabled").getAsBoolean());
    }

    @Test
    void persistsMultiColorArray(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("client.json");
        Setting<MultiColor> colors = Settings.multiColor(
            "colors",
            0xFF112233,
            0xFF445566,
            0xFF778899,
            0xFFAABBCC
        );

        try (ConfigService service = newService(file, new TestFeature("test", colors))) {
            service.load();
            service.saveNowBlocking();
        }

        JsonArray array = read(file)
            .getAsJsonObject("features")
            .getAsJsonObject("test")
            .getAsJsonArray("colors");
        assertEquals(4, array.size());
        assertEquals(0xFF112233, array.get(0).getAsInt());
        assertEquals(0xFF445566, array.get(1).getAsInt());
        assertEquals(0xFF778899, array.get(2).getAsInt());
        assertEquals(0xFFAABBCC, array.get(3).getAsInt());

        Setting<MultiColor> reloaded = Settings.multiColor("colors", 0, 0, 0, 0);
        try (ConfigService service = newService(file, new TestFeature("test", reloaded))) {
            service.load();
        }
        assertEquals(new MultiColor(0xFF112233, 0xFF445566, 0xFF778899, 0xFFAABBCC), reloaded.value());
    }

    @Test
    void persistsMultiSelectArray(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("client.json");
        Setting<MultiSelect<Variant>> selection = Settings.multiSelect(
            "variants",
            Variant.class,
            List.of(Variant.FPS, Variant.PING, Variant.NAME),
            List.of(Variant.FPS)
        );

        try (ConfigService service = newService(file, new TestFeature("test", selection))) {
            service.load();
            selection.set(MultiSelect.of(
                Variant.class,
                List.of(Variant.FPS, Variant.PING, Variant.NAME),
                List.of(Variant.NAME, Variant.PING)
            ));
            service.saveNowBlocking();
        }

        JsonArray array = read(file)
            .getAsJsonObject("features")
            .getAsJsonObject("test")
            .getAsJsonArray("variants");
        assertEquals(2, array.size());
        assertEquals("NAME", array.get(0).getAsString());
        assertEquals("PING", array.get(1).getAsString());

        Setting<MultiSelect<Variant>> reloaded = Settings.multiSelect(
            "variants",
            Variant.class,
            List.of(Variant.FPS, Variant.PING, Variant.NAME),
            List.of(Variant.FPS)
        );
        try (ConfigService service = newService(file, new TestFeature("test", reloaded))) {
            service.load();
        }
        assertEquals(List.of(Variant.NAME, Variant.PING), reloaded.value().selected());
    }

    @Test
    void migratesLegacyPlayerInfoComponents(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("client.json");
        Files.writeString(file, """
            {
              "schemaVersion": 1,
              "features": {
                "playerinfo": {
                  "playerinfocomponents": ["FPS", "NAME"]
                }
              },
              "hudPositions": {}
            }
            """);
        Setting<MultiSelect<Variant>> components = playerInfoComponents();

        try (ConfigService service = newService(file, new TestFeature("playerinfo", components))) {
            service.load();
            assertTrue(components.value().contains(Variant.FPS));
            assertTrue(components.value().contains(Variant.NAME));
            assertFalse(components.value().contains(Variant.PING));
            service.saveNowBlocking();
        }

        JsonObject playerInfo = read(file)
            .getAsJsonObject("features")
            .getAsJsonObject("playerinfo");
        assertFalse(playerInfo.has("playerinfocomponents"));
        JsonArray migrated = playerInfo.getAsJsonArray("components");
        assertEquals(2, migrated.size());
    }

    @Test
    void removesDuplicateLegacySettingWhenPrimaryExists(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("client.json");
        Files.writeString(file, """
            {
              "schemaVersion": 1,
              "features": {
                "playerinfo": {
                  "components": ["PING"],
                  "playerinfocomponents": ["FPS"]
                }
              },
              "hudPositions": {}
            }
            """);
        Setting<MultiSelect<Variant>> components = playerInfoComponents();

        try (ConfigService service = newService(file, new TestFeature("playerinfo", components))) {
            service.load();
            assertTrue(components.value().contains(Variant.PING));
            assertFalse(components.value().contains(Variant.FPS));
            service.saveNowBlocking();
        }

        JsonObject playerInfo = read(file)
            .getAsJsonObject("features")
            .getAsJsonObject("playerinfo");
        assertFalse(playerInfo.has("playerinfocomponents"));
        JsonArray saved = playerInfo.getAsJsonArray("components");
        assertEquals(1, saved.size());
        assertEquals("PING", saved.get(0).getAsString());
    }

    private static Setting<MultiSelect<Variant>> playerInfoComponents() {
        return Settings.multiSelect(
            "components",
            Variant.class,
            List.of(Variant.NAME, Variant.PING, Variant.FPS),
            List.of(Variant.NAME, Variant.PING, Variant.FPS)
        );
    }

    @Test
    void invalidMultiSelectFallsBackToDefault(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("client.json");
        Files.writeString(file, """
            {
              "schemaVersion": 1,
              "features": {"test": {"variants": ["UNKNOWN", 7]}},
              "hudPositions": {}
            }
            """);
        Setting<MultiSelect<Variant>> selection = Settings.multiSelect(
            "variants",
            Variant.class,
            List.of(Variant.FPS, Variant.PING),
            List.of(Variant.FPS)
        );

        try (ConfigService service = newService(file, new TestFeature("test", selection))) {
            service.load();
            assertEquals(List.of(Variant.FPS), selection.value().selected());
            service.saveNowBlocking();
        }

        JsonArray array = read(file)
            .getAsJsonObject("features")
            .getAsJsonObject("test")
            .getAsJsonArray("variants");
        assertEquals(1, array.size());
        assertEquals("FPS", array.get(0).getAsString());
    }

    @Test
    void hudPositionDefaultsAndPersists(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("client.json");
        try (ConfigService service = newService(file, new TestFeature("test"))) {
            service.load();
            assertEquals(new HudPosition(10, 20), service.hudPosition("watermark", 10, 20));
            service.setHudPosition("watermark", 30, 40);
            assertEquals(new HudPosition(30, 40), service.hudPosition("watermark", 10, 20));
            service.saveNowBlocking();
        }

        JsonObject watermark = read(file).getAsJsonObject("hudPositions").getAsJsonObject("watermark");
        assertEquals(30, watermark.get("x").getAsInt());
        assertEquals(40, watermark.get("y").getAsInt());

        try (ConfigService reloaded = newService(file, new TestFeature("test"))) {
            reloaded.load();
            assertEquals(new HudPosition(30, 40), reloaded.hudPosition("watermark", 10, 20));
        }
    }

    @Test
    void invalidHudPositionFallsBackToDefaults(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("client.json");
        Files.writeString(file, """
            {
              "schemaVersion": 1,
              "features": {},
              "hudPositions": {"watermark": "not-an-object", "other": {"x": "bad", "y": 4}}
            }
            """);

        try (ConfigService service = newService(file, new TestFeature("test"))) {
            service.load();
            assertEquals(new HudPosition(10, 20), service.hudPosition("watermark", 10, 20));
            assertEquals(new HudPosition(10, 20), service.hudPosition("other", 10, 20));
        }
    }

    @Test
    void featureEnabledStateIsNullByDefaultAndPersists(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("client.json");
        try (ConfigService service = newService(file, new TestFeature("test"))) {
            service.load();
            assertNull(service.featureEnabled("test"));
            service.setFeatureEnabled("test", true);
            assertEquals(Boolean.TRUE, service.featureEnabled("test"));
            service.saveNowBlocking();
        }

        assertTrue(
            read(file).getAsJsonObject("features").getAsJsonObject("test").get("enabled").getAsBoolean()
        );

        try (ConfigService reloaded = newService(file, new TestFeature("test"))) {
            reloaded.load();
            assertEquals(Boolean.TRUE, reloaded.featureEnabled("test"));
            reloaded.setFeatureEnabled("test", false);
            reloaded.saveNowBlocking();
        }

        assertFalse(
            read(file).getAsJsonObject("features").getAsJsonObject("test").get("enabled").getAsBoolean()
        );
    }

    @Test
    void invalidFeatureEnabledFallsBackToNull(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("client.json");
        Files.writeString(file, """
            {
              "schemaVersion": 1,
              "features": {"test": {"enabled": "yes", "count": 4}},
              "hudPositions": {}
            }
            """);

        try (ConfigService service = newService(file, new TestFeature("test"))) {
            service.load();
            assertNull(service.featureEnabled("test"));
        }
    }

    @Test
    void featureBindIsNullByDefaultAndPersists(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("client.json");
        try (ConfigService service = newService(file, new TestFeature("test"))) {
            service.load();
            assertNull(service.featureBind("test"));
            service.setFeatureBind("test", 71);
            assertEquals(71, service.featureBind("test"));
            service.saveNowBlocking();
        }

        assertEquals(
            71,
            read(file).getAsJsonObject("features").getAsJsonObject("test").get("bind").getAsInt()
        );

        try (ConfigService reloaded = newService(file, new TestFeature("test"))) {
            reloaded.load();
            assertEquals(71, reloaded.featureBind("test"));
            reloaded.clearFeatureBind("test");
            reloaded.saveNowBlocking();
        }

        assertEquals(
            -1,
            read(file).getAsJsonObject("features").getAsJsonObject("test").get("bind").getAsInt()
        );
    }

    @Test
    void invalidFeatureBindFallsBackToNull(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("client.json");
        Files.writeString(file, """
            {
              "schemaVersion": 1,
              "features": {"test": {"bind": "G"}, "other": {"bind": -9}},
              "hudPositions": {}
            }
            """);

        try (ConfigService service = newService(file, new TestFeature("test"))) {
            service.load();
            assertNull(service.featureBind("test"));
            assertNull(service.featureBind("other"));
        }
    }

    @Test
    void createsParentDirectories(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("nested/kuruma/client.json");
        Setting<Boolean> enabled = Settings.bool("enabled", true);

        try (ConfigService service = newService(file, new TestFeature("test", enabled))) {
            service.load();
            service.saveNowBlocking();
        }

        assertTrue(Files.exists(file));
    }

    private static ConfigService newService(Path file, Feature feature) {
        return new ConfigService(
            file,
            List.of(feature),
            Duration.ofMillis(10),
            Duration.ofMillis(20),
            Duration.ofMillis(5)
        );
    }

    private static JsonObject read(Path file) throws IOException {
        JsonElement element = JsonParser.parseString(Files.readString(file));
        assertTrue(element.isJsonObject());
        return element.getAsJsonObject();
    }

    private static final class TestFeature implements Feature {
        private final String id;
        private final List<Setting<?>> settings;

        private TestFeature(String id, Setting<?>... settings) {
            this.id = id;
            this.settings = List.of(settings);
        }

        @Override
        public String id() {
            return id;
        }

        @Override
        public List<Setting<?>> settings() {
            return settings;
        }
    }

    private enum Variant {
        NAME,
        PING,
        FPS
    }
}
