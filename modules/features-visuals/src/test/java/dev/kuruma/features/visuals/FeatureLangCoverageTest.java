package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.Setting;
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
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.Test;

/**
 * Every feature of this module has its name, description and every setting and option label in
 * both languages, so the menu never shows a raw key (audit 2026-12-02). The check reads the lang
 * files of all modules, as the runtime merges them.
 */
final class FeatureLangCoverageTest {

    private static final Path MODULES = Path.of("..").toAbsolutePath().normalize();

    @Test
    void everyFeatureTextExistsInEnglishAndRussian() throws IOException {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
        Set<String> english = keys("en_us.json");
        Set<String> russian = keys("ru_ru.json");
        List<Feature> features = new ArrayList<>();
        new VisualsFeatureProvider().registerFeatures(features::add);
        List<String> missing = new ArrayList<>();
        for (Feature feature : features) {
            need(missing, feature.nameKey(), english, russian);
            need(missing, feature.descriptionKey(), english, russian);
            for (Setting<?> setting : feature.settingList()) {
                check(missing, setting, english, russian);
            }
        }
        assertTrue(missing.isEmpty(), missing.size() + " lang keys missing:\n" + String.join("\n", missing));
    }

    private static void check(List<String> missing, Setting<?> setting, Set<String> english, Set<String> russian) {
        need(missing, setting.nameKey(), english, russian);
        need(missing, setting.descriptionKey(), english, russian);
        if (setting instanceof EnumSetting<?> choice) {
            for (Enum<?> option : choice.options()) {
                need(missing, optionKey(setting.nameKey(), option.name()), english, russian);
            }
        } else if (setting instanceof MultiSelectSetting<?> multi) {
            MultiSelect<?> value = multi.value();
            for (Enum<?> option : value.allowedOptions()) {
                need(missing, optionKey(setting.nameKey(), option.name()), english, russian);
            }
        } else if (setting instanceof GroupSetting group) {
            for (Setting<?> child : group.children()) {
                check(missing, child, english, russian);
            }
        }
    }

    private static String optionKey(String nameKey, String option) {
        return nameKey.substring(0, nameKey.length() - ".name".length()) + ".option." + option.toLowerCase(java.util.Locale.ROOT);
    }

    private static void need(List<String> missing, String key, Set<String> english, Set<String> russian) {
        if (!english.contains(key)) {
            missing.add("en " + key);
        }
        if (!russian.contains(key)) {
            missing.add("ru " + key);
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
