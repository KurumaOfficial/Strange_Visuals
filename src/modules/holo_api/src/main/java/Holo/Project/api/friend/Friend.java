package Holo.Project.api.friend;
import org.jetbrains.annotations.NotNull;

/**
 * Запись друга.
 *
 * <p>P2: создан для разблокировки FriendsListComponent на HOME странице GUI Theme 1.</p>
 *
 * @param username имя игрока
 * @param online   true если игрок сейчас онлайн
 *
 * @author Kuruma
 * @since 4.0.0
 */
public record Friend(@NotNull String username, boolean online) {}
