/**
 * Сервис интеграции с Discord.
 *
 * <p>Текущая runtime-реализация — {@code DiscordServiceImpl}: подключается к локальному
 * Discord IPC сокету (без native-библиотек), получает данные пользователя и аватар,
 * устанавливает Rich Presence и при недоступности Discord деградирует в состояние
 * {@code connected=false}, {@code online=false}, {@code avatar=null}.
 *
 * <p>Регистрируется в {@code HoloCoreEntrypoint.initServices()} и доступна через
 * {@link Holo.Project.api.service.ServiceRegistry}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.discord;

import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface DiscordService {

    /**
     * Возвращает роль/тег пользователя Discord.
     *
     * <p>Делегирует в {@link Holo.Project.api.role.RoleService} — роль из {@code holo/roles.json}.</p>
     *
     * @return строка роли, никогда не {@code null}
     */
    @NotNull
    String getRole();

    /**
     * Возвращает {@code true} если Discord-пользователь онлайн (статус Online/Idle/DND).
     *
     * <p>При недоступности Discord текущая реализация возвращает {@code false}.</p>
     *
     * @return статус онлайн
     */
    boolean isOnline();

    /**
     * Возвращает {@link Identifier} динамически загруженной текстуры аватара Discord,
     * или {@code null} если аватар ещё не загружен / Discord не подключён.
     *
     * <p>При {@code null} — UserComponent использует статическую иконку {@code GuiTextures.USER}.</p>
     *
     * @return идентификатор текстуры аватара, или {@code null}
     */
    @Nullable
    Identifier getAvatarTexture();

    /**
     * Возвращает {@code true} если Discord IPC-соединение активно.
     *
     * @return статус подключения
     */
    boolean isConnected();

    /**
     * Сигнализирует сервису о завершении работы (закрытие игры).
     *
     * <p>Реализация: останавливает IPC worker-поток.
     * Дефолтный контракт оставлен no-op для простых/тестовых реализаций.</p>
     */
    default void shutdown() {
        // Default: no-op
    }
}
