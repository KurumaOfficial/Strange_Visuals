package dev.kuruma.core.social;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import dev.kuruma.api.social.FriendManagementService;
import dev.kuruma.api.social.FriendService;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.entity.player.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;

/**
 * Persistent friend list used by the social features.
 *
 * <p>The list stores player names exactly as entered, compares them case-insensitively and
 * resolves UUID lookups through the current client connection. Every mutation is written to
 * {@code friends.json}; malformed files are reported and leave the in-memory list empty.</p>
 */
public final class MutableFriendService implements FriendService, FriendManagementService {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/friends");
    private static final Gson GSON = new GsonBuilder()
        .setPrettyPrinting()
        .disableHtmlEscaping()
        .create();

    private final Path file;
    private final Function<UUID, String> nameResolver;
    private final Set<String> friends = new LinkedHashSet<>();

    /**
     * Creates the service with the live client connection as the UUID resolver.
     *
     * @param file friends JSON path
     */
    public MutableFriendService(Path file) {
        this(file, MutableFriendService::resolvePlayerName);
    }

    /**
     * Creates the service with an explicit UUID resolver.
     *
     * <p>Visible for tests; production uses the client connection resolver.</p>
     *
     * @param file         friends JSON path
     * @param nameResolver UUID to player-name resolver
     */
    public MutableFriendService(Path file, Function<UUID, String> nameResolver) {
        this.file = Objects.requireNonNull(file, "file");
        this.nameResolver = Objects.requireNonNull(nameResolver, "nameResolver");
        load();
    }

    @Override
    public boolean isFriend(UUID playerId) {
        Objects.requireNonNull(playerId, "playerId");
        String name = nameResolver.apply(playerId);
        return name != null && isFriendName(name);
    }

    @Override
    public List<String> friendNames() {
        return List.copyOf(friends);
    }

    @Override
    public boolean addFriend(String name) {
        String normalized = normalize(name);
        if (normalized == null || findIgnoreCase(normalized) != null) {
            return false;
        }
        friends.add(normalized);
        save();
        return true;
    }

    @Override
    public boolean removeFriend(String name) {
        String normalized = normalize(name);
        if (normalized == null) {
            return false;
        }
        String existing = findIgnoreCase(normalized);
        if (existing == null) {
            return false;
        }
        friends.remove(existing);
        save();
        return true;
    }

    @Override
    public void clearFriends() {
        if (friends.isEmpty()) {
            return;
        }
        friends.clear();
        save();
    }

    @Override
    public boolean isFriendName(String name) {
        return findIgnoreCase(name) != null;
    }

    private String findIgnoreCase(String name) {
        for (String friend : friends) {
            if (friend.equalsIgnoreCase(name)) {
                return friend;
            }
        }
        return null;
    }

    private static String normalize(String name) {
        if (name == null) {
            return null;
        }
        String trimmed = name.trim();
        if (trimmed.isEmpty() || trimmed.length() > 32) {
            return null;
        }
        return trimmed;
    }

    private void load() {
        if (!Files.exists(file)) {
            return;
        }
        try {
            String text = Files.readString(file);
            JsonElement parsed = JsonParser.parseString(text);
            if (!parsed.isJsonObject()) {
                LOGGER.error("Friend file {} is not a JSON object", file);
                return;
            }
            JsonElement entries = parsed.getAsJsonObject().get("friends");
            if (entries == null || !entries.isJsonArray()) {
                LOGGER.error("Friend file {} has no 'friends' array", file);
                return;
            }
            JsonArray array = entries.getAsJsonArray();
            for (JsonElement entry : array) {
                if (!entry.isJsonPrimitive() || !entry.getAsJsonPrimitive().isString()) {
                    LOGGER.error("Ignoring non-string friend entry in {}", file);
                    continue;
                }
                String normalized = normalize(entry.getAsString());
                if (normalized != null) {
                    friends.add(normalized);
                }
            }
        } catch (IOException exception) {
            LOGGER.error("Cannot read friend file {}", file, exception);
        } catch (JsonParseException | IllegalStateException exception) {
            LOGGER.error("Cannot parse friend file {}", file, exception);
        }
    }

    private void save() {
        JsonObject root = new JsonObject();
        JsonArray array = new JsonArray();
        for (String friend : friends) {
            array.add(friend);
        }
        root.add("friends", array);
        try {
            Path parent = file.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            Files.writeString(file, GSON.toJson(root));
        } catch (IOException exception) {
            LOGGER.error("Cannot save friend file {}", file, exception);
        }
    }

    private static String resolvePlayerName(UUID playerId) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null) {
            return null;
        }
        if (minecraft.level != null) {
            Player player = minecraft.level.getPlayerByUUID(playerId);
            if (player != null) {
                return player.getGameProfile().name();
            }
        }
        if (minecraft.getConnection() == null) {
            return null;
        }
        PlayerInfo info = minecraft.getConnection().getPlayerInfo(playerId);
        return info == null ? null : info.getProfile().name();
    }
}
