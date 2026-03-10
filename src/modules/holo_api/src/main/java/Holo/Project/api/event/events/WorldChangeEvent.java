/**
 * Событие смены мира (подключение к серверу / выход).
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.event.events;

import Holo.Project.api.event.Event;
import net.minecraft.client.world.ClientWorld;
import org.jetbrains.annotations.Nullable;

public record WorldChangeEvent(
    @Nullable ClientWorld previousWorld,
    @Nullable ClientWorld newWorld
) implements Event {

    /**
     * Проверяет, что это подключение к миру.
     *
     * @return true если подключаемся к миру
     */
    public boolean isJoining() {
        return newWorld != null;
    }

    /**
     * Проверяет, что это выход из мира.
     *
     * @return true если выходим из мира
     */
    public boolean isLeaving() {
        return newWorld == null && previousWorld != null;
    }
}
