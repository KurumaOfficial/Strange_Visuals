package dev.kuruma.features.hud;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Who has which role, as the build fixed it (ADR-0239).
 *
 * <p>The directory is read from {@code assets/kuruma/roles.json} in the mod, which the build copies
 * from the roles file named in {@code gradle.properties}. Nothing is fetched from anywhere. A player
 * is found by account id, or - for accounts without one the server knows, such as offline ones - by
 * name, ignoring case; an id wins over a name. A player in neither list has no role here, and the
 * badge calls them a user.
 *
 * <pre>{@code
 * {"version": 1,
 *  "roles": [{"id": "developer", "name": "Developer", "color": "#FF5555"}],
 *  "players": [{"uuid": "069a79f4-44e9-4726-a5be-fca90e38aaf5", "name": "Notch", "role": "developer"}]}
 * }</pre>
 */
final class RoleDirectory {

    /** A role: its text and its colour (ARGB, or 0 for the layout's accent). */
    record Role(String id, String name, int color) {
    }

    static final String RESOURCE = "/assets/kuruma/roles.json";
    private static final int VERSION = 1;
    private static final int MAX_NAME = 24;
    private static final Pattern ID = Pattern.compile("[a-z][a-z0-9_]*");
    private static final Pattern COLOR = Pattern.compile("#[0-9a-fA-F]{6}");
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/roles");
    private static final RoleDirectory EMPTY = new RoleDirectory(Map.of(), Map.of());

    private final Map<UUID, Role> byId;
    private final Map<String, Role> byName;

    private RoleDirectory(Map<UUID, Role> byId, Map<String, Role> byName) {
        this.byId = byId;
        this.byName = byName;
    }

    static RoleDirectory empty() {
        return EMPTY;
    }

    /** The directory packed into this build; empty, with one warning, when it is missing or unreadable. */
    static RoleDirectory bundled() {
        try (InputStream stream = RoleDirectory.class.getResourceAsStream(RESOURCE)) {
            if (stream == null) {
                LOGGER.warn("The roles file {} is missing from the mod; everyone is a user", RESOURCE);
                return EMPTY;
            }
            return parse(new InputStreamReader(stream, StandardCharsets.UTF_8));
        } catch (IOException | IllegalArgumentException failure) {
            LOGGER.warn("Could not read the roles file {}; everyone is a user", RESOURCE, failure);
            return EMPTY;
        }
    }

    /** @throws IllegalArgumentException with the reason, when {@code source} is not a valid roles file */
    static RoleDirectory parse(Reader source) {
        JsonObject root;
        try {
            root = JsonParser.parseReader(source).getAsJsonObject();
        } catch (JsonParseException | IllegalStateException failure) {
            throw new IllegalArgumentException("not a JSON object", failure);
        }
        try {
            return build(root);
        } catch (IllegalStateException | UnsupportedOperationException | ClassCastException wrongShape) {
            throw new IllegalArgumentException("a value has the wrong type", wrongShape);
        }
    }

    private static RoleDirectory build(JsonObject root) {
        if (!root.has("version") || root.get("version").getAsInt() != VERSION) {
            throw new IllegalArgumentException("unsupported version, expected " + VERSION);
        }
        Map<String, Role> roles = new LinkedHashMap<>();
        for (JsonElement element : array(root, "roles")) {
            JsonObject entry = element.getAsJsonObject();
            String id = text(entry, "id");
            if (!ID.matcher(id).matches() || roles.containsKey(id)) {
                throw new IllegalArgumentException("bad or repeated role id '" + id + "'");
            }
            String name = text(entry, "name");
            if (name.length() > MAX_NAME) {
                throw new IllegalArgumentException("role '" + id + "' has a name over " + MAX_NAME + " characters");
            }
            roles.put(id, new Role(id, name, color(entry, id)));
        }
        Map<UUID, Role> byId = new HashMap<>();
        Map<String, Role> byName = new HashMap<>();
        for (JsonElement element : array(root, "players")) {
            JsonObject entry = element.getAsJsonObject();
            Role role = roles.get(text(entry, "role"));
            if (role == null) {
                throw new IllegalArgumentException("a player has the unknown role '" + text(entry, "role") + "'");
            }
            boolean named = entry.has("name");
            boolean identified = entry.has("uuid");
            if (!named && !identified) {
                throw new IllegalArgumentException("a player needs a uuid or a name");
            }
            if (identified) {
                UUID id = UUID.fromString(text(entry, "uuid"));
                if (byId.put(id, role) != null) {
                    throw new IllegalArgumentException("the uuid " + id + " is listed twice");
                }
            }
            if (named && byName.put(key(text(entry, "name")), role) != null) {
                throw new IllegalArgumentException("the name '" + text(entry, "name") + "' is listed twice");
            }
        }
        return new RoleDirectory(Map.copyOf(byId), Map.copyOf(byName));
    }

    private static JsonArray array(JsonObject object, String key) {
        if (!(object.get(key) instanceof JsonArray array)) {
            throw new IllegalArgumentException("'" + key + "' must be a list");
        }
        return array;
    }

    private static String text(JsonObject object, String key) {
        if (!object.has(key) || !object.get(key).isJsonPrimitive() || object.get(key).getAsString().isBlank()) {
            throw new IllegalArgumentException("'" + key + "' is missing or empty");
        }
        return object.get(key).getAsString().strip();
    }

    private static int color(JsonObject entry, String id) {
        if (!entry.has("color")) {
            return 0;
        }
        String color = text(entry, "color");
        if (!COLOR.matcher(color).matches()) {
            throw new IllegalArgumentException("role '" + id + "' has a colour that is not #RRGGBB");
        }
        return 0xFF000000 | Integer.parseInt(color.substring(1), 16);
    }

    private static String key(String name) {
        return name.toLowerCase(Locale.ROOT);
    }

    /** The role of the player, or {@code null} for none. {@code id} and {@code name} may be {@code null}. */
    Role roleOf(UUID id, String name) {
        Role role = id == null ? null : byId.get(id);
        if (role == null && name != null) {
            role = byName.get(key(name));
        }
        return role;
    }

    boolean isEmpty() {
        return byId.isEmpty() && byName.isEmpty();
    }
}
