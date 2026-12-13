package dev.kuruma.core.config;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.Setting;
import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Converts known, typed module preferences without executing actions or altering the source. */
final class LegacyProfiles {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/config");
    private static final int MAX_BYTES = 4 * 1024 * 1024;
    private final FeatureCatalog catalog;
    private final JsonObject rules;
    private final Set<String> seen = new HashSet<>();

    record Imported(String name, JsonObject sections, Path receipt) { }

    private LegacyProfiles(FeatureCatalog catalog, JsonObject rules) {
        this.catalog = catalog;
        this.rules = rules;
    }

    static void scan(Path directory, FeatureCatalog catalog, Consumer<Imported> store) {
        List<Path> locations = List.of(directory.resolveSibling("pulse").resolve("configs"), directory.resolve("imports"));
        if (locations.stream().noneMatch(Files::isDirectory)) {
            return;
        }
        try (InputStream schema = LegacyProfiles.class.getResourceAsStream("legacy-profiles.json")) {
            if (schema == null) {
                throw new IOException("Missing legacy profile mappings");
            }
            JsonObject rules = JsonParser.parseReader(new InputStreamReader(schema, StandardCharsets.UTF_8)).getAsJsonObject();
            LegacyProfiles importer = new LegacyProfiles(catalog, rules);
            for (Path location : locations) {
                importer.scanFolder(location, directory.resolve("imported"), store);
            }
        } catch (IOException | RuntimeException e) {
            LOGGER.warn("Could not initialise profile import", e);
        }
    }

    private void scanFolder(Path folder, Path receipts, Consumer<Imported> store) {
        if (!Files.isDirectory(folder, LinkOption.NOFOLLOW_LINKS)) {
            return;
        }
        try (var files = Files.list(folder)) {
            for (Path path : files.sorted().toList()) {
                String file = path.getFileName().toString();
                if (!file.toLowerCase(Locale.ROOT).endsWith(".json") || file.equalsIgnoreCase("index.json")
                    || file.equalsIgnoreCase("keys.json") || !Files.isRegularFile(path, LinkOption.NOFOLLOW_LINKS)) {
                    continue;
                }
                try {
                    if (Files.size(path) > MAX_BYTES) {
                        LOGGER.warn("Skipping oversized profile {}", path);
                        continue;
                    }
                    JsonElement parsed = JsonParser.parseString(Files.readString(path));
                    if (parsed instanceof JsonObject root) {
                        convert(root, file.substring(0, file.length() - 5), receipts, store);
                    }
                } catch (IOException | RuntimeException e) {
                    LOGGER.warn("Skipping unreadable profile {}", path, e);
                }
            }
        } catch (IOException e) {
            LOGGER.warn("Cannot list profiles in {}", folder, e);
        }
    }

    private void convert(JsonObject root, String fileName, Path receipts, Consumer<Imported> store) {
        JsonObject data = root.get("data") instanceof JsonObject wrapped ? wrapped : root;
        Integer version = data.has("version") ? integer(data.get("version")) : Integer.valueOf(1);
        if (version == null || version < 1 || version > 2 || !(data.get("modules") instanceof JsonObject modules)) {
            return;
        }
        JsonObject sections = new JsonObject();
        for (var entry : rules.entrySet()) {
            JsonObject rule = entry.getValue().getAsJsonObject();
            String id = rule.get("id").getAsString();
            Feature feature = catalog.find(id).orElse(null);
            if (feature == null) {
                continue;
            }
            JsonElement source = modules.get(entry.getKey());
            if (source == null) {
                source = modules.get(id);
            }
            if (source instanceof JsonObject module) {
                JsonObject section = section(feature, rule, module);
                if (!section.isEmpty()) {
                    sections.add(id, section);
                }
            }
        }
        if (sections.isEmpty()) {
            return;
        }
        JsonObject meta = data.get("metadata") instanceof JsonObject metadata ? metadata : data;
        String name = text(root.get("name"), text(meta.get("name"), fileName));
        // Ignore timestamps, cloud metadata and unsupported settings when detecting duplicates.
        String hash = fingerprint(name + "\n" + sections);
        Path receipt = receipts.resolve(hash);
        if (seen.add(hash) && !Files.exists(receipt)) {
            store.accept(new Imported(name, sections, receipt));
        }
    }

    private static String fingerprint(String content) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(content.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    private static JsonObject section(Feature feature, JsonObject rule, JsonObject module) {
        JsonObject section = new JsonObject();
        if (module.get("enabled") instanceof JsonPrimitive enabled && enabled.isBoolean()) {
            section.add(ConfigService.KEY_ENABLED, enabled);
        }
        Integer key = integer(module.get("key"));
        if (feature.bindable() && key != null && KeyBindSetting.isValidCode(key)) {
            section.addProperty(ConfigService.KEY_BIND, key == 0 ? KeyBindSetting.UNBOUND : key);
        }
        JsonObject settings = new JsonObject();
        if (module.get("settings") instanceof JsonObject source && rule.get("fields") instanceof JsonObject fields) {
            for (var entry : fields.entrySet()) {
                String id = entry.getKey();
                String label = entry.getValue().getAsString();
                Setting<?> target = feature.setting(id).orElse(null);
                JsonElement raw = source.has(label) ? source.get(label) : source.get(id);
                if (target == null || !target.isPersistent() || !(raw instanceof JsonObject field)) {
                    continue;
                }
                JsonElement mapped = value(target, field, rule, label);
                if (mapped != null) {
                    settings.add(id, mapped);
                }
            }
        }
        if (settings.isEmpty() && section.isEmpty()) {
            return section;
        }
        if (rule.get("defaults") instanceof JsonObject defaults) {
            defaults.entrySet().forEach(entry -> {
                if (!settings.has(entry.getKey()) && feature.setting(entry.getKey()).isPresent()) {
                    settings.add(entry.getKey(), entry.getValue());
                }
            });
        }
        if (!settings.isEmpty()) {
            section.add(ConfigService.KEY_SETTINGS, settings);
        }
        return section;
    }

    private static JsonElement value(Setting<?> target, JsonObject field, JsonObject rule, String label) {
        String type = text(field.get("type"), "");
        JsonElement raw = field.get("value");
        if (type.equals("color") && target instanceof ColorSetting) {
            float h = channel(field.get("hue"));
            float s = channel(field.get("saturation"));
            float b = channel(field.get("brightness"));
            return h >= 0 && s >= 0 && b >= 0 ? new JsonPrimitive(Color.HSBtoRGB(h, s, b)) : null;
        }
        if (type.equals("mode") && rule.get("modes") instanceof JsonObject modes && modes.get(label) instanceof JsonArray options) {
            if (target instanceof EnumSetting<?>) {
                return option(options, raw);
            }
            if (target instanceof MultiSelectSetting<?>) {
                JsonArray selected = new JsonArray();
                if (field.get("selectedIndices") instanceof JsonArray indices) {
                    for (JsonElement index : indices) {
                        JsonElement name = option(options, index);
                        if (name != null && !selected.contains(name)) {
                            selected.add(name);
                        }
                    }
                    if (indices.isEmpty()) {
                        return selected;
                    }
                } else if (option(options, raw) != null) {
                    selected.add(option(options, raw));
                }
                return selected.isEmpty() ? null : selected;
            }
        }
        if (!(raw instanceof JsonPrimitive scalar)) {
            return null;
        }
        if (scalar.isBoolean() && (target instanceof BooleanSetting && type.equals("boolean")
            || target instanceof GroupSetting && type.equals("folder"))) {
            return scalar;
        }
        if (scalar.isNumber() && type.equals("number") && Float.isFinite(scalar.getAsFloat())) {
            if (target instanceof FloatSetting || target instanceof IntSetting && integer(raw) != null) {
                return scalar;
            }
        }
        if (target instanceof KeyBindSetting && type.equals("key")) {
            Integer code = integer(raw);
            if (code != null && KeyBindSetting.isValidCode(code)) {
                return new JsonPrimitive(code == 0 ? KeyBindSetting.UNBOUND : code);
            }
        }
        return null;
    }

    private static JsonElement option(JsonArray options, JsonElement raw) {
        Integer index = integer(raw);
        if (index == null || index < 0 || index >= options.size() || options.get(index).isJsonNull()) {
            return null;
        }
        return options.get(index);
    }

    private static String text(JsonElement raw, String fallback) {
        return raw instanceof JsonPrimitive value && value.isString() && !value.getAsString().isBlank()
            ? value.getAsString() : fallback;
    }

    private static float channel(JsonElement raw) {
        if (raw instanceof JsonPrimitive value && value.isNumber() && value.getAsFloat() <= 1) {
            return value.getAsFloat();
        }
        return -1;
    }

    private static Integer integer(JsonElement raw) {
        if (raw instanceof JsonPrimitive value && value.isNumber()) {
            double number = value.getAsDouble();
            if ((int) number == number) {
                return (int) number;
            }
        }
        return null;
    }
}
