package dev.kuruma.core.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import org.junit.jupiter.api.Test;

/** Configs, profiles and copied blocks written before ADR-0085 load into the same styles and values. */
class LegacyIdsTest {

    private static JsonElement resource(String name) throws IOException {
        try (InputStream in = LegacyIdsTest.class.getResourceAsStream(name)) {
            return JsonParser.parseString(new String(in.readAllBytes(), StandardCharsets.UTF_8));
        }
    }

    private static JsonObject settings(JsonObject root, String feature) {
        return root.getAsJsonObject(ConfigService.KEY_FEATURES).getAsJsonObject(feature)
            .getAsJsonObject(ConfigService.KEY_SETTINGS);
    }

    @Test
    void everyOldStyleIdBecomesItsNumberedId() {
        Map<String, String> gui = Map.of("soup", "style1", "strange_legacy", "style2", "strange_beta", "style3",
            "system", "style4", "linken", "style5", "linken_panel", "style5_panel", "pulse", "style6", "rain", "style7");
        Map<String, String> hud = Map.of("soup", "style1", "strange_legacy", "style2", "system", "style4",
            "linken", "style5", "pulse", "style6", "rain", "style7", "strange_2", "style8",
            "strange_classic", "style8_classic");
        gui.forEach((old, current) -> {
            JsonObject root = JsonParser.parseString("{\"styles\":{\"gui\":\"" + old + "\"}}").getAsJsonObject();
            ConfigMigration.upgrade(root, 9);
            assertEquals(current, root.getAsJsonObject("styles").get("gui").getAsString(), old);
        });
        hud.forEach((old, current) -> {
            JsonObject root = JsonParser.parseString("{\"styles\":{\"hud\":\"" + old + "\"}}").getAsJsonObject();
            ConfigMigration.upgrade(root, 9);
            assertEquals(current, root.getAsJsonObject("styles").get("hud").getAsString(), old);
        });
    }

    @Test
    void theDevelopmentConfigKeepsItsStylesAndValues() throws IOException {
        JsonObject root = resource("legacy-devrun-v3.json").getAsJsonObject();
        ConfigMigration.upgrade(root, 3);

        assertEquals(ConfigService.SCHEMA_VERSION, root.get(ConfigService.KEY_SCHEMA_VERSION).getAsInt());
        assertEquals("style4", root.getAsJsonObject("styles").get("gui").getAsString());
        assertEquals("style4", root.getAsJsonObject("styles").get("hud").getAsString());
        assertEquals("alternate", root.getAsJsonObject("clientName").get("selected").getAsString());
        JsonObject trails = settings(root, "trails");
        assertEquals("STYLE1", trails.get("variant").getAsString());
        assertEquals("PARTICLES", trails.get("style2mode").getAsString());
        assertEquals(-8149272, trails.get("style2color").getAsInt());
        assertFalse(trails.has("strangemode"));
        assertEquals("STYLE2_RANDOM", settings(root, "hitsounds").get("soundtype").getAsString());
        assertEquals("STYLE2", settings(root, "hitparticles").get("variant").getAsString());
        assertEquals(0.5f, settings(root, "hitparticles").get("style2size").getAsFloat());
        // Ordinary words stay: the watermark's system information and the fog blur's rainbow.
        assertTrue(settings(root, "watermark").has("systeminfo"));
        assertEquals(0.75f, settings(root, "handsshader").get("pulsealpha").getAsFloat());

        JsonObject table = resource("legacy-ids.json").getAsJsonObject();
        for (Map.Entry<String, JsonElement> feature : table.getAsJsonObject("settingKeys").entrySet()) {
            JsonElement section = root.getAsJsonObject(ConfigService.KEY_FEATURES).get(feature.getKey());
            if (section == null) {
                continue;
            }
            JsonObject stored = section.getAsJsonObject().getAsJsonObject(ConfigService.KEY_SETTINGS);
            for (String old : feature.getValue().getAsJsonObject().keySet()) {
                assertFalse(stored.has(old), feature.getKey() + "." + old);
            }
        }
    }

    @Test
    void everyOldSettingIdKeepsItsValue() throws IOException {
        JsonObject root = resource("legacy-keys-v9.json").getAsJsonObject();
        ConfigMigration.upgrade(root, 9);
        assertEquals(resource("legacy-keys-v10.json"), root);
    }

    @Test
    void everyOldEnumValueBecomesItsNumberedName() throws IOException {
        JsonArray rows = resource("legacy-values.json").getAsJsonArray();
        assertTrue(rows.size() > 90);
        for (JsonElement element : rows) {
            JsonObject row = element.getAsJsonObject();
            String feature = row.get("feature").getAsString();
            String key = row.get("key").getAsString();
            JsonObject settings = new JsonObject();
            settings.addProperty(row.get("oldKey").getAsString(), row.get("old").getAsString());
            JsonObject root = new JsonObject();
            JsonObject features = new JsonObject();
            JsonObject section = new JsonObject();
            section.add(ConfigService.KEY_SETTINGS, settings);
            features.add(feature, section);
            root.add(ConfigService.KEY_FEATURES, features);

            ConfigMigration.upgradeProfile(root, 9);

            assertEquals(row.get("new").getAsString(), settings(root, feature).get(key).getAsString(),
                feature + "." + key + " " + row.get("old").getAsString());
        }
    }

    @Test
    void listsOfEnumNamesAreRenamedEntryByEntry() {
        JsonObject settings = JsonParser.parseString("{\"variant\":[\"SOUP\",\"STRANGE\",\"OTHER\"]}").getAsJsonObject();
        LegacyIds.get().renameSettings("trails", settings);
        assertEquals(JsonParser.parseString("[\"STYLE1\",\"STYLE2\",\"OTHER\"]"), settings.get("variant"));
    }

    @Test
    void renamingIsIdempotentAndACurrentIdWins() {
        JsonObject settings = JsonParser.parseString(
            "{\"strangemode\":\"IMAGE\",\"style2mode\":\"CUBES\",\"variant\":\"STYLE1\",\"radius\":2}").getAsJsonObject();
        LegacyIds.get().renameSettings("targetrender", settings);
        JsonObject once = settings.deepCopy();
        LegacyIds.get().renameSettings("targetrender", settings);

        assertEquals(once, settings);
        assertEquals(JsonParser.parseString("{\"style2mode\":\"CUBES\",\"variant\":\"STYLE1\",\"radius\":2}"), settings);
    }

    @Test
    void aProfileOfAnOlderBuildGetsCurrentIdsBeforeItsNewDefaults() {
        JsonObject root = JsonParser.parseString("""
            {"schemaVersion":8,"features":{
              "zoom":{"settings":{"mode":"LINKEN","linkenstrength":0.4}},
              "theme":{"settings":{"guidesign":"RAIN","huddesign":"PULSE","thememode":"SYSTEM",
                "linkenhudstyle":"GLASS","clientname":"strange_visuals"}}}}
            """).getAsJsonObject();
        ConfigMigration.upgradeProfile(root, 8);

        JsonObject zoom = settings(root, "zoom");
        assertEquals("STYLE5", zoom.get("mode").getAsString());
        assertEquals(0.4f, zoom.get("style5strength").getAsFloat());
        JsonObject theme = settings(root, "theme");
        assertEquals("STYLE7", theme.get("guidesign").getAsString());
        assertEquals("STYLE6", theme.get("huddesign").getAsString());
        assertEquals("OS", theme.get("thememode").getAsString());
        assertEquals("GLASS", theme.get("style5hudstyle").getAsString());
        assertEquals("alternate", theme.get("clientname").getAsString());
        assertEquals("ZOOM_OUT", theme.get("style3menuclose").getAsString());
        assertFalse(theme.has("linkenhudstyle"));
    }
}
