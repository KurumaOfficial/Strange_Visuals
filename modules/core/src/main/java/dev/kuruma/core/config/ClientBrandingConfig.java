package dev.kuruma.core.config;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.kuruma.api.client.ClientBranding;
import dev.kuruma.api.client.ConfigSection;
import dev.kuruma.api.setting.SelectOption;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Loads display-name options once and persists their active id with the client config. */
public final class ClientBrandingConfig implements ClientBranding, ConfigSection {

    static final String FILE_NAME = "client-names.json";
    private static final String STRANGE_ID = "strange_visuals";
    private static final String SELECTED = "selected";
    private static final int NAME_LIMIT = 48;
    private static final Pattern ID = Pattern.compile("[a-z][a-z0-9_]*");
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/branding");

    private final Map<String, String> names;
    private final List<SelectOption> options;
    private String selected = DEFAULT_ID;
    private Runnable changed = () -> { };

    public ClientBrandingConfig(Path directory) {
        Map<String, String> entries = new LinkedHashMap<>();
        entries.put(DEFAULT_ID, DEFAULT_NAME);
        entries.put(STRANGE_ID, "Strange Visuals");
        Path file = directory.resolve(FILE_NAME);
        try {
            readNames(file, entries);
        } catch (IOException | JsonParseException e) {
            LOGGER.warn("Could not read display-name options from {}", file, e);
        }
        this.names = Map.copyOf(entries);
        this.options = entries.entrySet().stream().map(entry -> SelectOption.literal(entry.getKey(), entry.getValue())).toList();
    }

    private static void readNames(Path file, Map<String, String> entries) throws IOException {
        if (Files.notExists(file)) {
            Files.createDirectories(file.getParent());
            try {
                Files.writeString(file, "[]\n", StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
            } catch (FileAlreadyExistsException raced) {
                // Read the file another process supplied.
            }
        }
        try (var reader = Files.newBufferedReader(file)) {
            if (!(JsonParser.parseReader(reader) instanceof JsonArray array)) {
                LOGGER.warn("Expected an array of display names in {}", file);
                return;
            }
            for (int index = 0; index < array.size(); index++) {
                if (!addName(array.get(index), entries)) {
                    LOGGER.warn("Invalid or duplicate display name at index {} in {}", index, file);
                }
            }
        }
    }

    private static boolean addName(JsonElement element, Map<String, String> entries) {
        if (!(element instanceof JsonObject entry)) {
            return false;
        }
        String id = string(entry.get("id"));
        String name = string(entry.get("name")).strip();
        if (!ID.matcher(id).matches() || name.isEmpty() || name.codePointCount(0, name.length()) > NAME_LIMIT
            || name.codePoints().anyMatch(ClientBrandingConfig::invalidCharacter)) {
            return false;
        }
        return entries.putIfAbsent(id, name) == null;
    }

    private static boolean invalidCharacter(int codePoint) {
        return Character.isISOControl(codePoint) || codePoint == 0x2028 || codePoint == 0x2029
            || codePoint >= Character.MIN_SURROGATE && codePoint <= Character.MAX_SURROGATE;
    }

    private static String string(JsonElement value) {
        return value instanceof JsonPrimitive primitive && primitive.isString() ? primitive.getAsString() : "";
    }

    @Override
    public String name() {
        return names.get(selected);
    }

    @Override
    public String selectedId() {
        return selected;
    }

    @Override
    public List<SelectOption> options() {
        return options;
    }

    @Override
    public void select(String id) {
        if (names.containsKey(id) && !selected.equals(id)) {
            selected = id;
            changed.run();
        }
    }

    @Override
    public String key() {
        return "clientName";
    }

    @Override
    public void read(JsonObject stored) {
        String id = string(stored.get(SELECTED));
        selected = names.containsKey(id) ? id : DEFAULT_ID;
    }

    @Override
    public void write(JsonObject block) {
        block.addProperty(SELECTED, selected);
    }

    @Override
    public void listen(Runnable changed) {
        this.changed = changed;
    }
}
