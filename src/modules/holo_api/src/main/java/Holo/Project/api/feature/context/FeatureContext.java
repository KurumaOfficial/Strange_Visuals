/**
 * Контекст для фичи с доступом к API и ресурсам.
 *
 * <p>Передаётся во все lifecycle методы фичи:</p>
 * <ul>
 *   <li>onRegister — базовый контекст</li>
 *   <li>onEnable — контекст с доступом к миру</li>
 *   <li>onTick — контекст с текущим состоянием</li>
 *   <li>onDisable — контекст для cleanup</li>
 * </ul>
 *
 * <p>Immutable record — гарантирует thread-safety.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.context;

import Holo.Project.api.event.EventBus;
import Holo.Project.api.service.ServiceRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public record FeatureContext(
    @NotNull MinecraftClient client,
    @NotNull ServiceRegistry services,
    @NotNull EventBus eventBus
) {

    public FeatureContext {
        Objects.requireNonNull(client, "client cannot be null");
        Objects.requireNonNull(services, "services cannot be null");
        Objects.requireNonNull(eventBus, "eventBus cannot be null");
    }

    /**
     * Текущий мир клиента.
     *
     * @return мир или null если не в игре
     */
    @Nullable
    public ClientWorld world() {
        return client.world;
    }

    /**
     * Текущий игрок.
     *
     * @return игрок или null если не в игре
     */
    @Nullable
    public ClientPlayerEntity player() {
        return client.player;
    }

    /**
     * Проверяет, находится ли игрок в мире.
     *
     * @return true если мир и игрок доступны
     */
    public boolean isInGame() {
        return client.world != null && client.player != null;
    }

    /**
     * Проверяет, что игра не на паузе.
     *
     * @return true если игра активна
     */
    public boolean isGameActive() {
        return isInGame() && !client.isPaused();
    }
}
