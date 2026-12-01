package dev.kuruma.gui.style9;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;

/** The menu's texts: both languages have the same keys and every key the pages ask for. */
class Style9LangTest {

    /** The widget texts the screen and the shared pages ask the host for. */
    private static final List<String> WIDGET_TEXTS = List.of("bind", "configs", "configs.active", "configs.hint",
        "configs.placeholder", "features", "friends", "friends.empty", "friends.hint", "friends.offline",
        "friends.online", "friends.placeholder", "hud", "hud_style", "items.global", "items.placeholder", "menu_style",
        "no_match", "none", "palette", "press", "search", "themes");

    private static JsonObject load(String language) throws IOException {
        String path = "/assets/kuruma/lang/kuruma_gui_style9/" + language + ".json";
        try (Reader reader = new InputStreamReader(Style9LangTest.class.getResourceAsStream(path),
            StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(reader).getAsJsonObject();
        }
    }

    @Test
    void languagesHaveTheSameKeys() throws IOException {
        assertEquals(load("en_us").keySet(), load("ru_ru").keySet());
    }

    @Test
    void everyWidgetTextExists() throws IOException {
        JsonObject english = load("en_us");
        for (String key : WIDGET_TEXTS) {
            assertTrue(english.has(Style9GuiProvider.PREFIX + key), key);
        }
    }

    @Test
    void theStyleIsNamedAndDescribedInBothLanguages() throws IOException {
        assertTrue(!load("en_us").get("style.gui.style9.name").getAsString().isBlank());
        assertTrue(load("ru_ru").has("style.gui.style9.desc"));
    }
}
