/**
 * Точка доступа к Holo Core.
 *
 * <p>Интерфейс для получения основных сервисов ядра без
 * прямой зависимости от реализации HoloCoreEntrypoint.</p>
 *
 * <h2>Использование:</h2>
 * <pre>{@code
 * HoloCoreAccessor core = HoloCoreAccessor.getInstance();
 * if (core != null && core.isInitialized()) {
 *     ServiceRegistry services = core.services();
 *     EventBus events = core.events();
 * }
 * }</pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.core;

import Holo.Project.api.event.EventBus;
import Holo.Project.api.service.ServiceRegistry;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface HoloCoreAccessor {

    // ═══════════════════════════════════════════════════════════════
    // Singleton access
    // ═══════════════════════════════════════════════════════════════

    /**
     * Holder для lazy-инициализации singleton.
     */
    final class Holder {
        private static volatile HoloCoreAccessor instance;

        private Holder() {}

        static void setInstance(@Nullable HoloCoreAccessor accessor) {
            instance = accessor;
        }

        @Nullable
        static HoloCoreAccessor getInstance() {
            return instance;
        }
    }

    /**
     * Получает экземпляр accessor.
     *
     * @return accessor или null если Core не инициализирован
     */
    @Nullable
    static HoloCoreAccessor getInstance() {
        return Holder.getInstance();
    }

    /**
     * Устанавливает экземпляр accessor.
     *
     * <p>Вызывается только из HoloCoreEntrypoint при инициализации.</p>
     *
     * @param accessor экземпляр
     */
    static void setInstance(@Nullable HoloCoreAccessor accessor) {
        Holder.setInstance(accessor);
    }

    // ═══════════════════════════════════════════════════════════════
    // API
    // ═══════════════════════════════════════════════════════════════

    /**
     * Проверяет, инициализировано ли ядро.
     *
     * @return true если инициализировано
     */
    boolean isInitialized();

    /**
     * Получает ServiceRegistry.
     *
     * @return реестр сервисов
     * @throws IllegalStateException если ядро не инициализировано
     */
    @NotNull
    ServiceRegistry services();

    /**
     * Получает EventBus.
     *
     * @return шина событий
     * @throws IllegalStateException если ядро не инициализировано
     */
    @NotNull
    EventBus events();
}
