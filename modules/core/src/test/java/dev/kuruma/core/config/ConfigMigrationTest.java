package dev.kuruma.core.config;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

class ConfigMigrationTest {

    private static JsonObject upgraded(String json, int from) {
        JsonObject root = JsonParser.parseString(json).getAsJsonObject();
        ConfigMigration.upgrade(root, from);
        return root;
    }

    private static String arrangement(JsonObject root) {
        return root.getAsJsonObject("features").getAsJsonObject("potions").getAsJsonObject("settings")
            .get("arrangement").getAsString();
    }

    @Test
    void theOldDefaultColumnsBecomesEachStylesOwn() {
        JsonObject root = upgraded("""
            {"schemaVersion":2,"features":{"potions":{"enabled":true,"settings":{"arrangement":"COLUMNS"}}}}""", 2);

        assertEquals("STYLE", arrangement(root));
        assertEquals(ConfigService.SCHEMA_VERSION, root.get("schemaVersion").getAsInt());
    }

    @Test
    void aChosenListStays() {
        JsonObject root = upgraded("""
            {"schemaVersion":2,"features":{"potions":{"enabled":true,"settings":{"arrangement":"LIST"}}}}""", 2);

        assertEquals("LIST", arrangement(root));
    }

    @Test
    void versionOneIsNestedFirstAndThenGetsTheArrangement() {
        JsonObject root = upgraded("""
            {"schemaVersion":1,"features":{"potions":{"enabled":true,"arrangement":"COLUMNS"}}}""", 1);

        assertEquals("STYLE", arrangement(root));
    }

    @Test
    void aDocumentWithoutPotionsIsLeftAlone() {
        JsonObject root = upgraded("""
            {"schemaVersion":2,"features":{"fog":{"enabled":true,"settings":{}}}}""", 2);

        assertEquals(1, root.getAsJsonObject("features").size());
    }
}
