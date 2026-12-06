package dev.kuruma.menu.screens.style8;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.yggdrasil.ProfileResult;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.User;
import net.minecraft.core.UUIDUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The nicknames the account manager of style 8's vanilla title keeps (ADR-0491), in {@code config/kuruma/accounts.json},
 * and the switch to one of them: the game's user becomes an offline user of that name, and its profile with it, so
 * the next world or server is joined under the new name. Nothing is sent anywhere; the switch lasts until the game
 * closes, as the reference's does.
 */
final class Style8Accounts {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/start");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final int MIN_LENGTH = 3;
    private static final int MAX_LENGTH = 16;

    private final Path file;
    private final List<String> names = new ArrayList<>();

    Style8Accounts(Path file) {
        this.file = file;
        load();
    }

    static Style8Accounts standard() {
        return new Style8Accounts(Minecraft.getInstance().gameDirectory.toPath().resolve("config/kuruma/accounts.json"));
    }

    /** Whether {@code name} can be a player's name: 3 to 16 letters, digits or underscores. */
    static boolean valid(String name) {
        if (name == null) {
            return false;
        }
        String trimmed = name.strip();
        if (trimmed.length() < MIN_LENGTH || trimmed.length() > MAX_LENGTH) {
            return false;
        }
        for (int i = 0; i < trimmed.length(); i++) {
            char c = trimmed.charAt(i);
            if (!(c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z' || c >= '0' && c <= '9' || c == '_')) {
                return false;
            }
        }
        return true;
    }

    List<String> names() {
        return names;
    }

    /** Adds {@code name}; false when it is not a valid name or is kept already (case ignored). */
    boolean add(String name) {
        if (!valid(name) || contains(name)) {
            return false;
        }
        names.add(name.strip());
        save();
        return true;
    }

    boolean contains(String name) {
        String key = name.strip().toLowerCase(Locale.ROOT);
        for (String kept : names) {
            if (kept.toLowerCase(Locale.ROOT).equals(key)) {
                return true;
            }
        }
        return false;
    }

    void remove(String name) {
        if (names.remove(name)) {
            save();
        }
    }

    /** Plays as {@code name} from now on: an offline user and profile of that name. */
    static void use(String name) {
        if (!valid(name)) {
            return;
        }
        String trimmed = name.strip();
        Minecraft minecraft = Minecraft.getInstance();
        minecraft.user = new User(trimmed, UUIDUtil.createOfflinePlayerUUID(trimmed), "0", Optional.empty(), Optional.empty());
        minecraft.profileFuture = CompletableFuture.completedFuture(new ProfileResult(UUIDUtil.createOfflineProfile(trimmed)));
    }

    static String active() {
        User user = Minecraft.getInstance().getUser();
        return user == null ? "" : user.getName();
    }

    private void load() {
        names.clear();
        if (!Files.isRegularFile(file)) {
            return;
        }
        try {
            JsonElement root = JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8));
            JsonArray list = root.isJsonObject() && root.getAsJsonObject().has("accounts")
                ? root.getAsJsonObject().getAsJsonArray("accounts") : new JsonArray();
            for (JsonElement element : list) {
                if (element.isJsonPrimitive() && valid(element.getAsString()) && !contains(element.getAsString())) {
                    names.add(element.getAsString().strip());
                }
            }
        } catch (IOException | RuntimeException broken) {
            LOGGER.warn("Account list {} cannot be read; it starts empty", file, broken);
            names.clear();
        }
    }

    private void save() {
        JsonObject root = new JsonObject();
        JsonArray list = new JsonArray();
        names.forEach(list::add);
        root.add("accounts", list);
        try {
            Files.createDirectories(file.getParent());
            Path temporary = file.resolveSibling(file.getFileName() + ".tmp");
            Files.writeString(temporary, GSON.toJson(root), StandardCharsets.UTF_8);
            Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException failed) {
            // The list stays in memory for this session; the next save tries again.
            LOGGER.warn("Account list {} cannot be saved", file, failed);
        }
    }
}
