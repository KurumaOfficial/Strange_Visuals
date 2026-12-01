package dev.kuruma.render.menu;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

/**
 * The shared menu pages (themes, friends, configs, item themes, setting rows) read their texts
 * through the open menu's {@code widgetText}, which adds the style's prefix. Every menu that
 * embeds them must define those texts in both languages, or the page shows a raw key (found in the
 * game on the style 2 themes page, audit 2026-12-02).
 */
final class WidgetLangCoverageTest {

    private static final Path MODULES = Path.of("..").toAbsolutePath().normalize();

    /** Texts of {@code ThemesPage}, {@code FriendsPage}, {@code ProfilesPage}, {@code ItemThemesPage}. */
    private static final List<String> PAGES = List.of("menu_style", "hud_style", "palette", "friends.hint",
        "friends.placeholder", "configs.active", "configs.placeholder", "items.global", "items.placeholder",
        "no_match", "search", "press");
    /** Texts of the shared setting rows; the style 9 menu draws its own rows. */
    private static final List<String> ROWS = List.of("choose", "items.open");
    private static final List<String> WITH_ROWS = List.of("gui.style2.", "gui.style3.", "gui.style5.", "gui.style6.",
        "gui.style7.");
    private static final List<String> ALL = List.of("gui.style2.", "gui.style3.", "gui.style5.", "gui.style6.",
        "gui.style7.", "gui.style9.");

    @Test
    void everyMenuDefinesTheTextsOfTheSharedPages() throws IOException {
        List<String> missing = new ArrayList<>();
        for (String language : List.of("en_us.json", "ru_ru.json")) {
            Set<String> keys = keys(language);
            for (String prefix : ALL) {
                for (String key : PAGES) {
                    need(missing, keys, language, prefix + key);
                }
            }
            for (String prefix : WITH_ROWS) {
                for (String key : ROWS) {
                    need(missing, keys, language, prefix + key);
                }
            }
        }
        assertTrue(missing.isEmpty(), "missing menu texts:\n" + String.join("\n", missing));
    }

    private static void need(List<String> missing, Set<String> keys, String language, String key) {
        if (!keys.contains(key)) {
            missing.add(language + " " + key);
        }
    }

    private static Set<String> keys(String file) throws IOException {
        Set<String> keys = new HashSet<>();
        try (Stream<Path> modules = Files.list(MODULES)) {
            for (Path module : (Iterable<Path>) modules::iterator) {
                Path lang = module.resolve("src/main/resources/assets/kuruma/lang");
                if (!Files.isDirectory(lang)) {
                    continue;
                }
                try (Stream<Path> files = Files.walk(lang)) {
                    for (Path path : (Iterable<Path>) files.filter(p -> p.getFileName().toString().equals(file))::iterator) {
                        try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
                            JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
                            keys.addAll(json.keySet());
                        }
                    }
                }
            }
        }
        return keys;
    }
}
