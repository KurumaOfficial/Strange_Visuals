/**
 * Сервис управления списком друзей.
 *
 * <h2>Архитектура (2026-03-04)</h2>
 * <p>Используется в {@code FriendsListComponent} на HOME странице GUI Theme 1.</p>
 *
 * <h3>Текущая реализация (FALLBACK):</h3>
 * <ul>
 *   <li>{@code holo_core}: {@code FriendServiceFileImpl} — список друзей в файле
 *       {@code holo/friends.json} (JSON-массив Minecraft-ников).
 *       Онлайн-статус {@link Holo.Project.api.friend.Friend#online()} всегда {@code false}
 *       (TODO основная система).</li>
 * </ul>
 *
 * <h3>TODO: основная система друзей (PLANNED, не реализована):</h3>
 * <p>В будущем планируется серверная система друзей (server-based/Discord-linked).
 * Когда она появится — {@code FriendServiceFileImpl} станет fallback'ом,
 * основная система будет зарегистрирована вместо неё в {@code ServiceRegistry}.</p>
 *
 * <h3>Интеграция:</h3>
 * <ul>
 *   <li>Регистрируется в {@code HoloCoreEntrypoint.initServices()} через {@code ServiceRegistry}.</li>
 *   <li>Инжектируется в {@code HomePageComponent} для отображения списка друзей.</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.friend;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface FriendService {

    /**
     * Возвращает список всех друзей.
     *
     * @return неизменяемый список {@link Friend}
     */
    @NotNull
    List<Friend> getFriends();

    /**
     * Проверяет, является ли игрок другом.
     *
     * @param username имя игрока
     * @return true если друг
     */
    boolean isFriend(@NotNull String username);

    /**
     * Добавляет игрока в список друзей.
     *
     * @param username имя игрока
     */
    void addFriend(@NotNull String username);

    /**
     * Удаляет игрока из списка друзей.
     *
     * @param username имя игрока
     */
    void removeFriend(@NotNull String username);
}
