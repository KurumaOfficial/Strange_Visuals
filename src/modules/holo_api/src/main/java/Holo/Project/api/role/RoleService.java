/**
 * Сервис управления ролями пользователей.
 *
 * <h2>Архитектура (2026-03-04)</h2>
 * <p>Роли отображаются в {@code UserComponent} GUI Theme 1 рядом с именем пользователя.</p>
 *
 * <h3>Текущая реализация (FALLBACK):</h3>
 * <ul>
 *   <li>{@code holo_core}: {@code NicknameRoleServiceImpl} — роль по Minecraft-нику
 *       из файла {@code holo/roles.json} (JSON-объект {@code {"roles": {"username": "Role"}, "default": "Player"}}).
 *       Если ник не найден — возвращается {@code getDefaultRole()} (= {@code "Player"}).
 *   </li>
 * </ul>
 *
 * <h3>TODO: основная система (PLANNED, не реализована):</h3>
 * <p>В будущем планируется централизованная система ролей (server-provided/Discord-linked),
 * которая будет основной реализацией этого интерфейса.
 * {@code NicknameRoleServiceImpl} остаётся как fallback при недоступности основной системы.</p>
 *
 * <h3>Интеграция:</h3>
 * <ul>
 *   <li>Регистрируется в {@code HoloCoreEntrypoint.initServices()} через {@code ServiceRegistry}.</li>
 *   <li>{@code DiscordService.getRole()} делегирует сюда (через текущее имя MC-сессии).</li>
 *   <li>При реальном Discord SDK — {@code DiscordServiceImpl} будет использовать Discord-роль напрямую,
 *       игнорируя {@code RoleService}.</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.role;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface RoleService {

    /**
     * Возвращает роль для указанного Minecraft-ника.
     *
     * <p>Если {@code username} равен {@code null} или не найден в хранилище ролей —
     * возвращается {@link #getDefaultRole()}.</p>
     *
     * @param username Minecraft-ник (регистронезависимо); может быть {@code null}
     * @return строка роли, никогда не {@code null}
     */
    @NotNull
    String getRole(@Nullable String username);

    /**
     * Возвращает роль по умолчанию для неизвестных пользователей.
     *
     * <p>Значение по умолчанию: {@code "Player"} (1:1 оригинал).</p>
     *
     * @return строка роли по умолчанию
     */
    @NotNull
    String getDefaultRole();

    /**
     * Назначает роль указанному Minecraft-нику.
     *
     * <p>Изменения персистируются в {@code holo/roles.json}.</p>
     *
     * @param username Minecraft-ник (не {@code null}, не пустой)
     * @param role     строка роли (не {@code null})
     */
    void setRole(@NotNull String username, @NotNull String role);

    /**
     * Удаляет кастомную роль для указанного пользователя.
     * После удаления {@link #getRole(String)} вернёт {@link #getDefaultRole()}.
     *
     * @param username Minecraft-ник (не {@code null})
     */
    void removeRole(@NotNull String username);
}
