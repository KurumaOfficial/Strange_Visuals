/**
 * FALLBACK реализация {@link Holo.Project.api.friend.FriendService}.
 *
 * <h2>Назначение</h2>
 * <p>Хранит список друзей локально в файле {@code holo/friends.json}.
 * Используется как fallback до появления основной серверной системы друзей.</p>
 *
 * <h3>Формат {@code holo/friends.json}:</h3>
 * <pre>{@code
 * ["username1", "username2", "username3"]
 * }</pre>
 * <p>Массив Minecraft-ников. Поиск регистронезависим.</p>
 *
 * <h3>Ограничения fallback-реализации:</h3>
 * <ul>
 *   <li>{@link Holo.Project.api.friend.Friend#online()} всегда {@code false}
 *       — онлайн-статус требует серверной интеграции (TODO основная система).</li>
 *   <li>Список не синхронизируется между клиентами — только локальный.</li>
 * </ul>
 *
 * <h3>TODO: основная система друзей (PLANNED, не реализована):</h3>
 * <p>В будущем планируется серверная система друзей (возможно, через Holo-сервер или Discord).
 * Когда она появится — {@code FriendServiceFileImpl} станет fallback'ом,
 * основная система будет зарегистрирована вместо этой реализации в {@code ServiceRegistry}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 * @see Holo.Project.api.friend.FriendService
 */
package Holo.Project.core.friend;

import Holo.Project.api.friend.Friend;
import Holo.Project.api.friend.FriendService;
import Holo.Project.api.util.HoloLogger;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class FriendServiceFileImpl implements FriendService {

    /** Путь к файлу списка друзей. */
    private static final Path FRIENDS_FILE = Paths.get("holo", "friends.json");

    /**
     * Список Minecraft-ников друзей (оригинальный регистр для отображения).
     * Thread-safe не требуется — всё на MC client-thread.
     */
    private final List<String> friends = new ArrayList<>();

    public FriendServiceFileImpl() {
        load();
        HoloLogger.debug("FriendService: loaded {} friend(s) from '{}'",
                friends.size(), FRIENDS_FILE);
    }

    @Override
    @NotNull
    public List<Friend> getFriends() {
        // online = false: TODO основная система (серверная интеграция для онлайн-статуса)
        List<Friend> result = new ArrayList<>(friends.size());
        for (String name : friends) {
            result.add(new Friend(name, false));
        }
        return Collections.unmodifiableList(result);
    }

    @Override
    public boolean isFriend(@NotNull String username) {
        String lower = username.toLowerCase();
        for (String name : friends) {
            if (name.equalsIgnoreCase(lower)) return true;
        }
        return false;
    }

    @Override
    public void addFriend(@NotNull String username) {
        if (!isFriend(username)) {
            friends.add(username);
            save();
            HoloLogger.debug("FriendService: added '{}'", username);
        }
    }

    @Override
    public void removeFriend(@NotNull String username) {
        boolean removed = friends.removeIf(name -> name.equalsIgnoreCase(username));
        if (removed) {
            save();
            HoloLogger.debug("FriendService: removed '{}'", username);
        }
    }

    // ── I/O ──────────────────────────────────────────────────────────────────

    /**
     * Загружает список друзей из {@code holo/friends.json}.
     * Если файл отсутствует — список остаётся пустым (без создания файла,
     * файл создаётся при первом {@code addFriend}).
     */
    private void load() {
        if (!Files.exists(FRIENDS_FILE)) {
            return; // пустой список — нормальное состояние при первом запуске
        }

        try (Reader reader = Files.newBufferedReader(FRIENDS_FILE)) {
            JsonArray arr = JsonParser.parseReader(reader).getAsJsonArray();
            for (JsonElement el : arr) {
                if (el.isJsonPrimitive()) {
                    String name = el.getAsString();
                    if (!name.isBlank()) {
                        friends.add(name);
                    }
                }
            }
        } catch (Exception e) {
            HoloLogger.error("FriendService: failed to load '{}': {}", FRIENDS_FILE, e.getMessage());
        }
    }

    /**
     * Сохраняет текущий список друзей в {@code holo/friends.json}.
     */
    private void save() {
        try {
            Files.createDirectories(FRIENDS_FILE.getParent());

            JsonArray arr = new JsonArray();
            friends.forEach(arr::add);

            String json = new GsonBuilder()
                    .setPrettyPrinting()
                    .create()
                    .toJson(arr);

            Files.writeString(FRIENDS_FILE, json);
        } catch (IOException e) {
            HoloLogger.error("FriendService: failed to save '{}': {}", FRIENDS_FILE, e.getMessage());
        }
    }
}
