/**
 * FALLBACK реализация {@link Holo.Project.api.role.RoleService}.
 *
 * <h2>Назначение</h2>
 * <p>Определяет роль пользователя по его Minecraft-нику на основе локального файла
 * {@code holo/roles.json}. Используется как fallback до появления основной системы ролей.</p>
 *
 * <h3>Формат {@code holo/roles.json}:</h3>
 * <pre>{@code
 * {
 *   "default": "Player",
 *   "roles": {
 *     "someadmin": "Admin",
 *     "devname": "Developer"
 *   }
 * }
 * }</pre>
 * <p>Ключи в {@code roles} — в нижнем регистре. Поиск регистронезависим.</p>
 *
 * <h3>Поведение при отсутствии файла:</h3>
 * <ul>
 *   <li>Файл создаётся автоматически с пустым {@code roles} и {@code default = "Player"}.</li>
 *   <li>Все пользователи получают роль {@code "Player"}.</li>
 * </ul>
 *
 * <h3>TODO: основная система ролей (PLANNED, не реализована):</h3>
 * <p>В будущем планируется централизованная система ролей (server-provided/Discord-linked).
 * Когда она появится — {@code NicknameRoleServiceImpl} станет fallback'ом,
 * основная система будет зарегистрирована вместо этой реализации в {@code ServiceRegistry}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 * @see Holo.Project.api.role.RoleService
 */
package Holo.Project.core.role;

import Holo.Project.api.role.RoleService;
import Holo.Project.api.util.HoloLogger;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedHashMap;
import java.util.Map;

public final class NicknameRoleServiceImpl implements RoleService {

    /** Путь к файлу ролей. */
    private static final Path ROLES_FILE = Paths.get("holo", "roles.json");

    /** Роль по умолчанию для пользователей без явно назначенной роли (1:1 оригинал). */
    private static final String DEFAULT_ROLE_VALUE = "Player";

    /** Карта username (нижний регистр) → role. Thread-safe не требуется (single-threaded MC). */
    private final Map<String, String> roles = new LinkedHashMap<>();

    /** Текущая роль по умолчанию (из конфига или DEFAULT_ROLE_VALUE). */
    private String defaultRole = DEFAULT_ROLE_VALUE;

    public NicknameRoleServiceImpl() {
        load();
        HoloLogger.debug("RoleService: loaded {} custom role(s) from '{}'",
                roles.size(), ROLES_FILE);
    }

    @Override
    @NotNull
    public String getRole(@Nullable String username) {
        if (username == null || username.isBlank()) {
            return defaultRole;
        }
        return roles.getOrDefault(username.toLowerCase(), defaultRole);
    }

    @Override
    @NotNull
    public String getDefaultRole() {
        return defaultRole;
    }

    @Override
    public void setRole(@NotNull String username, @NotNull String role) {
        roles.put(username.toLowerCase(), role);
        save();
        HoloLogger.debug("RoleService: set role '{}' for '{}'", role, username);
    }

    @Override
    public void removeRole(@NotNull String username) {
        if (roles.remove(username.toLowerCase()) != null) {
            save();
            HoloLogger.debug("RoleService: removed role for '{}'", username);
        }
    }

    // ── I/O ──────────────────────────────────────────────────────────────────

    /**
     * Загружает роли из {@code holo/roles.json}.
     * Если файл отсутствует — создаёт его с дефолтной структурой.
     */
    private void load() {
        if (!Files.exists(ROLES_FILE)) {
            save(); // создать файл с дефолтами
            return;
        }

        try (Reader reader = Files.newBufferedReader(ROLES_FILE)) {
            JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();

            if (root.has("default") && root.get("default").isJsonPrimitive()) {
                defaultRole = root.get("default").getAsString();
            }

            if (root.has("roles") && root.get("roles").isJsonObject()) {
                JsonObject rolesObj = root.get("roles").getAsJsonObject();
                for (Map.Entry<String, JsonElement> entry : rolesObj.entrySet()) {
                    if (entry.getValue().isJsonPrimitive()) {
                        roles.put(entry.getKey().toLowerCase(), entry.getValue().getAsString());
                    }
                }
            }
        } catch (Exception e) {
            HoloLogger.error("RoleService: failed to load '{}': {}", ROLES_FILE, e.getMessage());
        }
    }

    /**
     * Сохраняет текущие роли в {@code holo/roles.json}.
     */
    private void save() {
        try {
            Files.createDirectories(ROLES_FILE.getParent());

            JsonObject rolesObj = new JsonObject();
            roles.forEach(rolesObj::addProperty);

            JsonObject root = new JsonObject();
            root.addProperty("default", defaultRole);
            root.add("roles", rolesObj);

            String json = new GsonBuilder()
                    .setPrettyPrinting()
                    .create()
                    .toJson(root);

            Files.writeString(ROLES_FILE, json);
        } catch (IOException e) {
            HoloLogger.error("RoleService: failed to save '{}': {}", ROLES_FILE, e.getMessage());
        }
    }
}
